package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class InvalidProtocolBufferException extends IOException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f86725c = -1616151763072450476L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o2 f86726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86727b;

    public static class InvalidWireTypeException extends InvalidProtocolBufferException {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f86728d = 3283890091615336259L;

        public InvalidWireTypeException(String description) {
            super(description);
        }
    }

    public InvalidProtocolBufferException(String description) {
        super(description);
        this.f86726a = null;
    }

    static InvalidProtocolBufferException c() {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    static InvalidProtocolBufferException d() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    static InvalidProtocolBufferException e() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    static InvalidWireTypeException f() {
        return new InvalidWireTypeException("Protocol message tag had invalid wire type.");
    }

    static InvalidProtocolBufferException g() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    static InvalidProtocolBufferException h() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static InvalidProtocolBufferException i() {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    static InvalidProtocolBufferException j() {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    static InvalidProtocolBufferException m() {
        return new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static InvalidProtocolBufferException n() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.f86727b;
    }

    public o2 b() {
        return this.f86726a;
    }

    void k() {
        this.f86727b = true;
    }

    public InvalidProtocolBufferException l(o2 unfinishedMessage) {
        this.f86726a = unfinishedMessage;
        return this;
    }

    public IOException o() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public InvalidProtocolBufferException(Exception e10) {
        super(e10.getMessage(), e10);
        this.f86726a = null;
    }

    public InvalidProtocolBufferException(String description, Exception e10) {
        super(description, e10);
        this.f86726a = null;
    }

    public InvalidProtocolBufferException(IOException e10) {
        super(e10.getMessage(), e10);
        this.f86726a = null;
    }

    public InvalidProtocolBufferException(String description, IOException e10) {
        super(description, e10);
        this.f86726a = null;
    }
}