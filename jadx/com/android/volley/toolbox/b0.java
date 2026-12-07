package com.android.volley.toolbox;

import android.os.Looper;

/* JADX INFO: compiled from: Threads.java */
/* JADX INFO: loaded from: classes3.dex */
final class b0 {
    private b0() {
    }

    static void a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Must be invoked from the main thread.");
        }
    }
}