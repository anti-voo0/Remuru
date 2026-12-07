package com.bumptech.glide.load.data;

import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: DataFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d<T> {

    /* JADX INFO: compiled from: DataFetcher.java */
    public interface a<T> {
        void e(@q0 T t10);

        void f(@o0 Exception exc);
    }

    @o0
    Class<T> a();

    void b();

    @o0
    com.bumptech.glide.load.a c();

    void cancel();

    void d(@o0 com.bumptech.glide.h hVar, @o0 a<? super T> aVar);
}