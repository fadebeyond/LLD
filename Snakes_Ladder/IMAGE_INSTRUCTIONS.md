# Snake and Ladder Image Instructions

## Required Steps

Please save the snake and ladder images you provided to the following locations:

### Snake Images:
1. **Purple snake** → `app/src/main/res/drawable/snake1.png`
2. **Red snake** → `app/src/main/res/drawable/snake2.png`
3. **Yellow-blue snake** → `app/src/main/res/drawable/snake3.png`

### Ladder Images:
4. **Orange ladder** → `app/src/main/res/drawable/ladder1.png`
5. **Yellow ladder** → `app/src/main/res/drawable/ladder2.png`
6. **Green ladder** → `app/src/main/res/drawable/ladder3.png`

## How to Save:

1. Open the `app/src/main/res/drawable/` folder
2. Drag and drop each image into this folder
3. Rename them according to the names above (snake1.png, snake2.png, etc.)

## After Saving Images:

Run: `./gradlew assembleDebug installDebug`

## New Game Features Implemented:

✅ **Snake and Ladder Images**: Uses your provided PNG images for realistic game pieces
✅ **Guaranteed Snake 99→4**: There's always a big snake from position 99 to 4 (like classic games!)
✅ **Double Chance on 6**: When you roll a 6, you get another turn
✅ **Three 6s Rule**: If you roll three 6s in a row, your turn is voided (no movement)
✅ **Larger Player Tokens**: Player pieces are 50% bigger and easier to see

The code will work without images (won't crash), but to see your custom snakes and ladders, please save the images first!
