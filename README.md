# MoneyKarty – Minecraft Player Card Mod (Fabric)

MoneyKarty is a client-side Fabric mod for Minecraft 1.21.11 that adds a player info card HUD: press **J** while looking at a player to open a centered card showing their username, skin, stats (deaths, kills, time played) and a rotating presentation with a server logo on the back, plus a **K** key to download the selected player's skin to your game folder.

## Features

- Press **J** while your crosshair is on a player to open a centered player card.
- The card shows the player's username and skin (head and body texture).
- The card can be rotated with the left and right arrow keys; the back side displays the server data logo and server name.
- Shows deaths, kills, and play time when the configured stats endpoint provides them; otherwise it safely shows N/A.
- Press **K** to save the selected player's skin as a PNG in `.minecraft/moneykarty/skins/`.
- Both keys are registered as configurable key bindings in the Minecraft controls menu.
- Works purely client-side; no server-side installation is required.
- If the target player leaves the world, the card closes automatically.

## Install

1. Install the Fabric Loader for Minecraft 1.21.11.
2. Install the Fabric API mod for Minecraft 1.21.11.
3. Place the `moneykarty-1.0.0.jar` file into your `.minecraft/mods` folder.
4. Start Minecraft using the Fabric profile for 1.21.11.

## Use

1. Launch the game and join any world or server.
2. Aim your crosshair at another player.
3. Press **J** (or your rebound key) to open the player card with their skin, name, and stats.
4. Hold the left or right arrow key to rotate the card and view the back side.
5. Press **K** (or your rebound key) while the card is open to save the skin to `.minecraft/moneykarty/skins/<playername>.png`.
6. Press **J** again to close the card.

Notes:

- The statistics endpoint is configured in `StatsService.java` before building. The server must expose compatible JSON data (`deaths`, `kills`, `timePlayed`, and optionally `server.name`); otherwise the card shows zero or N/A values without breaking the HUD.
- Java 21 is required.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/d3da851e-7310-4c71-9d11-ca564c161696?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=d3da851e-7310-4c71-9d11-ca564c161696
