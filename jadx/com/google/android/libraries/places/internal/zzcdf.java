package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcdf extends InputStream implements zzbjv, zzbkw {

    @h
    private zzbet zza;
    private final zzbfb zzb;

    @h
    private ByteArrayInputStream zzc;

    zzcdf(zzbet zzbetVar, zzbfb zzbfbVar) {
        this.zza = zzbetVar;
        this.zzb = zzbfbVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        zzbet zzbetVar = this.zza;
        if (zzbetVar != null) {
            return zzbetVar.zzbv();
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        zzbet zzbetVar = this.zza;
        if (zzbetVar != null) {
            this.zzc = new ByteArrayInputStream(zzbetVar.zzbj());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // com.google.android.libraries.places.internal.zzbjv
    public final int zza(OutputStream outputStream) throws IOException {
        zzbet zzbetVar = this.zza;
        if (zzbetVar != null) {
            int iZzbv = zzbetVar.zzbv();
            this.zza.zzbk(outputStream);
            this.zza = null;
            return iZzbv;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream == null) {
            return 0;
        }
        int i10 = zzcdh.zzb;
        j0.F(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j10 = 0;
        while (true) {
            int i11 = byteArrayInputStream.read(bArr);
            if (i11 == -1) {
                int i12 = (int) j10;
                this.zzc = null;
                return i12;
            }
            outputStream.write(bArr, 0, i11);
            j10 += (long) i11;
        }
    }

    final zzbet zzb() {
        zzbet zzbetVar = this.zza;
        if (zzbetVar != null) {
            return zzbetVar;
        }
        throw new IllegalStateException("message not available");
    }

    final zzbfb zzc() {
        return this.zzb;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        zzbet zzbetVar = this.zza;
        if (zzbetVar != null) {
            int iZzbv = zzbetVar.zzbv();
            if (iZzbv == 0) {
                this.zza = null;
                this.zzc = null;
                return -1;
            }
            if (i11 >= iZzbv) {
                zzbcq zzbcqVarZzx = zzbcq.zzx(bArr, i10, iZzbv);
                this.zza.zzbJ(zzbcqVarZzx);
                zzbcqVarZzx.zzC();
                this.zza = null;
                this.zzc = null;
                return iZzbv;
            }
            this.zzc = new ByteArrayInputStream(this.zza.zzbj());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i10, i11);
        }
        return -1;
    }
}