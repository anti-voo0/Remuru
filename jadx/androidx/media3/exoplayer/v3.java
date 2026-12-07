package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.s0;

/* JADX INFO: compiled from: LoadControl.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final s0.b f54561a = new s0.b(new Object());

    /* JADX INFO: compiled from: LoadControl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.analytics.j4 f54562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.common.o4 f54563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s0.b f54564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f54565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f54566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f54567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f54568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f54569h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f54570i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f54571j;

        public a(androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.o4 o4Var, s0.b bVar, long j10, long j11, float f10, boolean z10, boolean z11, long j12, long j13) {
            this.f54562a = j4Var;
            this.f54563b = o4Var;
            this.f54564c = bVar;
            this.f54565d = j10;
            this.f54566e = j11;
            this.f54567f = f10;
            this.f54568g = z10;
            this.f54569h = z11;
            this.f54570i = j12;
            this.f54571j = j13;
        }
    }

    @Deprecated
    default void b() {
        throw new IllegalStateException("onReleased not implemented");
    }

    @Deprecated
    default boolean c() {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    @Deprecated
    default void d(h5[] h5VarArr, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    @Deprecated
    default void e() {
        throw new IllegalStateException("onPrepared not implemented");
    }

    default void f(androidx.media3.exoplayer.analytics.j4 j4Var) {
        e();
        throw null;
    }

    @Deprecated
    default void g(androidx.media3.common.o4 o4Var, s0.b bVar, h5[] h5VarArr, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        d(h5VarArr, f2Var, vVarArr);
        throw null;
    }

    default boolean h(a aVar) {
        k(aVar.f54565d, aVar.f54566e, aVar.f54567f);
        throw null;
    }

    @Deprecated
    default void i(androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.o4 o4Var, s0.b bVar, h5[] h5VarArr, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        g(o4Var, bVar, h5VarArr, f2Var, vVarArr);
    }

    default boolean j(androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.o4 o4Var, s0.b bVar, long j10) {
        androidx.media3.common.util.c0.n("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    @Deprecated
    default boolean k(long j10, long j11, float f10) {
        throw new IllegalStateException("shouldContinueLoading not implemented");
    }

    default long l(androidx.media3.exoplayer.analytics.j4 j4Var) {
        n();
        throw null;
    }

    default boolean m(a aVar) {
        return t(aVar.f54563b, aVar.f54564c, aVar.f54566e, aVar.f54567f, aVar.f54569h, aVar.f54570i);
    }

    @Deprecated
    default long n() {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    @Deprecated
    default boolean o(long j10, float f10, boolean z10, long j11) {
        throw new IllegalStateException("shouldStartPlayback not implemented");
    }

    default void p(a aVar, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    @Deprecated
    default void q() {
        throw new IllegalStateException("onStopped not implemented");
    }

    default void r(androidx.media3.exoplayer.analytics.j4 j4Var) {
        b();
        throw null;
    }

    default void s(androidx.media3.exoplayer.analytics.j4 j4Var) {
        q();
        throw null;
    }

    @Deprecated
    default boolean t(androidx.media3.common.o4 o4Var, s0.b bVar, long j10, float f10, boolean z10, long j11) {
        o(j10, f10, z10, j11);
        throw null;
    }

    androidx.media3.exoplayer.upstream.b u(androidx.media3.exoplayer.analytics.j4 j4Var);

    default boolean v(androidx.media3.exoplayer.analytics.j4 j4Var) {
        c();
        throw null;
    }
}