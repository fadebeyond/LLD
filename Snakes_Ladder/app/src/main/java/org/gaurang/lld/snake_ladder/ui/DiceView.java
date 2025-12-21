package org.gaurang.lld.snake_ladder.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

public class DiceView extends View {

    private Paint dicePaint;
    private Paint dotPaint;
    private Paint shadowPaint;
    private RectF diceRect;
    private int currentValue = 1;
    private boolean isRolling = false;
    private float rotationAngle = 0f;
    private float scale = 1f;

    public DiceView(Context context) {
        super(context);
        init();
    }

    public DiceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public DiceView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        dicePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        dicePaint.setColor(Color.parseColor("#F5E6D3")); // Match board color
        dicePaint.setStyle(Paint.Style.FILL);

        dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        dotPaint.setColor(Color.BLACK);
        dotPaint.setStyle(Paint.Style.FILL);

        shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        shadowPaint.setColor(Color.argb(50, 0, 0, 0));
        shadowPaint.setStyle(Paint.Style.FILL);

        diceRect = new RectF();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();
        int size = Math.min(width, height);
        float padding = size * 0.1f;

        canvas.save();
        canvas.translate(width / 2f, height / 2f);
        canvas.rotate(rotationAngle);
        canvas.scale(scale, scale);
        canvas.translate(-width / 2f, -height / 2f);

        // Draw shadow
        diceRect.set(padding + 4, padding + 4, size - padding + 4, size - padding + 4);
        float cornerRadius = size * 0.15f;
        canvas.drawRoundRect(diceRect, cornerRadius, cornerRadius, shadowPaint);

        // Draw dice
        diceRect.set(padding, padding, size - padding, size - padding);
        dicePaint.setShadowLayer(10, 0, 5, Color.argb(100, 0, 0, 0));
        canvas.drawRoundRect(diceRect, cornerRadius, cornerRadius, dicePaint);

        // Draw dots based on current value
        float dotRadius = size * 0.08f;
        float center = size / 2f;
        float offset = size * 0.25f;

        switch (currentValue) {
            case 1:
                canvas.drawCircle(center, center, dotRadius, dotPaint);
                break;
            case 2:
                canvas.drawCircle(center - offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center + offset, dotRadius, dotPaint);
                break;
            case 3:
                canvas.drawCircle(center - offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center, center, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center + offset, dotRadius, dotPaint);
                break;
            case 4:
                canvas.drawCircle(center - offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center - offset, center + offset, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center + offset, dotRadius, dotPaint);
                break;
            case 5:
                canvas.drawCircle(center - offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center, center, dotRadius, dotPaint);
                canvas.drawCircle(center - offset, center + offset, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center + offset, dotRadius, dotPaint);
                break;
            case 6:
                canvas.drawCircle(center - offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center - offset, dotRadius, dotPaint);
                canvas.drawCircle(center - offset, center, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center, dotRadius, dotPaint);
                canvas.drawCircle(center - offset, center + offset, dotRadius, dotPaint);
                canvas.drawCircle(center + offset, center + offset, dotRadius, dotPaint);
                break;
        }

        canvas.restore();
    }

    public void rollDice(int finalValue, DiceRollListener listener) {
        if (isRolling) return;
        
        isRolling = true;
        
        // Create rolling animation
        ValueAnimator rotationAnimator = ValueAnimator.ofFloat(0, 720); // Two full rotations
        rotationAnimator.setDuration(800);
        rotationAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        rotationAnimator.addUpdateListener(animation -> {
            rotationAngle = (float) animation.getAnimatedValue();
            // Change value randomly during roll
            if (animation.getAnimatedFraction() < 0.8f) {
                currentValue = (int) (Math.random() * 6) + 1;
            } else {
                currentValue = finalValue;
            }
            invalidate();
        });

        // Scale animation
        ValueAnimator scaleAnimator = ValueAnimator.ofFloat(1f, 1.2f, 1f);
        scaleAnimator.setDuration(800);
        scaleAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        scaleAnimator.addUpdateListener(animation -> {
            scale = (float) animation.getAnimatedValue();
        });

        rotationAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                isRolling = false;
                rotationAngle = 0;
                scale = 1f;
                currentValue = finalValue;
                invalidate();
                if (listener != null) {
                    listener.onRollComplete(finalValue);
                }
            }
        });

        rotationAnimator.start();
        scaleAnimator.start();
    }

    public boolean isRolling() {
        return isRolling;
    }

    public void setValue(int value) {
        this.currentValue = value;
        invalidate();
    }

    public interface DiceRollListener {
        void onRollComplete(int value);
    }
}
