package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: DifferentialMotionFlingController.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f44293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f44294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f44295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f44296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f44297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f44300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f44301j;

    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    @androidx.annotation.m1
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    @androidx.annotation.m1
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public v(Context context, w wVar) {
        this(context, wVar, new t(), new u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = c2.i(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = c2.h(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f44299h == source && this.f44300i == deviceId && this.f44298g == i10) {
            return false;
        }
        this.f44294c.a(this.f44292a, this.f44301j, motionEvent, i10);
        this.f44299h = source;
        this.f44300i = deviceId;
        this.f44298g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f44296e == null) {
            this.f44296e = VelocityTracker.obtain();
        }
        return this.f44295d.a(this.f44296e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        v1.a(velocityTracker, motionEvent);
        v1.d(velocityTracker, 1000, Float.MAX_VALUE);
        return v1.e(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f44301j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f44296e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f44296e = null;
                return;
            }
            return;
        }
        float fA = this.f44293b.a() * e(motionEvent, i10);
        float fSignum = Math.signum(fA);
        if (zD || (fSignum != Math.signum(this.f44297f) && fSignum != 0.0f)) {
            this.f44293b.c();
        }
        float fAbs = Math.abs(fA);
        int[] iArr = this.f44301j;
        if (fAbs < iArr[0]) {
            return;
        }
        float fMax = Math.max(-r5, Math.min(fA, iArr[1]));
        this.f44297f = this.f44293b.b(fMax) ? fMax : 0.0f;
    }

    @androidx.annotation.m1
    v(Context context, w wVar, b bVar, a aVar) {
        this.f44298g = -1;
        this.f44299h = -1;
        this.f44300i = -1;
        this.f44301j = new int[]{Integer.MAX_VALUE, 0};
        this.f44292a = context;
        this.f44293b = wVar;
        this.f44294c = bVar;
        this.f44295d = aVar;
    }
}