package androidx.viewpager2.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.l1;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: FakeDrag.java */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewPager2 f64098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f64099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView f64100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VelocityTracker f64101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f64103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f64104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f64105h;

    d(ViewPager2 viewPager2, g gVar, RecyclerView recyclerView) {
        this.f64098a = viewPager2;
        this.f64099b = gVar;
        this.f64100c = recyclerView;
    }

    private void a(long j10, int i10, float f10, float f11) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.f64105h, j10, i10, f10, f11, 0);
        this.f64101d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void c() {
        VelocityTracker velocityTracker = this.f64101d;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.f64101d = VelocityTracker.obtain();
            this.f64102e = ViewConfiguration.get(this.f64098a.getContext()).getScaledMaximumFlingVelocity();
        }
    }

    @l1
    boolean b() {
        if (this.f64099b.g()) {
            return false;
        }
        this.f64104g = 0;
        this.f64103f = 0;
        this.f64105h = SystemClock.uptimeMillis();
        c();
        this.f64099b.k();
        if (!this.f64099b.i()) {
            this.f64100c.J2();
        }
        a(this.f64105h, 0, 0.0f, 0.0f);
        return true;
    }

    @l1
    boolean d() {
        if (!this.f64099b.h()) {
            return false;
        }
        this.f64099b.m();
        VelocityTracker velocityTracker = this.f64101d;
        velocityTracker.computeCurrentVelocity(1000, this.f64102e);
        if (this.f64100c.s0((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.f64098a.I();
        return true;
    }

    @l1
    boolean e(float f10) {
        if (!this.f64099b.h()) {
            return false;
        }
        float f11 = this.f64103f - f10;
        this.f64103f = f11;
        int iRound = Math.round(f11 - this.f64104g);
        this.f64104g += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z10 = this.f64098a.l() == 0;
        int i10 = z10 ? iRound : 0;
        int i11 = z10 ? 0 : iRound;
        float f12 = z10 ? this.f64103f : 0.0f;
        float f13 = z10 ? 0.0f : this.f64103f;
        this.f64100c.scrollBy(i10, i11);
        a(jUptimeMillis, 2, f12, f13);
        return true;
    }

    boolean f() {
        return this.f64099b.h();
    }
}