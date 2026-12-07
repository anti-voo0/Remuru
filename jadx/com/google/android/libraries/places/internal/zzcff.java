package com.google.android.libraries.places.internal;

import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcff {

    @l
    @JvmField
    public final byte[] zza;

    @JvmField
    public int zzb;

    @JvmField
    public int zzc;

    @JvmField
    public boolean zzd;

    @JvmField
    public final boolean zze;

    @m
    @JvmField
    public zzcff zzf;

    @m
    @JvmField
    public zzcff zzg;

    public zzcff() {
        this.zza = new byte[8192];
        this.zze = true;
        this.zzd = false;
    }

    @l
    public final zzcff zza() {
        this.zzd = true;
        return new zzcff(this.zza, this.zzb, this.zzc, true, false);
    }

    @m
    public final zzcff zzb() {
        zzcff zzcffVar = this.zzf;
        if (zzcffVar == this) {
            zzcffVar = null;
        }
        zzcff zzcffVar2 = this.zzg;
        Intrinsics.m(zzcffVar2);
        zzcffVar2.zzf = this.zzf;
        zzcff zzcffVar3 = this.zzf;
        Intrinsics.m(zzcffVar3);
        zzcffVar3.zzg = this.zzg;
        this.zzf = null;
        this.zzg = null;
        return zzcffVar;
    }

    @l
    public final zzcff zzc(@l zzcff segment) {
        Intrinsics.p(segment, "segment");
        segment.zzg = this;
        segment.zzf = this.zzf;
        zzcff zzcffVar = this.zzf;
        Intrinsics.m(zzcffVar);
        zzcffVar.zzg = segment;
        this.zzf = segment;
        return segment;
    }

    @l
    public final zzcff zzd(int i10) {
        zzcff zzcffVarZza;
        if (i10 > this.zzc - this.zzb) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            zzcffVarZza = zza();
        } else {
            byte[] bArr = this.zza;
            zzcffVarZza = zzcfg.zza();
            byte[] bArr2 = zzcffVarZza.zza;
            int i11 = this.zzb;
            ArraysKt.E0(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        zzcffVarZza.zzc = zzcffVarZza.zzb + i10;
        this.zzb += i10;
        zzcff zzcffVar = this.zzg;
        Intrinsics.m(zzcffVar);
        zzcffVar.zzc(zzcffVarZza);
        return zzcffVarZza;
    }

    public final void zze(@l zzcff sink, int i10) {
        Intrinsics.p(sink, "sink");
        if (!sink.zze) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.zzc;
        int i12 = i11 + i10;
        if (i12 > 8192) {
            if (sink.zzd) {
                throw new IllegalArgumentException();
            }
            int i13 = sink.zzb;
            if (i12 - i13 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.zza;
            ArraysKt.E0(bArr, bArr, 0, i13, i11, 2, null);
            i11 = sink.zzc - sink.zzb;
            sink.zzc = i11;
            sink.zzb = 0;
        }
        byte[] bArr2 = this.zza;
        byte[] bArr3 = sink.zza;
        int i14 = this.zzb;
        ArraysKt.v0(bArr2, bArr3, i11, i14, i14 + i10);
        sink.zzc += i10;
        this.zzb += i10;
    }

    public zzcff(@l byte[] data, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.p(data, "data");
        this.zza = data;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = z10;
        this.zze = false;
    }
}