package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.annotation.o0;
import androidx.core.util.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FactoryPools.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f76154b = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f76153a = "FactoryPools";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g<Object> f76155c = new C0804a();

    /* JADX INFO: renamed from: com.bumptech.glide.util.pool.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FactoryPools.java */
    class C0804a implements g<Object> {
        C0804a() {
        }

        @Override // com.bumptech.glide.util.pool.a.g
        public void a(@o0 Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // com.bumptech.glide.util.pool.a.d
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FactoryPools.java */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // com.bumptech.glide.util.pool.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@o0 List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface d<T> {
        T create();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    private static final class e<T> implements s.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<T> f76156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g<T> f76157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s.a<T> f76158c;

        e(@o0 s.a<T> aVar, @o0 d<T> dVar, @o0 g<T> gVar) {
            this.f76158c = aVar;
            this.f76156a = dVar;
            this.f76157b = gVar;
        }

        @Override // androidx.core.util.s.a
        public T a() {
            T tCreate = (T) this.f76158c.a();
            if (tCreate == null) {
                tCreate = this.f76156a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    tCreate.getClass().toString();
                }
            }
            if (tCreate instanceof f) {
                tCreate.f().b(false);
            }
            return (T) tCreate;
        }

        @Override // androidx.core.util.s.a
        public boolean b(@o0 T t10) {
            if (t10 instanceof f) {
                ((f) t10).f().b(true);
            }
            this.f76157b.a(t10);
            return this.f76158c.b(t10);
        }
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface f {
        @o0
        com.bumptech.glide.util.pool.c f();
    }

    /* JADX INFO: compiled from: FactoryPools.java */
    public interface g<T> {
        void a(@o0 T t10);
    }

    private a() {
    }

    @o0
    private static <T extends f> s.a<T> a(@o0 s.a<T> aVar, @o0 d<T> dVar) {
        return new e(aVar, dVar, f76155c);
    }

    @o0
    private static <T> s.a<T> b(@o0 s.a<T> aVar, @o0 d<T> dVar, @o0 g<T> gVar) {
        return new e(aVar, dVar, gVar);
    }

    @o0
    private static <T> g<T> c() {
        return (g<T>) f76155c;
    }

    @o0
    public static <T extends f> s.a<T> d(int i10, @o0 d<T> dVar) {
        return a(new s.b(i10), dVar);
    }

    @o0
    public static <T extends f> s.a<T> e(int i10, @o0 d<T> dVar) {
        return a(new s.c(i10), dVar);
    }

    @o0
    public static <T> s.a<List<T>> f() {
        return g(20);
    }

    @o0
    public static <T> s.a<List<T>> g(int i10) {
        return new e(new s.c(i10), new b(), new c());
    }
}