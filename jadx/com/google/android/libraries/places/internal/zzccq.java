package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccq {
    zzcco[] zza = new zzcco[8];
    int zzb;
    private final zzceu zzc;
    private int zzd;
    private int zze;

    zzccq(int i10, boolean z10, zzceu zzceuVar) {
        this.zzd = r1.length - 1;
        this.zzc = zzceuVar;
    }

    private final void zzd(zzcco zzccoVar) {
        int i10;
        int i11 = zzccoVar.zzh;
        if (i11 > 4096) {
            Arrays.fill(this.zza, (Object) null);
            this.zzd = this.zza.length - 1;
            this.zzb = 0;
            this.zze = 0;
            return;
        }
        int i12 = (this.zze + i11) - 4096;
        if (i12 > 0) {
            int length = this.zza.length - 1;
            int i13 = 0;
            while (true) {
                i10 = this.zzd;
                if (length < i10 || i12 <= 0) {
                    break;
                }
                int i14 = this.zza[length].zzh;
                i12 -= i14;
                this.zze -= i14;
                this.zzb--;
                i13++;
                length--;
            }
            zzcco[] zzccoVarArr = this.zza;
            int i15 = i10 + 1;
            System.arraycopy(zzccoVarArr, i15, zzccoVarArr, i15 + i13, this.zzb);
            this.zzd += i13;
        }
        int i16 = this.zzb + 1;
        zzcco[] zzccoVarArr2 = this.zza;
        int length2 = zzccoVarArr2.length;
        if (i16 > length2) {
            zzcco[] zzccoVarArr3 = new zzcco[length2 + length2];
            System.arraycopy(zzccoVarArr2, 0, zzccoVarArr3, length2, length2);
            this.zzd = this.zza.length - 1;
            this.zza = zzccoVarArr3;
        }
        int i17 = this.zzd;
        this.zzd = i17 - 1;
        this.zza[i17] = zzccoVar;
        this.zzb++;
        this.zze += i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zza(List list) throws IOException {
        int i10;
        int i11;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            zzcco zzccoVar = (zzcco) list.get(i12);
            zzcey zzceyVarZzh = zzccoVar.zzf.zzh();
            zzcey zzceyVar = zzccoVar.zzg;
            Integer num = (Integer) zzccr.zzc.get(zzceyVarZzh);
            if (num != null) {
                int iIntValue = num.intValue();
                i11 = iIntValue + 1;
                if (i11 < 2 || i11 > 7) {
                    i10 = i11;
                    i11 = -1;
                } else if (zzccr.zzb[iIntValue].zzg.equals(zzceyVar)) {
                    i10 = i11;
                } else if (zzccr.zzb[i11].zzg.equals(zzceyVar)) {
                    i11 = iIntValue + 2;
                    i10 = i11;
                }
            } else {
                i10 = -1;
                i11 = -1;
            }
            if (i11 == -1) {
                int i13 = this.zzd;
                while (true) {
                    i13++;
                    zzcco[] zzccoVarArr = this.zza;
                    if (i13 >= zzccoVarArr.length) {
                        i11 = -1;
                        break;
                    }
                    if (zzccoVarArr[i13].zzf.equals(zzceyVarZzh)) {
                        if (this.zza[i13].zzg.equals(zzceyVar)) {
                            int i14 = i13 - this.zzd;
                            int length = zzccr.zzb.length;
                            i11 = i14 + 61;
                            break;
                        } else if (i10 == -1) {
                            int i15 = i13 - this.zzd;
                            int length2 = zzccr.zzb.length;
                            i10 = i15 + 61;
                        }
                    }
                }
            }
            if (i11 != -1) {
                zzb(i11, 127, 128);
            } else if (i10 == -1) {
                this.zzc.zzA(64);
                zzc(zzceyVarZzh);
                zzc(zzceyVar);
                zzd(zzccoVar);
            } else if (!zzceyVarZzh.zzp(zzccr.zza) || zzcco.zze.equals(zzceyVarZzh)) {
                zzb(i10, 63, 64);
                zzc(zzceyVar);
                zzd(zzccoVar);
            } else {
                zzb(i10, 15, 0);
                zzc(zzceyVar);
            }
        }
    }

    final void zzb(int i10, int i11, int i12) throws IOException {
        if (i10 < i11) {
            this.zzc.zzA(i10 | i12);
            return;
        }
        zzceu zzceuVar = this.zzc;
        zzceuVar.zzA(i12 | i11);
        int i13 = i10 - i11;
        while (i13 >= 128) {
            zzceuVar.zzA(128 | (i13 & 127));
            i13 >>>= 7;
        }
        zzceuVar.zzA(i13);
    }

    final void zzc(zzcey zzceyVar) throws IOException {
        zzb(zzceyVar.zzj(), 127, 0);
        this.zzc.zzu(zzceyVar);
    }
}