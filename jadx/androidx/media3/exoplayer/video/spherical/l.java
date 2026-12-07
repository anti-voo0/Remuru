package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.exoplayer.video.spherical.d;

/* JADX INFO: compiled from: TouchTracker.java */
/* JADX INFO: loaded from: classes3.dex */
final class l extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final float f54961g = 45.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f54964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f54965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final GestureDetector f54966e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f54962a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f54963b = new PointF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile float f54967f = 3.1415927f;

    /* JADX INFO: compiled from: TouchTracker.java */
    public interface a {
        void b(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public l(Context context, a aVar, float f10) {
        this.f54964c = aVar;
        this.f54965d = f10;
        this.f54966e = new GestureDetector(context, this);
    }

    @Override // androidx.media3.exoplayer.video.spherical.d.a
    @androidx.annotation.g
    public void a(float[] fArr, float f10) {
        this.f54967f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f54962a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f54962a.x) / this.f54965d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f54962a;
        float f12 = (y10 - pointF.y) / this.f54965d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f54967f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f54963b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = (fCos * f12) + (fSin * x10) + pointF2.y;
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(f54961g, f13));
        this.f54964c.b(this.f54963b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f54964c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f54966e.onTouchEvent(motionEvent);
    }
}