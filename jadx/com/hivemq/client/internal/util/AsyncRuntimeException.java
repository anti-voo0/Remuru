package com.hivemq.client.internal.util;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AsyncRuntimeException extends RuntimeException {
    protected AsyncRuntimeException(@Nullable String str) {
        super(str, null);
    }

    @NotNull
    public static RuntimeException fillInStackTrace(@NotNull RuntimeException runtimeException) {
        if (runtimeException instanceof AsyncRuntimeException) {
            runtimeException = ((AsyncRuntimeException) runtimeException).copy();
            StackTraceElement[] stackTrace = runtimeException.getStackTrace();
            int i10 = 0;
            while (i10 < stackTrace.length) {
                StackTraceElement stackTraceElement = stackTrace[i10];
                i10++;
                if (stackTraceElement.getClassName().equals(AsyncRuntimeException.class.getCanonicalName()) && stackTraceElement.getMethodName().equals("fillInStackTrace")) {
                    break;
                }
            }
            runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10, stackTrace.length));
        }
        return runtimeException;
    }

    @NotNull
    protected abstract AsyncRuntimeException copy();

    protected AsyncRuntimeException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }

    protected AsyncRuntimeException(@Nullable Throwable th) {
        super(th);
    }

    protected AsyncRuntimeException(@NotNull AsyncRuntimeException asyncRuntimeException) {
        super(asyncRuntimeException.getMessage(), asyncRuntimeException.getCause());
        super.fillInStackTrace();
    }

    @Override // java.lang.Throwable
    @NotNull
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}