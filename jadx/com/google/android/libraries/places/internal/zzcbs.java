package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbs {
    private final zzcbq zza;
    private final zzccn zzb;
    private int zzc;
    private final zzcbp zzd;

    public zzcbs(zzcbq zzcbqVar, zzccn zzccnVar) {
        j0.F(zzcbqVar, "transport");
        this.zza = zzcbqVar;
        j0.F(zzccnVar, "frameWriter");
        this.zzb = zzccnVar;
        this.zzc = 65535;
        this.zzd = new zzcbp(this, 0, 65535, null);
    }

    public final boolean zza(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(q1.a(new StringBuilder(String.valueOf(i10).length() + 29), "Invalid initial window size: ", i10));
        }
        int i11 = i10 - this.zzc;
        this.zzc = i10;
        for (zzcbp zzcbpVar : this.zza.zzm()) {
            zzcbpVar.zzf(i11);
        }
        return i11 > 0;
    }

    public final int zzb(@h zzcbp zzcbpVar, int i10) {
        if (zzcbpVar == null) {
            int iZzf = this.zzd.zzf(i10);
            zzf();
            return iZzf;
        }
        int iZzf2 = zzcbpVar.zzf(i10);
        zzcbr zzcbrVar = new zzcbr(null);
        zzcbpVar.zzi(zzcbpVar.zzg(), zzcbrVar);
        if (!zzcbrVar.zza()) {
            return iZzf2;
        }
        zzd();
        return iZzf2;
    }

    public final void zzc(boolean z10, zzcbp zzcbpVar, zzceu zzceuVar, boolean z11) {
        j0.F(zzceuVar, "source");
        int iZzg = zzcbpVar.zzg();
        boolean zZzh = zzcbpVar.zzh();
        int iZzb = (int) zzceuVar.zzb();
        if (zZzh || iZzg < iZzb) {
            if (!zZzh && iZzg > 0) {
                zzcbpVar.zzj(zzceuVar, iZzg, false);
            }
            zzcbpVar.zzk(zzceuVar, (int) zzceuVar.zzb(), z10);
        } else {
            zzcbpVar.zzj(zzceuVar, iZzb, z10);
        }
        if (z11) {
            zzd();
        }
    }

    public final void zzd() {
        try {
            this.zzb.zze();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final zzcbp zze(zzcbo zzcboVar, int i10) {
        int i11 = this.zzc;
        j0.F(zzcboVar, "stream");
        return new zzcbp(this, i10, i11, zzcboVar);
    }

    public final void zzf() {
        int i10;
        zzcbq zzcbqVar = this.zza;
        zzcbp[] zzcbpVarArrZzm = zzcbqVar.zzm();
        Collections.shuffle(Arrays.asList(zzcbpVarArrZzm));
        int length = zzcbpVarArrZzm.length;
        int iZza = this.zzd.zza();
        while (true) {
            i10 = 0;
            if (length <= 0 || iZza <= 0) {
                break;
            }
            int iCeil = (int) Math.ceil(iZza / length);
            for (int i11 = 0; i11 < length && iZza > 0; i11++) {
                zzcbp zzcbpVar = zzcbpVarArrZzm[i11];
                int iMin = Math.min(iZza, Math.min(zzcbpVar.zzd(), iCeil));
                if (iMin > 0) {
                    zzcbpVar.zzb(iMin);
                    iZza -= iMin;
                }
                if (zzcbpVar.zzd() > 0) {
                    zzcbpVarArrZzm[i10] = zzcbpVar;
                    i10++;
                }
            }
            length = i10;
        }
        zzcbr zzcbrVar = new zzcbr(null);
        zzcbp[] zzcbpVarArrZzm2 = zzcbqVar.zzm();
        int length2 = zzcbpVarArrZzm2.length;
        while (i10 < length2) {
            zzcbp zzcbpVar2 = zzcbpVarArrZzm2[i10];
            zzcbpVar2.zzi(zzcbpVar2.zzc(), zzcbrVar);
            zzcbpVar2.zze();
            i10++;
        }
        if (zzcbrVar.zza()) {
            zzd();
        }
    }

    final /* synthetic */ zzccn zzg() {
        return this.zzb;
    }

    final /* synthetic */ zzcbp zzh() {
        return this.zzd;
    }
}