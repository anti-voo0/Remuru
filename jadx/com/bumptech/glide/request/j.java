package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.b0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.k;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.m;
import com.bumptech.glide.request.target.o;
import com.bumptech.glide.request.target.p;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SingleRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j<R> implements d, o, i {
    private static final String D = "Request";
    private static final String E = "Glide";
    private static final boolean F = Log.isLoggable("Request", 2);

    @b0("requestLock")
    private int A;

    @b0("requestLock")
    private boolean B;

    @q0
    private RuntimeException C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final String f76000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.c f76001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f76002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final g<R> f76003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f76004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f76005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.d f76006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private final Object f76007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class<R> f76008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.bumptech.glide.request.a<?> f76009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f76010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f76011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.bumptech.glide.h f76012m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p<R> f76013n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private final List<g<R>> f76014o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.bumptech.glide.request.transition.g<? super R> f76015p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f76016q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @b0("requestLock")
    private u<R> f76017r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @b0("requestLock")
    private k.d f76018s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @b0("requestLock")
    private long f76019t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.k f76020u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @b0("requestLock")
    private a f76021v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @q0
    @b0("requestLock")
    private Drawable f76022w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @q0
    @b0("requestLock")
    private Drawable f76023x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    @b0("requestLock")
    private Drawable f76024y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @b0("requestLock")
    private int f76025z;

    /* JADX INFO: compiled from: SingleRequest.java */
    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private j(Context context, com.bumptech.glide.d dVar, @o0 Object obj, @q0 Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i10, int i11, com.bumptech.glide.h hVar, p<R> pVar, @q0 g<R> gVar, @q0 List<g<R>> list, e eVar, com.bumptech.glide.load.engine.k kVar, com.bumptech.glide.request.transition.g<? super R> gVar2, Executor executor) {
        this.f76000a = F ? String.valueOf(hashCode()) : null;
        this.f76001b = com.bumptech.glide.util.pool.c.a();
        this.f76002c = obj;
        this.f76005f = context;
        this.f76006g = dVar;
        this.f76007h = obj2;
        this.f76008i = cls;
        this.f76009j = aVar;
        this.f76010k = i10;
        this.f76011l = i11;
        this.f76012m = hVar;
        this.f76013n = pVar;
        this.f76003d = gVar;
        this.f76014o = list;
        this.f76004e = eVar;
        this.f76020u = kVar;
        this.f76015p = gVar2;
        this.f76016q = executor;
        this.f76021v = a.PENDING;
        if (this.C == null && dVar.i()) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @b0("requestLock")
    private void A() {
        if (l()) {
            Drawable drawableP = this.f76007h == null ? p() : null;
            if (drawableP == null) {
                drawableP = o();
            }
            if (drawableP == null) {
                drawableP = q();
            }
            this.f76013n.onLoadFailed(drawableP);
        }
    }

    @b0("requestLock")
    private void j() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @b0("requestLock")
    private boolean k() {
        e eVar = this.f76004e;
        return eVar == null || eVar.j(this);
    }

    @b0("requestLock")
    private boolean l() {
        e eVar = this.f76004e;
        return eVar == null || eVar.d(this);
    }

    @b0("requestLock")
    private boolean m() {
        e eVar = this.f76004e;
        return eVar == null || eVar.e(this);
    }

    @b0("requestLock")
    private void n() {
        j();
        this.f76001b.c();
        this.f76013n.removeCallback(this);
        k.d dVar = this.f76018s;
        if (dVar != null) {
            dVar.a();
            this.f76018s = null;
        }
    }

    @b0("requestLock")
    private Drawable o() {
        if (this.f76022w == null) {
            Drawable drawableH = this.f76009j.H();
            this.f76022w = drawableH;
            if (drawableH == null && this.f76009j.G() > 0) {
                this.f76022w = s(this.f76009j.G());
            }
        }
        return this.f76022w;
    }

    @b0("requestLock")
    private Drawable p() {
        if (this.f76024y == null) {
            Drawable drawableJ = this.f76009j.J();
            this.f76024y = drawableJ;
            if (drawableJ == null && this.f76009j.K() > 0) {
                this.f76024y = s(this.f76009j.K());
            }
        }
        return this.f76024y;
    }

    @b0("requestLock")
    private Drawable q() {
        if (this.f76023x == null) {
            Drawable drawableP = this.f76009j.P();
            this.f76023x = drawableP;
            if (drawableP == null && this.f76009j.Q() > 0) {
                this.f76023x = s(this.f76009j.Q());
            }
        }
        return this.f76023x;
    }

    @b0("requestLock")
    private boolean r() {
        e eVar = this.f76004e;
        return eVar == null || !eVar.getRoot().a();
    }

    @b0("requestLock")
    private Drawable s(@v int i10) {
        return com.bumptech.glide.load.resource.drawable.a.a(this.f76006g, i10, this.f76009j.V() != null ? this.f76009j.V() : this.f76005f.getTheme());
    }

    private void t(String str) {
    }

    private static int u(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    @b0("requestLock")
    private void v() {
        e eVar = this.f76004e;
        if (eVar != null) {
            eVar.h(this);
        }
    }

    @b0("requestLock")
    private void w() {
        e eVar = this.f76004e;
        if (eVar != null) {
            eVar.c(this);
        }
    }

    public static <R> j<R> x(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i10, int i11, com.bumptech.glide.h hVar, p<R> pVar, g<R> gVar, @q0 List<g<R>> list, e eVar, com.bumptech.glide.load.engine.k kVar, com.bumptech.glide.request.transition.g<? super R> gVar2, Executor executor) {
        return new j<>(context, dVar, obj, obj2, cls, aVar, i10, i11, hVar, pVar, gVar, list, eVar, kVar, gVar2, executor);
    }

    private void y(GlideException glideException, int i10) {
        this.f76001b.c();
        synchronized (this.f76002c) {
            try {
                glideException.l(this.C);
                int iG = this.f76006g.g();
                if (iG <= i10) {
                    Objects.toString(this.f76007h);
                    if (iG <= 4) {
                        glideException.h("Glide");
                    }
                }
                this.f76018s = null;
                this.f76021v = a.FAILED;
                this.B = true;
                try {
                    List<g<R>> list = this.f76014o;
                    if (list != null) {
                        Iterator<g<R>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().a(glideException, this.f76007h, this.f76013n, r());
                        }
                    }
                    g<R> gVar = this.f76003d;
                    if (gVar != null) {
                        gVar.a(glideException, this.f76007h, this.f76013n, r());
                    }
                    A();
                    this.B = false;
                    v();
                } catch (Throwable th) {
                    this.B = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @b0("requestLock")
    private void z(u<R> uVar, R r10, com.bumptech.glide.load.a aVar) {
        boolean zR = r();
        this.f76021v = a.COMPLETE;
        this.f76017r = uVar;
        if (this.f76006g.g() <= 3) {
            r10.getClass();
            Objects.toString(aVar);
            Objects.toString(this.f76007h);
            com.bumptech.glide.util.g.a(this.f76019t);
        }
        this.B = true;
        try {
            List<g<R>> list = this.f76014o;
            if (list != null) {
                Iterator<g<R>> it = list.iterator();
                while (it.hasNext()) {
                    R r11 = r10;
                    com.bumptech.glide.load.a aVar2 = aVar;
                    it.next().b(r11, this.f76007h, this.f76013n, aVar2, zR);
                    r10 = r11;
                    aVar = aVar2;
                }
            }
            R r12 = r10;
            com.bumptech.glide.load.a aVar3 = aVar;
            g<R> gVar = this.f76003d;
            if (gVar != null) {
                gVar.b(r12, this.f76007h, this.f76013n, aVar3, zR);
            }
            this.f76013n.onResourceReady(r12, this.f76015p.a(aVar3, zR));
            this.B = false;
            w();
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean a() {
        boolean z10;
        synchronized (this.f76002c) {
            z10 = this.f76021v == a.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f76002c) {
            z10 = this.f76021v == a.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.i
    public void c(GlideException glideException) {
        y(glideException, 5);
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f76002c) {
            try {
                j();
                this.f76001b.c();
                a aVar = this.f76021v;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                n();
                u<R> uVar = this.f76017r;
                if (uVar != null) {
                    this.f76017r = null;
                } else {
                    uVar = null;
                }
                if (k()) {
                    this.f76013n.onLoadCleared(q());
                }
                this.f76021v = aVar2;
                if (uVar != null) {
                    this.f76020u.l(uVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.i
    public void d(u<?> uVar, com.bumptech.glide.load.a aVar) {
        this.f76001b.c();
        u<?> uVar2 = null;
        try {
            synchronized (this.f76002c) {
                try {
                    this.f76018s = null;
                    if (uVar == null) {
                        y(new GlideException("Expected to receive a Resource<R> with an object of " + this.f76008i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = uVar.get();
                    try {
                        if (obj == null || !this.f76008i.isAssignableFrom(obj.getClass())) {
                            this.f76017r = null;
                            StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                            sb2.append(this.f76008i);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(uVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            y(new GlideException(sb2.toString()), 5);
                        } else if (m()) {
                            z(uVar, obj, aVar);
                            return;
                        } else {
                            this.f76017r = null;
                            this.f76021v = a.COMPLETE;
                        }
                        this.f76020u.l(uVar);
                    } catch (Throwable th) {
                        uVar2 = uVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (uVar2 != null) {
                this.f76020u.l(uVar2);
            }
            throw th3;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.bumptech.glide.request.target.o
    public void e(int i10, int i11) throws Throwable {
        Object obj;
        j<R> jVar = this;
        jVar.f76001b.c();
        Object obj2 = jVar.f76002c;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = F;
                    if (z10) {
                        com.bumptech.glide.util.g.a(jVar.f76019t);
                    }
                    if (jVar.f76021v == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        jVar.f76021v = aVar;
                        float fU = jVar.f76009j.U();
                        jVar.f76025z = u(i10, fU);
                        jVar.A = u(i11, fU);
                        if (z10) {
                            com.bumptech.glide.util.g.a(jVar.f76019t);
                        }
                        try {
                            com.bumptech.glide.load.engine.k kVar = jVar.f76020u;
                            com.bumptech.glide.d dVar = jVar.f76006g;
                            try {
                                Object obj3 = jVar.f76007h;
                                com.bumptech.glide.load.f fVarT = jVar.f76009j.T();
                                try {
                                    int i12 = jVar.f76025z;
                                    int i13 = jVar.A;
                                    Class<?> clsS = jVar.f76009j.S();
                                    Class<R> cls = jVar.f76008i;
                                    try {
                                        com.bumptech.glide.h hVar = jVar.f76012m;
                                        com.bumptech.glide.load.engine.j jVarE = jVar.f76009j.E();
                                        Map<Class<?>, m<?>> mapW = jVar.f76009j.W();
                                        boolean zJ0 = jVar.f76009j.j0();
                                        boolean zE0 = jVar.f76009j.e0();
                                        com.bumptech.glide.load.i iVarM = jVar.f76009j.M();
                                        boolean zC0 = jVar.f76009j.c0();
                                        boolean zY = jVar.f76009j.Y();
                                        boolean zX = jVar.f76009j.X();
                                        boolean zL = jVar.f76009j.L();
                                        Executor executor = jVar.f76016q;
                                        Object obj4 = obj2;
                                        try {
                                            jVar.f76018s = kVar.g(dVar, obj3, fVarT, i12, i13, clsS, cls, hVar, jVarE, mapW, zJ0, zE0, iVarM, zC0, zY, zX, zL, jVar, executor);
                                            if (jVar.f76021v != aVar) {
                                                jVar.f76018s = null;
                                            }
                                            if (z10) {
                                                com.bumptech.glide.util.g.a(jVar.f76019t);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = jVar;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = obj2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean f() {
        boolean z10;
        synchronized (this.f76002c) {
            z10 = this.f76021v == a.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g(d dVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        com.bumptech.glide.request.a<?> aVar;
        com.bumptech.glide.h hVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        com.bumptech.glide.request.a<?> aVar2;
        com.bumptech.glide.h hVar2;
        int size2;
        if (!(dVar instanceof j)) {
            return false;
        }
        synchronized (this.f76002c) {
            try {
                i10 = this.f76010k;
                i11 = this.f76011l;
                obj = this.f76007h;
                cls = this.f76008i;
                aVar = this.f76009j;
                hVar = this.f76012m;
                List<g<R>> list = this.f76014o;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        j jVar = (j) dVar;
        synchronized (jVar.f76002c) {
            try {
                i12 = jVar.f76010k;
                i13 = jVar.f76011l;
                obj2 = jVar.f76007h;
                cls2 = jVar.f76008i;
                aVar2 = jVar.f76009j;
                hVar2 = jVar.f76012m;
                List<g<R>> list2 = jVar.f76014o;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i10 == i12 && i11 == i13 && com.bumptech.glide.util.m.c(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && hVar == hVar2 && size == size2;
    }

    @Override // com.bumptech.glide.request.i
    public Object h() {
        this.f76001b.c();
        return this.f76002c;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f76002c) {
            try {
                j();
                this.f76001b.c();
                this.f76019t = com.bumptech.glide.util.g.b();
                if (this.f76007h == null) {
                    if (com.bumptech.glide.util.m.v(this.f76010k, this.f76011l)) {
                        this.f76025z = this.f76010k;
                        this.A = this.f76011l;
                    }
                    y(new GlideException("Received null model"), p() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f76021v;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    d(this.f76017r, com.bumptech.glide.load.a.MEMORY_CACHE);
                    return;
                }
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f76021v = aVar3;
                if (com.bumptech.glide.util.m.v(this.f76010k, this.f76011l)) {
                    e(this.f76010k, this.f76011l);
                } else {
                    this.f76013n.getSize(this);
                }
                a aVar4 = this.f76021v;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && l()) {
                    this.f76013n.onLoadStarted(q());
                }
                if (F) {
                    com.bumptech.glide.util.g.a(this.f76019t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f76002c) {
            try {
                a aVar = this.f76021v;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f76002c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}