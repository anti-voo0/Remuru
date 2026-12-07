package com.google.android.libraries.places.internal;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvz extends OutputStream {
    final /* synthetic */ zzbwc zza;
    private final List zzb;
    private zzcab zzc;

    /* synthetic */ zzbvz(zzbwc zzbwcVar, byte[] bArr) {
        Objects.requireNonNull(zzbwcVar);
        this.zza = zzbwcVar;
        this.zzb = new ArrayList();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        zzcab zzcabVar = this.zzc;
        byte b10 = (byte) i10;
        if (zzcabVar == null || zzcabVar.zzc() <= 0) {
            write(new byte[]{b10}, 0, 1);
        } else {
            zzcabVar.zzb(b10);
        }
    }

    final /* synthetic */ int zza() {
        Iterator it = this.zzb.iterator();
        int iZzd = 0;
        while (it.hasNext()) {
            iZzd += ((zzcab) it.next()).zzd();
        }
        return iZzd;
    }

    final /* synthetic */ List zzb() {
        return this.zzb;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        if (this.zzc == null) {
            zzbwc zzbwcVar = this.zza;
            zzcab zzcabVarZza = zzbwcVar.zzh().zza(Math.max(4096, i11));
            this.zzc = zzcabVarZza;
            this.zzb.add(zzcabVarZza);
        }
        while (i11 > 0) {
            int iMin = Math.min(i11, this.zzc.zzc());
            if (iMin == 0) {
                int iZzd = this.zzc.zzd();
                zzcab zzcabVarZza2 = this.zza.zzh().zza(Math.max(i11, iZzd + iZzd));
                this.zzc = zzcabVarZza2;
                this.zzb.add(zzcabVarZza2);
            } else {
                this.zzc.zza(bArr, i10, iMin);
                i10 += iMin;
                i11 -= iMin;
            }
        }
    }
}