package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzcfm {
    static {
        new zzcfl();
    }

    public void zzb() throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
    }
}