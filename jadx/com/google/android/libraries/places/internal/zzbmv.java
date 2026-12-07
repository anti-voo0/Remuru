package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbmv extends zzbit {
    zzbmv() {
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", zzf());
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public void zzc(int i10) {
        zzf().zzc(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public void zzd() {
        zzf().zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public void zze(@h String str, @h Throwable th) {
        zzf().zze(str, th);
    }

    protected abstract zzbit zzf();
}