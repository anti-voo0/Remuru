package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrz {
    private final zzrr zza;

    private zzrz(zzrr zzrrVar) {
        this.zza = zzrrVar;
    }

    public static zzrz zza() {
        return new zzrz(zzrd.zzb(false));
    }

    public static Runnable zzb(zzrz zzrzVar, Runnable runnable) {
        zzrr zzrrVar = zzrzVar.zza;
        j0.F(zzrrVar, "Trying to propagate null trace");
        int i10 = zzry.zza;
        Intrinsics.p(runnable, "runnable");
        return new zzrw(zzrrVar, runnable);
    }

    public final String toString() {
        return this.zza.toString();
    }
}