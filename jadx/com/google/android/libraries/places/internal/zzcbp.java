package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcbp {
    final /* synthetic */ zzcbs zza;
    private final zzceu zzb;
    private final int zzc;
    private int zzd;
    private int zze;
    private final zzcbo zzf;
    private boolean zzg;

    zzcbp(zzcbs zzcbsVar, int i10, int i11, zzcbo zzcboVar) {
        Objects.requireNonNull(zzcbsVar);
        this.zza = zzcbsVar;
        this.zzb = new zzceu();
        this.zzg = false;
        this.zzc = i10;
        this.zzd = i11;
        this.zzf = zzcboVar;
    }

    final int zza() {
        return this.zzd;
    }

    final void zzb(int i10) {
        this.zze += i10;
    }

    final int zzc() {
        return this.zze;
    }

    final int zzd() {
        return Math.max(0, Math.min(this.zzd, (int) this.zzb.zzb())) - this.zze;
    }

    final void zze() {
        this.zze = 0;
    }

    final int zzf(int i10) {
        if (i10 > 0 && Integer.MAX_VALUE - i10 < this.zzd) {
            int i11 = this.zzc;
            throw new IllegalArgumentException(q1.a(new StringBuilder(String.valueOf(i11).length() + 33), "Window size overflow for stream: ", i11));
        }
        int i12 = this.zzd + i10;
        this.zzd = i12;
        return i12;
    }

    final int zzg() {
        return Math.min(this.zzd, this.zza.zzh().zzd);
    }

    final boolean zzh() {
        return this.zzb.zzb() > 0;
    }

    final int zzi(int i10, zzcbr zzcbrVar) {
        int iMin = Math.min(i10, zzg());
        int iZzb = 0;
        while (zzh() && iMin > 0) {
            zzceu zzceuVar = this.zzb;
            if (iMin >= zzceuVar.zzb()) {
                iZzb += (int) zzceuVar.zzb();
                zzj(zzceuVar, (int) zzceuVar.zzb(), this.zzg);
            } else {
                iZzb += iMin;
                zzj(zzceuVar, iMin, false);
            }
            zzcbrVar.zza++;
            iMin = Math.min(i10 - iZzb, zzg());
        }
        return iZzb;
    }

    final void zzj(zzceu zzceuVar, int i10, boolean z10) {
        do {
            zzcbs zzcbsVar = this.zza;
            int iMin = Math.min(i10, zzcbsVar.zzg().zzg());
            int i11 = -iMin;
            zzcbsVar.zzh().zzf(i11);
            zzf(i11);
            try {
                boolean z11 = false;
                if (zzceuVar.zzb() == iMin && z10) {
                    z11 = true;
                }
                zzcbsVar.zzg().zzh(z11, this.zzc, zzceuVar, iMin);
                this.zzf.zzt(iMin);
                i10 -= iMin;
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        } while (i10 > 0);
    }

    final void zzk(zzceu zzceuVar, int i10, boolean z10) {
        this.zzb.zzc(zzceuVar, i10);
        this.zzg |= z10;
    }
}