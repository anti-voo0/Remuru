package org.java_websocket_new.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidFrameException extends InvalidDataException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f116601c = -9016496369828887591L;

    public InvalidFrameException() {
        super(1002);
    }

    public InvalidFrameException(String str) {
        super(1002, str);
    }

    public InvalidFrameException(Throwable th) {
        super(1002, th);
    }

    public InvalidFrameException(String str, Throwable th) {
        super(1002, str, th);
    }
}