package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: compiled from: VelocityTrackerFallback.java */
/* JADX INFO: loaded from: classes2.dex */
class w1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f44303f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f44304g = 20;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f44305h = 40;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f44306a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f44307b = new long[20];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f44308c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44309d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44310e = 0;

    w1() {
    }

    private void b() {
        this.f44309d = 0;
        this.f44308c = 0.0f;
    }

    private float f() {
        long[] jArr;
        long j10;
        int i10 = this.f44309d;
        if (i10 < 2) {
            return 0.0f;
        }
        int i11 = this.f44310e;
        int i12 = ((i11 + 20) - (i10 - 1)) % 20;
        long j11 = this.f44307b[i11];
        while (true) {
            jArr = this.f44307b;
            j10 = jArr[i12];
            if (j11 - j10 <= f44303f) {
                break;
            }
            this.f44309d--;
            i12 = (i12 + 1) % 20;
        }
        int i13 = this.f44309d;
        if (i13 < 2) {
            return 0.0f;
        }
        if (i13 == 2) {
            int i14 = (i12 + 1) % 20;
            if (j10 == jArr[i14]) {
                return 0.0f;
            }
            return this.f44306a[i14] / (r2 - j10);
        }
        float f10 = 0.0f;
        int i15 = 0;
        for (int i16 = 0; i16 < this.f44309d - 1; i16++) {
            int i17 = i16 + i12;
            long[] jArr2 = this.f44307b;
            long j12 = jArr2[i17 % 20];
            int i18 = (i17 + 1) % 20;
            if (jArr2[i18] != j12) {
                i15++;
                float fG = g(f10);
                float f11 = this.f44306a[i18] / (this.f44307b[i18] - j12);
                float fAbs = (Math.abs(f11) * (f11 - fG)) + f10;
                if (i15 == 1) {
                    fAbs *= 0.5f;
                }
                f10 = fAbs;
            }
        }
        return g(f10);
    }

    private static float g(float f10) {
        return (f10 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f10) * 2.0f));
    }

    void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f44309d != 0 && eventTime - this.f44307b[this.f44310e] > f44305h) {
            b();
        }
        int i10 = (this.f44310e + 1) % 20;
        this.f44310e = i10;
        int i11 = this.f44309d;
        if (i11 != 20) {
            this.f44309d = i11 + 1;
        }
        this.f44306a[i10] = motionEvent.getAxisValue(26);
        this.f44307b[this.f44310e] = eventTime;
    }

    void c(int i10) {
        d(i10, Float.MAX_VALUE);
    }

    void d(int i10, float f10) {
        float f11 = f() * i10;
        this.f44308c = f11;
        if (f11 < (-Math.abs(f10))) {
            this.f44308c = -Math.abs(f10);
        } else if (this.f44308c > Math.abs(f10)) {
            this.f44308c = Math.abs(f10);
        }
    }

    float e(int i10) {
        if (i10 != 26) {
            return 0.0f;
        }
        return this.f44308c;
    }
}