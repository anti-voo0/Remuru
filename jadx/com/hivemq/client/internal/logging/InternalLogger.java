package com.hivemq.client.internal.logging;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface InternalLogger {
    void error(@NotNull String str);

    void error(@NotNull String str, @NotNull Object obj);

    void error(@NotNull String str, @NotNull Object obj, @NotNull Object obj2);

    void error(@NotNull String str, @NotNull Throwable th);

    void warn(@NotNull String str);

    void warn(@NotNull String str, @NotNull Object obj);

    void warn(@NotNull String str, @NotNull Object obj, @NotNull Object obj2);
}