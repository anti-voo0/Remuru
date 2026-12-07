package androidx.media3.exoplayer.source;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: MaskingMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class e0 implements r0, r0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0.b f53164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f53165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f53166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private s0 f53167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r0 f53168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private r0.a f53169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private a f53170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f53171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f53172i = -9223372036854775807L;

    /* JADX INFO: compiled from: MaskingMediaPeriod.java */
    public interface a {
        void a(s0.b bVar);

        void b(s0.b bVar, IOException iOException);
    }

    public e0(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        this.f53164a = bVar;
        this.f53166c = bVar2;
        this.f53165b = j10;
    }

    private long q(long j10) {
        long j11 = this.f53172i;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        r0 r0Var = this.f53168e;
        return r0Var != null && r0Var.a();
    }

    public void b(s0.b bVar) {
        long jQ = q(this.f53165b);
        s0 s0Var = this.f53167d;
        s0Var.getClass();
        r0 r0VarD = s0Var.D(bVar, this.f53166c, jQ);
        this.f53168e = r0VarD;
        if (this.f53169f != null) {
            r0VarD.v(this, jQ);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.c(j10, o5Var);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.d();
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        r0Var.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        r0 r0Var = this.f53168e;
        return r0Var != null && r0Var.f(w3Var);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.g();
    }

    @Override // androidx.media3.exoplayer.source.r0.a
    public void h(r0 r0Var) {
        r0.a aVar = this.f53169f;
        androidx.media3.common.util.r1.o(aVar);
        aVar.h(this);
        a aVar2 = this.f53170g;
        if (aVar2 != null) {
            aVar2.a(this.f53164a);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public List<StreamKey> i(List<androidx.media3.exoplayer.trackselection.v> list) {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.i(list);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.j(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.k();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long l(long j10) {
        r0 r0Var = this.f53168e;
        if (r0Var != null) {
            return r0Var.l(j10);
        }
        return Long.MIN_VALUE;
    }

    public long n() {
        return this.f53172i;
    }

    public long o() {
        return this.f53165b;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.p();
    }

    @Override // androidx.media3.exoplayer.source.r1.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void m(r0 r0Var) {
        r0.a aVar = this.f53169f;
        androidx.media3.common.util.r1.o(aVar);
        aVar.m(this);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        long j11 = this.f53172i;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f53165b) ? j10 : j11;
        this.f53172i = -9223372036854775807L;
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        return r0Var.s(vVarArr, zArr, q1VarArr, zArr2, j12);
    }

    public void t(long j10) {
        this.f53172i = j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() throws IOException {
        try {
            r0 r0Var = this.f53168e;
            if (r0Var != null) {
                r0Var.u();
                return;
            }
            s0 s0Var = this.f53167d;
            if (s0Var != null) {
                s0Var.v();
            }
        } catch (IOException e10) {
            a aVar = this.f53170g;
            if (aVar == null) {
                throw e10;
            }
            if (this.f53171h) {
                return;
            }
            this.f53171h = true;
            aVar.b(this.f53164a, e10);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        this.f53169f = aVar;
        r0 r0Var = this.f53168e;
        if (r0Var != null) {
            r0Var.v(this, q(this.f53165b));
        }
    }

    public void w() {
        if (this.f53168e != null) {
            s0 s0Var = this.f53167d;
            s0Var.getClass();
            s0Var.r(this.f53168e);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
        r0 r0Var = this.f53168e;
        androidx.media3.common.util.r1.o(r0Var);
        r0Var.x(j10, z10);
    }

    public void y(s0 s0Var) {
        com.google.common.base.j0.g0(this.f53167d == null);
        this.f53167d = s0Var;
    }

    public void z(a aVar) {
        this.f53170g = aVar;
    }
}