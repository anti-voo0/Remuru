package androidx.media3.exoplayer.source;

import androidx.media3.common.z0;
import androidx.media3.exoplayer.source.s0;
import java.util.Objects;

/* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class x extends androidx.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f53836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f53837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private androidx.media3.common.z0 f53838j;

    /* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
    public static final class b implements s0.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f53839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v f53840d;

        public b(long j10, v vVar) {
            this.f53839c = j10;
            this.f53840d = vVar;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public s0.a d(androidx.media3.exoplayer.drm.t tVar) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public int[] e() {
            return new int[]{4};
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public s0.a f(androidx.media3.exoplayer.upstream.m mVar) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public x h(androidx.media3.common.z0 z0Var) {
            return new x(z0Var, this.f53839c, this.f53840d);
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        androidx.media3.common.z0 z0VarB = b();
        z0VarB.f49337b.getClass();
        com.google.common.base.j0.F(z0VarB.f49337b.f49439b, "Externally loaded mediaItems require a MIME type.");
        z0.h hVar = z0VarB.f49337b;
        return new w(hVar.f49438a, hVar.f49439b, this.f53836h);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized void M(androidx.media3.common.z0 z0Var) {
        this.f53838j = z0Var;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(androidx.media3.common.z0 z0Var) {
        z0.h hVar = z0Var.f49337b;
        z0.h hVar2 = b().f49337b;
        hVar2.getClass();
        if (hVar == null || !hVar.f49438a.equals(hVar2.f49438a) || !Objects.equals(hVar.f49439b, hVar2.f49439b)) {
            return false;
        }
        long j10 = hVar.f49447j;
        return j10 == -9223372036854775807L || androidx.media3.common.util.r1.N1(j10) == this.f53837i;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized androidx.media3.common.z0 b() {
        return this.f53838j;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        p0(new u1(this.f53837i, true, false, false, (Object) null, b()));
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void q0() {
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        ((w) r0Var).o();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void v() {
    }

    private x(androidx.media3.common.z0 z0Var, long j10, v vVar) {
        this.f53838j = z0Var;
        this.f53837i = j10;
        this.f53836h = vVar;
    }
}