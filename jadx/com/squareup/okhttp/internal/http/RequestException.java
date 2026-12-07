package com.squareup.okhttp.internal.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class RequestException extends Exception {
    public RequestException(IOException iOException) {
        super(iOException);
    }

    public IOException a() {
        return (IOException) super.getCause();
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return (IOException) super.getCause();
    }
}