package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.b;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.cache.l;
import com.bumptech.glide.manager.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bumptech.glide.load.engine.k f74683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.bitmap_recycle.e f74684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bumptech.glide.load.engine.bitmap_recycle.b f74685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.load.engine.cache.j f74686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.bumptech.glide.load.engine.executor.a f74687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.bumptech.glide.load.engine.executor.a f74688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a.InterfaceC0787a f74689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.load.engine.cache.l f74690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bumptech.glide.manager.d f74691j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private l.b f74694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.bumptech.glide.load.engine.executor.a f74695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f74696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private List<com.bumptech.glide.request.g<Object>> f74697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f74698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f74699r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, l<?, ?>> f74682a = new androidx.collection.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f74692k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b.a f74693l = new a();

    /* JADX INFO: compiled from: GlideBuilder.java */
    class a implements b.a {
        a() {
        }

        @Override // com.bumptech.glide.b.a
        @o0
        public com.bumptech.glide.request.h build() {
            return new com.bumptech.glide.request.h();
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    class b implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bumptech.glide.request.h f74701a;

        b(com.bumptech.glide.request.h hVar) {
            this.f74701a = hVar;
        }

        @Override // com.bumptech.glide.b.a
        @o0
        public com.bumptech.glide.request.h build() {
            com.bumptech.glide.request.h hVar = this.f74701a;
            return hVar != null ? hVar : new com.bumptech.glide.request.h();
        }
    }

    @o0
    public c a(@o0 com.bumptech.glide.request.g<Object> gVar) {
        if (this.f74697p == null) {
            this.f74697p = new ArrayList();
        }
        this.f74697p.add(gVar);
        return this;
    }

    @o0
    com.bumptech.glide.b b(@o0 Context context) {
        if (this.f74687f == null) {
            this.f74687f = com.bumptech.glide.load.engine.executor.a.k();
        }
        if (this.f74688g == null) {
            this.f74688g = com.bumptech.glide.load.engine.executor.a.f();
        }
        if (this.f74695n == null) {
            this.f74695n = com.bumptech.glide.load.engine.executor.a.c();
        }
        if (this.f74690i == null) {
            this.f74690i = new l.a(context).a();
        }
        if (this.f74691j == null) {
            this.f74691j = new com.bumptech.glide.manager.f();
        }
        if (this.f74684c == null) {
            int iB = this.f74690i.b();
            if (iB > 0) {
                this.f74684c = new com.bumptech.glide.load.engine.bitmap_recycle.k(iB);
            } else {
                this.f74684c = new com.bumptech.glide.load.engine.bitmap_recycle.f();
            }
        }
        if (this.f74685d == null) {
            this.f74685d = new com.bumptech.glide.load.engine.bitmap_recycle.j(this.f74690i.a());
        }
        if (this.f74686e == null) {
            this.f74686e = new com.bumptech.glide.load.engine.cache.i(this.f74690i.d());
        }
        if (this.f74689h == null) {
            this.f74689h = new com.bumptech.glide.load.engine.cache.h(context);
        }
        if (this.f74683b == null) {
            this.f74683b = new com.bumptech.glide.load.engine.k(this.f74686e, this.f74689h, this.f74688g, this.f74687f, com.bumptech.glide.load.engine.executor.a.r(), this.f74695n, this.f74696o);
        }
        List<com.bumptech.glide.request.g<Object>> list = this.f74697p;
        if (list == null) {
            this.f74697p = Collections.EMPTY_LIST;
        } else {
            this.f74697p = Collections.unmodifiableList(list);
        }
        return new com.bumptech.glide.b(context, this.f74683b, this.f74686e, this.f74684c, this.f74685d, new com.bumptech.glide.manager.l(this.f74694m), this.f74691j, this.f74692k, this.f74693l, this.f74682a, this.f74697p, this.f74698q, this.f74699r);
    }

    @o0
    public c c(@q0 com.bumptech.glide.load.engine.executor.a aVar) {
        this.f74695n = aVar;
        return this;
    }

    @o0
    public c d(@q0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f74685d = bVar;
        return this;
    }

    @o0
    public c e(@q0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        this.f74684c = eVar;
        return this;
    }

    @o0
    public c f(@q0 com.bumptech.glide.manager.d dVar) {
        this.f74691j = dVar;
        return this;
    }

    @o0
    public c g(@o0 b.a aVar) {
        com.bumptech.glide.util.k.e(aVar, "Argument must not be null");
        this.f74693l = aVar;
        return this;
    }

    @o0
    public c h(@q0 com.bumptech.glide.request.h hVar) {
        this.f74693l = new b(hVar);
        return this;
    }

    @o0
    public <T> c i(@o0 Class<T> cls, @q0 l<?, T> lVar) {
        this.f74682a.put(cls, lVar);
        return this;
    }

    @o0
    public c j(@q0 a.InterfaceC0787a interfaceC0787a) {
        this.f74689h = interfaceC0787a;
        return this;
    }

    @o0
    public c k(@q0 com.bumptech.glide.load.engine.executor.a aVar) {
        this.f74688g = aVar;
        return this;
    }

    c l(com.bumptech.glide.load.engine.k kVar) {
        this.f74683b = kVar;
        return this;
    }

    public c m(boolean z10) {
        if (!androidx.core.os.b.i()) {
            return this;
        }
        this.f74699r = z10;
        return this;
    }

    @o0
    public c n(boolean z10) {
        this.f74696o = z10;
        return this;
    }

    @o0
    public c o(int i10) {
        if (i10 < 2 || i10 > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f74692k = i10;
        return this;
    }

    public c p(boolean z10) {
        this.f74698q = z10;
        return this;
    }

    @o0
    public c q(@q0 com.bumptech.glide.load.engine.cache.j jVar) {
        this.f74686e = jVar;
        return this;
    }

    @o0
    public c r(@o0 l.a aVar) {
        this.f74690i = aVar.a();
        return this;
    }

    @o0
    public c s(@q0 com.bumptech.glide.load.engine.cache.l lVar) {
        this.f74690i = lVar;
        return this;
    }

    void t(@q0 l.b bVar) {
        this.f74694m = bVar;
    }

    @Deprecated
    public c u(@q0 com.bumptech.glide.load.engine.executor.a aVar) {
        this.f74687f = aVar;
        return this;
    }

    @o0
    public c v(@q0 com.bumptech.glide.load.engine.executor.a aVar) {
        this.f74687f = aVar;
        return this;
    }
}