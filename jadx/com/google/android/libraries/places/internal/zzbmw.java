package com.google.android.libraries.places.internal;

import com.google.common.base.b0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbmw extends zzbis {
    zzbmw() {
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", zze());
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzd() {
        zze().zzd();
    }

    protected abstract zzbis zze();
}