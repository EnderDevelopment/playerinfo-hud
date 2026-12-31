package com.moneykarty.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.UUID;

/**
 * Fetches player statistics (deaths, kills, time played) for the card from a
 * public HTTP stats endpoint. When the request fails the fields show N/A and
 * the card keeps rendering, so the HUD never breaks.
 */
public final class StatsService {
    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private static final String ENDPOINT = "https://api.minotar.eu/stats/";

    private static String deaths = "N/A";
    private static String kills = "N/A";
    private static String timePlayed = "N/A";
    private static String serverName = "Unknown server";
    private static boolean loading;
    private static UUID requestedId;

    private StatsService() {
    }

    /** Sends an async request for the stats of the given player. */
    public static void request(String name, UUID id) {
        requestedId = id;
        deaths = "N/A";
        kills = "N/A";
        timePlayed = "N/A";
        loading = true;
        String url = ENDPOINT + (id != null ? id.toString().replace("-", "") : name);
        HTTP.sendAsync(HttpRequest.newBuilder(URI.create(url))
                        .timeout(Duration.ofSeconds(5))
                        .header("User-Agent", "MoneyKarty/1.0.0")
                        .GET().build(),
                HttpResponse.BodyHandlers.ofString())
                .thenAccept(StatsService::onResponse)
                .exceptionally(t -> {
                    loading = false;
                    return null;
                });
    }

    private static void onResponse(HttpResponse<String> response) {
        try {
            JsonObject root = JsonParser.parseString(response.body()).getAsJsonObject();
            deaths = String.valueOf(optLong(root, "deaths"));
            kills = String.valueOf(optLong(root, "kills"));
            timePlayed = formatDuration(optLong(root, "timePlayed"));
            if (root.has("server") && root.get("server").isJsonObject()) {
                JsonObject server = root.getAsJsonObject("server");
                if (server.has("name")) {
                    serverName = server.get("name").getAsString();
                }
            }
            loading = false;
        } catch (Exception e) {
            loading = false;
        }
    }

    private static long optLong(JsonObject object, String key) {
        return object.has(key) && object.get(key).isJsonPrimitive()
                ? object.get(key).getAsLong() : 0L;
    }

    private static String formatDuration(long seconds) {
        if (seconds < 0) {
            seconds = 0;
        }
        long days = seconds / 86400;
        long hours = (seconds % 86400) / 3600;
        long minutes = (seconds % 3600) / 60;
        if (days > 0) {
            return days + "d " + hours + "h";
        }
        if (hours > 0) {
            return hours + "h " + minutes + "m";
        }
        return minutes + "m";
    }

    /** Called on the render thread so the HUD can show a loading hint. */
    public static void checkStale(Minecraft minecraft) {
        if (loading && requestedId != null
                && !requestedId.equals(CardState.playerId())) {
            loading = false;
        }
    }

    public static String deaths() {
        return deaths;
    }

    public static String kills() {
        return kills;
    }

    public static String timePlayed() {
        return timePlayed;
    }

    public static String serverName() {
        return serverName;
    }

    public static boolean isLoading() {
        return loading;
    }
}
