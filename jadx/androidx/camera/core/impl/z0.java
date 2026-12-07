package androidx.camera.core.impl;

import androidx.camera.core.impl.k2;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ConstantObservable.java */
/* JADX INFO: loaded from: classes.dex */
public final class z0<T> implements k2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.util.concurrent.t1<T> f4960a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4959c = "ConstantObservable";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z0<Object> f4958b = new z0<>(null);

    private z0(@androidx.annotation.q0 T t10) {
        this.f4960a = androidx.camera.core.impl.utils.futures.n.p(t10);
    }

    public static /* synthetic */ void d(z0 z0Var, k2.a aVar) {
        z0Var.getClass();
        try {
            aVar.a(z0Var.f4960a.get());
        } catch (InterruptedException | ExecutionException e10) {
            aVar.onError(e10);
        }
    }

    @androidx.annotation.o0
    public static <U> k2<U> e(@androidx.annotation.q0 U u10) {
        return u10 == null ? f4958b : new z0(u10);
    }

    @Override // androidx.camera.core.impl.k2
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<T> a() {
        return this.f4960a;
    }

    @Override // androidx.camera.core.impl.k2
    public void b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 final k2.a<? super T> aVar) {
        this.f4960a.addListener(new Runnable() { // from class: androidx.camera.core.impl.y0
            @Override // java.lang.Runnable
            public final void run() {
                z0.d(this.f4954a, aVar);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.k2
    public void c(@androidx.annotation.o0 k2.a<? super T> aVar) {
    }
}