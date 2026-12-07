package com.hjq.xtoast.draggable;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class SpringDraggable extends BaseDraggable {
    private boolean mMoveTouch;
    private final int mOrientation;
    private float mViewDownX;
    private float mViewDownY;

    public SpringDraggable() {
        this(0);
    }

    private void startHorizontalAnimation(float f10, float f11, final float f12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.hjq.xtoast.draggable.SpringDraggable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SpringDraggable.this.updateLocation(((Float) valueAnimator.getAnimatedValue()).floatValue(), f12);
            }
        });
        valueAnimatorOfFloat.start();
    }

    private void startVerticalAnimation(final float f10, float f11, float f12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.hjq.xtoast.draggable.SpringDraggable.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SpringDraggable.this.updateLocation(f10, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
    
        if (r5 != 3) goto L33;
     */
    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    updateLocation((motionEvent.getRawX() - getWindowInvisibleWidth()) - this.mViewDownX, (motionEvent.getRawY() - getWindowInvisibleHeight()) - this.mViewDownY);
                    if (!this.mMoveTouch && isTouchMove(this.mViewDownX, motionEvent.getX(), this.mViewDownY, motionEvent.getY())) {
                        this.mMoveTouch = true;
                    }
                }
            }
            float rawX = motionEvent.getRawX() - getWindowInvisibleWidth();
            float rawY = motionEvent.getRawY() - getWindowInvisibleHeight();
            int i10 = this.mOrientation;
            if (i10 == 0) {
                float windowWidth = getWindowWidth();
                float f10 = rawX >= windowWidth / 2.0f ? windowWidth : 0.0f;
                float f11 = this.mViewDownX;
                startHorizontalAnimation(rawX - f11, f10 - f11, rawY - this.mViewDownY);
            } else if (i10 == 1) {
                float windowHeight = getWindowHeight();
                startVerticalAnimation(rawX - this.mViewDownX, rawY - this.mViewDownY, rawY >= windowHeight / 2.0f ? windowHeight : 0.0f);
            }
            return this.mMoveTouch;
        }
        this.mViewDownX = motionEvent.getX();
        this.mViewDownY = motionEvent.getY();
        this.mMoveTouch = false;
        return false;
    }

    public SpringDraggable(int i10) {
        this.mOrientation = i10;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("You cannot pass in directions other than horizontal or vertical");
        }
    }
}