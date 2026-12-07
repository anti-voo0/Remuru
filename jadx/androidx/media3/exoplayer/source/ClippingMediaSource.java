package androidx.media3.exoplayer.source;

import androidx.media3.common.o4;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class ClippingMediaSource extends g2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f52852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f52853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f52854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f52855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f52856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f52857r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f52858s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ArrayList<d> f52859t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o4.d f52860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private c f52861v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private IllegalClippingException f52862w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f52863x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52864y;

    public static final class IllegalClippingException extends IOException {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f52865b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f52866c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f52867d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f52868a;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public IllegalClippingException(int i10) {
            this(i10, -9223372036854775807L, -9223372036854775807L);
        }

        private static String a(int i10, long j10, long j11) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 == 1) {
                return "not seekable to start";
            }
            if (i10 != 2) {
                return "unknown";
            }
            com.google.common.base.j0.g0((j10 == -9223372036854775807L || j11 == -9223372036854775807L) ? false : true);
            return "start exceeds end. Start time: " + j10 + ", End time: " + j11;
        }

        public IllegalClippingException(int i10, long j10, long j11) {
            super("Illegal clipping: " + a(i10, j10, j11));
            this.f52868a = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0 f52869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f52870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f52871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f52872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f52873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f52874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f52875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f52876h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f52877i;

        public b(s0 s0Var) {
            s0Var.getClass();
            this.f52869a = s0Var;
            this.f52872d = true;
            this.f52871c = Long.MIN_VALUE;
        }

        public ClippingMediaSource i() {
            this.f52877i = true;
            return new ClippingMediaSource(this);
        }

        @y5.a
        public b j(boolean z10) {
            com.google.common.base.j0.g0(!this.f52877i);
            this.f52873e = z10;
            return this;
        }

        @y5.a
        public b k(boolean z10) {
            com.google.common.base.j0.g0(!this.f52877i);
            this.f52875g = z10;
            return this;
        }

        @androidx.media3.common.util.u
        @y5.a
        public b l(boolean z10) {
            com.google.common.base.j0.g0(!this.f52877i);
            this.f52876h = z10;
            return this;
        }

        @y5.a
        public b m(boolean z10) {
            com.google.common.base.j0.g0(!this.f52877i);
            this.f52872d = z10;
            return this;
        }

        @y5.a
        public b n(long j10) {
            o(androidx.media3.common.util.r1.N1(j10));
            return this;
        }

        @y5.a
        public b o(long j10) {
            com.google.common.base.j0.g0(!this.f52877i);
            this.f52871c = j10;
            return this;
        }

        @y5.a
        public b p(boolean z10) {
            com.google.common.base.j0.g0(!this.f52877i);
            this.f52874f = z10;
            return this;
        }

        @y5.a
        public b q(long j10) {
            r(androidx.media3.common.util.r1.N1(j10));
            return this;
        }

        @y5.a
        public b r(long j10) {
            com.google.common.base.j0.d(j10 >= 0);
            com.google.common.base.j0.g0(!this.f52877i);
            this.f52870b = j10;
            return this;
        }
    }

    private static final class c extends a0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f52878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f52879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f52880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f52881i;

        public c(o4 o4Var, long j10, long j11, boolean z10) throws IllegalClippingException {
            super(o4Var);
            if (j11 != Long.MIN_VALUE && j11 < j10) {
                throw new IllegalClippingException(2, j10, j11);
            }
            boolean z11 = false;
            if (o4Var.p() != 1) {
                throw new IllegalClippingException(0);
            }
            o4.d dVarX = o4Var.x(0, new o4.d(), 0L);
            long jMax = Math.max(0L, j10);
            if (!z10 && !dVarX.f48530k && jMax != 0 && !dVarX.f48527h) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? dVarX.f48532m : Math.max(0L, j11);
            long j12 = dVarX.f48532m;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f52878f = jMax;
            this.f52879g = jMax2;
            this.f52880h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (dVarX.f48528i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z11 = true;
            }
            this.f52881i = z11;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            this.f52912e.n(0, bVar, z10);
            long j10 = bVar.f48503e - this.f52878f;
            long j11 = this.f52880h;
            bVar.w(bVar.f48499a, bVar.f48500b, 0, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, j10);
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            this.f52912e.x(0, dVar, 0L);
            long j11 = dVar.f48535p;
            long j12 = this.f52878f;
            dVar.f48535p = j11 + j12;
            dVar.f48532m = this.f52880h;
            dVar.f48528i = this.f52881i;
            long j13 = dVar.f48531l;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                dVar.f48531l = jMax;
                long j14 = this.f52879g;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                dVar.f48531l = jMax - this.f52878f;
            }
            long jQ2 = androidx.media3.common.util.r1.Q2(this.f52878f);
            long j15 = dVar.f48524e;
            if (j15 != -9223372036854775807L) {
                dVar.f48524e = j15 + jQ2;
            }
            long j16 = dVar.f48525f;
            if (j16 != -9223372036854775807L) {
                dVar.f48525f = j16 + jQ2;
            }
            return dVar;
        }
    }

    private void R0(o4 o4Var) {
        long j10;
        long j11;
        o4Var.w(0, this.f52860u);
        long j12 = this.f52860u.f48535p;
        if (this.f52861v == null || this.f52859t.isEmpty() || this.f52855p) {
            j10 = this.f52852m;
            long j13 = this.f52853n;
            if (this.f52856q) {
                long j14 = this.f52860u.f48531l;
                j10 += j14;
                j11 = j14 + j13;
            } else {
                j11 = j13;
            }
            this.f52863x = j12 + j10;
            this.f52864y = j13 != Long.MIN_VALUE ? j12 + j11 : Long.MIN_VALUE;
            int size = this.f52859t.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f52859t.get(i10).B(this.f52863x, this.f52864y);
            }
            j = j11;
        } else {
            j10 = this.f52863x - j12;
            if (this.f52853n != Long.MIN_VALUE) {
                j = this.f52864y - j12;
            }
        }
        try {
            c cVar = new c(o4Var, j10, j, this.f52857r);
            this.f52861v = cVar;
            p0(cVar);
        } catch (IllegalClippingException e10) {
            this.f52862w = e10;
            for (int i11 = 0; i11 < this.f52859t.size(); i11++) {
                this.f52859t.get(i11).z(this.f52862w);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        d dVar = new d(this.f53215k.D(bVar, bVar2, j10), this.f52854o, this.f52863x, this.f52864y, this.f52858s);
        this.f52859t.add(dVar);
        return dVar;
    }

    @Override // androidx.media3.exoplayer.source.g2
    protected void M0(o4 o4Var) {
        if (this.f52862w != null) {
            return;
        }
        R0(o4Var);
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public boolean R(androidx.media3.common.z0 z0Var) {
        return this.f53215k.b().f49341f.equals(z0Var.f49341f) && this.f53215k.R(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void q0() {
        super.q0();
        this.f52862w = null;
        this.f52861v = null;
    }

    @Override // androidx.media3.exoplayer.source.g2, androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        com.google.common.base.j0.g0(this.f52859t.remove(r0Var));
        this.f53215k.r(((d) r0Var).f53131a);
        if (!this.f52859t.isEmpty() || this.f52855p) {
            return;
        }
        c cVar = this.f52861v;
        cVar.getClass();
        R0(cVar.f52912e);
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.s0
    public void v() throws IOException {
        IllegalClippingException illegalClippingException = this.f52862w;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.v();
    }

    @Deprecated
    public ClippingMediaSource(s0 s0Var, long j10, long j11) {
        b bVar = new b(s0Var);
        bVar.r(j10);
        bVar.o(j11);
        this(bVar);
    }

    @Deprecated
    public ClippingMediaSource(s0 s0Var, long j10) {
        b bVar = new b(s0Var);
        bVar.o(j10);
        bVar.p(true);
        this(bVar);
    }

    @Deprecated
    public ClippingMediaSource(s0 s0Var, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        b bVar = new b(s0Var);
        bVar.r(j10);
        bVar.o(j11);
        bVar.m(z10);
        bVar.j(z11);
        bVar.p(z12);
        this(bVar);
    }

    private ClippingMediaSource(b bVar) {
        super(bVar.f52869a);
        this.f52852m = bVar.f52870b;
        this.f52853n = bVar.f52871c;
        this.f52854o = bVar.f52872d;
        this.f52855p = bVar.f52873e;
        this.f52856q = bVar.f52874f;
        this.f52857r = bVar.f52875g;
        this.f52858s = bVar.f52876h;
        this.f52859t = new ArrayList<>();
        this.f52860u = new o4.d();
    }
}