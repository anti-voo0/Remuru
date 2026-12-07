package com.google.android.libraries.places.internal;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcfh extends zzcey {

    @l
    private final transient byte[][] zzb;

    @l
    private final transient int[] zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcfh(@l byte[][] segments, @l int[] directory) {
        super(zzcey.zza.zza());
        Intrinsics.p(segments, "segments");
        Intrinsics.p(directory, "directory");
        this.zzb = segments;
        this.zzc = directory;
    }

    private final zzcey zzs() {
        return new zzcey(zzk());
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    public final boolean equals(@m Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcey) {
            zzcey zzceyVar = (zzcey) obj;
            return zzceyVar.zzj() == zzj() && zzn(0, zzceyVar, 0, zzj());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    public final int hashCode() {
        int iZzb = zzb();
        if (iZzb != 0) {
            return iZzb;
        }
        byte[][] bArr = this.zzb;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.zzc;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            byte[] bArr2 = bArr[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr2[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        zzc(i11);
        return i11;
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    @l
    public final String toString() {
        return zzs().toString();
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    @l
    public final String zzg() {
        return zzs().zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    @l
    public final zzcey zzh() {
        return zzs().zzh();
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    public final byte zzi(int i10) {
        byte[][] bArr = this.zzb;
        int length = bArr.length;
        int[] iArr = this.zzc;
        zzceq.zza(iArr[length - 1], i10, 1L);
        int iZza = zzcfq.zza(this, i10);
        return bArr[iZza][(i10 - (iZza == 0 ? 0 : iArr[iZza - 1])) + iArr[length + iZza]];
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    public final int zzj() {
        return this.zzc[this.zzb.length - 1];
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    @l
    public final byte[] zzk() {
        byte[] bArr = new byte[zzj()];
        byte[][] bArr2 = this.zzb;
        int length = bArr2.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.zzc;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            int i15 = i14 - i11;
            ArraysKt.v0(bArr2[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    @l
    public final byte[] zzl() {
        return zzk();
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    public final void zzm(@l zzceu buffer, int i10, int i11) {
        int i12;
        Intrinsics.p(buffer, "buffer");
        int iZza = zzcfq.zza(this, 0);
        int i13 = 0;
        while (i13 < i11) {
            if (iZza == 0) {
                iZza = 0;
                i12 = 0;
            } else {
                i12 = this.zzc[iZza - 1];
            }
            int[] iArr = this.zzc;
            int i14 = iArr[iZza] - i12;
            byte[][] bArr = this.zzb;
            int i15 = iArr[bArr.length + iZza];
            int iMin = Math.min(i11, i14 + i12) - i13;
            int i16 = (i13 - i12) + i15;
            zzcff zzcffVar = new zzcff(bArr[iZza], i16, i16 + iMin, true, false);
            zzcff zzcffVar2 = buffer.zza;
            if (zzcffVar2 == null) {
                zzcffVar.zzg = zzcffVar;
                zzcffVar.zzf = zzcffVar;
                buffer.zza = zzcffVar;
            } else {
                zzcff zzcffVar3 = zzcffVar2.zzg;
                Intrinsics.m(zzcffVar3);
                zzcffVar3.zzc(zzcffVar);
            }
            i13 += iMin;
            iZza++;
        }
        buffer.zzd(buffer.zzb() + ((long) i11));
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    public final boolean zzn(int i10, @l zzcey other, int i11, int i12) {
        int i13;
        Intrinsics.p(other, "other");
        if (zzj() - i12 < 0) {
            return false;
        }
        int iZza = zzcfq.zza(this, 0);
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            if (iZza == 0) {
                iZza = 0;
                i13 = 0;
            } else {
                i13 = this.zzc[iZza - 1];
            }
            int[] iArr = this.zzc;
            int i16 = iArr[iZza] - i13;
            byte[][] bArr = this.zzb;
            int i17 = iArr[bArr.length + iZza];
            int iMin = Math.min(i12, i16 + i13) - i14;
            if (!other.zzo(i15, bArr[iZza], (i14 - i13) + i17, iMin)) {
                return false;
            }
            i15 += iMin;
            i14 += iMin;
            iZza++;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzcey
    public final boolean zzo(int i10, @l byte[] other, int i11, int i12) {
        int i13;
        Intrinsics.p(other, "other");
        if (i10 < 0 || i10 > zzj() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i14 = i12 + i10;
        int iZza = zzcfq.zza(this, i10);
        while (i10 < i14) {
            if (iZza == 0) {
                iZza = 0;
                i13 = 0;
            } else {
                i13 = this.zzc[iZza - 1];
            }
            int[] iArr = this.zzc;
            int i15 = iArr[iZza] - i13;
            byte[][] bArr = this.zzb;
            int i16 = iArr[bArr.length + iZza];
            int iMin = Math.min(i14, i15 + i13) - i10;
            if (!zzceq.zzb(bArr[iZza], (i10 - i13) + i16, other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iZza++;
        }
        return true;
    }

    @l
    public final byte[][] zzq() {
        return this.zzb;
    }

    @l
    public final int[] zzr() {
        return this.zzc;
    }
}