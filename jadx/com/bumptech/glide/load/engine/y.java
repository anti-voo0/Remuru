package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.model.n;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
class y implements f, f.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f75480h = "SourceGenerator";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<?> f75481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f75482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f75484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f75485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile n.a<?> f75486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f75487g;

    /* JADX INFO: compiled from: SourceGenerator.java */
    class a implements d.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n.a f75488a;

        a(n.a aVar) {
            this.f75488a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void e(@q0 Object obj) {
            if (y.this.g(this.f75488a)) {
                y.this.h(this.f75488a, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(@o0 Exception exc) {
            if (y.this.g(this.f75488a)) {
                y.this.i(this.f75488a, exc);
            }
        }
    }

    y(g<?> gVar, f.a aVar) {
        this.f75481a = gVar;
        this.f75482b = aVar;
    }

    private void e(Object obj) {
        long jB = com.bumptech.glide.util.g.b();
        try {
            com.bumptech.glide.load.d dVarP = this.f75481a.p(obj);
            e eVar = new e(dVarP, obj, this.f75481a.k());
            this.f75487g = new d(this.f75486f.f75559a, this.f75481a.o());
            this.f75481a.d().a(this.f75487g, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Objects.toString(this.f75487g);
                Objects.toString(obj);
                Objects.toString(dVarP);
                com.bumptech.glide.util.g.a(jB);
            }
            this.f75486f.f75561c.b();
            this.f75484d = new c(Collections.singletonList(this.f75486f.f75559a), this.f75481a, this);
        } catch (Throwable th) {
            this.f75486f.f75561c.b();
            throw th;
        }
    }

    private boolean f() {
        return this.f75483c < this.f75481a.g().size();
    }

    private void j(n.a<?> aVar) {
        this.f75486f.f75561c.d(this.f75481a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        Object obj = this.f75485e;
        if (obj != null) {
            this.f75485e = null;
            e(obj);
        }
        c cVar = this.f75484d;
        if (cVar != null && cVar.a()) {
            return true;
        }
        this.f75484d = null;
        this.f75486f = null;
        boolean z10 = false;
        while (!z10 && f()) {
            List listG = this.f75481a.g();
            int i10 = this.f75483c;
            this.f75483c = i10 + 1;
            this.f75486f = (n.a) listG.get(i10);
            if (this.f75486f != null && (this.f75481a.e().c(this.f75486f.f75561c.c()) || this.f75481a.t(this.f75486f.f75561c.a()))) {
                j(this.f75486f);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b(com.bumptech.glide.load.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, com.bumptech.glide.load.a aVar) {
        this.f75482b.b(fVar, exc, dVar, this.f75486f.f75561c.c());
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        n.a<?> aVar = this.f75486f;
        if (aVar != null) {
            aVar.f75561c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d(com.bumptech.glide.load.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.f fVar2) {
        this.f75482b.d(fVar, obj, dVar, this.f75486f.f75561c.c(), fVar);
    }

    boolean g(n.a<?> aVar) {
        n.a<?> aVar2 = this.f75486f;
        return aVar2 != null && aVar2 == aVar;
    }

    void h(n.a<?> aVar, Object obj) {
        j jVarE = this.f75481a.e();
        if (obj != null && jVarE.c(aVar.f75561c.c())) {
            this.f75485e = obj;
            this.f75482b.c();
        } else {
            f.a aVar2 = this.f75482b;
            com.bumptech.glide.load.f fVar = aVar.f75559a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.f75561c;
            aVar2.d(fVar, obj, dVar, dVar.c(), this.f75487g);
        }
    }

    void i(n.a<?> aVar, @o0 Exception exc) {
        f.a aVar2 = this.f75482b;
        d dVar = this.f75487g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.f75561c;
        aVar2.b(dVar, exc, dVar2, dVar2.c());
    }
}