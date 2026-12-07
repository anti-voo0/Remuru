package com.google.firebase.concurrent;

import androidx.activity.d1;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: PausableScheduledExecutorService.java */
/* JADX INFO: loaded from: classes5.dex */
public interface k0 extends ScheduledExecutorService, g0, AutoCloseable {
    @Override // com.google.firebase.concurrent.g0, java.lang.AutoCloseable
    /* synthetic */ default void close() {
        d1.a(this);
    }
}