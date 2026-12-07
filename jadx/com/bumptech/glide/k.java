package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.b0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.v0;
import com.bumptech.glide.manager.c;
import com.bumptech.glide.manager.m;
import com.bumptech.glide.manager.n;
import com.bumptech.glide.manager.p;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: RequestManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements ComponentCallbacks2, com.bumptech.glide.manager.i, g<j<Drawable>> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.bumptech.glide.request.h f74992m = com.bumptech.glide.request.h.a1(Bitmap.class).m0();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.bumptech.glide.request.h f74993n = com.bumptech.glide.request.h.a1(com.bumptech.glide.load.resource.gif.c.class).m0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.bumptech.glide.request.h f74994o = com.bumptech.glide.request.h.b1(com.bumptech.glide.load.engine.j.f75336c).A0(h.LOW).J0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.bumptech.glide.b f74995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f74996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.bumptech.glide.manager.h f74997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0("this")
    private final n f74998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @b0("this")
    private final m f74999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @b0("this")
    private final p f75000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f75001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Handler f75002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.bumptech.glide.manager.c f75003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArrayList<com.bumptech.glide.request.g<Object>> f75004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @b0("this")
    private com.bumptech.glide.request.h f75005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f75006l;

    /* JADX INFO: compiled from: RequestManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            kVar.f74997c.b(kVar);
        }
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private static class b extends com.bumptech.glide.request.target.f<View, Object> {
        b(@o0 View view) {
            super(view);
        }

        @Override // com.bumptech.glide.request.target.f
        protected void f(@q0 Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onLoadFailed(@q0 Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onResourceReady(@o0 Object obj, @q0 com.bumptech.glide.request.transition.f<? super Object> fVar) {
        }
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private class c implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @b0("RequestManager.this")
        private final n f75008a;

        c(@o0 n nVar) {
            this.f75008a = nVar;
        }

        @Override // com.bumptech.glide.manager.c.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (k.this) {
                    this.f75008a.g();
                }
            }
        }
    }

    public k(@o0 com.bumptech.glide.b bVar, @o0 com.bumptech.glide.manager.h hVar, @o0 m mVar, @o0 Context context) {
        this(bVar, hVar, mVar, new n(), bVar.h(), context);
    }

    private void R(@o0 com.bumptech.glide.request.target.p<?> pVar) {
        boolean zQ = Q(pVar);
        com.bumptech.glide.request.d request = pVar.getRequest();
        if (zQ || this.f74995a.v(pVar) || request == null) {
            return;
        }
        pVar.setRequest(null);
        request.clear();
    }

    private synchronized void S(@o0 com.bumptech.glide.request.h hVar) {
        this.f75005k = this.f75005k.i(hVar);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public j<Drawable> b(@q0 File file) {
        return m().b(file);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public j<Drawable> h(@q0 @v0 @v Integer num) {
        return m().h(num);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public j<Drawable> d(@q0 Object obj) {
        return m().d(obj);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public j<Drawable> load(@q0 String str) {
        return m().load(str);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @Deprecated
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public j<Drawable> a(@q0 URL url) {
        return m().a(url);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public j<Drawable> f(@q0 byte[] bArr) {
        return m().f(bArr);
    }

    public synchronized void G() {
        this.f74998d.e();
    }

    public synchronized void H() {
        G();
        Iterator<k> it = this.f74999e.a().iterator();
        while (it.hasNext()) {
            it.next().G();
        }
    }

    public synchronized void I() {
        this.f74998d.f();
    }

    public synchronized void J() {
        I();
        Iterator<k> it = this.f74999e.a().iterator();
        while (it.hasNext()) {
            it.next().I();
        }
    }

    public synchronized void K() {
        this.f74998d.h();
    }

    public synchronized void L() {
        com.bumptech.glide.util.m.b();
        K();
        Iterator<k> it = this.f74999e.a().iterator();
        while (it.hasNext()) {
            it.next().K();
        }
    }

    @o0
    public synchronized k M(@o0 com.bumptech.glide.request.h hVar) {
        O(hVar);
        return this;
    }

    public void N(boolean z10) {
        this.f75006l = z10;
    }

    protected synchronized void O(@o0 com.bumptech.glide.request.h hVar) {
        this.f75005k = hVar.clone().j();
    }

    synchronized void P(@o0 com.bumptech.glide.request.target.p<?> pVar, @o0 com.bumptech.glide.request.d dVar) {
        this.f75000f.c(pVar);
        this.f74998d.i(dVar);
    }

    synchronized boolean Q(@o0 com.bumptech.glide.request.target.p<?> pVar) {
        com.bumptech.glide.request.d request = pVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f74998d.b(request)) {
            return false;
        }
        this.f75000f.d(pVar);
        pVar.setRequest(null);
        return true;
    }

    public k i(com.bumptech.glide.request.g<Object> gVar) {
        this.f75004j.add(gVar);
        return this;
    }

    @o0
    public synchronized k j(@o0 com.bumptech.glide.request.h hVar) {
        S(hVar);
        return this;
    }

    @androidx.annotation.j
    @o0
    public <ResourceType> j<ResourceType> k(@o0 Class<ResourceType> cls) {
        return new j<>(this.f74995a, this, cls, this.f74996b);
    }

    @androidx.annotation.j
    @o0
    public j<Bitmap> l() {
        return k(Bitmap.class).i(f74992m);
    }

    @androidx.annotation.j
    @o0
    public j<Drawable> m() {
        return k(Drawable.class);
    }

    @androidx.annotation.j
    @o0
    public j<File> n() {
        return k(File.class).i(com.bumptech.glide.request.h.v1(true));
    }

    @androidx.annotation.j
    @o0
    public j<com.bumptech.glide.load.resource.gif.c> o() {
        return k(com.bumptech.glide.load.resource.gif.c.class).i(f74993n);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.i
    public synchronized void onDestroy() {
        try {
            this.f75000f.onDestroy();
            ArrayList arrayList = (ArrayList) this.f75000f.b();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                q((com.bumptech.glide.request.target.p) obj);
            }
            this.f75000f.a();
            this.f74998d.c();
            this.f74997c.a(this);
            this.f74997c.a(this.f75003i);
            this.f75002h.removeCallbacks(this.f75001g);
            this.f74995a.A(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.i
    public synchronized void onStart() {
        K();
        this.f75000f.onStart();
    }

    @Override // com.bumptech.glide.manager.i
    public synchronized void onStop() {
        I();
        this.f75000f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f75006l) {
            H();
        }
    }

    public void p(@o0 View view) {
        q(new b(view));
    }

    public void q(@q0 com.bumptech.glide.request.target.p<?> pVar) {
        if (pVar == null) {
            return;
        }
        R(pVar);
    }

    @androidx.annotation.j
    @o0
    public j<File> r(@q0 Object obj) {
        return s().d(obj);
    }

    @androidx.annotation.j
    @o0
    public j<File> s() {
        return k(File.class).i(f74994o);
    }

    List<com.bumptech.glide.request.g<Object>> t() {
        return this.f75004j;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f74998d + ", treeNode=" + this.f74999e + "}";
    }

    synchronized com.bumptech.glide.request.h u() {
        return this.f75005k;
    }

    @o0
    <T> l<?, T> v(Class<T> cls) {
        return this.f74995a.j().e(cls);
    }

    public synchronized boolean w() {
        return this.f74998d.d();
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public j<Drawable> g(@q0 Bitmap bitmap) {
        return m().g(bitmap);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public j<Drawable> c(@q0 Drawable drawable) {
        return m().c(drawable);
    }

    @Override // com.bumptech.glide.g
    @androidx.annotation.j
    @o0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public j<Drawable> e(@q0 Uri uri) {
        return m().e(uri);
    }

    k(com.bumptech.glide.b bVar, com.bumptech.glide.manager.h hVar, m mVar, n nVar, com.bumptech.glide.manager.d dVar, Context context) {
        this.f75000f = new p();
        a aVar = new a();
        this.f75001g = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f75002h = handler;
        this.f74995a = bVar;
        this.f74997c = hVar;
        this.f74999e = mVar;
        this.f74998d = nVar;
        this.f74996b = context;
        com.bumptech.glide.manager.c cVarA = dVar.a(context.getApplicationContext(), new c(nVar));
        this.f75003i = cVarA;
        if (com.bumptech.glide.util.m.s()) {
            handler.post(aVar);
        } else {
            hVar.b(this);
        }
        hVar.b(cVarA);
        this.f75004j = new CopyOnWriteArrayList<>(bVar.j().c());
        O(bVar.j().d());
        bVar.u(this);
    }
}