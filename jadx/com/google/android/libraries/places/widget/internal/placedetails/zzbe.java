package com.google.android.libraries.places.widget.internal.placedetails;

import com.google.android.libraries.places.api.model.PhotoMetadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbe extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ r0 zzc;
    final /* synthetic */ zzbj zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbe(r0 r0Var, zzbj zzbjVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = r0Var;
        this.zzd = zzbjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbe zzbeVar = new zzbe(this.zzc, this.zzd, continuation);
        zzbeVar.zzb = obj;
        return zzbeVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbe) create((zzav) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzav zzavVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.zza != 0) {
            zzavVar = (zzav) this.zzb;
            ResultKt.n(obj);
        } else {
            ResultKt.n(obj);
            zzav zzavVar2 = (zzav) this.zzb;
            zzbj zzbjVar = this.zzd;
            PhotoMetadata photoMetadataZza = zzavVar2.zza();
            int iZzb = zzavVar2.zzb();
            this.zzb = zzavVar2;
            this.zza = 1;
            Object objZzo = zzbjVar.zzo(photoMetadataZza, iZzb, this);
            if (objZzo == coroutineSingletons) {
                return coroutineSingletons;
            }
            zzavVar = zzavVar2;
            obj = objZzo;
        }
        zzavVar.zzc().o((zzbq) obj);
        return Unit.f107790a;
    }
}