package com.google.android.libraries.places.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsh extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;
    Object zzc;
    final /* synthetic */ zzsi zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzsh(zzsi zzsiVar, Continuation continuation) {
        super(continuation);
        this.zzd = zzsiVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return this.zzd.emit(null, this);
    }
}