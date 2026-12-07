package androidx.media3.exoplayer.source;

import android.util.Pair;
import androidx.media3.common.o4;
import androidx.media3.exoplayer.source.s0;
import java.util.Objects;

/* JADX INFO: compiled from: MaskingMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class f0 extends g2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f53183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o4.d f53184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o4.b f53185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f53186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private e0 f53187q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f53188r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f53189s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f53190t;

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    private static final class a extends a0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f53191h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        private final Object f53192f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private final Object f53193g;

        private a(o4 o4Var, @androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2) {
            super(o4Var);
            this.f53192f = obj;
            this.f53193g = obj2;
        }

        public static a F(androidx.media3.common.z0 z0Var) {
            return new a(new b(z0Var), o4.d.f48510q, f53191h);
        }

        public static a G(o4 o4Var, @androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2) {
            return new a(o4Var, obj, obj2);
        }

        public a E(o4 o4Var) {
            return new a(o4Var, this.f53192f, this.f53193g);
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public int i(Object obj) {
            Object obj2;
            o4 o4Var = this.f52912e;
            if (f53191h.equals(obj) && (obj2 = this.f53193g) != null) {
                obj = obj2;
            }
            return o4Var.i(obj);
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            this.f52912e.n(i10, bVar, z10);
            if (Objects.equals(bVar.f48500b, this.f53193g) && z10) {
                bVar.f48500b = f53191h;
            }
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public Object v(int i10) {
            Object objV = this.f52912e.v(i10);
            return Objects.equals(objV, this.f53193g) ? f53191h : objV;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            this.f52912e.x(i10, dVar, j10);
            if (Objects.equals(dVar.f48520a, this.f53192f)) {
                dVar.f48520a = o4.d.f48510q;
            }
            return dVar;
        }
    }

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    @androidx.annotation.m1
    public static final class b extends o4 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.media3.common.z0 f53194e;

        public b(androidx.media3.common.z0 z0Var) {
            this.f53194e = z0Var;
        }

        @Override // androidx.media3.common.o4
        public int i(Object obj) {
            return obj == a.f53191h ? 0 : -1;
        }

        @Override // androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            bVar.x(z10 ? 0 : null, z10 ? a.f53191h : null, 0, -9223372036854775807L, 0L, androidx.media3.common.b.f47785l, true);
            return bVar;
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return 1;
        }

        @Override // androidx.media3.common.o4
        public Object v(int i10) {
            return a.f53191h;
        }

        @Override // androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            dVar.k(o4.d.f48510q, this.f53194e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.f48530k = true;
            return dVar;
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return 1;
        }
    }

    public f0(s0 s0Var, boolean z10) {
        super(s0Var);
        this.f53183m = z10 && s0Var.Q();
        this.f53184n = new o4.d();
        this.f53185o = new o4.b();
        o4 o4VarX = s0Var.x();
        if (o4VarX == null) {
            this.f53186p = a.F(s0Var.b());
        } else {
            this.f53186p = a.G(o4VarX, null, null);
            this.f53190t = true;
        }
    }

    private Object S0(Object obj) {
        return (this.f53186p.f53193g == null || !this.f53186p.f53193g.equals(obj)) ? obj : a.f53191h;
    }

    private Object T0(Object obj) {
        return (this.f53186p.f53193g == null || !obj.equals(a.f53191h)) ? obj : this.f53186p.f53193g;
    }

    @xc.m({"unpreparedMaskingMediaPeriod"})
    private boolean V0(long j10) {
        e0 e0Var = this.f53187q;
        int i10 = this.f53186p.i(e0Var.f53164a.f53722a);
        if (i10 == -1) {
            return false;
        }
        a aVar = this.f53186p;
        o4.b bVar = this.f53185o;
        aVar.n(i10, bVar, false);
        long j11 = bVar.f48502d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        e0Var.t(j10);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.g2
    @androidx.annotation.q0
    protected s0.b G0(s0.b bVar) {
        return bVar.a(S0(bVar.f53722a));
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public void M(androidx.media3.common.z0 z0Var) {
        if (this.f53190t) {
            a aVar = this.f53186p;
            this.f53186p = aVar.E(b2.D(aVar.f52912e, z0Var));
        } else {
            this.f53186p = a.F(z0Var);
        }
        this.f53215k.M(z0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.source.g2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void M0(o4 o4Var) {
        s0.b bVarA;
        if (this.f53189s) {
            this.f53186p = this.f53186p.E(o4Var);
            e0 e0Var = this.f53187q;
            if (e0Var != null) {
                V0(e0Var.n());
            }
        } else {
            if (!o4Var.z()) {
                o4Var.w(0, this.f53184n);
                o4.d dVar = this.f53184n;
                long j10 = dVar.f48531l;
                Object obj = dVar.f48520a;
                e0 e0Var2 = this.f53187q;
                if (e0Var2 != null) {
                    long jO = e0Var2.o();
                    this.f53186p.o(this.f53187q.f53164a.f53722a, this.f53185o);
                    long j11 = this.f53185o.f48503e + jO;
                    a aVar = this.f53186p;
                    o4.d dVar2 = this.f53184n;
                    aVar.x(0, dVar2, 0L);
                    long j12 = j11 != dVar2.f48531l ? j11 : j10;
                    Pair pairS = o4Var.s(this.f53184n, this.f53185o, 0, j12);
                    Object obj2 = pairS.first;
                    long jLongValue = ((Long) pairS.second).longValue();
                    this.f53186p = this.f53190t ? this.f53186p.E(o4Var) : a.G(o4Var, obj, obj2);
                    e0 e0Var3 = this.f53187q;
                    if (e0Var3 != null && V0(jLongValue)) {
                        s0.b bVar = e0Var3.f53164a;
                        bVarA = bVar.a(T0(bVar.f53722a));
                    }
                }
                this.f53190t = true;
                this.f53189s = true;
                p0(this.f53186p);
                if (bVarA == null) {
                    e0 e0Var4 = this.f53187q;
                    e0Var4.getClass();
                    e0Var4.b(bVarA);
                    return;
                }
                return;
            }
            this.f53186p = this.f53190t ? this.f53186p.E(o4Var) : a.G(o4Var, o4.d.f48510q, a.f53191h);
        }
        bVarA = null;
        this.f53190t = true;
        this.f53189s = true;
        p0(this.f53186p);
        if (bVarA == null) {
        }
    }

    @Override // androidx.media3.exoplayer.source.g2
    public void P0() {
        if (this.f53183m) {
            return;
        }
        this.f53188r = true;
        O0();
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public boolean R(androidx.media3.common.z0 z0Var) {
        return this.f53215k.R(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public e0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        e0 e0Var = new e0(bVar, bVar2, j10);
        e0Var.y(this.f53215k);
        if (this.f53189s) {
            e0Var.b(bVar.a(T0(bVar.f53722a)));
            return e0Var;
        }
        this.f53187q = e0Var;
        if (!this.f53188r) {
            this.f53188r = true;
            O0();
        }
        return e0Var;
    }

    public o4 U0() {
        return this.f53186p;
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    public void q0() {
        this.f53189s = false;
        this.f53188r = false;
        super.q0();
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        ((e0) r0Var).w();
        if (r0Var == this.f53187q) {
            this.f53187q = null;
        }
    }
}