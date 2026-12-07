package com.google.android.libraries.places.internal;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbfz extends zzbga {
    zzbfz(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.libraries.places.internal.zzbga
    public final void zza(Object obj, long j10, byte b10) {
        if (zzbgb.zzb) {
            zzbgb.zzD(obj, j10, b10);
        } else {
            zzbgb.zzE(obj, j10, b10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbga
    public final boolean zzb(Object obj, long j10) {
        return zzbgb.zzb ? zzbgb.zzu(obj, j10) : zzbgb.zzv(obj, j10);
    }

    /* JADX WARN: Failed to inline method: com.google.android.libraries.places.internal.zzbgb.zzw(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.libraries.places.internal.zzbgb.zzx(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z10' boolean)' in method call: com.google.android.libraries.places.internal.zzbgb.zzw(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z10' boolean)' in method call: com.google.android.libraries.places.internal.zzbgb.zzx(java.lang.Object, long, boolean):void */
    @Override // com.google.android.libraries.places.internal.zzbga
    public final void zzc(Object obj, long j10, boolean z10) {
        if (zzbgb.zzb) {
            zzbgb.zzw(obj, j10, z10);
        } else {
            zzbgb.zzx(obj, j10, z10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbga
    public final float zzd(Object obj, long j10) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j10));
    }

    @Override // com.google.android.libraries.places.internal.zzbga
    public final void zze(Object obj, long j10, float f10) {
        this.zza.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.libraries.places.internal.zzbga
    public final double zzf(Object obj, long j10) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j10));
    }

    @Override // com.google.android.libraries.places.internal.zzbga
    public final void zzg(Object obj, long j10, double d10) {
        this.zza.putLong(obj, j10, Double.doubleToLongBits(d10));
    }
}