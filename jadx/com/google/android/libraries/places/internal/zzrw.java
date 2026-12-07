package com.google.android.libraries.places.internal;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrw implements Runnable {
    final /* synthetic */ zzrs zza;
    final /* synthetic */ Runnable zzb;

    zzrw(zzrs zzrsVar, Runnable runnable) {
        this.zza = zzrsVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzrs zzrsVar = this.zza;
        Intrinsics.n(zzrsVar, "null cannot be cast to non-null type com.google.apps.tiktok.tracing.Trace");
        zzrr zzrrVarZzc = zzrd.zzc(zzrd.zzd(), (zzrr) zzrsVar);
        try {
            this.zzb.run();
            Unit unit = Unit.f107790a;
        } finally {
        }
    }

    public final String toString() {
        Runnable runnable = this.zzb;
        StringBuilder sb2 = new StringBuilder(runnable.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(runnable);
        sb2.append("]");
        return sb2.toString();
    }
}