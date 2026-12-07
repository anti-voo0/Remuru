package com.google.android.libraries.places.internal;

import android.net.Uri;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzie implements SuccessContinuation {
    static final /* synthetic */ zzie zza = new zzie();

    private /* synthetic */ zzie() {
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final /* synthetic */ Task then(Object obj) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(FetchResolvedPhotoUriResponse.newInstance(Uri.parse(((zzayk) obj).zza())));
        return taskCompletionSource.getTask();
    }
}