package org.java_websocket_new.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidHandshakeException extends InvalidDataException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f116602c = -1426533877490484964L;

    public InvalidHandshakeException() {
        super(1002);
    }

    public InvalidHandshakeException(String str, Throwable th) {
        super(1002, str, th);
    }

    public InvalidHandshakeException(String str) {
        super(1002, str);
    }

    public InvalidHandshakeException(Throwable th) {
        super(1002, th);
    }
}