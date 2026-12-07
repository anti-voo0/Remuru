package com.google.common.util.concurrent;

/* JADX INFO: compiled from: FutureCallback.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
public interface e1<V> {
    void onFailure(Throwable t10);

    void onSuccess(@d2 V result);
}