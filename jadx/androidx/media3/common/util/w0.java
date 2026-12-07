package androidx.media3.common.util;

import java.util.ArrayList;

/* JADX INFO: compiled from: SpeedProviderUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class w0 {

    /* JADX INFO: compiled from: SpeedProviderUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long[] f49078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f49079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f49080c;

        public a(androidx.media3.common.audio.e0 e0Var) {
            d0 d0Var = new d0();
            d0 d0Var2 = new d0();
            ArrayList arrayList = new ArrayList();
            e0Var.getClass();
            d0Var.a(0L);
            d0Var2.a(0L);
            arrayList.add(Float.valueOf(1.0f));
            this.f49078a = d0Var.e();
            this.f49079b = d0Var2.e();
            this.f49080c = com.google.common.primitives.g.B(arrayList);
        }

        public long a(long j10) {
            com.google.common.base.j0.d((j10 == androidx.media3.common.z.f49203b || j10 == Long.MIN_VALUE) ? false : true);
            com.google.common.base.j0.d(j10 >= 0);
            int iN = r1.n(this.f49079b, j10, true, true);
            return r1.M0(j10 - this.f49079b[iN], this.f49080c[iN]) + this.f49078a[iN];
        }

        public long b(long j10) {
            com.google.common.base.j0.d((j10 == androidx.media3.common.z.f49203b || j10 == Long.MIN_VALUE) ? false : true);
            com.google.common.base.j0.d(j10 >= 0);
            int iN = r1.n(this.f49078a, j10, true, true);
            return r1.F0(j10 - this.f49078a[iN], this.f49080c[iN]) + this.f49079b[iN];
        }
    }

    private w0() {
    }

    public static long a(androidx.media3.common.audio.e0 e0Var, long j10) {
        long j11 = 0;
        double dMin = 0.0d;
        while (j11 < j10) {
            e0Var.getClass();
            com.google.common.base.j0.g0(Long.MAX_VALUE > j11);
            dMin += (Math.min(Long.MAX_VALUE, j10) - j11) / ((double) 1.0f);
            j11 = Long.MAX_VALUE;
        }
        return (long) Math.floor(dMin);
    }

    public static long b(androidx.media3.common.audio.e0 e0Var, long j10, int i10) {
        com.google.common.base.j0.d(j10 >= 0);
        com.google.common.base.j0.d(i10 > 0);
        r1.k2(j10, i10);
        e0Var.getClass();
        return -1L;
    }

    public static float c(androidx.media3.common.audio.e0 e0Var, long j10, int i10) {
        com.google.common.base.j0.d(j10 >= 0);
        com.google.common.base.j0.d(i10 > 0);
        r1.k2(j10, i10);
        e0Var.getClass();
        return 1.0f;
    }
}