package com.google.android.libraries.places.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.k;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzsl implements j {
    final /* synthetic */ j0 zza;
    final /* synthetic */ Function2 zzb;

    zzsl(j0 j0Var, Function2 function2) {
        this.zza = j0Var;
        this.zzb = function2;
    }

    @Override // kotlinx.coroutines.flow.j
    public final Object emit(Object obj, Continuation continuation) {
        j0 j0Var = this.zza;
        Object objR0 = j0Var.r0(k.b(j0Var, null, null, new zzsk(this.zzb, obj, null), 3, null), continuation);
        return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
    }
}