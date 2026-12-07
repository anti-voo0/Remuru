package com.google.android.libraries.places.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsi implements j {
    final /* synthetic */ j zza;

    public zzsi(j jVar) {
        this.zza = jVar;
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
        zzsh zzshVar;
        j jVar;
        if (continuation instanceof zzsh) {
            zzshVar = (zzsh) continuation;
            int i10 = zzshVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzshVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzshVar = new zzsh(this, continuation);
            }
        }
        Object obj2 = zzshVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zzshVar.zzb;
        if (i11 == 0) {
            ResultKt.n(obj2);
            j jVar2 = this.zza;
            zzshVar.zzc = jVar2;
            zzshVar.zzb = 1;
            Object objF = ((z0) obj).f(zzshVar);
            if (objF != coroutineSingletons) {
                obj2 = objF;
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
        jVar = (j) zzshVar.zzc;
        ResultKt.n(obj2);
        zzshVar.zzc = null;
        zzshVar.zzb = 2;
    }
}