package com.google.android.gms.common.api;

import androidx.annotation.o0;
import com.google.android.gms.common.api.Result;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class Response<T extends Result> {
    private Result zza;

    public Response() {
    }

    @o0
    protected T getResult() {
        return (T) this.zza;
    }

    public void setResult(@o0 T t10) {
        this.zza = t10;
    }

    protected Response(@o0 T t10) {
        this.zza = t10;
    }
}