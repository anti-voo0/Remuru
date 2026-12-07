package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.n1;
import java.io.Closeable;

/* JADX INFO: compiled from: EventStore.java */
/* JADX INFO: loaded from: classes3.dex */
@n1
public interface d extends Closeable {
    @androidx.annotation.q0
    k B4(com.google.android.datatransport.runtime.s sVar, com.google.android.datatransport.runtime.k kVar);

    long C3(com.google.android.datatransport.runtime.s sVar);

    boolean E3(com.google.android.datatransport.runtime.s sVar);

    void H2(Iterable<k> iterable);

    void H3(Iterable<k> iterable);

    void I0(com.google.android.datatransport.runtime.s sVar, long j10);

    Iterable<com.google.android.datatransport.runtime.s> R2();

    Iterable<k> Y3(com.google.android.datatransport.runtime.s sVar);

    int w();
}