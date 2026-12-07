package androidx.transition;

import java.util.Arrays;

/* JADX INFO: compiled from: VelocityTracker1D.java */
/* JADX INFO: loaded from: classes3.dex */
class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f63624d = 20;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f63625e = 40;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f63626f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f63627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f63628b = new float[20];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63629c = 0;

    j0() {
        long[] jArr = new long[20];
        this.f63627a = jArr;
        Arrays.fill(jArr, Long.MIN_VALUE);
    }

    private float c(float f10) {
        return (float) (Math.sqrt(Math.abs(f10) * 2.0f) * ((double) Math.signum(f10)));
    }

    public void a(long j10, float f10) {
        int i10 = (this.f63629c + 1) % 20;
        this.f63629c = i10;
        this.f63627a[i10] = j10;
        this.f63628b[i10] = f10;
    }

    float b() {
        float fC;
        int i10 = this.f63629c;
        if (i10 == 0 && this.f63627a[i10] == Long.MIN_VALUE) {
            return 0.0f;
        }
        long j10 = this.f63627a[i10];
        int i11 = 0;
        long j11 = j10;
        while (true) {
            long j12 = this.f63627a[i10];
            if (j12 == Long.MIN_VALUE) {
                break;
            }
            float f10 = j10 - j12;
            float fAbs = Math.abs(j12 - j11);
            if (f10 > 100.0f || fAbs > 40.0f) {
                break;
            }
            if (i10 == 0) {
                i10 = 20;
            }
            i10--;
            i11++;
            if (i11 >= 20) {
                break;
            }
            j11 = j12;
        }
        if (i11 < 2) {
            return 0.0f;
        }
        if (i11 == 2) {
            int i12 = this.f63629c;
            int i13 = i12 == 0 ? 19 : i12 - 1;
            long[] jArr = this.f63627a;
            float f11 = jArr[i12] - jArr[i13];
            if (f11 == 0.0f) {
                return 0.0f;
            }
            float[] fArr = this.f63628b;
            fC = (fArr[i12] - fArr[i13]) / f11;
        } else {
            int i14 = this.f63629c;
            int i15 = ((i14 - i11) + 21) % 20;
            int i16 = (i14 + 21) % 20;
            long j13 = this.f63627a[i15];
            float f12 = this.f63628b[i15];
            int i17 = i15 + 1;
            float f13 = 0.0f;
            for (int i18 = i17 % 20; i18 != i16; i18 = (i18 + 1) % 20) {
                long j14 = this.f63627a[i18];
                float f14 = j14 - j13;
                if (f14 != 0.0f) {
                    float f15 = this.f63628b[i18];
                    float f16 = (f15 - f12) / f14;
                    float fAbs2 = (Math.abs(f16) * (f16 - c(f13))) + f13;
                    if (i18 == i17) {
                        fAbs2 *= 0.5f;
                    }
                    f13 = fAbs2;
                    f12 = f15;
                    j13 = j14;
                }
            }
            fC = c(f13);
        }
        return fC * 1000.0f;
    }

    public void d() {
        this.f63629c = 0;
        Arrays.fill(this.f63627a, Long.MIN_VALUE);
        Arrays.fill(this.f63628b, 0.0f);
    }
}