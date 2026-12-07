package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzlc;
import com.google.common.base.c;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzjo {
    private static volatile int zza = 100;

    static double zza(byte[] bArr, int i10) {
        return Double.longBitsToDouble(zzd(bArr, i10));
    }

    static float zzb(byte[] bArr, int i10) {
        return Float.intBitsToFloat(zzc(bArr, i10));
    }

    static int zzc(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int zzd(byte[] bArr, int i10, zzjn zzjnVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            zzjnVar.zzb = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        zzjnVar.zzb = j11;
        return i12;
    }

    static int zza(byte[] bArr, int i10, zzjn zzjnVar) throws zzlk {
        int iZzc = zzc(bArr, i10, zzjnVar);
        int i11 = zzjnVar.zza;
        if (i11 < 0) {
            throw zzlk.zzf();
        }
        if (i11 > bArr.length - iZzc) {
            throw zzlk.zzi();
        }
        if (i11 == 0) {
            zzjnVar.zzc = zzjs.zza;
            return iZzc;
        }
        zzjnVar.zzc = zzjs.zza(bArr, iZzc, i11);
        return iZzc + i11;
    }

    static int zzb(zznd<?> zzndVar, int i10, byte[] bArr, int i11, int i12, zzll<?> zzllVar, zzjn zzjnVar) throws IOException {
        int iZza = zza(zzndVar, bArr, i11, i12, zzjnVar);
        zzllVar.add(zzjnVar.zzc);
        while (iZza < i12) {
            int iZzc = zzc(bArr, iZza, zzjnVar);
            if (i10 != zzjnVar.zza) {
                break;
            }
            iZza = zza(zzndVar, bArr, iZzc, i12, zzjnVar);
            zzllVar.add(zzjnVar.zzc);
        }
        return iZza;
    }

    static int zzc(byte[] bArr, int i10, zzjn zzjnVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zza(b10, bArr, i11, zzjnVar);
        }
        zzjnVar.zza = b10;
        return i11;
    }

    static long zzd(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    static int zzb(byte[] bArr, int i10, zzjn zzjnVar) throws zzlk {
        int iZzc = zzc(bArr, i10, zzjnVar);
        int i11 = zzjnVar.zza;
        if (i11 < 0) {
            throw zzlk.zzf();
        }
        if (i11 == 0) {
            zzjnVar.zzc = "";
            return iZzc;
        }
        zzjnVar.zzc = zzoc.zzb(bArr, iZzc, i11);
        return iZzc + i11;
    }

    static int zza(int i10, byte[] bArr, int i11, int i12, Object obj, zzml zzmlVar, zznx<zznw, zznw> zznxVar, zzjn zzjnVar) throws IOException {
        if (zzjnVar.zzd.zza(zzmlVar, i10 >>> 3) == null) {
            return zza(i10, bArr, i11, i12, zzmp.zzc(obj), zzjnVar);
        }
        zzlc.zzd zzdVar = (zzlc.zzd) obj;
        zzdVar.zza();
        zzkv<zzlc.zzc> zzkvVar = zzdVar.zzc;
        throw new NoSuchMethodError();
    }

    private static int zza(zznd zzndVar, byte[] bArr, int i10, int i11, int i12, zzjn zzjnVar) throws IOException {
        Object objZza = zzndVar.zza();
        int iZza = zza(objZza, zzndVar, bArr, i10, i11, i12, zzjnVar);
        zzndVar.zzd(objZza);
        zzjnVar.zzc = objZza;
        return iZza;
    }

    static int zza(zznd zzndVar, int i10, byte[] bArr, int i11, int i12, zzll<?> zzllVar, zzjn zzjnVar) throws IOException {
        int i13 = (i10 & (-8)) | 4;
        int iZza = zza(zzndVar, bArr, i11, i12, i13, zzjnVar);
        zzllVar.add(zzjnVar.zzc);
        while (iZza < i12) {
            int iZzc = zzc(bArr, iZza, zzjnVar);
            if (i10 != zzjnVar.zza) {
                break;
            }
            iZza = zza(zzndVar, bArr, iZzc, i12, i13, zzjnVar);
            zzllVar.add(zzjnVar.zzc);
        }
        return iZza;
    }

    static int zza(zznd zzndVar, byte[] bArr, int i10, int i11, zzjn zzjnVar) throws IOException {
        Object objZza = zzndVar.zza();
        int iZza = zza(objZza, zzndVar, bArr, i10, i11, zzjnVar);
        zzndVar.zzd(objZza);
        zzjnVar.zzc = objZza;
        return iZza;
    }

    static int zza(byte[] bArr, int i10, zzll<?> zzllVar, zzjn zzjnVar) throws IOException {
        zzlf zzlfVar = (zzlf) zzllVar;
        int iZzc = zzc(bArr, i10, zzjnVar);
        int i11 = zzjnVar.zza + iZzc;
        while (iZzc < i11) {
            iZzc = zzc(bArr, iZzc, zzjnVar);
            zzlfVar.zzd(zzjnVar.zza);
        }
        if (iZzc == i11) {
            return iZzc;
        }
        throw zzlk.zzi();
    }

    static int zza(int i10, byte[] bArr, int i11, int i12, zznw zznwVar, zzjn zzjnVar) throws zzlk {
        if ((i10 >>> 3) == 0) {
            throw zzlk.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iZzd = zzd(bArr, i11, zzjnVar);
            zznwVar.zza(i10, Long.valueOf(zzjnVar.zzb));
            return iZzd;
        }
        if (i13 == 1) {
            zznwVar.zza(i10, Long.valueOf(zzd(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iZzc = zzc(bArr, i11, zzjnVar);
            int i14 = zzjnVar.zza;
            if (i14 >= 0) {
                if (i14 > bArr.length - iZzc) {
                    throw zzlk.zzi();
                }
                if (i14 == 0) {
                    zznwVar.zza(i10, zzjs.zza);
                } else {
                    zznwVar.zza(i10, zzjs.zza(bArr, iZzc, i14));
                }
                return iZzc + i14;
            }
            throw zzlk.zzf();
        }
        if (i13 != 3) {
            if (i13 == 5) {
                zznwVar.zza(i10, Integer.valueOf(zzc(bArr, i11)));
                return i11 + 4;
            }
            throw zzlk.zzc();
        }
        zznw zznwVarZzd = zznw.zzd();
        int i15 = (i10 & (-8)) | 4;
        int i16 = zzjnVar.zze + 1;
        zzjnVar.zze = i16;
        zza(i16);
        int i17 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int iZzc2 = zzc(bArr, i11, zzjnVar);
            i17 = zzjnVar.zza;
            if (i17 == i15) {
                i11 = iZzc2;
                break;
            }
            i11 = zza(i17, bArr, iZzc2, i12, zznwVarZzd, zzjnVar);
        }
        zzjnVar.zze--;
        if (i11 <= i12 && i17 == i15) {
            zznwVar.zza(i10, zznwVarZzd);
            return i11;
        }
        throw zzlk.zzg();
    }

    static int zza(int i10, byte[] bArr, int i11, zzjn zzjnVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            zzjnVar.zza = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            zzjnVar.zza = i14 | (b11 << c.f81825p);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zzjnVar.zza = i16 | (b12 << c.f81834y);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            zzjnVar.zza = i18 | (b13 << c.F);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                zzjnVar.zza = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int zza(int i10, byte[] bArr, int i11, int i12, zzll<?> zzllVar, zzjn zzjnVar) {
        zzlf zzlfVar = (zzlf) zzllVar;
        int iZzc = zzc(bArr, i11, zzjnVar);
        zzlfVar.zzd(zzjnVar.zza);
        while (iZzc < i12) {
            int iZzc2 = zzc(bArr, iZzc, zzjnVar);
            if (i10 != zzjnVar.zza) {
                break;
            }
            iZzc = zzc(bArr, iZzc2, zzjnVar);
            zzlfVar.zzd(zzjnVar.zza);
        }
        return iZzc;
    }

    static int zza(Object obj, zznd zzndVar, byte[] bArr, int i10, int i11, int i12, zzjn zzjnVar) throws IOException {
        int i13 = zzjnVar.zze + 1;
        zzjnVar.zze = i13;
        zza(i13);
        int iZza = ((zzmp) zzndVar).zza(obj, bArr, i10, i11, i12, zzjnVar);
        zzjnVar.zze--;
        zzjnVar.zzc = obj;
        return iZza;
    }

    static int zza(Object obj, zznd zzndVar, byte[] bArr, int i10, int i11, zzjn zzjnVar) throws IOException {
        int iZza = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iZza = zza(i12, bArr, iZza, zzjnVar);
            i12 = zzjnVar.zza;
        }
        int i13 = iZza;
        if (i12 >= 0 && i12 <= i11 - i13) {
            int i14 = zzjnVar.zze + 1;
            zzjnVar.zze = i14;
            zza(i14);
            int i15 = i13 + i12;
            zzndVar.zza(obj, bArr, i13, i15, zzjnVar);
            zzjnVar.zze--;
            zzjnVar.zzc = obj;
            return i15;
        }
        throw zzlk.zzi();
    }

    static int zza(int i10, byte[] bArr, int i11, int i12, zzjn zzjnVar) throws zzlk {
        if ((i10 >>> 3) == 0) {
            throw zzlk.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return zzd(bArr, i11, zzjnVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return zzc(bArr, i11, zzjnVar) + zzjnVar.zza;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw zzlk.zzc();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = zzc(bArr, i11, zzjnVar);
            i15 = zzjnVar.zza;
            if (i15 == i14) {
                break;
            }
            i11 = zza(i15, bArr, i11, i12, zzjnVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw zzlk.zzg();
        }
        return i11;
    }

    private static void zza(int i10) throws zzlk {
        if (i10 >= zza) {
            throw zzlk.zzh();
        }
    }
}