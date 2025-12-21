package org.gaurang.lld.snake_ladder.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;

import org.gaurang.lld.snake_ladder.Entity.Board;
import org.gaurang.lld.snake_ladder.Entity.Ladder;
import org.gaurang.lld.snake_ladder.Entity.Player;
import org.gaurang.lld.snake_ladder.Entity.Snake;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BoardView extends View {

    private static final int BOARD_SIZE = 10;
    private static final int TOTAL_CELLS = 100;

    private Paint cellPaint;
    private Paint cellAltPaint;
    private Paint textPaint;
    private Paint snakePaint;
    private Paint ladderPaint;
    private Paint playerPaint;
    private Paint snakeHeadPaint;
    private Paint ladderTopPaint;

    private Board board;
    private List<Player> players;
    private float cellSize;
    private Map<Integer, PointF> cellCenters;
    
    // Snake and Ladder bitmaps
    private Bitmap[] snakeBitmaps;
    private Bitmap[] ladderBitmaps;
    
    // Animation variables
    private Player animatingPlayer;
    private PointF animationStart;
    private PointF animationEnd;
    private float animationProgress = 0f;
    private boolean isAnimating = false;
    private AnimationType animationType = AnimationType.MOVE;
    private float snakeBiteScale = 1f;
    private float ladderClimbOffset = 0f;

    private enum AnimationType {
        MOVE, SNAKE_BITE, LADDER_CLIMB
    }

    public BoardView(Context context) {
        super(context);
        init();
    }

    public BoardView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public BoardView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        cellPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        cellPaint.setColor(Color.parseColor("#F5E6D3"));
        cellPaint.setStyle(Paint.Style.FILL);

        cellAltPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        cellAltPaint.setColor(Color.parseColor("#D4A574"));
        cellAltPaint.setStyle(Paint.Style.FILL);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextAlign(Paint.Align.CENTER);

        snakePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        snakePaint.setColor(Color.parseColor("#FF5722"));
        snakePaint.setStyle(Paint.Style.STROKE);
        snakePaint.setStrokeWidth(8);
        snakePaint.setStrokeCap(Paint.Cap.ROUND);

        snakeHeadPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        snakeHeadPaint.setColor(Color.parseColor("#D32F2F"));
        snakeHeadPaint.setStyle(Paint.Style.FILL);

        ladderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        ladderPaint.setColor(Color.parseColor("#4CAF50"));
        ladderPaint.setStyle(Paint.Style.STROKE);
        ladderPaint.setStrokeWidth(6);

        ladderTopPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        ladderTopPaint.setColor(Color.parseColor("#2E7D32"));
        ladderTopPaint.setStyle(Paint.Style.FILL);

        playerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        playerPaint.setStyle(Paint.Style.FILL);

        cellCenters = new HashMap<>();
        players = new ArrayList<>();
        
        // Load snake and ladder bitmaps
        loadBitmaps();
    }
    
    private void loadBitmaps() {
        // Load only snake1 and snake2 (snake3 removed as requested)
        snakeBitmaps = new Bitmap[2];
        try {
            snakeBitmaps[0] = BitmapFactory.decodeResource(getResources(), 
                getResources().getIdentifier("snake1", "drawable", getContext().getPackageName()));
        } catch (Exception e) { }
        try {
            snakeBitmaps[1] = BitmapFactory.decodeResource(getResources(), 
                getResources().getIdentifier("snake2", "drawable", getContext().getPackageName()));
        } catch (Exception e) { }
        
        // Load ladder images
        ladderBitmaps = new Bitmap[3];
        try {
            ladderBitmaps[0] = BitmapFactory.decodeResource(getResources(), 
                getResources().getIdentifier("ladder1", "drawable", getContext().getPackageName()));
        } catch (Exception e) { }
        try {
            ladderBitmaps[1] = BitmapFactory.decodeResource(getResources(), 
                getResources().getIdentifier("ladder2", "drawable", getContext().getPackageName()));
        } catch (Exception e) { }
        try {
            ladderBitmaps[2] = BitmapFactory.decodeResource(getResources(), 
                getResources().getIdentifier("ladder3", "drawable", getContext().getPackageName()));
        } catch (Exception e) { }
    }

    public void setBoard(Board board) {
        this.board = board;
        this.players = board.getPlayers();
        calculateCellCenters();
        invalidate();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        cellSize = Math.min(w, h) / (float) BOARD_SIZE;
        textPaint.setTextSize(cellSize * 0.2f);
        calculateCellCenters();
    }

    private void calculateCellCenters() {
        cellCenters.clear();
        // Position 0 is the starting position (same as position 1)
        cellCenters.put(0, getCellCenter(1));
        for (int i = 1; i <= TOTAL_CELLS; i++) {
            cellCenters.put(i, getCellCenter(i));
        }
    }

    private PointF getCellCenter(int position) {
        if (position < 1 || position > TOTAL_CELLS) {
            // Return position 1 center for out of bounds
            position = 1;
        }

        int row = (position - 1) / BOARD_SIZE;
        int col = (position - 1) % BOARD_SIZE;

        // Snake and ladder board goes from bottom to top
        row = BOARD_SIZE - 1 - row;

        // Alternate rows go right to left
        if ((BOARD_SIZE - 1 - row) % 2 == 1) {
            col = BOARD_SIZE - 1 - col;
        }

        float x = col * cellSize + cellSize / 2f;
        float y = row * cellSize + cellSize / 2f;

        return new PointF(x, y);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (cellSize == 0) return;

        // Draw board cells first (background)
        drawBoardCells(canvas);
        
        // Draw snakes and ladders BEHIND the numbers (with transparency)
        if (board != null) {
            drawSnakes(canvas);
            drawLadders(canvas);
        }
        
        // Draw cell numbers on top so they're readable
        drawBoardNumbers(canvas);
        
        // Draw animations
        if (animationType == AnimationType.SNAKE_BITE && isAnimating) {
            drawSnakeBiteAnimation(canvas);
        } else if (animationType == AnimationType.LADDER_CLIMB && isAnimating) {
            drawLadderClimbAnimation(canvas);
        }
        
        // Draw players on top of everything
        drawPlayers(canvas);
    }

    private void drawBoardCells(Canvas canvas) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                float left = j * cellSize;
                float top = i * cellSize;
                float right = left + cellSize;
                float bottom = top + cellSize;

                // Alternate cell colors
                Paint paint = ((i + j) % 2 == 0) ? cellPaint : cellAltPaint;
                canvas.drawRect(left, top, right, bottom, paint);
            }
        }
    }

    private void drawBoardNumbers(Canvas canvas) {
        textPaint.setTextSize(cellSize * 0.2f);
        
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                int position = (BOARD_SIZE - 1 - i) * BOARD_SIZE + j + 1;
                
                // Alternate rows
                if ((BOARD_SIZE - 1 - i) % 2 == 1) {
                    position = (BOARD_SIZE - i) * BOARD_SIZE - j;
                }

                float left = j * cellSize;
                float top = i * cellSize;

                // Draw cell number with white background for readability
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(Color.BLACK);
                canvas.drawText(String.valueOf(position),
                        left + cellSize / 2f,
                        top + cellSize * 0.3f,
                        textPaint);
            }
        }
    }

    private void drawSnakes(Canvas canvas) {
        if (board == null) return;

        int snakeIndex = 0;
        for (Snake snake : board.getSnakeHashMap().values()) {
            // Validate: snakes must go DOWN (head > tail)
            if (snake.getHead() <= snake.getTail()) {
                continue; // Skip invalid snake
            }
            
            PointF head = cellCenters.get(snake.getHead());
            PointF tail = cellCenters.get(snake.getTail());

            if (head != null && tail != null) {
                // Get the bitmap for this snake (cycle through available images)
                Bitmap snakeBitmap = snakeBitmaps[snakeIndex % snakeBitmaps.length];
                
                if (snakeBitmap != null) {
                    // Calculate distance and angle
                    float dx = tail.x - head.x;
                    float dy = tail.y - head.y;
                    float distance = (float) Math.sqrt(dx * dx + dy * dy);
                    float angle = (float) Math.toDegrees(Math.atan2(dy, dx));
                    
                    // Create matrix for transformation
                    Matrix matrix = new Matrix();
                    
                    // Scale bitmap much smaller so it doesn't cover numbers
                    float scale = distance / snakeBitmap.getWidth();
                    matrix.postScale(scale * 0.5f, scale * 0.4f); // Much smaller: 50% width, 40% height
                    
                    // Rotate to match the snake direction
                    matrix.postRotate(angle, 0, 0);
                    
                    // Translate to position
                    matrix.postTranslate(head.x, head.y);
                    
                    // Draw the snake bitmap with transparency
                    Paint bitmapPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
                    bitmapPaint.setFilterBitmap(true);
                    bitmapPaint.setAlpha(180); // 70% opacity so numbers show through
                    canvas.drawBitmap(snakeBitmap, matrix, bitmapPaint);
                }
                
                snakeIndex++;
            }
        }
    }

    private void drawLadders(Canvas canvas) {
        if (board == null) return;

        int ladderIndex = 0;
        for (Ladder ladder : board.getLadderHashMap().values()) {
            // Validate: ladders must go UP (end > start)
            if (ladder.getEnd() <= ladder.getStart()) {
                continue; // Skip invalid ladder
            }
            
            PointF start = cellCenters.get(ladder.getStart());
            PointF end = cellCenters.get(ladder.getEnd());

            if (start != null && end != null) {
                // Get the bitmap for this ladder (cycle through available images)
                Bitmap ladderBitmap = ladderBitmaps[ladderIndex % ladderBitmaps.length];
                
                if (ladderBitmap != null) {
                    // Calculate distance and angle
                    float dx = end.x - start.x;
                    float dy = end.y - start.y;
                    float distance = (float) Math.sqrt(dx * dx + dy * dy);
                    float angle = (float) Math.toDegrees(Math.atan2(dy, dx));
                    
                    // Create matrix for transformation
                    Matrix matrix = new Matrix();
                    
                    // Scale bitmap much smaller so it doesn't cover numbers
                    float scale = distance / ladderBitmap.getHeight();
                    matrix.postScale(scale * 0.3f, scale * 0.5f); // Much smaller: 30% width, 50% height
                    
                    // Rotate to match the ladder direction (ladders point up, so adjust by 90)
                    matrix.postRotate(angle + 90, 0, 0);
                    
                    // Translate to position
                    matrix.postTranslate(start.x, start.y);
                    
                    // Draw the ladder bitmap with transparency
                    Paint bitmapPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
                    bitmapPaint.setFilterBitmap(true);
                    bitmapPaint.setAlpha(150); // Even more transparent (60%) so numbers show through
                    canvas.drawBitmap(ladderBitmap, matrix, bitmapPaint);
                }
                
                // Draw clear START marker (bottom of ladder - GREEN circle with white border)
                float markerRadius = cellSize * 0.12f; // Bigger markers
                
                // White border for start marker
                Paint startBorder = new Paint(Paint.ANTI_ALIAS_FLAG);
                startBorder.setColor(Color.WHITE);
                startBorder.setStyle(Paint.Style.FILL);
                canvas.drawCircle(start.x, start.y, markerRadius + 3, startBorder);
                
                // Green fill for start
                Paint startMarker = new Paint(Paint.ANTI_ALIAS_FLAG);
                startMarker.setColor(Color.parseColor("#4CAF50")); // Green
                startMarker.setStyle(Paint.Style.FILL);
                canvas.drawCircle(start.x, start.y, markerRadius, startMarker);
                
                // Draw clear END marker (top of ladder - BLUE circle with white border)
                // White border for end marker
                Paint endBorder = new Paint(Paint.ANTI_ALIAS_FLAG);
                endBorder.setColor(Color.WHITE);
                endBorder.setStyle(Paint.Style.FILL);
                canvas.drawCircle(end.x, end.y, markerRadius + 3, endBorder);
                
                // Blue fill for end
                Paint endMarker = new Paint(Paint.ANTI_ALIAS_FLAG);
                endMarker.setColor(Color.parseColor("#2196F3")); // Blue
                endMarker.setStyle(Paint.Style.FILL);
                canvas.drawCircle(end.x, end.y, markerRadius, endMarker);
                
                ladderIndex++;
            }
        }
    }

    private void drawSnakeBiteAnimation(Canvas canvas) {
        if (animatingPlayer == null || animationStart == null) return;

        // Pulsing red circle effect
        Paint bitePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        bitePaint.setColor(Color.argb((int) (100 * (1 - animationProgress)), 255, 0, 0));
        bitePaint.setStyle(Paint.Style.FILL);
        
        float radius = cellSize * 0.5f * (1 + animationProgress * 2);
        canvas.drawCircle(animationStart.x, animationStart.y, radius, bitePaint);
    }

    private void drawLadderClimbAnimation(Canvas canvas) {
        if (animatingPlayer == null || animationStart == null) return;

        // Climbing sparkle effect
        Paint sparklePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        sparklePaint.setColor(Color.argb((int) (150 * (1 - animationProgress)), 76, 175, 80));
        sparklePaint.setStyle(Paint.Style.FILL);
        
        for (int i = 0; i < 5; i++) {
            float offset = i * animationProgress * cellSize * 0.3f;
            canvas.drawCircle(
                    animationStart.x + (float) Math.cos(i) * offset,
                    animationStart.y - offset,
                    cellSize * 0.08f * (1 - animationProgress),
                    sparklePaint
            );
        }
    }

    private void drawPlayers(Canvas canvas) {
        if (players == null || players.isEmpty()) return;

        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            PointF center;

            if (isAnimating && player == animatingPlayer) {
                // Draw animating player at interpolated position
                float x = animationStart.x + (animationEnd.x - animationStart.x) * animationProgress;
                float y = animationStart.y + (animationEnd.y - animationStart.y) * animationProgress;
                center = new PointF(x, y);
                
                // Apply special effects based on animation type
                if (animationType == AnimationType.SNAKE_BITE) {
                    // Shake effect
                    float shake = (float) Math.sin(animationProgress * Math.PI * 8) * cellSize * 0.1f;
                    center.x += shake;
                }
            } else {
                center = cellCenters.get(player.getPosition());
                if (center == null) center = cellCenters.get(1); // Fallback to position 1
            }

            if (center != null) {
                playerPaint.setColor(player.getColor());
                
                // Offset players so they don't overlap
                float offsetX = (i - players.size() / 2f + 0.5f) * cellSize * 0.2f;
                
                // Draw player token with shadow (BIGGER)
                Paint shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
                shadowPaint.setColor(Color.argb(100, 0, 0, 0));
                canvas.drawCircle(center.x + offsetX + 2, center.y + 2, 
                        cellSize * 0.18f, shadowPaint); // Increased from 0.12f
                
                canvas.drawCircle(center.x + offsetX, center.y, 
                        cellSize * 0.18f, playerPaint); // Increased from 0.12f
                
                // Draw player initial
                Paint initialPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
                initialPaint.setColor(Color.WHITE);
                initialPaint.setTextAlign(Paint.Align.CENTER);
                initialPaint.setTextSize(cellSize * 0.2f); // Increased from 0.15f
                initialPaint.setFakeBoldText(true);
                
                String initial = player.getName().substring(0, 1).toUpperCase();
                canvas.drawText(initial, center.x + offsetX, 
                        center.y + cellSize * 0.07f, initialPaint);
            }
        }
    }

    public void animatePlayerMovement(Player player, int oldPosition, int newPosition, 
                                     AnimationCompleteListener listener) {
        if (isAnimating) return;

        this.animatingPlayer = player;
        this.animationStart = cellCenters.get(oldPosition);
        this.animationEnd = cellCenters.get(newPosition);
        
        if (animationStart == null) animationStart = cellCenters.get(0);
        if (animationEnd == null) animationEnd = cellCenters.get(0);

        // Determine animation type
        if (board != null && board.hasSnakeAt(newPosition)) {
            animationType = AnimationType.SNAKE_BITE;
        } else if (board != null && board.hasLadderAt(newPosition)) {
            animationType = AnimationType.LADDER_CLIMB;
        } else {
            animationType = AnimationType.MOVE;
        }

        isAnimating = true;
        animationProgress = 0f;

        ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(animationType == AnimationType.MOVE ? 500 : 800);
        animator.setInterpolator(animationType == AnimationType.MOVE ? 
                new AccelerateDecelerateInterpolator() : new BounceInterpolator());
        
        animator.addUpdateListener(animation -> {
            animationProgress = (float) animation.getAnimatedValue();
            invalidate();
        });

        animator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                isAnimating = false;
                animationProgress = 0f;
                animatingPlayer = null;
                invalidate();
                
                if (listener != null) {
                    listener.onAnimationComplete();
                }
            }
        });

        animator.start();
    }

    public boolean isAnimating() {
        return isAnimating;
    }

    public interface AnimationCompleteListener {
        void onAnimationComplete();
    }
}
