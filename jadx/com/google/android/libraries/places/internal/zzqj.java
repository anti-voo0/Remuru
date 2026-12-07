package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f;
import kotlinx.coroutines.k;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzqj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ List zzb;
    final /* synthetic */ zzqn zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzqj(List list, zzqn zzqnVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = list;
        this.zzc = zzqnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzqj zzqjVar = new zzqj(this.zzb, this.zzc, continuation);
        zzqjVar.zzd = obj;
        return zzqjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzqj) create((r0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 == 0) {
            r0 r0Var = (r0) this.zzd;
            List list = this.zzb;
            zzqn zzqnVar = this.zzc;
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(k.b(r0Var, null, null, new zzqi(zzqnVar, (Place) it.next(), null), 3, null));
            }
            this.zza = 1;
            obj = f.a(arrayList, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzqn zzqnVar2 = this.zzc;
        zzqnVar2.zzf.o((List) obj);
        PlacesClient placesClientZzd = zzqnVar2.zzd();
        if (placesClientZzd != null) {
            placesClientZzd.zzm();
        }
        return Unit.f107790a;
    }
}