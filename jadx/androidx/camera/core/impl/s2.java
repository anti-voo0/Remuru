package androidx.camera.core.impl;

import androidx.camera.core.impl.k2;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: QuirkSettingsHolder.java */
/* JADX INFO: loaded from: classes.dex */
public final class s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r2 f4652b = r2.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s2 f4653c = new s2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2<r2> f4654a = i2.l(f4652b);

    /* JADX INFO: compiled from: QuirkSettingsHolder.java */
    private static class a<T> implements k2.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f4655b = "ObserverToConsumerAdapter";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.core.util.e<T> f4656a;

        a(@androidx.annotation.o0 androidx.core.util.e<T> eVar) {
            this.f4656a = eVar;
        }

        @Override // androidx.camera.core.impl.k2.a
        public void a(@androidx.annotation.q0 T t10) {
            this.f4656a.accept(t10);
        }

        @Override // androidx.camera.core.impl.k2.a
        public void onError(@androidx.annotation.o0 Throwable th) {
            androidx.camera.core.j2.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
        }
    }

    @androidx.annotation.o0
    public static s2 b() {
        return f4653c;
    }

    @androidx.annotation.o0
    public r2 a() {
        try {
            return this.f4654a.a().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    public void c(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 androidx.core.util.e<r2> eVar) {
        this.f4654a.b(executor, new a(eVar));
    }

    @androidx.annotation.m1
    public void d() {
        this.f4654a.e();
        this.f4654a.j(f4652b);
    }

    public void e(@androidx.annotation.o0 r2 r2Var) {
        this.f4654a.j(r2Var);
    }
}