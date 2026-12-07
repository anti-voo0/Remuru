package androidx.media3.exoplayer.source;

import androidx.media3.common.o4;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.source.s1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LoopingMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public final class d0 extends g2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f53144m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<s0.b, s0.b> f53145n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<r0, s0.b> f53146o;

    /* JADX INFO: compiled from: LoopingMediaSource.java */
    private static final class a extends a0 {
        public a(o4 o4Var) {
            super(o4Var);
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public int l(int i10, int i11, boolean z10) {
            int iL = this.f52912e.l(i10, i11, z10);
            return iL == -1 ? this.f52912e.h(z10) : iL;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public int u(int i10, int i11, boolean z10) {
            int iU = this.f52912e.u(i10, i11, z10);
            return iU == -1 ? this.f52912e.j(z10) : iU;
        }
    }

    /* JADX INFO: compiled from: LoopingMediaSource.java */
    private static final class b extends androidx.media3.exoplayer.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final o4 f53147h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f53148i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f53149j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f53150k;

        public b(o4 o4Var, int i10) {
            super(false, new s1.b(i10));
            this.f53147h = o4Var;
            int iP = o4Var.p();
            this.f53148i = iP;
            this.f53149j = o4Var.y();
            this.f53150k = i10;
            if (iP > 0) {
                com.google.common.base.j0.h0(i10 <= Integer.MAX_VALUE / iP, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // androidx.media3.exoplayer.a
        protected int D(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.a
        protected int E(int i10) {
            return i10 / this.f53148i;
        }

        @Override // androidx.media3.exoplayer.a
        protected int F(int i10) {
            return i10 / this.f53149j;
        }

        @Override // androidx.media3.exoplayer.a
        protected Object I(int i10) {
            return Integer.valueOf(i10);
        }

        @Override // androidx.media3.exoplayer.a
        protected int K(int i10) {
            return i10 * this.f53148i;
        }

        @Override // androidx.media3.exoplayer.a
        protected int L(int i10) {
            return i10 * this.f53149j;
        }

        @Override // androidx.media3.exoplayer.a
        protected o4 O(int i10) {
            return this.f53147h;
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return this.f53148i * this.f53150k;
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return this.f53149j * this.f53150k;
        }
    }

    public d0(s0 s0Var) {
        this(s0Var, Integer.MAX_VALUE);
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        if (this.f53144m == Integer.MAX_VALUE) {
            return this.f53215k.D(bVar, bVar2, j10);
        }
        s0.b bVarA = bVar.a(androidx.media3.exoplayer.a.G(bVar.f53722a));
        this.f53145n.put(bVarA, bVar);
        r0 r0VarD = this.f53215k.D(bVarA, bVar2, j10);
        this.f53146o.put(r0VarD, bVarA);
        return r0VarD;
    }

    @Override // androidx.media3.exoplayer.source.g2
    @androidx.annotation.q0
    protected s0.b G0(s0.b bVar) {
        return this.f53144m != Integer.MAX_VALUE ? this.f53145n.get(bVar) : bVar;
    }

    @Override // androidx.media3.exoplayer.source.g2
    protected void M0(o4 o4Var) {
        p0(this.f53144m != Integer.MAX_VALUE ? new b(o4Var, this.f53144m) : new a(o4Var));
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public boolean Q() {
        return false;
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        this.f53215k.r(r0Var);
        s0.b bVarRemove = this.f53146o.remove(r0Var);
        if (bVarRemove != null) {
            this.f53145n.remove(bVarRemove);
        }
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    @androidx.annotation.q0
    public o4 x() {
        f0 f0Var = (f0) this.f53215k;
        return this.f53144m != Integer.MAX_VALUE ? new b(f0Var.U0(), this.f53144m) : new a(f0Var.U0());
    }

    public d0(s0 s0Var, int i10) {
        super(new f0(s0Var, false));
        com.google.common.base.j0.d(i10 > 0);
        this.f53144m = i10;
        this.f53145n = new HashMap();
        this.f53146o = new HashMap();
    }
}