package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.Place;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzqi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzqn zzb;
    final /* synthetic */ Place zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzqi(zzqn zzqnVar, Place place, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzqnVar;
        this.zzc = place;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzqi(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzqi) create((r0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 != 0) {
            return obj;
        }
        zzqn zzqnVar = this.zzb;
        List photoMetadatas = this.zzc.getPhotoMetadatas();
        this.zza = 1;
        Object objZzo = zzqnVar.zzo(photoMetadatas, this);
        return objZzo == coroutineSingletons ? coroutineSingletons : objZzo;
    }
}