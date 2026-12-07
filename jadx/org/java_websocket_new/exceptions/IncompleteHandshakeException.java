package org.java_websocket_new.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class IncompleteHandshakeException extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f116597b = 7906596804233893092L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116598a;

    public IncompleteHandshakeException(int i10) {
        this.f116598a = i10;
    }

    public int a() {
        return this.f116598a;
    }

    public IncompleteHandshakeException() {
        this.f116598a = 0;
    }
}