package com.google.android.libraries.places.widget.internal.placedetails;

import com.google.android.libraries.places.internal.zzsn;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ List zzb;
    final /* synthetic */ zzbj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbf(List list, zzbj zzbjVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = list;
        this.zzc = zzbjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbf zzbfVar = new zzbf(this.zzb, this.zzc, continuation);
        zzbfVar.zzd = obj;
        return zzbfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((r0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 == 0) {
            r0 r0Var = (r0) this.zzd;
            i iVarZza = zzsn.zza(new l.d(this.zzb), k.Q0(), new zzbe(r0Var, this.zzc, null));
            this.zza = 1;
            if (k.x(iVarZza, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f107790a;
    }
}