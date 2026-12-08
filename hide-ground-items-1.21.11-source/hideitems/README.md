# Hide Ground Items (Fabric, client-side)
Hides dropped item entities so they don't render (great for lag with big item farms/water streams).
Items still exist and can be picked up - they're just not drawn.

- Toggle key: **H** (rebind in Options > Controls > Hide Ground Items)
- State is saved in `config/hideitems.properties` (`hideItems=true/false`)

## Build
Requires JDK 21.
    gradle wrapper      (or copy a gradle wrapper from the Fabric example mod)
    ./gradlew build
Jar appears in build/libs/. Put it in your mods folder with Fabric Loader + Fabric API (MC 1.21.11).
For another Minecraft version, change the versions in gradle.properties (see https://fabricmc.net/develop).
