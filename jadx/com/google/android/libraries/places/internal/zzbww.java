package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbww extends zzblj {
    private final zzble zza;

    zzbww(zzble zzbleVar) {
        j0.F(zzbleVar, "result");
        this.zza = zzbleVar;
    }

    public final String toString() {
        b0.b bVarB = b0.b(zzbww.class);
        bVarB.f("result", this.zza);
        return bVarB.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzblj
    public final zzble zza(zzblf zzblfVar) {
        return this.zza;
    }
}