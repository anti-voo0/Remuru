package com.google.common.cache;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RemovalListeners.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@h
public final class y {
    private y() {
    }

    public static <K, V> v<K, V> c(final v<K, V> listener, final Executor executor) {
        listener.getClass();
        executor.getClass();
        return new v() { // from class: com.google.common.cache.x
            @Override // com.google.common.cache.v
            public final void a(z zVar) {
                executor.execute(new Runnable() { // from class: com.google.common.cache.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        vVar.a(zVar);
                    }
                });
            }
        };
    }
}