# FRIEND online — source project v0.2.0

This is a starter client-mod project for Minecraft Java Edition. It is **not yet a complete internet multiplayer product**.

## Included source targets
- Fabric 1.21.1
- Fabric 1.21.11 (added in this update)
- Forge 1.20.1

Forge 1.21.11 is intentionally not claimed as supported: the Forge project does not provide a matching 1.21.11 target in this starter. Do not upload a JAR under a loader/game-version combination unless it builds and is tested against that exact combination. If a compatible Forge-family loader is needed for 1.21.11, evaluate NeoForge as a separate target.

## Features in this starter
- Title-screen `FRIEND online` button
- Friend screen shell
- Backend HTTP client interface for listing friends and sending friend requests / invites
- Backend API contract in `backend-api/`

## Not implemented yet
- A deployed account/presence service
- OAuth sign-in and identity verification
- Live presence polling / right-side popups
- Secure relay / NAT traversal for singleplayer and private multiplayer invitations
- End-to-end join flow and cross-version protocol translation

A local singleplayer world is not reachable over the internet just because a client mod is installed. Internet invites require a hosted rendezvous and relay/server component, plus security and consent controls.

## Build
Use Java 21 for 1.21.x and Java 17 for Forge 1.20.1. Gradle must be installed.

```bash
cd fabric-1.21.11
gradle build
```

```bash
cd fabric-1.21.1
gradle build
```

```bash
cd forge-1.20.1
gradle build
```

JAR files, if the builds succeed, are in each module's `build/libs/` folder. The ZIP contains source, not prebuilt/tested JARs.

## Modrinth
Create one Modrinth project named `FRIEND online`, then upload each tested JAR as a separate version with exact loader and Minecraft-version metadata. Do not upload placeholder or untested builds. Add a privacy policy before collecting account IDs or presence data.
