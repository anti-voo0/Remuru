package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.util.concurrent.f;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcdp extends f {
    private final zzbit zza;

    zzcdp(zzbit zzbitVar) {
        this.zza = zzbitVar;
    }

    @Override // com.google.common.util.concurrent.f
    protected final void interruptTask() {
        this.zza.zze("GrpcFuture was cancelled", null);
    }

    @Override // com.google.common.util.concurrent.f
    protected final String pendingToString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("clientCall", this.zza);
        return bVarC.toString();
    }

    @Override // com.google.common.util.concurrent.f
    protected final boolean set(@h Object obj) {
        return super.set(obj);
    }

    @Override // com.google.common.util.concurrent.f
    protected final boolean setException(Throwable th) {
        return super.setException(th);
    }

    final /* synthetic */ zzbit zza() {
        return this.zza;
    }
}