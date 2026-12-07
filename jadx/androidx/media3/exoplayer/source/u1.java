package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.o4;
import androidx.media3.common.z0;

/* JADX INFO: compiled from: SinglePeriodTimeline.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class u1 extends o4 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f53756r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final androidx.media3.common.z0 f53757s;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f53758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f53759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f53760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f53761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f53762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f53763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f53764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f53765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f53766m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f53767n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    private final Object f53768o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private final androidx.media3.common.z0 f53769p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private final z0.g f53770q;

    static {
        z0.c cVar = new z0.c();
        cVar.E("SinglePeriodTimeline");
        cVar.M(Uri.EMPTY);
        f53757s = cVar.a();
    }

    @Deprecated
    public u1(long j10, boolean z10, boolean z11, boolean z12, @androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, obj2);
    }

    @Override // androidx.media3.common.o4
    public int i(Object obj) {
        return f53756r.equals(obj) ? 0 : -1;
    }

    @Override // androidx.media3.common.o4
    public o4.b n(int i10, o4.b bVar, boolean z10) {
        com.google.common.base.j0.C(i10, 1);
        bVar.w(null, z10 ? f53756r : null, 0, this.f53761h, -this.f53763j);
        return bVar;
    }

    @Override // androidx.media3.common.o4
    public int p() {
        return 1;
    }

    @Override // androidx.media3.common.o4
    public Object v(int i10) {
        com.google.common.base.j0.C(i10, 1);
        return f53756r;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r1
      0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.media3.common.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o4.d x(int i10, o4.d dVar, long j10) {
        long j11;
        com.google.common.base.j0.C(i10, 1);
        long j12 = this.f53764k;
        boolean z10 = this.f53766m;
        if (!z10 || this.f53767n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f53762i;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 > j13) {
                }
            }
            j11 = -9223372036854775807L;
        }
        dVar.k(o4.d.f48510q, this.f53769p, this.f53768o, this.f53758e, this.f53759f, this.f53760g, this.f53765l, z10, this.f53770q, j11, this.f53762i, 0, 0, this.f53763j);
        return dVar;
    }

    @Override // androidx.media3.common.o4
    public int y() {
        return 1;
    }

    public u1(long j10, boolean z10, boolean z11, boolean z12, @androidx.annotation.q0 Object obj, androidx.media3.common.z0 z0Var) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, z0Var);
    }

    @Deprecated
    public u1(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, z12, obj, obj2);
    }

    public u1(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, @androidx.annotation.q0 Object obj, androidx.media3.common.z0 z0Var) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, z0Var, z12 ? z0Var.f49339d : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public u1(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2) {
        androidx.media3.common.z0 z0Var = f53757s;
        z0.c cVarA = z0Var.a();
        cVarA.L(obj2);
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, cVarA.a(), z12 ? z0Var.f49339d : null);
    }

    @Deprecated
    public u1(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, @androidx.annotation.q0 Object obj, androidx.media3.common.z0 z0Var, @androidx.annotation.q0 z0.g gVar) {
        this(j10, j11, j12, j13, j14, j15, j16, z10, z11, false, obj, z0Var, gVar);
    }

    public u1(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @androidx.annotation.q0 Object obj, androidx.media3.common.z0 z0Var, @androidx.annotation.q0 z0.g gVar) {
        this.f53758e = j10;
        this.f53759f = j11;
        this.f53760g = j12;
        this.f53761h = j13;
        this.f53762i = j14;
        this.f53763j = j15;
        this.f53764k = j16;
        this.f53765l = z10;
        this.f53766m = z11;
        this.f53767n = z12;
        this.f53768o = obj;
        z0Var.getClass();
        this.f53769p = z0Var;
        this.f53770q = gVar;
    }
}