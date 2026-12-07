package com.google.android.libraries.places.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsg implements i {
    final /* synthetic */ i zza;
    final /* synthetic */ Function2 zzb;

    public zzsg(i iVar, Function2 function2) {
        this.zza = iVar;
        this.zzb = function2;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object collect(j jVar, Continuation continuation) {
        Object objCollect = this.zza.collect(new zzsf(jVar, this.zzb), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }
}