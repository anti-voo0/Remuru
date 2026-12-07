package androidx.camera.core.impl;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes.dex */
public interface k2<T> {

    /* JADX INFO: compiled from: Observable.java */
    public interface a<T> {
        void a(@androidx.annotation.q0 T t10);

        void onError(@androidx.annotation.o0 Throwable th);
    }

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<T> a();

    void b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 a<? super T> aVar);

    void c(@androidx.annotation.o0 a<? super T> aVar);
}