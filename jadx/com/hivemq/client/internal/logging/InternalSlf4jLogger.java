package com.hivemq.client.internal.logging;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
class InternalSlf4jLogger implements InternalLogger {

    @NotNull
    private final Logger delegate;

    InternalSlf4jLogger(@NotNull Class<?> cls) {
        this.delegate = LoggerFactory.getLogger(cls);
    }

    @Override // com.hivemq.client.internal.logging.InternalLogger
    public void error(@NotNull String str) {
        this.delegate.error(str);
    }

    @Override // com.hivemq.client.internal.logging.InternalLogger
    public void warn(@NotNull String str) {
        this.delegate.warn(str);
    }

    @Override // com.hivemq.client.internal.logging.InternalLogger
    public void error(@NotNull String str, @NotNull Throwable th) {
        this.delegate.error(str, th);
    }

    @Override // com.hivemq.client.internal.logging.InternalLogger
    public void warn(@NotNull String str, @NotNull Object obj) {
        this.delegate.warn(str, obj);
    }

    @Override // com.hivemq.client.internal.logging.InternalLogger
    public void error(@NotNull String str, @NotNull Object obj) {
        this.delegate.error(str, obj);
    }

    @Override // com.hivemq.client.internal.logging.InternalLogger
    public void warn(@NotNull String str, @NotNull Object obj, @NotNull Object obj2) {
        this.delegate.warn(str, obj, obj2);
    }

    @Override // com.hivemq.client.internal.logging.InternalLogger
    public void error(@NotNull String str, @NotNull Object obj, @NotNull Object obj2) {
        this.delegate.error(str, obj, obj2);
    }
}