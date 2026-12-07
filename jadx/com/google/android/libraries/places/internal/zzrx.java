package com.google.android.libraries.places.internal;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrx implements Runnable {
    final /* synthetic */ Ref.ObjectRef zza;
    final /* synthetic */ zzrr zzb;
    final /* synthetic */ Runnable zzc;

    zzrx(Ref.ObjectRef objectRef, zzrr zzrrVar, Runnable runnable) {
        this.zza = objectRef;
        this.zzb = zzrrVar;
        this.zzc = runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (((zzsd) this.zza.f108336a) != null) {
            throw null;
        }
        zzrr zzrrVar = this.zzb;
        Intrinsics.n(zzrrVar, "null cannot be cast to non-null type com.google.apps.tiktok.tracing.Trace");
        Runnable runnable = this.zzc;
        zzrr zzrrVarZzc = zzrd.zzc(zzrd.zzd(), zzrrVar);
        try {
            runnable.run();
            Unit unit = Unit.f107790a;
        } finally {
        }
    }

    public final String toString() {
        Runnable runnable = this.zzc;
        StringBuilder sb2 = new StringBuilder(runnable.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(runnable);
        sb2.append("]");
        return sb2.toString();
    }
}