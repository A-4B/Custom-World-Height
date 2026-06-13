# Custom World Height Mod Documentation

## What this mod does
This mod allows players to set custom height limits for Minecraft dimensions using commands.

## ⚠️ CRITICAL WARNINGS
1. **ALWAYS set your desired world height BEFORE creating a new world!**
2. **NEVER change the world height while a world is loaded!**
3. **After changing height with the command, QUIT MINECRAFT COMPLETELY and restart BEFORE playing!**
4. **Using an existing world with a different height limit WILL cause crashes, world corruption, or other issues!**

## Components

### 1. Main Class (`CustomWorldHeight.java`)
- Path: `src/main/java/com/custom_world_height/hindustani_gamer_fardin/CustomWorldHeight.java`
- Initializes the mod
- Loads the config file
- Registers the `/customworldheight` command

### 2. Config Class (`CustomWorldHeightConfig.java`)
- Path: `src/main/java/com/custom_world_height/hindustani_gamer_fardin/CustomWorldHeightConfig.java`
- Handles saving and loading custom height limits to a JSON config file
- The config is stored at `.minecraft/config/custom-world-height.json`

### 3. Command Class (`CustomWorldHeightCommand.java`)
- Path: `src/main/java/com/custom_world_height/hindustani_gamer_fardin/CustomWorldHeightCommand.java`
- Implements the `/customworldheight` command
- Requires operator permissions (level 2)
- Usage:
  - `/customworldheight <height>` - Sets height limit for current dimension
  - `/customworldheight <height> <dimension>` - Sets height limit for specified dimension (e.g., `overworld`, `the_nether`, `the_end`)
- **NOTE:** Per-dimension height ranges:
  - Overworld: Y=-64 to Y=(height-65) (bedrock layer remains at bottom)
  - Nether: Y=0 to Y=(height-1)
  - End: Y=0 to Y=(height-1)
  - Example: `/customworldheight 512 overworld` will give a world from Y=-64 to Y=447!


### 4. Mixin (`DimensionTypeMixin.java`)
- Path: `src/main/java/com/custom_world_height/hindustani_gamer_fardin/mixin/DimensionTypeMixin.java`
- Modifies Minecraft's `DimensionType` class
- Injects custom height and minY (set to 0) values from config
- Overrides the default dimension height limits

### 5. Configuration Files
- `fabric.mod.json`: Mod metadata and entrypoints
- `custom-world-height.mixins.json`: Mixin configuration for server/common
- `custom-world-height.client.mixins.json`: Mixin configuration for client

## How to use
1. Launch Minecraft with the mod installed
2. Join/create a world (set height BEFORE creating if possible!)
3. Run `/customworldheight <height>` or `/customworldheight <height> <dimension>`
4. **QUIT MINECRAFT COMPLETELY**
5. Restart Minecraft
6. Create a NEW world to use your custom height!

## How it works
1. When the mod loads, it reads the config file (or creates a new one if it doesn't exist)
2. The `/customworldheight` command is registered
3. When a player uses the command, the config is updated and saved
4. Mixins intercept calls to `DimensionType.height()` and `DimensionType.minY()` and return the custom configured values (minY is set to 0, so height goes upward)
