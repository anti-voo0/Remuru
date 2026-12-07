package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.o0;
import androidx.core.util.s;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.util.pool.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: DecodeJob.java */
/* JADX INFO: loaded from: classes3.dex */
class h<R> implements f.a, Runnable, Comparable<h<?>>, a.f {
    private static final String F = "DecodeJob";
    private com.bumptech.glide.load.a A;
    private com.bumptech.glide.load.data.d<?> B;
    private volatile com.bumptech.glide.load.engine.f C;
    private volatile boolean D;
    private volatile boolean E;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f75294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s.a<h<?>> f75295e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.bumptech.glide.d f75298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.load.f f75299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bumptech.glide.h f75300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n f75301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f75302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f75303m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f75304n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.load.i f75305o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b<R> f75306p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f75307q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private EnumC0792h f75308r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private g f75309s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f75310t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f75311u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f75312v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Thread f75313w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.bumptech.glide.load.f f75314x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.bumptech.glide.load.f f75315y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f75316z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.g<R> f75291a = new com.bumptech.glide.load.engine.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f75292b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.c f75293c = com.bumptech.glide.util.pool.c.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d<?> f75296f = new d<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f75297g = new f();

    /* JADX INFO: compiled from: DecodeJob.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f75318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f75319c;

        static {
            int[] iArr = new int[com.bumptech.glide.load.c.values().length];
            f75319c = iArr;
            try {
                iArr[com.bumptech.glide.load.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75319c[com.bumptech.glide.load.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0792h.values().length];
            f75318b = iArr2;
            try {
                iArr2[EnumC0792h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f75318b[EnumC0792h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f75318b[EnumC0792h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f75318b[EnumC0792h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f75318b[EnumC0792h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f75317a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f75317a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f75317a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface b<R> {
        void c(GlideException glideException);

        void d(u<R> uVar, com.bumptech.glide.load.a aVar);

        void e(h<?> hVar);
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private final class c<Z> implements i.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.a f75320a;

        c(com.bumptech.glide.load.a aVar) {
            this.f75320a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.i.a
        @o0
        public u<Z> a(@o0 u<Z> uVar) {
            return h.this.w(this.f75320a, uVar);
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class d<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.bumptech.glide.load.f f75322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bumptech.glide.load.l<Z> f75323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t<Z> f75324c;

        d() {
        }

        void a() {
            this.f75322a = null;
            this.f75323b = null;
            this.f75324c = null;
        }

        void b(e eVar, com.bumptech.glide.load.i iVar) {
            try {
                eVar.a().a(this.f75322a, new com.bumptech.glide.load.engine.e(this.f75323b, this.f75324c, iVar));
            } finally {
                this.f75324c.g();
            }
        }

        boolean c() {
            return this.f75324c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.l<X> lVar, t<X> tVar) {
            this.f75322a = fVar;
            this.f75323b = lVar;
            this.f75324c = tVar;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface e {
        com.bumptech.glide.load.engine.cache.a a();
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f75325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f75326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f75327c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f75327c || z10 || this.f75326b) && this.f75325a;
        }

        synchronized boolean b() {
            this.f75326b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f75327c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f75325a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f75326b = false;
            this.f75325a = false;
            this.f75327c = false;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DecodeJob.java */
    private enum EnumC0792h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, s.a<h<?>> aVar) {
        this.f75294d = eVar;
        this.f75295e = aVar;
    }

    private void A() {
        this.f75313w = Thread.currentThread();
        this.f75310t = com.bumptech.glide.util.g.b();
        boolean zA = false;
        while (!this.E && this.C != null && !(zA = this.C.a())) {
            this.f75308r = k(this.f75308r);
            this.C = j();
            if (this.f75308r == EnumC0792h.SOURCE) {
                c();
                return;
            }
        }
        if ((this.f75308r == EnumC0792h.FINISHED || this.E) && !zA) {
            s();
        }
    }

    private <Data, ResourceType> u<R> B(Data data, com.bumptech.glide.load.a aVar, s<Data, ResourceType, R> sVar) throws GlideException {
        com.bumptech.glide.load.i iVarL = l(aVar);
        com.bumptech.glide.load.data.e eVarL = this.f75298h.h().l(data);
        try {
            return sVar.b(eVarL, iVarL, this.f75302l, this.f75303m, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void C() {
        int i10 = a.f75317a[this.f75309s.ordinal()];
        if (i10 == 1) {
            this.f75308r = k(EnumC0792h.INITIALIZE);
            this.C = j();
            A();
        } else if (i10 == 2) {
            A();
        } else if (i10 == 3) {
            i();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f75309s);
        }
    }

    private void D() {
        this.f75293c.c();
        if (this.D) {
            throw new IllegalStateException("Already notified", this.f75292b.isEmpty() ? null : (Throwable) androidx.appcompat.view.menu.d.a(this.f75292b, 1));
        }
        this.D = true;
    }

    private <Data> u<R> g(com.bumptech.glide.load.data.d<?> dVar, Data data, com.bumptech.glide.load.a aVar) throws GlideException {
        if (data == null) {
            return null;
        }
        try {
            long jB = com.bumptech.glide.util.g.b();
            u<R> uVarH = h(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                p("Decoded result " + uVarH, jB, null);
            }
            return uVarH;
        } finally {
            dVar.b();
        }
    }

    private <Data> u<R> h(Data data, com.bumptech.glide.load.a aVar) throws GlideException {
        return B(data, aVar, this.f75291a.h(data.getClass()));
    }

    private void i() {
        u<R> uVarG;
        if (Log.isLoggable("DecodeJob", 2)) {
            p("Retrieved data", this.f75310t, "data: " + this.f75316z + ", cache key: " + this.f75314x + ", fetcher: " + this.B);
        }
        try {
            uVarG = g(this.B, this.f75316z, this.A);
        } catch (GlideException e10) {
            e10.k(this.f75315y, this.A, null);
            this.f75292b.add(e10);
            uVarG = null;
        }
        if (uVarG != null) {
            r(uVarG, this.A);
        } else {
            A();
        }
    }

    private com.bumptech.glide.load.engine.f j() {
        int i10 = a.f75318b[this.f75308r.ordinal()];
        if (i10 == 1) {
            return new v(this.f75291a, this);
        }
        if (i10 == 2) {
            return new com.bumptech.glide.load.engine.c(this.f75291a, this);
        }
        if (i10 == 3) {
            return new y(this.f75291a, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f75308r);
    }

    private EnumC0792h k(EnumC0792h enumC0792h) {
        int i10 = a.f75318b[enumC0792h.ordinal()];
        if (i10 == 1) {
            return this.f75304n.a() ? EnumC0792h.DATA_CACHE : k(EnumC0792h.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f75311u ? EnumC0792h.FINISHED : EnumC0792h.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return EnumC0792h.FINISHED;
        }
        if (i10 == 5) {
            return this.f75304n.b() ? EnumC0792h.RESOURCE_CACHE : k(EnumC0792h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0792h);
    }

    @o0
    private com.bumptech.glide.load.i l(com.bumptech.glide.load.a aVar) {
        com.bumptech.glide.load.i iVar = this.f75305o;
        boolean z10 = aVar == com.bumptech.glide.load.a.RESOURCE_DISK_CACHE || this.f75291a.w();
        com.bumptech.glide.load.h<Boolean> hVar = com.bumptech.glide.load.resource.bitmap.p.f75743k;
        Boolean bool = (Boolean) iVar.a(hVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return iVar;
        }
        com.bumptech.glide.load.i iVar2 = new com.bumptech.glide.load.i();
        iVar2.b(this.f75305o);
        iVar2.c(hVar, Boolean.valueOf(z10));
        return iVar2;
    }

    private int m() {
        return this.f75300j.ordinal();
    }

    private void o(String str, long j10) {
        p(str, j10, null);
    }

    private void p(String str, long j10, String str2) {
        com.bumptech.glide.util.g.a(j10);
        Objects.toString(this.f75301k);
        if (str2 != null) {
            ", ".concat(str2);
        }
        Thread.currentThread().getName();
    }

    private void q(u<R> uVar, com.bumptech.glide.load.a aVar) {
        D();
        this.f75306p.d(uVar, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(u<R> uVar, com.bumptech.glide.load.a aVar) {
        t tVar;
        if (uVar instanceof q) {
            ((q) uVar).b();
        }
        if (this.f75296f.c()) {
            uVar = t.d(uVar);
            tVar = uVar;
        } else {
            tVar = 0;
        }
        q(uVar, aVar);
        this.f75308r = EnumC0792h.ENCODE;
        try {
            if (this.f75296f.c()) {
                this.f75296f.b(this.f75294d, this.f75305o);
            }
            t();
        } finally {
            if (tVar != 0) {
                tVar.g();
            }
        }
    }

    private void s() {
        D();
        this.f75306p.c(new GlideException("Failed to load resource", new ArrayList(this.f75292b)));
        u();
    }

    private void t() {
        if (this.f75297g.b()) {
            z();
        }
    }

    private void u() {
        if (this.f75297g.c()) {
            z();
        }
    }

    private void z() {
        this.f75297g.e();
        this.f75296f.a();
        this.f75291a.a();
        this.D = false;
        this.f75298h = null;
        this.f75299i = null;
        this.f75305o = null;
        this.f75300j = null;
        this.f75301k = null;
        this.f75306p = null;
        this.f75308r = null;
        this.C = null;
        this.f75313w = null;
        this.f75314x = null;
        this.f75316z = null;
        this.A = null;
        this.B = null;
        this.f75310t = 0L;
        this.E = false;
        this.f75312v = null;
        this.f75292b.clear();
        this.f75295e.b(this);
    }

    boolean E() {
        EnumC0792h enumC0792hK = k(EnumC0792h.INITIALIZE);
        return enumC0792hK == EnumC0792h.RESOURCE_CACHE || enumC0792hK == EnumC0792h.DATA_CACHE;
    }

    public void a() {
        this.E = true;
        com.bumptech.glide.load.engine.f fVar = this.C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b(com.bumptech.glide.load.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, com.bumptech.glide.load.a aVar) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.k(fVar, aVar, dVar.a());
        this.f75292b.add(glideException);
        if (Thread.currentThread() == this.f75313w) {
            A();
        } else {
            this.f75309s = g.SWITCH_TO_SOURCE_SERVICE;
            this.f75306p.e(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void c() {
        this.f75309s = g.SWITCH_TO_SOURCE_SERVICE;
        this.f75306p.e(this);
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d(com.bumptech.glide.load.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.f fVar2) {
        this.f75314x = fVar;
        this.f75316z = obj;
        this.B = dVar;
        this.A = aVar;
        this.f75315y = fVar2;
        if (Thread.currentThread() == this.f75313w) {
            i();
        } else {
            this.f75309s = g.DECODE_DATA;
            this.f75306p.e(this);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(@o0 h<?> hVar) {
        int iOrdinal = this.f75300j.ordinal() - hVar.f75300j.ordinal();
        return iOrdinal == 0 ? this.f75307q - hVar.f75307q : iOrdinal;
    }

    @Override // com.bumptech.glide.util.pool.a.f
    @o0
    public com.bumptech.glide.util.pool.c f() {
        return this.f75293c;
    }

    h<R> n(com.bumptech.glide.d dVar, Object obj, n nVar, com.bumptech.glide.load.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z10, boolean z11, boolean z12, com.bumptech.glide.load.i iVar, b<R> bVar, int i12) {
        this.f75291a.u(dVar, obj, fVar, i10, i11, jVar, cls, cls2, hVar, iVar, map, z10, z11, this.f75294d);
        this.f75298h = dVar;
        this.f75299i = fVar;
        this.f75300j = hVar;
        this.f75301k = nVar;
        this.f75302l = i10;
        this.f75303m = i11;
        this.f75304n = jVar;
        this.f75311u = z12;
        this.f75305o = iVar;
        this.f75306p = bVar;
        this.f75307q = i12;
        this.f75309s = g.INITIALIZE;
        this.f75312v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            try {
                if (this.E) {
                    s();
                    if (dVar != null) {
                        dVar.b();
                        return;
                    }
                    return;
                }
                C();
                if (dVar != null) {
                    dVar.b();
                }
            } catch (Throwable th) {
                if (dVar != null) {
                    dVar.b();
                }
                throw th;
            }
        } catch (com.bumptech.glide.load.engine.b e10) {
            throw e10;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Objects.toString(this.f75308r);
            }
            if (this.f75308r != EnumC0792h.ENCODE) {
                this.f75292b.add(th2);
                s();
            }
            if (!this.E) {
                throw th2;
            }
            throw th2;
        }
    }

    @o0
    <Z> u<Z> w(com.bumptech.glide.load.a aVar, @o0 u<Z> uVar) {
        u<Z> uVarTransform;
        com.bumptech.glide.load.m<Z> mVar;
        com.bumptech.glide.load.c cVarB;
        com.bumptech.glide.load.f dVar;
        Class<?> cls = uVar.get().getClass();
        com.bumptech.glide.load.l<Z> lVarN = null;
        if (aVar != com.bumptech.glide.load.a.RESOURCE_DISK_CACHE) {
            com.bumptech.glide.load.m<Z> mVarR = this.f75291a.r(cls);
            mVar = mVarR;
            uVarTransform = mVarR.transform(this.f75298h, uVar, this.f75302l, this.f75303m);
        } else {
            uVarTransform = uVar;
            mVar = null;
        }
        if (!uVar.equals(uVarTransform)) {
            uVar.a();
        }
        if (this.f75291a.v(uVarTransform)) {
            lVarN = this.f75291a.n(uVarTransform);
            cVarB = lVarN.b(this.f75305o);
        } else {
            cVarB = com.bumptech.glide.load.c.NONE;
        }
        com.bumptech.glide.load.l lVar = lVarN;
        if (!this.f75304n.d(!this.f75291a.x(this.f75314x), aVar, cVarB)) {
            return uVarTransform;
        }
        if (lVar == null) {
            throw new Registry.NoResultEncoderAvailableException(uVarTransform.get().getClass());
        }
        int i10 = a.f75319c[cVarB.ordinal()];
        if (i10 == 1) {
            dVar = new com.bumptech.glide.load.engine.d(this.f75314x, this.f75299i);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarB);
            }
            dVar = new w(this.f75291a.b(), this.f75314x, this.f75299i, this.f75302l, this.f75303m, mVar, cls, this.f75305o);
        }
        t tVarD = t.d(uVarTransform);
        this.f75296f.d(dVar, lVar, tVarD);
        return tVarD;
    }

    void x(boolean z10) {
        if (this.f75297g.d(z10)) {
            z();
        }
    }
}