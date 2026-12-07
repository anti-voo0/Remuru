package com.google.android.libraries.places.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzbxf extends Closeable, AutoCloseable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    boolean zza();

    void zzb();

    void zzc();

    int zzf();

    int zzg();

    void zzh(int i10);

    void zzi(byte[] bArr, int i10, int i11);

    void zzj(ByteBuffer byteBuffer);

    void zzk(OutputStream outputStream, int i10) throws IOException;

    zzbxf zzl(int i10);
}