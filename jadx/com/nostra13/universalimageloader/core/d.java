package com.nostra13.universalimageloader.core;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.nostra13.universalimageloader.core.c;

/* JADX INFO: compiled from: ImageLoader.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f93188d = "d";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f93189e = "Initialize ImageLoader with configuration";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f93190f = "Destroy ImageLoader";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f93191g = "Load image from memory cache [%s]";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f93192h = "Try to initialize ImageLoader which had already been initialized before. To re-init ImageLoader with new configuration call ImageLoader.destroy() at first.";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f93193i = "Wrong arguments were passed to displayImage() method (ImageView reference must not be null)";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f93194j = "ImageLoader must be init with configuration before using";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f93195k = "ImageLoader configuration can not be initialized with null";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile d f93196l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f93197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f93198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e8.a f93199c = new e8.d();

    /* JADX INFO: compiled from: ImageLoader.java */
    private static class b extends e8.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bitmap f93200a;

        private b() {
        }

        @Override // e8.d, e8.a
        public void c(String str, View view, Bitmap bitmap) {
            this.f93200a = bitmap;
        }

        public Bitmap e() {
            return this.f93200a;
        }

        b(a aVar) {
        }
    }

    protected d() {
    }

    private void c() {
        if (this.f93197a == null) {
            throw new IllegalStateException("ImageLoader must be init with configuration before using");
        }
    }

    private static Handler g(c cVar) {
        Handler handlerY = cVar.y();
        if (cVar.J()) {
            return null;
        }
        return (handlerY == null && Looper.myLooper() == Looper.getMainLooper()) ? new Handler() : handlerY;
    }

    public static d x() {
        if (f93196l == null) {
            synchronized (d.class) {
                try {
                    if (f93196l == null) {
                        f93196l = new d();
                    }
                } finally {
                }
            }
        }
        return f93196l;
    }

    public com.nostra13.universalimageloader.cache.memory.c A() {
        c();
        return this.f93197a.f93268n;
    }

    public void B(boolean z10) {
        this.f93198b.l(z10);
    }

    public synchronized void C(e eVar) {
        try {
            if (eVar == null) {
                throw new IllegalArgumentException("ImageLoader configuration can not be initialized with null");
            }
            if (this.f93197a == null) {
                com.nostra13.universalimageloader.utils.d.a("Initialize ImageLoader with configuration", new Object[0]);
                this.f93198b = new f(eVar);
                this.f93197a = eVar;
            } else {
                com.nostra13.universalimageloader.utils.d.i("Try to initialize ImageLoader which had already been initialized before. To re-init ImageLoader with new configuration call ImageLoader.destroy() at first.", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean D() {
        return this.f93197a != null;
    }

    public void E(String str, c cVar, e8.a aVar) {
        G(str, null, cVar, aVar, null);
    }

    public void F(String str, com.nostra13.universalimageloader.core.assist.e eVar, c cVar, e8.a aVar) {
        G(str, eVar, cVar, aVar, null);
    }

    public void G(String str, com.nostra13.universalimageloader.core.assist.e eVar, c cVar, e8.a aVar, e8.b bVar) {
        c();
        if (eVar == null) {
            eVar = this.f93197a.b();
        }
        if (cVar == null) {
            cVar = this.f93197a.f93272r;
        }
        t(str, new com.nostra13.universalimageloader.core.imageaware.c(str, eVar, com.nostra13.universalimageloader.core.assist.h.CROP), cVar, aVar, bVar);
    }

    public void H(String str, com.nostra13.universalimageloader.core.assist.e eVar, e8.a aVar) {
        G(str, eVar, null, aVar, null);
    }

    public void I(String str, e8.a aVar) {
        G(str, null, null, aVar, null);
    }

    public Bitmap J(String str) {
        return M(str, null, null);
    }

    public Bitmap K(String str, c cVar) {
        return M(str, null, cVar);
    }

    public Bitmap L(String str, com.nostra13.universalimageloader.core.assist.e eVar) {
        return M(str, eVar, null);
    }

    public Bitmap M(String str, com.nostra13.universalimageloader.core.assist.e eVar, c cVar) {
        if (cVar == null) {
            cVar = this.f93197a.f93272r;
        }
        c.b bVar = new c.b();
        bVar.A(cVar);
        bVar.T(true);
        c cVarU = bVar.u();
        b bVar2 = new b();
        F(str, eVar, cVarU, bVar2);
        return bVar2.e();
    }

    public void N() {
        this.f93198b.p();
    }

    public void O() {
        this.f93198b.r();
    }

    public void P(e8.a aVar) {
        if (aVar == null) {
            aVar = new e8.d();
        }
        this.f93199c = aVar;
    }

    public void Q() {
        this.f93198b.s();
    }

    public void a(ImageView imageView) {
        this.f93198b.d(new com.nostra13.universalimageloader.core.imageaware.b((View) imageView, true));
    }

    public void b(com.nostra13.universalimageloader.core.imageaware.a aVar) {
        this.f93198b.d(aVar);
    }

    @Deprecated
    public void d() {
        e();
    }

    public void e() {
        c();
        this.f93197a.f93269o.clear();
    }

    public void f() {
        c();
        this.f93197a.f93268n.clear();
    }

    public void h(boolean z10) {
        this.f93198b.f(z10);
    }

    public void i() {
        if (this.f93197a != null) {
            com.nostra13.universalimageloader.utils.d.a("Destroy ImageLoader", new Object[0]);
        }
        Q();
        this.f93197a.f93269o.close();
        this.f93198b = null;
        this.f93197a = null;
    }

    public void j(String str, ImageView imageView) {
        t(str, new com.nostra13.universalimageloader.core.imageaware.b((View) imageView, true), null, null, null);
    }

    public void k(String str, ImageView imageView, c cVar) {
        t(str, new com.nostra13.universalimageloader.core.imageaware.b((View) imageView, true), cVar, null, null);
    }

    public void l(String str, ImageView imageView, c cVar, e8.a aVar) {
        m(str, imageView, cVar, aVar, null);
    }

    public void m(String str, ImageView imageView, c cVar, e8.a aVar, e8.b bVar) {
        t(str, new com.nostra13.universalimageloader.core.imageaware.b((View) imageView, true), cVar, aVar, bVar);
    }

    public void n(String str, ImageView imageView, com.nostra13.universalimageloader.core.assist.e eVar) {
        r(str, new com.nostra13.universalimageloader.core.imageaware.b((View) imageView, true), null, eVar, null, null);
    }

    public void o(String str, ImageView imageView, e8.a aVar) {
        t(str, new com.nostra13.universalimageloader.core.imageaware.b((View) imageView, true), null, aVar, null);
    }

    public void p(String str, com.nostra13.universalimageloader.core.imageaware.a aVar) {
        t(str, aVar, null, null, null);
    }

    public void q(String str, com.nostra13.universalimageloader.core.imageaware.a aVar, c cVar) {
        t(str, aVar, cVar, null, null);
    }

    public void r(String str, com.nostra13.universalimageloader.core.imageaware.a aVar, c cVar, com.nostra13.universalimageloader.core.assist.e eVar, e8.a aVar2, e8.b bVar) {
        c();
        if (aVar == null) {
            throw new IllegalArgumentException("Wrong arguments were passed to displayImage() method (ImageView reference must not be null)");
        }
        if (aVar2 == null) {
            aVar2 = this.f93199c;
        }
        e8.a aVar3 = aVar2;
        if (cVar == null) {
            cVar = this.f93197a.f93272r;
        }
        c cVar2 = cVar;
        if (TextUtils.isEmpty(str)) {
            this.f93198b.d(aVar);
            aVar.c();
            aVar3.getClass();
            if (cVar2.N()) {
                aVar.d(cVar2.z(this.f93197a.f93255a));
            } else {
                aVar.d(null);
            }
            aVar3.c(str, aVar.c(), null);
            return;
        }
        if (eVar == null) {
            eVar = com.nostra13.universalimageloader.utils.b.e(aVar, this.f93197a.b());
        }
        com.nostra13.universalimageloader.core.assist.e eVar2 = eVar;
        String strD = com.nostra13.universalimageloader.utils.e.d(str, eVar2);
        this.f93198b.q(aVar, strD);
        aVar.c();
        aVar3.getClass();
        Bitmap bitmap = this.f93197a.f93268n.get(strD);
        if (bitmap == null || bitmap.isRecycled()) {
            if (cVar2.P()) {
                aVar.d(cVar2.B(this.f93197a.f93255a));
            } else if (cVar2.I()) {
                aVar.d(null);
            }
            h hVar = new h(this.f93198b, new g(str, aVar, eVar2, strD, cVar2, aVar3, bVar, this.f93198b.i(str)), g(cVar2));
            if (cVar2.J()) {
                hVar.run();
                return;
            } else {
                this.f93198b.t(hVar);
                return;
            }
        }
        com.nostra13.universalimageloader.utils.d.a("Load image from memory cache [%s]", strD);
        if (!cVar2.L()) {
            cVar2.w().a(bitmap, aVar, com.nostra13.universalimageloader.core.assist.f.MEMORY_CACHE);
            aVar3.c(str, aVar.c(), bitmap);
            return;
        }
        i iVar = new i(this.f93198b, bitmap, new g(str, aVar, eVar2, strD, cVar2, aVar3, bVar, this.f93198b.i(str)), g(cVar2));
        if (cVar2.J()) {
            iVar.run();
        } else {
            this.f93198b.u(iVar);
        }
    }

    public void s(String str, com.nostra13.universalimageloader.core.imageaware.a aVar, c cVar, e8.a aVar2) {
        t(str, aVar, cVar, aVar2, null);
    }

    public void t(String str, com.nostra13.universalimageloader.core.imageaware.a aVar, c cVar, e8.a aVar2, e8.b bVar) {
        r(str, aVar, cVar, null, aVar2, bVar);
    }

    public void u(String str, com.nostra13.universalimageloader.core.imageaware.a aVar, e8.a aVar2) {
        t(str, aVar, null, aVar2, null);
    }

    @Deprecated
    public c8.a v() {
        return w();
    }

    public c8.a w() {
        c();
        return this.f93197a.f93269o;
    }

    public String y(ImageView imageView) {
        return this.f93198b.h(new com.nostra13.universalimageloader.core.imageaware.b((View) imageView, true));
    }

    public String z(com.nostra13.universalimageloader.core.imageaware.a aVar) {
        return this.f93198b.h(aVar);
    }
}