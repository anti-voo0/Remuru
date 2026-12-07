package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbfv {
    private static final zzbfv zza = new zzbfv(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzbfv(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zze = -1;
        this.zzb = i10;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z10;
    }

    public static zzbfv zza() {
        return zza;
    }

    static zzbfv zzb() {
        return new zzbfv(0, new int[8], new Object[8], true);
    }

    static zzbfv zzc(zzbfv zzbfvVar, zzbfv zzbfvVar2) {
        int i10 = zzbfvVar.zzb + zzbfvVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzbfvVar.zzc, i10);
        System.arraycopy(zzbfvVar2.zzc, 0, iArrCopyOf, zzbfvVar.zzb, zzbfvVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzbfvVar.zzd, i10);
        System.arraycopy(zzbfvVar2.zzd, 0, objArrCopyOf, zzbfvVar.zzb, zzbfvVar2.zzb);
        return new zzbfv(i10, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zzm(int i10) {
        int[] iArr = this.zzc;
        if (i10 > iArr.length) {
            int i11 = this.zzb;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i10);
            this.zzd = Arrays.copyOf(this.zzd, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzbfv)) {
            return false;
        }
        zzbfv zzbfvVar = (zzbfv) obj;
        int i10 = this.zzb;
        if (i10 == zzbfvVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzbfvVar.zzc;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzbfvVar.zzd;
                    int i12 = this.zzb;
                    for (int i13 = 0; i13 < i12; i13++) {
                        if (objArr[i13].equals(objArr2[i13])) {
                        }
                    }
                    return true;
                }
                if (iArr[i11] != iArr2[i11]) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzb;
        int i11 = i10 + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.zzd;
        int i15 = this.zzb;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public final void zzd() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    final void zze() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    final void zzf(zzbgh zzbghVar) throws IOException {
        for (int i10 = 0; i10 < this.zzb; i10++) {
            zzbghVar.zzv(this.zzc[i10] >>> 3, this.zzd[i10]);
        }
    }

    public final void zzg(zzbgh zzbghVar) throws IOException {
        if (this.zzb != 0) {
            for (int i10 = 0; i10 < this.zzb; i10++) {
                int i11 = this.zzc[i10];
                Object obj = this.zzd[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    zzbghVar.zzc(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    zzbghVar.zzj(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    zzbghVar.zzn(i13, (zzbch) obj);
                } else if (i12 == 3) {
                    zzbghVar.zzt(i13);
                    ((zzbfv) obj).zzg(zzbghVar);
                    zzbghVar.zzu(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new zzbdy("Protocol message tag had invalid wire type."));
                    }
                    zzbghVar.zzk(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int zzh() {
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        int iA = 0;
        for (int i11 = 0; i11 < this.zzb; i11++) {
            int i12 = this.zzc[i11] >>> 3;
            zzbch zzbchVar = (zzbch) this.zzd[i11];
            int iZzy = zzbcq.zzy(8);
            int iZzy2 = zzbcq.zzy(i12) + zzbcq.zzy(16);
            int iZzy3 = zzbcq.zzy(24);
            int iZzc = zzbchVar.zzc();
            iA += iZzy + iZzy + iZzy2 + a.a(iZzc, iZzc, iZzy3);
        }
        this.zze = iA;
        return iA;
    }

    public final int zzi() {
        int iZzy;
        int iZzz;
        int iZzy2;
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        int iZzy3 = 0;
        for (int i11 = 0; i11 < this.zzb; i11++) {
            int i12 = this.zzc[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.zzd[i11]).getClass();
                    iZzy2 = zzbcq.zzy(i13 << 3) + 8;
                } else if (i14 == 2) {
                    int i15 = i13 << 3;
                    zzbch zzbchVar = (zzbch) this.zzd[i11];
                    int iZzy4 = zzbcq.zzy(i15);
                    int iZzc = zzbchVar.zzc();
                    iZzy3 = zzbcq.zzy(iZzc) + iZzc + iZzy4 + iZzy3;
                } else if (i14 == 3) {
                    int iZzy5 = zzbcq.zzy(i13 << 3);
                    iZzy = iZzy5 + iZzy5;
                    iZzz = ((zzbfv) this.zzd[i11]).zzi();
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(new zzbdy("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i11]).getClass();
                    iZzy2 = zzbcq.zzy(i13 << 3) + 4;
                }
                iZzy3 = iZzy2 + iZzy3;
            } else {
                int i16 = i13 << 3;
                long jLongValue = ((Long) this.zzd[i11]).longValue();
                iZzy = zzbcq.zzy(i16);
                iZzz = zzbcq.zzz(jLongValue);
            }
            iZzy3 = iZzz + iZzy + iZzy3;
        }
        this.zze = iZzy3;
        return iZzy3;
    }

    final void zzj(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.zzb; i11++) {
            zzbev.zzb(sb2, i10, String.valueOf(this.zzc[i11] >>> 3), this.zzd[i11]);
        }
    }

    final void zzk(int i10, Object obj) {
        zze();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i11 = this.zzb;
        iArr[i11] = i10;
        this.zzd[i11] = obj;
        this.zzb = i11 + 1;
    }

    final zzbfv zzl(zzbfv zzbfvVar) {
        if (zzbfvVar.equals(zza)) {
            return this;
        }
        zze();
        int i10 = this.zzb + zzbfvVar.zzb;
        zzm(i10);
        System.arraycopy(zzbfvVar.zzc, 0, this.zzc, this.zzb, zzbfvVar.zzb);
        System.arraycopy(zzbfvVar.zzd, 0, this.zzd, this.zzb, zzbfvVar.zzb);
        this.zzb = i10;
        return this;
    }

    private zzbfv() {
        this(0, new int[8], new Object[8], true);
    }
}