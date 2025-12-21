# 2048 Game - Quick Reference Guide

## 🎮 Game Controls

**Swipe Gestures:**
- ← Swipe Left: Move tiles left
- → Swipe Right: Move tiles right
- ↑ Swipe Up: Move tiles up
- ↓ Swipe Down: Move tiles down

**Button:**
- "New Game": Restart the game (appears on win/game over)

---

## 🎨 Visual Features at a Glance

### Color-Coded Tiles
Each tile value has its own unique color for instant recognition:

```
┌─────────────────────────────────────────────┐
│  2    │  4    │  8    │  16               │
│ Beige │ Cream │ Light │ Orange            │
│       │       │Orange │                    │
├─────────────────────────────────────────────┤
│  32   │  64   │  128  │  256              │
│ Dark  │ Red   │ Light │ Gold              │
│Orange │Orange │ Gold  │                    │
├─────────────────────────────────────────────┤
│  512  │ 1024  │ 2048  │ 4096+             │
│ Deep  │ Amber │ Rich  │ Charcoal          │
│ Gold  │       │Amber  │                    │
└─────────────────────────────────────────────┘
```

### Text Colors
- **Dark text (#776E65):** On tiles 2 and 4
- **Light text (#F9F6F2):** On tiles 8 and above

### Animations
- **New tiles:** Pop-in with bounce effect
- **Duration:** 200ms (smooth and snappy)
- **Effect:** Scale + fade

---

## 📱 Screen Layout

```
╔══════════════════════════════════════╗
║                                      ║
║             2048                     ║  ← Game Title
║                                      ║
║    ┌─────────────────────────┐      ║
║    │  ┌──┬──┬──┬──┐          │      ║
║    │  │  │  │  │  │          │      ║
║    │  ├──┼──┼──┼──┤          │      ║
║    │  │  │  │  │  │  BOARD   │      ║  ← Game Board
║    │  ├──┼──┼──┼──┤          │      ║     (CardView)
║    │  │  │  │  │  │          │      ║
║    │  ├──┼──┼──┼──┤          │      ║
║    │  │  │  │  │  │          │      ║
║    │  └──┴──┴──┴──┘          │      ║
║    └─────────────────────────┘      ║
║                                      ║
║         [ New Game ]                 ║  ← Button
║                                      ║
╚══════════════════════════════════════╝
```

---

## 🎯 Design Specifications

### Spacing
- Tile margins: 8dp between tiles
- Board padding: 12dp inside board
- Screen margins: 24dp from edges
- Tile corner radius: 8dp
- Board corner radius: 12dp

### Typography
- Title: 48sp, Bold
- Large numbers (1000+): 28sp, Bold
- Medium numbers (100-999): 32sp, Bold
- Small numbers (2-99): 36sp, Bold
- All text: Centered, Bold

### Elevation
- Tiles: 4dp
- Board container: 8dp
- Status overlay: 16dp

### Dimensions
- Board: Square aspect ratio (1:1)
- Max board width: 500dp (for tablets)
- Responsive to screen size

---

## 🏗️ Project Structure

```
app/src/main/
├── java/.../twopower11/
│   ├── MainActivity.java           ← Main game logic
│   ├── Entity/
│   │   └── Board.java             ← Game board model
│   └── service/
│       ├── GameService.java       ← Service interface
│       ├── GameServiceImpl.java   ← Service implementation
│       ├── MoveService.java       ← Move interface
│       └── MoveServiceImpl.java   ← Move logic
└── res/
    ├── drawable/                  ← Tile backgrounds
    │   ├── board_background.xml
    │   ├── tile_*.xml (14 files)
    ├── layout/
    │   └── activity_main.xml      ← UI layout
    ├── values/
    │   ├── colors.xml             ← Color palette
    │   ├── dimens.xml             ← Dimensions
    │   ├── strings.xml            ← Text strings
    │   └── themes.xml             ← App theme
    └── xml/                       ← Android configs
```

---

## 🚀 Build Commands

```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Build release APK
./gradlew assembleRelease

# Run all tasks
./gradlew tasks
```

---

## 📦 APK Location

```
app/build/outputs/apk/debug/app-debug.apk
```

**Size:** 5.4 MB  
**Target:** Android 7.0+ (API 24+)

---

## 🎨 Customization Tips

### Change Tile Colors
Edit: `app/src/main/res/values/colors.xml`
```xml
<color name="tile_2">#YOUR_COLOR</color>
```

### Adjust Spacing
Edit: `app/src/main/res/values/dimens.xml`
```xml
<dimen name="tile_margin">8dp</dimen>
```

### Modify Animations
Edit: `MainActivity.java` → `animateTile()` method
```java
animatorSet.setDuration(200); // milliseconds
```

### Change Board Size
Edit: `MainActivity.java` → `onCreate()` method
```java
board = new Board(4, 2048, 2); // (size, win value, starting value)
```

---

## ✨ Key Features

✅ Authentic 2048 color scheme  
✅ Smooth pop-in animations  
✅ Rounded corners everywhere  
✅ Elevated card design  
✅ Dynamic text sizing  
✅ Smart text colors  
✅ Responsive layout  
✅ Professional polish  
✅ Swipe gesture controls  
✅ Win/lose detection  

---

**Ready to Play!** 🎮

The app is fully functional with a professional UI. Just install the APK or run in Android Studio!
