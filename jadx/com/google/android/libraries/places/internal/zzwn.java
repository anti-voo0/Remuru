package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzwn {
    private final int zza;
    private final zzug zzb;

    protected zzwn(zzug zzugVar, int i10) {
        if (zzugVar == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(q1.a(new StringBuilder(String.valueOf(i10).length() + 15), "invalid index: ", i10));
        }
        this.zza = i10;
        this.zzb = zzugVar;
    }

    protected abstract void zzb(zzwo zzwoVar, Object obj);

    public final int zzc() {
        return this.zza;
    }

    protected final zzug zzd() {
        return this.zzb;
    }

    public final void zze(zzwo zzwoVar, Object[] objArr) {
        if (this.zza > 0) {
            zzwoVar.zze();
            return;
        }
        Object obj = objArr[0];
        if (obj != null) {
            zzb(zzwoVar, obj);
        } else {
            zzwoVar.zzf();
        }
    }
}