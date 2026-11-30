# VanillaFlow — FastStart baseline

Target: Minecraft Java 26.3, Fabric, Java 25.

This initial module measures two startup milestones:
- time from mod class initialization to Fabric client entrypoint;
- time from mod class initialization to CLIENT_STARTED.

It does not claim to improve FPS or reduce Minecraft startup time yet. It does not remove mobs, particles, animations, blocks, textures, or change graphics settings. It does not move game-state work to background threads.

The GitHub Actions workflow builds the JAR with Java 25 and Gradle 9.6. The artifact is published as a downloadable workflow artifact.
