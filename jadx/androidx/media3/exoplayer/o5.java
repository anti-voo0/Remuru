package androidx.media3.exoplayer;

/* JADX INFO: compiled from: SeekParameters.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class o5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o5 f52408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o5 f52409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o5 f52410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o5 f52411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o5 f52412g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f52413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f52414b;

    static {
        o5 o5Var = new o5(0L, 0L);
        f52408c = o5Var;
        f52409d = new o5(Long.MAX_VALUE, Long.MAX_VALUE);
        f52410e = new o5(Long.MAX_VALUE, 0L);
        f52411f = new o5(0L, Long.MAX_VALUE);
        f52412g = o5Var;
    }

    public o5(long j10, long j11) {
        com.google.common.base.j0.d(j10 >= 0);
        com.google.common.base.j0.d(j11 >= 0);
        this.f52413a = j10;
        this.f52414b = j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long a(long j10, long j11, long j12) {
        long j13 = this.f52413a;
        if (j13 == 0 && this.f52414b == 0) {
            return j10;
        }
        long jE2 = androidx.media3.common.util.r1.E2(j10, j13, Long.MIN_VALUE);
        long jF = androidx.media3.common.util.r1.f(j10, this.f52414b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jE2 <= j11 && j11 <= jF;
        if (jE2 <= j12 && j12 <= jF) {
            z10 = true;
        }
        if (!z11 || !z10) {
            if (!z11) {
                return z10 ? j12 : jE2;
            }
            return j11;
        }
        if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
            return j11;
        }
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o5.class == obj.getClass()) {
            o5 o5Var = (o5) obj;
            if (this.f52413a == o5Var.f52413a && this.f52414b == o5Var.f52414b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f52413a) * 31) + ((int) this.f52414b);
    }
}