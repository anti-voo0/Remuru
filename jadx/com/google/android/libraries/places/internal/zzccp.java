package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;
import com.google.common.primitives.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccp {
    int zzb;
    private final zzcew zzf;
    private final List zze = new ArrayList();
    zzcco[] zza = new zzcco[8];
    int zzc = 0;
    int zzd = 0;
    private int zzg = 4096;
    private int zzh = 4096;

    zzccp(int i10, int i11, zzcfk zzcfkVar) {
        this.zzb = r1.length - 1;
        this.zzf = zzcfa.zzc(zzcfkVar);
    }

    private final void zzf() {
        int i10 = this.zzh;
        int i11 = this.zzd;
        if (i10 < i11) {
            if (i10 == 0) {
                zzg();
            } else {
                zzh(i11 - i10);
            }
        }
    }

    private final void zzg() {
        Arrays.fill(this.zza, (Object) null);
        this.zzb = this.zza.length - 1;
        this.zzc = 0;
        this.zzd = 0;
    }

    private final int zzh(int i10) {
        int i11;
        int i12 = 0;
        if (i10 > 0) {
            int length = this.zza.length;
            while (true) {
                length--;
                i11 = this.zzb;
                if (length < i11 || i10 <= 0) {
                    break;
                }
                int i13 = this.zza[length].zzh;
                i10 -= i13;
                this.zzd -= i13;
                this.zzc--;
                i12++;
            }
            zzcco[] zzccoVarArr = this.zza;
            int i14 = i11 + 1;
            System.arraycopy(zzccoVarArr, i14, zzccoVarArr, i14 + i12, this.zzc);
            this.zzb += i12;
        }
        return i12;
    }

    private final int zzi(int i10) {
        return this.zzb + 1 + i10;
    }

    private final zzcey zzj(int i10) throws IOException {
        if (zzm(i10)) {
            return zzccr.zzb[i10].zzf;
        }
        int length = zzccr.zzb.length;
        int iZzi = zzi(i10 - 61);
        if (iZzi >= 0) {
            zzcco[] zzccoVarArr = this.zza;
            if (iZzi < zzccoVarArr.length) {
                return zzccoVarArr[iZzi].zzf;
            }
        }
        int i11 = i10 + 1;
        throw new IOException(q1.a(new StringBuilder(String.valueOf(i11).length() + 23), "Header index too large ", i11));
    }

    private final void zzk(int i10, zzcco zzccoVar) {
        this.zze.add(zzccoVar);
        int i11 = zzccoVar.zzh;
        int i12 = this.zzh;
        if (i11 > i12) {
            zzg();
            return;
        }
        zzh((this.zzd + i11) - i12);
        int i13 = this.zzc + 1;
        zzcco[] zzccoVarArr = this.zza;
        int length = zzccoVarArr.length;
        if (i13 > length) {
            zzcco[] zzccoVarArr2 = new zzcco[length + length];
            System.arraycopy(zzccoVarArr, 0, zzccoVarArr2, length, length);
            this.zzb = this.zza.length - 1;
            this.zza = zzccoVarArr2;
        }
        int i14 = this.zzb;
        this.zzb = i14 - 1;
        this.zza[i14] = zzccoVar;
        this.zzc++;
        this.zzd += i11;
    }

    private final int zzl() throws IOException {
        return this.zzf.zzj() & 255;
    }

    private static final boolean zzm(int i10) {
        if (i10 < 0) {
            return false;
        }
        int length = zzccr.zzb.length;
        return i10 <= 60;
    }

    final void zza(int i10) {
        this.zzg = i10;
        this.zzh = i10;
        zzf();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        throw new java.io.IOException(androidx.media3.common.util.q1.a(new java.lang.StringBuilder(java.lang.String.valueOf(r0).length() + 23), "Header index too large ", r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzb() throws IOException {
        int iZzd;
        while (true) {
            zzcew zzcewVar = this.zzf;
            if (zzcewVar.zzf()) {
                return;
            }
            byte bZzj = zzcewVar.zzj();
            int i10 = bZzj & 255;
            if (i10 == 128) {
                throw new IOException("index == 0");
            }
            if ((bZzj & 128) == 128) {
                int iZzd2 = zzd(i10, 127);
                int i11 = iZzd2 - 1;
                if (!zzm(i11)) {
                    int length = zzccr.zzb.length;
                    int iZzi = zzi(iZzd2 - 62);
                    if (iZzi < 0) {
                        break;
                    }
                    zzcco[] zzccoVarArr = this.zza;
                    if (iZzi > zzccoVarArr.length - 1) {
                        break;
                    } else {
                        this.zze.add(zzccoVarArr[iZzi]);
                    }
                } else {
                    this.zze.add(zzccr.zzb[i11]);
                }
            } else if (i10 == 64) {
                zzcey zzceyVarZze = zze();
                zzccr.zza(zzceyVarZze);
                zzk(-1, new zzcco(zzceyVarZze, zze()));
            } else if ((bZzj & t.f84657a) == 64) {
                zzk(-1, new zzcco(zzj(zzd(i10, 63) - 1), zze()));
            } else if ((bZzj & 32) == 32) {
                iZzd = zzd(i10, 31);
                this.zzh = iZzd;
                if (iZzd < 0 || iZzd > this.zzg) {
                    break;
                } else {
                    zzf();
                }
            } else if (i10 == 16 || i10 == 0) {
                zzcey zzceyVarZze2 = zze();
                zzccr.zza(zzceyVarZze2);
                this.zze.add(new zzcco(zzceyVarZze2, zze()));
            } else {
                this.zze.add(new zzcco(zzj(zzd(i10, 15) - 1), zze()));
            }
        }
        throw new IOException(q1.a(new StringBuilder(String.valueOf(iZzd).length() + 34), "Invalid dynamic table size update ", iZzd));
    }

    public final List zzc() {
        List list = this.zze;
        ArrayList arrayList = new ArrayList(list);
        list.clear();
        return arrayList;
    }

    final int zzd(int i10, int i11) throws IOException {
        int i12 = i10 & i11;
        if (i12 < i11) {
            return i12;
        }
        int i13 = 0;
        while (true) {
            int iZzl = zzl();
            if ((iZzl & 128) == 0) {
                return i11 + (iZzl << i13);
            }
            i11 += (iZzl & 127) << i13;
            i13 += 7;
        }
    }

    final zzcey zze() throws IOException {
        int iZzl = zzl();
        int i10 = iZzl & 128;
        long jZzd = zzd(iZzl, 127);
        if (i10 != 128) {
            return this.zzf.zzn(jZzd);
        }
        byte[] bArrZzb = zzccy.zza().zzb(this.zzf.zzr(jZzd));
        zzcey zzceyVar = zzcey.zza;
        return zzcex.zzb(bArrZzb);
    }
}