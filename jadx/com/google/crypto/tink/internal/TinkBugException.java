package com.google.crypto.tink.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class TinkBugException extends RuntimeException {

    public interface a {
        void run() throws Exception;
    }

    public interface b<T> {
        T get() throws Exception;
    }

    public TinkBugException(String message) {
        super(message);
    }

    public static <T> T a(b<T> t10) {
        try {
            return t10.get();
        } catch (Exception e10) {
            throw new TinkBugException(e10);
        }
    }

    public static void b(a v10) {
        try {
            v10.run();
        } catch (Exception e10) {
            throw new TinkBugException(e10);
        }
    }

    public TinkBugException(String message, Throwable cause) {
        super(message, cause);
    }

    public TinkBugException(Throwable cause) {
        super(cause);
    }
}