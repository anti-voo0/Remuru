package com.google.android.gms.common.api;

import android.os.Looper;
import androidx.annotation.o0;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.OptionalPendingResultImpl;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class PendingResults {
    private PendingResults() {
    }

    @o0
    public static PendingResult<Status> canceledPendingResult() {
        StatusPendingResult statusPendingResult = new StatusPendingResult(Looper.getMainLooper());
        statusPendingResult.cancel();
        return statusPendingResult;
    }

    @o0
    @KeepForSdk
    public static <R extends Result> PendingResult<R> immediateFailedResult(@o0 R r10, @o0 GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(r10, "Result must not be null");
        Preconditions.checkArgument(!r10.getStatus().isSuccess(), "Status code must not be SUCCESS");
        zag zagVar = new zag(googleApiClient, r10);
        zagVar.setResult(r10);
        return zagVar;
    }

    @o0
    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(@o0 R r10) {
        Preconditions.checkNotNull(r10, "Result must not be null");
        zah zahVar = new zah(null);
        zahVar.setResult(r10);
        return new OptionalPendingResultImpl(zahVar);
    }

    @o0
    public static <R extends Result> PendingResult<R> canceledPendingResult(@o0 R r10) {
        Preconditions.checkNotNull(r10, "Result must not be null");
        Preconditions.checkArgument(r10.getStatus().getStatusCode() == 16, "Status code must be CommonStatusCodes.CANCELED");
        zaf zafVar = new zaf(r10);
        zafVar.cancel();
        return zafVar;
    }

    @o0
    @KeepForSdk
    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(@o0 R r10, @o0 GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(r10, "Result must not be null");
        zah zahVar = new zah(googleApiClient);
        zahVar.setResult(r10);
        return new OptionalPendingResultImpl(zahVar);
    }

    @o0
    public static PendingResult<Status> immediatePendingResult(@o0 Status status) {
        Preconditions.checkNotNull(status, "Result must not be null");
        StatusPendingResult statusPendingResult = new StatusPendingResult(Looper.getMainLooper());
        statusPendingResult.setResult(status);
        return statusPendingResult;
    }

    @o0
    @KeepForSdk
    public static PendingResult<Status> immediatePendingResult(@o0 Status status, @o0 GoogleApiClient googleApiClient) {
        Preconditions.checkNotNull(status, "Result must not be null");
        StatusPendingResult statusPendingResult = new StatusPendingResult(googleApiClient);
        statusPendingResult.setResult(status);
        return statusPendingResult;
    }
}