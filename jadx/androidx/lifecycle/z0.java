package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MediatorLiveData.java */
/* JADX INFO: loaded from: classes2.dex */
public class z0<T> extends b1<T> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.arch.core.internal.b<v0<?>, a<?>> f47040m;

    /* JADX INFO: compiled from: MediatorLiveData.java */
    private static class a<V> implements c1<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v0<V> f47041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c1<? super V> f47042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f47043c = -1;

        a(v0<V> v0Var, c1<? super V> c1Var) {
            this.f47041a = v0Var;
            this.f47042b = c1Var;
        }

        void a() {
            this.f47041a.l(this);
        }

        void b() {
            this.f47041a.p(this);
        }

        @Override // androidx.lifecycle.c1
        public void onChanged(V v10) {
            if (this.f47043c != this.f47041a.g()) {
                this.f47043c = this.f47041a.g();
                this.f47042b.onChanged(v10);
            }
        }
    }

    public z0(T t10) {
        super(t10);
        this.f47040m = new androidx.arch.core.internal.b<>();
    }

    @Override // androidx.lifecycle.v0
    @androidx.annotation.i
    protected void m() {
        Iterator it = this.f47040m.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).a();
        }
    }

    @Override // androidx.lifecycle.v0
    @androidx.annotation.i
    protected void n() {
        Iterator it = this.f47040m.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).b();
        }
    }

    @androidx.annotation.l0
    public <S> void s(v0<S> v0Var, c1<? super S> c1Var) {
        if (v0Var == null) {
            throw new NullPointerException("source cannot be null");
        }
        a aVar = new a(v0Var, c1Var);
        a aVar2 = (a) this.f47040m.j(v0Var, aVar);
        if (aVar2 != null && aVar2.f47042b != c1Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && h()) {
            aVar.a();
        }
    }

    @androidx.annotation.l0
    public <S> void t(v0<S> v0Var) {
        a aVar = (a) this.f47040m.l(v0Var);
        if (aVar != null) {
            aVar.b();
        }
    }

    public z0() {
        this.f47040m = new androidx.arch.core.internal.b<>();
    }
}