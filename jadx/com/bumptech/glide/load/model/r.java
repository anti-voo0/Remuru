package com.bumptech.glide.load.model;

import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.s;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.model.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiModelLoaderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f75575e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n<Object, Object> f75576f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<?, ?>> f75577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f75578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<b<?, ?>> f75579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a<List<Throwable>> f75580d;

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class a implements n<Object, Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.model.n
        @q0
        public n.a<Object> a(@o0 Object obj, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.model.n
        public boolean b(@o0 Object obj) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Model> f75581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<Data> f75582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o<? extends Model, ? extends Data> f75583c;

        public b(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
            this.f75581a = cls;
            this.f75582b = cls2;
            this.f75583c = oVar;
        }

        public boolean a(@o0 Class<?> cls) {
            return this.f75581a.isAssignableFrom(cls);
        }

        public boolean b(@o0 Class<?> cls, @o0 Class<?> cls2) {
            return a(cls) && this.f75582b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: MultiModelLoaderFactory.java */
    static class c {
        c() {
        }

        @o0
        public <Model, Data> q<Model, Data> a(@o0 List<n<Model, Data>> list, @o0 s.a<List<Throwable>> aVar) {
            return new q<>(list, aVar);
        }
    }

    public r(@o0 s.a<List<Throwable>> aVar) {
        this(aVar, f75575e);
    }

    private <Model, Data> void a(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar, boolean z10) {
        b<?, ?> bVar = new b<>(cls, cls2, oVar);
        List<b<?, ?>> list = this.f75577a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    @o0
    private <Model, Data> n<Model, Data> c(@o0 b<?, ?> bVar) {
        n<Model, Data> nVar = (n<Model, Data>) bVar.f75583c.c(this);
        com.bumptech.glide.util.k.e(nVar, "Argument must not be null");
        return nVar;
    }

    @o0
    private static <Model, Data> n<Model, Data> f() {
        return (n<Model, Data>) f75576f;
    }

    @o0
    private <Model, Data> o<Model, Data> h(@o0 b<?, ?> bVar) {
        return (o<Model, Data>) bVar.f75583c;
    }

    synchronized <Model, Data> void b(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, true);
    }

    @o0
    public synchronized <Model, Data> n<Model, Data> d(@o0 Class<Model> cls, @o0 Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b<?, ?> bVar : this.f75577a) {
                if (this.f75579c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f75579c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f75579c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f75578b.a(arrayList, this.f75580d);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z10) {
                throw new Registry.NoModelLoaderAvailableException(cls, cls2);
            }
            return (n<Model, Data>) f75576f;
        } catch (Throwable th) {
            this.f75579c.clear();
            throw th;
        }
    }

    @o0
    synchronized <Model> List<n<Model, ?>> e(@o0 Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f75577a) {
                if (!this.f75579c.contains(bVar) && bVar.a(cls)) {
                    this.f75579c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f75579c.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    @o0
    synchronized List<Class<?>> g(@o0 Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f75577a) {
            if (!arrayList.contains(bVar.f75582b) && bVar.a(cls)) {
                arrayList.add(bVar.f75582b);
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> void i(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, false);
    }

    @o0
    synchronized <Model, Data> List<o<? extends Model, ? extends Data>> j(@o0 Class<Model> cls, @o0 Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f75577a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.b(cls, cls2)) {
                it.remove();
                arrayList.add(next.f75583c);
            }
        }
        return arrayList;
    }

    @o0
    synchronized <Model, Data> List<o<? extends Model, ? extends Data>> k(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
        List<o<? extends Model, ? extends Data>> listJ;
        listJ = j(cls, cls2);
        b(cls, cls2, oVar);
        return listJ;
    }

    @m1
    r(@o0 s.a<List<Throwable>> aVar, @o0 c cVar) {
        this.f75577a = new ArrayList();
        this.f75579c = new HashSet();
        this.f75580d = aVar;
        this.f75578b = cVar;
    }
}