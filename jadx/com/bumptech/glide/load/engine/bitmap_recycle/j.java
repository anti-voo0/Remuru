package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.q0;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements com.bumptech.glide.load.engine.bitmap_recycle.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f75128h = 4194304;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m1
    static final int f75129i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f75130j = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<a, Object> f75131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f75132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f75133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, com.bumptech.glide.load.engine.bitmap_recycle.a<?>> f75134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f75135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f75136g;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f75137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f75138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f75139c;

        a(b bVar) {
            this.f75137a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.m
        public void a() {
            this.f75137a.c(this);
        }

        void b(int i10, Class<?> cls) {
            this.f75138b = i10;
            this.f75139c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f75138b == aVar.f75138b && this.f75139c == aVar.f75139c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f75138b * 31;
            Class<?> cls = this.f75139c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f75138b + "array=" + this.f75139c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends d<a> {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
        protected m a() {
            return new a(this);
        }

        protected a d() {
            return new a(this);
        }

        a e(int i10, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i10, cls);
            return aVarB;
        }
    }

    @m1
    public j() {
        this.f75131b = new h<>();
        this.f75132c = new b();
        this.f75133d = new HashMap();
        this.f75134e = new HashMap();
        this.f75135f = 4194304;
    }

    private void a(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapN = n(cls);
        Integer num = navigableMapN.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapN.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapN.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void g() {
        h(this.f75135f);
    }

    private void h(int i10) {
        while (this.f75136g > i10) {
            Object objF = this.f75131b.f();
            com.bumptech.glide.util.k.d(objF);
            com.bumptech.glide.load.engine.bitmap_recycle.a aVarJ = j(objF.getClass());
            this.f75136g -= aVarJ.a(objF) * aVarJ.b();
            a(aVarJ.a(objF), objF.getClass());
            if (Log.isLoggable(aVarJ.getTag(), 2)) {
                aVarJ.a(objF);
            }
        }
    }

    private <T> com.bumptech.glide.load.engine.bitmap_recycle.a<T> i(T t10) {
        return j(t10.getClass());
    }

    private <T> com.bumptech.glide.load.engine.bitmap_recycle.a<T> j(Class<T> cls) {
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> gVar;
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVar = (com.bumptech.glide.load.engine.bitmap_recycle.a) this.f75134e.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            gVar = new i();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            gVar = new g();
        }
        this.f75134e.put(cls, gVar);
        return gVar;
    }

    @q0
    private <T> T k(a aVar) {
        return (T) this.f75131b.a(aVar);
    }

    private <T> T m(a aVar, Class<T> cls) {
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVarJ = j(cls);
        T t10 = (T) this.f75131b.a(aVar);
        if (t10 != null) {
            this.f75136g -= aVarJ.a(t10) * aVarJ.b();
            a(aVarJ.a(t10), cls);
        }
        if (t10 != null) {
            return t10;
        }
        if (Log.isLoggable(aVarJ.getTag(), 2)) {
            int i10 = aVar.f75138b;
        }
        return aVarJ.newArray(aVar.f75138b);
    }

    private NavigableMap<Integer, Integer> n(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f75133d.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f75133d.put(cls, treeMap);
        return treeMap;
    }

    private boolean o() {
        int i10 = this.f75136g;
        return i10 == 0 || this.f75135f / i10 >= 2;
    }

    private boolean p(int i10) {
        return i10 <= this.f75135f / 2;
    }

    private boolean q(int i10, Integer num) {
        if (num != null) {
            return o() || num.intValue() <= i10 * 8;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public synchronized void b(int i10) {
        try {
            if (i10 >= 40) {
                c();
            } else if (i10 >= 20 || i10 == 15) {
                h(this.f75135f / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public synchronized void c() {
        h(0);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public synchronized <T> T d(int i10, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = n(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th) {
            throw th;
        }
        return (T) m(q(i10, numCeilingKey) ? this.f75132c.e(numCeilingKey.intValue(), cls) : this.f75132c.e(i10, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public synchronized <T> T e(int i10, Class<T> cls) {
        return (T) m(this.f75132c.e(i10, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    @Deprecated
    public <T> void f(T t10, Class<T> cls) {
        put(t10);
    }

    int l() {
        int iIntValue = 0;
        for (Class<?> cls : this.f75133d.keySet()) {
            for (Integer num : this.f75133d.get(cls).keySet()) {
                com.bumptech.glide.load.engine.bitmap_recycle.a aVarJ = j(cls);
                iIntValue += this.f75133d.get(cls).get(num).intValue() * num.intValue() * aVarJ.b();
            }
        }
        return iIntValue;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public synchronized <T> void put(T t10) {
        Class<?> cls = t10.getClass();
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVarJ = j(cls);
        int iA = aVarJ.a(t10);
        int iB = aVarJ.b() * iA;
        if (p(iB)) {
            a aVarE = this.f75132c.e(iA, cls);
            this.f75131b.d(aVarE, t10);
            NavigableMap<Integer, Integer> navigableMapN = n(cls);
            Integer num = navigableMapN.get(Integer.valueOf(aVarE.f75138b));
            Integer numValueOf = Integer.valueOf(aVarE.f75138b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapN.put(numValueOf, Integer.valueOf(iIntValue));
            this.f75136g += iB;
            g();
        }
    }

    public j(int i10) {
        this.f75131b = new h<>();
        this.f75132c = new b();
        this.f75133d = new HashMap();
        this.f75134e = new HashMap();
        this.f75135f = i10;
    }
}