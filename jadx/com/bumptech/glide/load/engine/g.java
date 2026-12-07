package com.bumptech.glide.load.engine;

import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.model.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: classes3.dex */
final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n.a<?>> f75273a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.load.f> f75274b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.d f75275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f75276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f75277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f75278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class<?> f75279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.e f75280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.load.i f75281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Class<?>, com.bumptech.glide.load.m<?>> f75282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class<Transcode> f75283k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f75284l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f75285m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.bumptech.glide.load.f f75286n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.h f75287o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f75288p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f75289q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f75290r;

    g() {
    }

    void a() {
        this.f75275c = null;
        this.f75276d = null;
        this.f75286n = null;
        this.f75279g = null;
        this.f75283k = null;
        this.f75281i = null;
        this.f75287o = null;
        this.f75282j = null;
        this.f75288p = null;
        this.f75273a.clear();
        this.f75284l = false;
        this.f75274b.clear();
        this.f75285m = false;
    }

    com.bumptech.glide.load.engine.bitmap_recycle.b b() {
        return this.f75275c.b();
    }

    List<com.bumptech.glide.load.f> c() {
        if (!this.f75285m) {
            this.f75285m = true;
            this.f75274b.clear();
            List<n.a<?>> listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                n.a<?> aVar = listG.get(i10);
                if (!this.f75274b.contains(aVar.f75559a)) {
                    this.f75274b.add(aVar.f75559a);
                }
                for (int i11 = 0; i11 < aVar.f75560b.size(); i11++) {
                    if (!this.f75274b.contains(aVar.f75560b.get(i11))) {
                        this.f75274b.add(aVar.f75560b.get(i11));
                    }
                }
            }
        }
        return this.f75274b;
    }

    com.bumptech.glide.load.engine.cache.a d() {
        return this.f75280h.a();
    }

    j e() {
        return this.f75288p;
    }

    int f() {
        return this.f75278f;
    }

    List<n.a<?>> g() {
        if (!this.f75284l) {
            this.f75284l = true;
            this.f75273a.clear();
            List listI = this.f75275c.h().i(this.f75276d);
            int size = listI.size();
            for (int i10 = 0; i10 < size; i10++) {
                n.a<?> aVarA = ((com.bumptech.glide.load.model.n) listI.get(i10)).a(this.f75276d, this.f75277e, this.f75278f, this.f75281i);
                if (aVarA != null) {
                    this.f75273a.add(aVarA);
                }
            }
        }
        return this.f75273a;
    }

    <Data> s<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f75275c.h().h(cls, this.f75279g, this.f75283k);
    }

    Class<?> i() {
        return this.f75276d.getClass();
    }

    List<com.bumptech.glide.load.model.n<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f75275c.h().i(file);
    }

    com.bumptech.glide.load.i k() {
        return this.f75281i;
    }

    com.bumptech.glide.h l() {
        return this.f75287o;
    }

    List<Class<?>> m() {
        return this.f75275c.h().j(this.f75276d.getClass(), this.f75279g, this.f75283k);
    }

    <Z> com.bumptech.glide.load.l<Z> n(u<Z> uVar) {
        return this.f75275c.h().k(uVar);
    }

    com.bumptech.glide.load.f o() {
        return this.f75286n;
    }

    <X> com.bumptech.glide.load.d<X> p(X x10) throws Registry.NoSourceEncoderAvailableException {
        return this.f75275c.h().m(x10);
    }

    Class<?> q() {
        return this.f75283k;
    }

    <Z> com.bumptech.glide.load.m<Z> r(Class<Z> cls) {
        com.bumptech.glide.load.m<Z> mVar = (com.bumptech.glide.load.m) this.f75282j.get(cls);
        if (mVar == null) {
            Iterator<Map.Entry<Class<?>, com.bumptech.glide.load.m<?>>> it = this.f75282j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, com.bumptech.glide.load.m<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    mVar = (com.bumptech.glide.load.m) next.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.f75282j.isEmpty() || !this.f75289q) {
            return com.bumptech.glide.load.resource.f.a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int s() {
        return this.f75277e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void u(com.bumptech.glide.d dVar, Object obj, com.bumptech.glide.load.f fVar, int i10, int i11, j jVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, com.bumptech.glide.load.i iVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z10, boolean z11, h.e eVar) {
        this.f75275c = dVar;
        this.f75276d = obj;
        this.f75286n = fVar;
        this.f75277e = i10;
        this.f75278f = i11;
        this.f75288p = jVar;
        this.f75279g = cls;
        this.f75280h = eVar;
        this.f75283k = cls2;
        this.f75287o = hVar;
        this.f75281i = iVar;
        this.f75282j = map;
        this.f75289q = z10;
        this.f75290r = z11;
    }

    boolean v(u<?> uVar) {
        return this.f75275c.h().n(uVar);
    }

    boolean w() {
        return this.f75290r;
    }

    boolean x(com.bumptech.glide.load.f fVar) {
        List<n.a<?>> listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listG.get(i10).f75559a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}