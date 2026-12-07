package com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zab implements PendingResult.StatusListener {
    final /* synthetic */ Batch zaa;

    zab(Batch batch) {
        this.zaa = batch;
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void onComplete(Status status) {
        synchronized (Batch.zab(this.zaa)) {
            try {
                if (this.zaa.isCanceled()) {
                    return;
                }
                if (status.isCanceled()) {
                    Batch.zad(this.zaa, true);
                } else if (!status.isSuccess()) {
                    Batch.zac(this.zaa, true);
                }
                Batch.zae(this.zaa, Batch.zaa(r5) - 1);
                Batch batch = this.zaa;
                if (Batch.zaa(batch) == 0) {
                    if (Batch.zah(batch)) {
                        Batch.zaf(batch);
                    } else {
                        Status status2 = Batch.zag(batch) ? new Status(13) : Status.RESULT_SUCCESS;
                        Batch batch2 = this.zaa;
                        batch2.setResult(new BatchResult(status2, Batch.zai(batch2)));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}