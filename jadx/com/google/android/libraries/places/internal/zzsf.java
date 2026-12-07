package com.google.android.libraries.places.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsf implements j {
    final /* synthetic */ j zza;
    final /* synthetic */ Function2 zzb;

    public zzsf(j jVar, Function2 function2) {
        this.zza = jVar;
        this.zzb = function2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r7.emit(r8, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzse zzseVar;
        j jVar;
        if (continuation instanceof zzse) {
            zzseVar = (zzse) continuation;
            int i10 = zzseVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzseVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzseVar = new zzse(this, continuation);
            }
        }
        Object obj2 = zzseVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzseVar.zzb;
        if (i11 == 0) {
            ResultKt.n(obj2);
            j jVar2 = this.zza;
            Function2 function2 = this.zzb;
            zzseVar.zzc = jVar2;
            zzseVar.zzb = 1;
            Object objInvoke = function2.invoke(obj, zzseVar);
            if (objInvoke != coroutineSingletons) {
                obj2 = objInvoke;
                jVar = jVar2;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj2);
            return Unit.f107790a;
        }
        jVar = (j) zzseVar.zzc;
        ResultKt.n(obj2);
        zzseVar.zzc = null;
        zzseVar.zzb = 2;
    }
}