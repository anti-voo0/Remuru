package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.e1;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzek implements e1 {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ t1 zzb;
    final /* synthetic */ CancellationTokenSource zzc;

    zzek(TaskCompletionSource taskCompletionSource, t1 t1Var, CancellationTokenSource cancellationTokenSource) {
        this.zza = taskCompletionSource;
        this.zzb = t1Var;
        this.zzc = cancellationTokenSource;
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onFailure(Throwable th) {
        if (this.zzb.isCancelled()) {
            this.zzc.cancel();
        } else if (th instanceof Exception) {
            this.zza.setException((Exception) th);
        } else {
            this.zza.setException(new ExecutionException(th));
        }
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onSuccess(Object obj) {
        this.zza.setResult(obj);
    }
}