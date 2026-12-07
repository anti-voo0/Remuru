package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzpl implements zzpo {
    private Context zza;
    private zzmu zzb;

    private zzpl() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzpo
    public final zzpp zza() {
        zzbic.zzb(this.zza, Context.class);
        zzbic.zzb(this.zzb, zzmu.class);
        return new zzpm(this.zza, this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzpo
    public final /* bridge */ /* synthetic */ zzpo zzb(zzmu zzmuVar) {
        zzmuVar.getClass();
        this.zzb = zzmuVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzpo
    public final /* bridge */ /* synthetic */ zzpo zzc(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    /* synthetic */ zzpl(byte[] bArr) {
    }
}