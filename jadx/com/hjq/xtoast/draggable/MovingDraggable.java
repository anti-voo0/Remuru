package com.hjq.xtoast.draggable;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class MovingDraggable extends BaseDraggable {
    private boolean mMoveTouch;
    private float mViewDownX;
    private float mViewDownY;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
    
        if (r5 != 3) goto L19;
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
            return this.mMoveTouch;
        }
        this.mViewDownX = motionEvent.getX();
        this.mViewDownY = motionEvent.getY();
        this.mMoveTouch = false;
        return false;
    }
}