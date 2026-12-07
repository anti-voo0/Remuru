package androidx.media3.common.util;

import android.os.Handler;
import android.os.Message;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import java.util.Objects;

/* JADX INFO: compiled from: StuckPlayerDetector.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class y0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f49098k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f49099l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f49100m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f49101n = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.common.m1 f49102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m1.g f49103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f49104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f49105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o4.b f49106e = new o4.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f49107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f49108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f49109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e f49110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f49111j;

    /* JADX INFO: compiled from: StuckPlayerDetector.java */
    class a implements m1.g {
        a() {
        }

        @Override // androidx.media3.common.m1.g
        public void M(androidx.media3.common.m1 m1Var, m1.f fVar) {
            y0.this.i();
        }
    }

    /* JADX INFO: compiled from: StuckPlayerDetector.java */
    public interface b {
        void D(StuckPlayerException stuckPlayerException);
    }

    /* JADX INFO: compiled from: StuckPlayerDetector.java */
    private final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f49113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f49114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f49115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f49116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f49117e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f49118f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f49119g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f49120h;

        public c(int i10) {
            this.f49113a = i10;
        }

        public void a() {
            if (y0.this.f49102a.getPlaybackState() != 2 || !y0.this.f49102a.p0() || y0.this.f49102a.M1() != 0) {
                if (this.f49119g) {
                    y0.this.f49107f.p(1);
                }
                this.f49119g = false;
                return;
            }
            o4 o4VarN1 = y0.this.f49102a.N1();
            Object objV = o4VarN1.z() ? null : o4VarN1.v(y0.this.f49102a.x0());
            int iA0 = y0.this.f49102a.a0();
            int iC0 = y0.this.f49102a.C0();
            long jM2 = y0.this.f49102a.m2();
            long jMax = Math.max(0L, y0.this.f49102a.x() - Math.max(0L, jM2 - y0.this.f49102a.b1()));
            if (objV != null && iA0 == -1) {
                jM2 -= r1.Q2(o4VarN1.o(objV, y0.this.f49106e).f48503e);
            }
            long jElapsedRealtime = y0.this.f49105d.elapsedRealtime();
            if (this.f49119g && Objects.equals(objV, this.f49114b) && iA0 == this.f49115c && iC0 == this.f49116d && jM2 == this.f49117e && jMax == this.f49118f) {
                if (jElapsedRealtime - this.f49120h >= this.f49113a) {
                    y0.this.f49104c.D(new StuckPlayerException(1, this.f49113a));
                    return;
                }
                return;
            }
            this.f49119g = true;
            this.f49120h = jElapsedRealtime;
            this.f49114b = objV;
            this.f49115c = iA0;
            this.f49116d = iC0;
            this.f49117e = jM2;
            this.f49118f = jMax;
            y0.this.f49107f.p(1);
            y0.this.f49107f.a(1, this.f49113a);
        }
    }

    /* JADX INFO: compiled from: StuckPlayerDetector.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f49122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f49123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f49124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f49125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f49126e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f49127f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f49128g;

        public d(int i10) {
            this.f49122a = i10;
        }

        public void a() {
            if (!y0.this.f49102a.l()) {
                if (this.f49127f) {
                    y0.this.f49107f.p(2);
                }
                this.f49127f = false;
                return;
            }
            o4 o4VarN1 = y0.this.f49102a.N1();
            Object objV = o4VarN1.z() ? null : o4VarN1.v(y0.this.f49102a.x0());
            int iA0 = y0.this.f49102a.a0();
            int iC0 = y0.this.f49102a.C0();
            long jB1 = y0.this.f49102a.b1();
            if (objV != null && iA0 == -1) {
                jB1 -= r1.Q2(o4VarN1.o(objV, y0.this.f49106e).f48503e);
            }
            long jElapsedRealtime = y0.this.f49105d.elapsedRealtime();
            if (this.f49127f && Objects.equals(objV, this.f49123b) && iA0 == this.f49124c && iC0 == this.f49125d && jB1 == this.f49126e) {
                if (jElapsedRealtime - this.f49128g >= this.f49122a) {
                    y0.this.f49104c.D(new StuckPlayerException(2, this.f49122a));
                    return;
                }
                return;
            }
            this.f49127f = true;
            this.f49128g = jElapsedRealtime;
            this.f49123b = objV;
            this.f49124c = iA0;
            this.f49125d = iC0;
            this.f49126e = jB1;
            y0.this.f49107f.p(2);
            y0.this.f49107f.a(2, this.f49122a);
        }
    }

    /* JADX INFO: compiled from: StuckPlayerDetector.java */
    private final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f49130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f49131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f49132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f49133d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f49134e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f49135f;

        public e(int i10) {
            this.f49130a = i10;
        }

        public void a() {
            long jB;
            o4 o4VarN1 = y0.this.f49102a.N1();
            Object objV = o4VarN1.z() ? null : o4VarN1.v(y0.this.f49102a.x0());
            int iA0 = y0.this.f49102a.a0();
            int iC0 = y0.this.f49102a.C0();
            long jB1 = y0.this.f49102a.b1();
            if (objV == null || iA0 != -1) {
                jB = iA0 != -1 ? y0.this.f49102a.b() : -9223372036854775807L;
            } else {
                o4VarN1.o(objV, y0.this.f49106e);
                jB1 -= r1.Q2(y0.this.f49106e.f48503e);
                jB = r1.Q2(y0.this.f49106e.f48502d);
            }
            boolean zL = y0.this.f49102a.l();
            if (!zL || jB == androidx.media3.common.z.f49203b || jB1 < jB) {
                y0.this.f49107f.p(3);
                if (zL && jB != androidx.media3.common.z.f49203b) {
                    y0.this.f49107f.a(3, (int) Math.ceil((jB - jB1) / y0.this.f49102a.d().f48274a));
                }
                this.f49134e = false;
                return;
            }
            long jElapsedRealtime = y0.this.f49105d.elapsedRealtime();
            if (this.f49134e && Objects.equals(objV, this.f49131b) && iA0 == this.f49132c && iC0 == this.f49133d) {
                if (jElapsedRealtime - this.f49135f >= this.f49130a) {
                    y0.this.f49104c.D(new StuckPlayerException(3, this.f49130a));
                    return;
                }
                return;
            }
            this.f49134e = true;
            this.f49135f = jElapsedRealtime;
            this.f49131b = objV;
            this.f49132c = iA0;
            this.f49133d = iC0;
            y0.this.f49107f.p(3);
            y0.this.f49107f.a(3, this.f49130a);
        }
    }

    /* JADX INFO: compiled from: StuckPlayerDetector.java */
    private final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f49137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f49138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f49139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f49140d;

        public f(int i10) {
            this.f49137a = i10;
        }

        public void a() {
            int iM1 = y0.this.f49102a.M1();
            if (!y0.this.f49102a.p0() || y0.this.f49102a.getPlaybackState() == 1 || y0.this.f49102a.getPlaybackState() == 4 || iM1 == 0 || iM1 == 1) {
                if (this.f49139c) {
                    y0.this.f49107f.p(4);
                }
                this.f49139c = false;
                return;
            }
            long jElapsedRealtime = y0.this.f49105d.elapsedRealtime();
            if (this.f49139c && this.f49138b == iM1) {
                if (jElapsedRealtime - this.f49140d >= this.f49137a) {
                    y0.this.f49104c.D(new StuckPlayerException(4, this.f49137a));
                }
            } else {
                this.f49139c = true;
                this.f49140d = jElapsedRealtime;
                this.f49138b = iM1;
                y0.this.f49107f.p(4);
                y0.this.f49107f.a(4, this.f49137a);
            }
        }
    }

    public y0(androidx.media3.common.m1 m1Var, b bVar, k kVar, int i10, int i11, int i12, int i13) {
        this.f49102a = m1Var;
        this.f49104c = bVar;
        this.f49105d = kVar;
        this.f49107f = kVar.c(m1Var.O1(), new Handler.Callback() { // from class: androidx.media3.common.util.x0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f49083a.h(message);
            }
        });
        this.f49108g = new c(i10);
        this.f49109h = new d(i11);
        this.f49110i = new e(i12);
        this.f49111j = new f(i13);
        a aVar = new a();
        this.f49103b = aVar;
        m1Var.L1(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            this.f49108g.a();
            return true;
        }
        if (i10 == 2) {
            this.f49109h.a();
            return true;
        }
        if (i10 == 3) {
            this.f49110i.a();
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        this.f49111j.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f49108g.a();
        this.f49109h.a();
        this.f49110i.a();
        this.f49111j.a();
    }

    public void j() {
        this.f49107f.f(null);
        this.f49102a.H1(this.f49103b);
    }
}