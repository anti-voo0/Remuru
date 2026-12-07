package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxh extends zzbny {
    int zza;
    final int zzb;
    final byte[] zzc;
    int zzd = -1;

    zzbxh(byte[] bArr, int i10, int i11) {
        j0.e(i10 >= 0, "offset must be >= 0");
        j0.e(i11 >= 0, "length must be >= 0");
        int i12 = i11 + i10;
        j0.e(i12 <= bArr.length, "offset + length exceeds array boundary");
        this.zzc = bArr;
        this.zza = i10;
        this.zzb = i12;
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf
    public final void zzb() {
        this.zzd = this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbny, com.google.android.libraries.places.internal.zzbxf
    public final void zzc() {
        int i10 = this.zzd;
        if (i10 == -1) {
            throw new InvalidMarkException();
        }
        this.zza = i10;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final int zzf() {
        return this.zzb - this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final int zzg() {
        zzd(1);
        int i10 = this.zza;
        this.zza = i10 + 1;
        return this.zzc[i10] & 255;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzh(int i10) {
        zzd(i10);
        this.zza += i10;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzi(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.zzc, this.zza, bArr, i10, i11);
        this.zza += i11;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzj(ByteBuffer byteBuffer) {
        j0.F(byteBuffer, "dest");
        int iRemaining = byteBuffer.remaining();
        zzd(iRemaining);
        byteBuffer.put(this.zzc, this.zza, iRemaining);
        this.zza += iRemaining;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final void zzk(OutputStream outputStream, int i10) throws IOException {
        zzd(i10);
        outputStream.write(this.zzc, this.zza, i10);
        this.zza += i10;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public final /* bridge */ /* synthetic */ zzbxf zzl(int i10) {
        zzd(i10);
        int i11 = this.zza;
        this.zza = i11 + i10;
        return new zzbxh(this.zzc, i11, i10);
    }
}