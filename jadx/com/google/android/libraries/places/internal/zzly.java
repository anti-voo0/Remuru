package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzly implements zzmi {
    private Context zza;
    private zzml zzb;
    private zzmv zzc;

    private zzly() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzmi
    public final zzmj zza() {
        zzbic.zzb(this.zza, Context.class);
        zzbic.zzb(this.zzb, zzml.class);
        zzbic.zzb(this.zzc, zzmv.class);
        return new zzlz(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.libraries.places.internal.zzmi
    public final /* bridge */ /* synthetic */ zzmi zzb(zzmv zzmvVar) {
        this.zzc = zzmvVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzmi
    public final /* bridge */ /* synthetic */ zzmi zzc(zzml zzmlVar) {
        this.zzb = zzmlVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzmi
    public final /* bridge */ /* synthetic */ zzmi zzd(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    /* synthetic */ zzly(byte[] bArr) {
    }
}