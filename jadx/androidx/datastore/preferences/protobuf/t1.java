package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class t1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final s0 f45129e = s0.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w f45130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s0 f45131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile i2 f45132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile w f45133d;

    public t1(s0 s0Var, w wVar) {
        a(s0Var, wVar);
        this.f45131b = s0Var;
        this.f45130a = wVar;
    }

    private static void a(s0 s0Var, w wVar) {
        if (s0Var == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (wVar == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static t1 e(i2 i2Var) {
        t1 t1Var = new t1();
        t1Var.m(i2Var);
        return t1Var;
    }

    private static i2 j(i2 i2Var, w wVar, s0 s0Var) {
        try {
            return i2Var.u1().N6(wVar, s0Var).build();
        } catch (InvalidProtocolBufferException unused) {
            return i2Var;
        }
    }

    public void b() {
        this.f45130a = null;
        this.f45132c = null;
        this.f45133d = null;
    }

    public boolean c() {
        w wVar = this.f45133d;
        w wVar2 = w.f45174e;
        if (wVar == wVar2) {
            return true;
        }
        if (this.f45132c != null) {
            return false;
        }
        w wVar3 = this.f45130a;
        return wVar3 == null || wVar3 == wVar2;
    }

    protected void d(i2 i2Var) {
        if (this.f45132c != null) {
            return;
        }
        synchronized (this) {
            if (this.f45132c != null) {
                return;
            }
            try {
                if (this.f45130a != null) {
                    this.f45132c = i2Var.p2().u(this.f45130a, this.f45131b);
                    this.f45133d = this.f45130a;
                } else {
                    this.f45132c = i2Var;
                    this.f45133d = w.f45174e;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f45132c = i2Var;
                this.f45133d = w.f45174e;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        i2 i2Var = this.f45132c;
        i2 i2Var2 = t1Var.f45132c;
        return (i2Var == null && i2Var2 == null) ? n().equals(t1Var.n()) : (i2Var == null || i2Var2 == null) ? i2Var != null ? i2Var.equals(t1Var.g(i2Var.U0())) : g(i2Var2.U0()).equals(i2Var2) : i2Var.equals(i2Var2);
    }

    public int f() {
        if (this.f45133d != null) {
            return this.f45133d.size();
        }
        w wVar = this.f45130a;
        if (wVar != null) {
            return wVar.size();
        }
        if (this.f45132c != null) {
            return this.f45132c.F1();
        }
        return 0;
    }

    public i2 g(i2 i2Var) {
        d(i2Var);
        return this.f45132c;
    }

    public void h(t1 t1Var) {
        w wVar;
        if (t1Var.c()) {
            return;
        }
        if (c()) {
            k(t1Var);
            return;
        }
        if (this.f45131b == null) {
            this.f45131b = t1Var.f45131b;
        }
        w wVar2 = this.f45130a;
        if (wVar2 != null && (wVar = t1Var.f45130a) != null) {
            this.f45130a = wVar2.m(wVar);
            return;
        }
        if (this.f45132c == null && t1Var.f45132c != null) {
            m(j(t1Var.f45132c, this.f45130a, this.f45131b));
        } else if (this.f45132c == null || t1Var.f45132c != null) {
            m(this.f45132c.u1().u2(t1Var.f45132c).build());
        } else {
            m(j(this.f45132c, t1Var.f45130a, t1Var.f45131b));
        }
    }

    public int hashCode() {
        return 1;
    }

    public void i(z zVar, s0 s0Var) throws IOException {
        if (c()) {
            l(zVar.x(), s0Var);
            return;
        }
        if (this.f45131b == null) {
            this.f45131b = s0Var;
        }
        w wVar = this.f45130a;
        if (wVar != null) {
            l(wVar.m(zVar.x()), this.f45131b);
        } else {
            try {
                m(this.f45132c.u1().x6(zVar, s0Var).build());
            } catch (InvalidProtocolBufferException unused) {
            }
        }
    }

    public void k(t1 t1Var) {
        this.f45130a = t1Var.f45130a;
        this.f45132c = t1Var.f45132c;
        this.f45133d = t1Var.f45133d;
        s0 s0Var = t1Var.f45131b;
        if (s0Var != null) {
            this.f45131b = s0Var;
        }
    }

    public void l(w wVar, s0 s0Var) {
        a(s0Var, wVar);
        this.f45130a = wVar;
        this.f45131b = s0Var;
        this.f45132c = null;
        this.f45133d = null;
    }

    public i2 m(i2 i2Var) {
        i2 i2Var2 = this.f45132c;
        this.f45130a = null;
        this.f45133d = null;
        this.f45132c = i2Var;
        return i2Var2;
    }

    public w n() {
        if (this.f45133d != null) {
            return this.f45133d;
        }
        w wVar = this.f45130a;
        if (wVar != null) {
            return wVar;
        }
        synchronized (this) {
            try {
                if (this.f45133d != null) {
                    return this.f45133d;
                }
                if (this.f45132c == null) {
                    this.f45133d = w.f45174e;
                } else {
                    this.f45133d = this.f45132c.z1();
                }
                return this.f45133d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void o(w4 w4Var, int i10) throws IOException {
        if (this.f45133d != null) {
            w4Var.N(i10, this.f45133d);
            return;
        }
        w wVar = this.f45130a;
        if (wVar != null) {
            w4Var.N(i10, wVar);
        } else if (this.f45132c != null) {
            w4Var.E(i10, this.f45132c);
        } else {
            w4Var.N(i10, w.f45174e);
        }
    }

    public t1() {
    }
}