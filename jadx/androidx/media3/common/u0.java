package androidx.media3.common;

/* JADX INFO: compiled from: FrameInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f48771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f48772b;

    public u0(m0 m0Var, long j10) {
        com.google.common.base.j0.e(m0Var.F != null, "format colorInfo must be set");
        int i10 = m0Var.f48335w;
        com.google.common.base.j0.k(i10 > 0, "format width must be positive, but is: %s", i10);
        int i11 = m0Var.f48336x;
        com.google.common.base.j0.k(i11 > 0, "format height must be positive, but is: %s", i11);
        this.f48771a = m0Var;
        this.f48772b = j10;
    }
}