# Snake and Ladder Android Game 🎲🐍🪜

A fully-featured Android implementation of the classic Snake and Ladder board game with smooth animations and interactive UI.

## Features ✨

### 🎮 Gameplay Features
- **2-Player Game**: Play with customizable player names
- **Random Board Generation**: Snakes (4-9) and Ladders (6-11) are randomly generated each game
- **100-Cell Board**: Classic 10x10 board layout

### 🎨 Visual Features
- **Smooth Animations**:
  - Dice rolling animation with rotating dice showing actual dots (1-6)
  - Player token movement across board cells
  - Snake bite animation with shaking and red pulsing effect
  - Ladder climb animation with green sparkle effects
  
- **Interactive Dice**: 
  - Clickable dice view that displays actual dice faces with dots
  - Realistic 3D rotation effect when rolling
  - Bounce and scale animations

- **Beautiful Board Design**:
  - Checkered board pattern with alternating colors
  - Curved snake bodies with detailed heads and eyes
  - Ladder rungs with side rails
  - Color-coded player tokens with initials

### 🎯 Game Mechanics
- **Exact Win**: Players must roll the exact number to reach position 100
- **Turn-Based Play**: Automatic turn switching between players
- **Snake & Ladder Detection**: Automatic handling of snakes and ladders
- **Recursive Path Finding**: Handles multiple snakes/ladders in sequence
- **Winner Celebration**: Dialog popup when a player wins

## Project Structure 📁

```
app/src/main/java/org/gaurang/lld/snake_ladder/
├── Entity/
│   ├── Board.java          # Board logic with random generation
│   ├── Player.java         # Player entity with Parcelable support
│   ├── Snake.java          # Snake entity
│   ├── Ladder.java         # Ladder entity
│   └── Dice.java           # Dice entity
├── ui/
│   ├── MainActivity.java   # Player name input screen
│   ├── GameActivity.java   # Main game screen
│   ├── BoardView.java      # Custom board view with animations
│   └── DiceView.java       # Custom dice view with roll animation
```

## Technical Details 🔧

### Android Components Used
- **Custom Views**: BoardView and DiceView with Canvas drawing
- **ValueAnimator**: For smooth animations
- **Parcelable**: For passing data between activities
- **Material Design**: Using Material Components for UI
- **Handler & Looper**: For timing and animation sequencing

### Animation Types
1. **Dice Roll Animation**:
   - 720-degree rotation
   - Scale effect (1.0 → 1.2 → 1.0)
   - Random value changes during roll
   - Duration: 800ms

2. **Player Movement**:
   - Smooth position interpolation
   - Accelerate-decelerate interpolator
   - Duration: 500ms

3. **Snake Bite Animation**:
   - Red pulsing circle effect
   - Token shake effect
   - Bounce interpolator
   - Duration: 800ms

4. **Ladder Climb Animation**:
   - Green sparkle particles
   - Upward movement effect
   - Bounce interpolator
   - Duration: 800ms

## Building the Project 🛠️

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24 or higher
- Gradle 8.1.0

### Build Instructions

1. **Open the project in Android Studio**
   ```bash
   cd /path/to/Snakes_Ladder
   # Open with Android Studio
   ```

2. **Sync Gradle**
   - Click "Sync Project with Gradle Files" in Android Studio

3. **Run on Device/Emulator**
   - Connect an Android device or start an emulator
   - Click the "Run" button or use `Shift + F10`

### Build from Command Line
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug
```

## How to Play 🎮

1. **Launch the App**: Open Snake and Ladder on your Android device

2. **Enter Player Names**: 
   - Enter names for Player 1 and Player 2 (optional, defaults provided)
   - Names must be different
   - Click "Start Game"

3. **Playing the Game**:
   - Click the dice or "Roll Dice" button to roll
   - Watch your token move across the board
   - If you land on a snake head 🐍, you'll slide down to its tail
   - If you land on a ladder start 🪜, you'll climb up to the top
   - First player to reach position 100 wins!

4. **Winning**:
   - You must roll the exact number to reach 100
   - Winner gets a celebration dialog
   - Choose "New Game" or "Exit"

## Game Rules 📋

- Starting position: 0
- Winning position: 100
- Players take turns rolling a 6-sided dice
- Move forward by the number shown on dice
- Landing on snake head: Slide down to tail
- Landing on ladder start: Climb up to top
- Must roll exact number to win
- If roll exceeds 100, stay in current position

## Customization Options 🎨

### Changing Colors
Edit `app/src/main/res/values/colors.xml`:
```xml
<color name="player1_color">#2196F3</color>  <!-- Blue -->
<color name="player2_color">#E91E63</color>  <!-- Pink -->
<color name="snake_color">#FF5722</color>    <!-- Red -->
<color name="ladder_color">#4CAF50</color>   <!-- Green -->
```

### Adjusting Snake/Ladder Count
Edit `Board.java`:
```java
// Line ~28-29
int numberOfSnakes = random.nextInt(6) + 4;    // 4-9 snakes
int numberOfLadders = random.nextInt(6) + 6;   // 6-11 ladders
```

### Animation Speed
Edit animation durations in `BoardView.java` and `DiceView.java`:
```java
animator.setDuration(500);  // Adjust milliseconds
```

## Future Enhancements 💡

- [ ] Add sound effects
- [ ] Support for more than 2 players
- [ ] Online multiplayer
- [ ] Different board themes
- [ ] Achievement system
- [ ] Game statistics and history
- [ ] Custom board editor
- [ ] AI opponent mode

## License 📄

This project is open source and available for educational purposes.

## Credits 👏

Developed by Gaurang Kaushik
- Original Java console version converted to Android
- All animations and UI designed from scratch
- Uses Material Design components

## Support 🤝

For issues, questions, or suggestions, please create an issue in the project repository.

---

Enjoy playing Snake and Ladder! 🎉🎲
