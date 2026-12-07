package com.google.android.gms.common.api;

import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class ApiException extends Exception {

    @o0
    @Deprecated
    protected final Status mStatus;

    public ApiException(@o0 Status status) {
        super(status.getStatusCode() + ": " + (status.getStatusMessage() != null ? status.getStatusMessage() : ""));
        this.mStatus = status;
    }

    @o0
    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    @q0
    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }
}