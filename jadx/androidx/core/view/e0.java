package androidx.core.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: GestureDetectorCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GestureDetector f43902a;

    public e0(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public boolean a() {
        return this.f43902a.isLongpressEnabled();
    }

    public boolean b(MotionEvent motionEvent) {
        return this.f43902a.onTouchEvent(motionEvent);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void c(boolean z10) {
        this.f43902a.setIsLongpressEnabled(z10);
    }

    public void d(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f43902a.setOnDoubleTapListener(onDoubleTapListener);
    }

    public e0(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f43902a = new GestureDetector(context, onGestureListener, handler);
    }
}