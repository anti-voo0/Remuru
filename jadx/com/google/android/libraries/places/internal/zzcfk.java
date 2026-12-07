package com.google.android.libraries.places.internal;

import java.io.Closeable;
import java.io.IOException;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzcfk extends Closeable, AutoCloseable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    long zza(@l zzceu zzceuVar, long j10) throws IOException;
}