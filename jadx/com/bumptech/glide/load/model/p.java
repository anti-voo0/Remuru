package com.bumptech.glide.load.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.s;
import androidx.datastore.preferences.protobuf.o1;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ModelLoaderRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f75562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f75563b;

    /* JADX INFO: compiled from: ModelLoaderRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0798a<?>> f75564a = new HashMap();

        /* JADX INFO: renamed from: com.bumptech.glide.load.model.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModelLoaderRegistry.java */
        private static class C0798a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<n<Model, ?>> f75565a;

            public C0798a(List<n<Model, ?>> list) {
                this.f75565a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f75564a.clear();
        }

        @q0
        public <Model> List<n<Model, ?>> b(Class<Model> cls) {
            C0798a<?> c0798a = this.f75564a.get(cls);
            if (c0798a == null) {
                return null;
            }
            return (List<n<Model, ?>>) c0798a.f75565a;
        }

        public <Model> void c(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f75564a.put(cls, new C0798a<>(list)) != null) {
                throw new IllegalStateException(o1.a("Already cached loaders for model: ", cls));
            }
        }
    }

    public p(@o0 s.a<List<Throwable>> aVar) {
        this(new r(aVar));
    }

    @o0
    private static <A> Class<A> c(@o0 A a10) {
        return (Class<A>) a10.getClass();
    }

    @o0
    private synchronized <A> List<n<A, ?>> f(@o0 Class<A> cls) {
        List<n<A, ?>> listB;
        listB = this.f75563b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f75562a.e(cls));
            this.f75563b.c(cls, listB);
        }
        return listB;
    }

    private <Model, Data> void j(@o0 List<o<? extends Model, ? extends Data>> list) {
        Iterator<o<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public synchronized <Model, Data> void a(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
        this.f75562a.b(cls, cls2, oVar);
        this.f75563b.a();
    }

    public synchronized <Model, Data> n<Model, Data> b(@o0 Class<Model> cls, @o0 Class<Data> cls2) {
        return this.f75562a.d(cls, cls2);
    }

    @o0
    public synchronized List<Class<?>> d(@o0 Class<?> cls) {
        return this.f75562a.g(cls);
    }

    @o0
    public <A> List<n<A, ?>> e(@o0 A a10) {
        List<n<A, ?>> listF = f(a10.getClass());
        if (listF.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a10);
        }
        int size = listF.size();
        List<n<A, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            n<A, ?> nVar = listF.get(i10);
            if (nVar.b(a10)) {
                if (z10) {
                    arrayList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                arrayList.add(nVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a10, listF);
        }
        return arrayList;
    }

    public synchronized <Model, Data> void g(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
        this.f75562a.i(cls, cls2, oVar);
        this.f75563b.a();
    }

    public synchronized <Model, Data> void h(@o0 Class<Model> cls, @o0 Class<Data> cls2) {
        j(this.f75562a.j(cls, cls2));
        this.f75563b.a();
    }

    public synchronized <Model, Data> void i(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
        j(this.f75562a.k(cls, cls2, oVar));
        this.f75563b.a();
    }

    private p(@o0 r rVar) {
        this.f75563b = new a();
        this.f75562a = rVar;
    }
}