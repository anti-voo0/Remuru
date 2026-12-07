package com.hivemq.client.mqtt.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.AsyncRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionFailedException extends AsyncRuntimeException {
    public ConnectionFailedException(@NotNull String str) {
        super(str);
    }

    public ConnectionFailedException(@NotNull Throwable th) {
        super(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public ConnectionFailedException copy() {
        return new ConnectionFailedException(this);
    }

    private ConnectionFailedException(@NotNull ConnectionFailedException connectionFailedException) {
        super((AsyncRuntimeException) connectionFailedException);
    }
}