package com.google.android.gms.tasks;

import androidx.annotation.o0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface SuccessContinuation<TResult, TContinuationResult> {
    @o0
    Task<TContinuationResult> then(TResult tresult) throws Exception;
}