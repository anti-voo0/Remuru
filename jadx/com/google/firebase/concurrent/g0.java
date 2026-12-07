package com.google.firebase.concurrent;

import androidx.activity.d1;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: PausableExecutorService.java */
/* JADX INFO: loaded from: classes5.dex */
public interface g0 extends ExecutorService, e0, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        d1.a(this);
    }
}