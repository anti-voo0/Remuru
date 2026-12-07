package com.google.android.libraries.places.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbk extends zzbny {
    private final zzceu zza;

    zzcbk(zzceu zzceuVar) {
        this.zza = zzceuVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        zzceu zzceuVar = this.zza;
        zzceuVar.zzt(zzceuVar.zzb());
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final int zzf() {
        return (int) this.zza.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final int zzg() {
        try {
            return this.zza.zzj() & 255;
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzh(int i10) {
        try {
            this.zza.zzt(i10);
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzi(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            int iZzs = this.zza.zzs(bArr, i10, i11);
            if (iZzs == -1) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 25);
                sb2.append("EOF trying to read ");
                sb2.append(i11);
                sb2.append(" bytes");
                throw new IndexOutOfBoundsException(sb2.toString());
            }
            i11 -= iZzs;
            i10 += iZzs;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzj(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzk(OutputStream outputStream, int i10) throws IOException {
        this.zza.zzh(outputStream, i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final zzbxf zzl(int i10) {
        zzceu zzceuVar = new zzceu();
        zzceuVar.zzc(this.zza, i10);
        return new zzcbk(zzceuVar);
    }
}