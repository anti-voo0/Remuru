package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxg extends InputStream implements zzbkw, AutoCloseable {
    private final zzbxf zza;

    public zzbxg(zzbxf zzbxfVar) {
        j0.F(zzbxfVar, "buffer");
        this.zza = zzbxfVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.zza.zzf();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        this.zza.zzb();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.zza.zza();
    }

    @Override // java.io.InputStream
    public final int read() {
        zzbxf zzbxfVar = this.zza;
        if (zzbxfVar.zzf() == 0) {
            return -1;
        }
        return zzbxfVar.zzg();
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        this.zza.zzc();
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        zzbxf zzbxfVar = this.zza;
        int iMin = (int) Math.min(zzbxfVar.zzf(), j10);
        zzbxfVar.zzh(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        zzbxf zzbxfVar = this.zza;
        if (zzbxfVar.zzf() == 0) {
            return -1;
        }
        int iMin = Math.min(zzbxfVar.zzf(), i11);
        zzbxfVar.zzi(bArr, i10, iMin);
        return iMin;
    }
}