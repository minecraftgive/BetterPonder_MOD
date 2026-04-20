# BetterPonder
![BetterPonder_mod_icon.png](BetterPonder_mod_icon.png)

### AI assisted

Little QoL improvement to the mod Ponder


### SpeedUp
- **Z** - Set to 1x 
- **X** - SlowDown
- **C** - SpeedUp
- Range [1,10]

### Quick Think Back
- **B** - To previous screen about PonderUI

## For DEV

### Environment
- Java 21
- Gradle
- NeoForge 1.21.1
- Add Create and Ponder to lib

### How to Build
```bash
./gradlew build
```

### Run with Client
```bash
./gradlew runClient
```

## Tech

Use 'Mixin' to modded PonderUI Class:
- Read KeyCode through GLFW
- @Inject SpeedUp Logic
- Show Current Speed

## License

LGPL 3