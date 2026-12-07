package androidx.lifecycle;

import androidx.lifecycle.d0;
import androidx.lifecycle.g;

/* JADX INFO: compiled from: ReflectiveGenericLifecycleObserver.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class i1 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f46798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.a f46799b;

    i1(Object obj) {
        this.f46798a = obj;
        this.f46799b = g.f46755c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.j0
    public void k(o0 o0Var, d0.a aVar) {
        this.f46799b.a(o0Var, aVar, this.f46798a);
    }
}