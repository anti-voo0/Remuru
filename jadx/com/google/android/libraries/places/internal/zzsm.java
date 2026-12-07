package com.google.android.libraries.places.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzsm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ i zzb;
    final /* synthetic */ Function2 zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzsm(i iVar, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.zzb = iVar;
        this.zzc = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzsm zzsmVar = new zzsm(this.zzb, this.zzc, continuation);
        zzsmVar.zzd = obj;
        return zzsmVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzsm) create((j0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 == 0) {
            j0 j0Var = (j0) this.zzd;
            i iVar = this.zzb;
            zzsl zzslVar = new zzsl(j0Var, this.zzc);
            this.zza = 1;
            if (iVar.collect(zzslVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f107790a;
    }
}