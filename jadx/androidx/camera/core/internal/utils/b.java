package androidx.camera.core.internal.utils;

import androidx.annotation.o0;

/* JADX INFO: compiled from: RingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public interface b<T> {

    /* JADX INFO: compiled from: RingBuffer.java */
    public interface a<T> {
        void a(@o0 T t10);
    }

    int a();

    @o0
    T b();

    void c(@o0 T t10);

    boolean isEmpty();
}