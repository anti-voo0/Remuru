package com.hjq.xtoast.draggable;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import com.hjq.xtoast.XToast;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseDraggable implements View.OnTouchListener {
    private View mDecorView;
    private XToast<?> mToast;
    private WindowManager mWindowManager;
    private WindowManager.LayoutParams mWindowParams;

    protected View getRootView() {
        return this.mDecorView;
    }

    protected float getScaledTouchSlop() {
        return TypedValue.applyDimension(1, 1.0f, Resources.getSystem().getDisplayMetrics());
    }

    protected int getWindowHeight() {
        Rect rect = new Rect();
        getRootView().getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    protected int getWindowInvisibleHeight() {
        Rect rect = new Rect();
        this.mDecorView.getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    protected int getWindowInvisibleWidth() {
        Rect rect = new Rect();
        this.mDecorView.getWindowVisibleDisplayFrame(rect);
        return rect.left;
    }

    protected WindowManager getWindowManager() {
        return this.mWindowManager;
    }

    protected WindowManager.LayoutParams getWindowParams() {
        return this.mWindowParams;
    }

    protected int getWindowWidth() {
        Rect rect = new Rect();
        getRootView().getWindowVisibleDisplayFrame(rect);
        return rect.right - rect.left;
    }

    protected XToast<?> getXToast() {
        return this.mToast;
    }

    protected boolean isTouchMove(float f10, float f11, float f12, float f13) {
        float scaledTouchSlop = getScaledTouchSlop();
        return Math.abs(f10 - f11) >= scaledTouchSlop || Math.abs(f12 - f13) >= scaledTouchSlop;
    }

    public void start(XToast<?> xToast) {
        this.mToast = xToast;
        this.mDecorView = xToast.getDecorView();
        this.mWindowManager = xToast.getWindowManager();
        this.mWindowParams = xToast.getWindowParams();
        this.mDecorView.setOnTouchListener(this);
    }

    protected void updateLocation(float f10, float f11) {
        updateLocation((int) f10, (int) f11);
    }

    protected void updateLocation(int i10, int i11) {
        WindowManager.LayoutParams layoutParams = this.mWindowParams;
        if (layoutParams.gravity == 8388659 && layoutParams.x == i10 && layoutParams.y == i11) {
            return;
        }
        layoutParams.x = i10;
        layoutParams.y = i11;
        layoutParams.gravity = 8388659;
        try {
            this.mWindowManager.updateViewLayout(this.mDecorView, layoutParams);
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
    }
}