# ESP (Fabric, Minecraft 1.21.11)

## Layout
    ESP/
    ├── settings.gradle, build.gradle, gradle.properties
    └── src/main/
        ├── java/com/example/mobesp/
        │   ├── MobEspClient.java        entry point
        │   ├── EspKeybind.java          key registration and toggle
        │   ├── EspState.java            on/off, targets, colours
        │   └── mixin/
        │       ├── EntityRendererMixin.java   outline + distance culling
        │       └── LevelRendererMixin.java    hidden chunk sections
        └── resources/
            ├── fabric.mod.json, mobesp.mixins.json
            └── assets/mobesp/lang/en_us.json

## Build
1. Install JDK 21 and check with `java -version`.
2. Install Gradle 9.5 (https://gradle.org/releases/) and check with `gradle -v`.
3. Unzip, open a terminal in the `ESP` folder, run `gradle build`
   (the first run downloads Minecraft and takes several minutes).
4. The mod is `build/libs/ESP.jar` (not the `-sources` jar).

## Install
1. Run the Fabric installer (https://fabricmc.net/use/) for 1.21.11, loader 0.19.5 or newer.
2. Download Fabric API for 1.21.11.
3. Put Fabric API and `ESP.jar` in the mods folder:
   - Windows: `%APPDATA%\.minecraft\mods`
   - macOS: `~/Library/Application Support/minecraft/mods`
   - Linux: `~/.minecraft/mods`
4. Start the Fabric 1.21.11 profile.

## Use
Press 9 to toggle. Rebind under Options > Controls > Key Binds > ESP.
9 is also vanilla "Hotbar Slot 9": rebind or unbind that one to avoid the clash.
Red = hostile, green = other mobs, cyan = players.
