package com.google.android.libraries.places.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsj implements i {
    final /* synthetic */ i zza;

    public zzsj(i iVar) {
        this.zza = iVar;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object collect(j jVar, Continuation continuation) {
        Object objCollect = this.zza.collect(new zzsi(jVar), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }
}