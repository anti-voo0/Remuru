package com.hivemq.client.mqtt.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.AsyncRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionClosedException extends AsyncRuntimeException {
    public ConnectionClosedException(@NotNull String str) {
        super(str);
    }

    public ConnectionClosedException(@NotNull Throwable th) {
        super(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public ConnectionClosedException copy() {
        return new ConnectionClosedException(this);
    }

    private ConnectionClosedException(@NotNull ConnectionClosedException connectionClosedException) {
        super((AsyncRuntimeException) connectionClosedException);
    }
}