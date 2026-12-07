package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes5.dex */
@y
public interface o2 extends p2 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends p2, Cloneable {
        @x
        a E0(InputStream input) throws IOException;

        @x
        a F4(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException;

        @x
        a F5(z input) throws IOException;

        @x
        a I4(byte[] data, int off, int len, u0 extensionRegistry) throws InvalidProtocolBufferException;

        o2 J1();

        boolean K3(InputStream input, u0 extensionRegistry) throws IOException;

        @x
        a W0(byte[] data) throws InvalidProtocolBufferException;

        boolean X1(InputStream input) throws IOException;

        @x
        a Z7(o2 other);

        o2 build();

        @x
        a clear();

        /* JADX INFO: renamed from: clone */
        a mo4clone();

        @x
        a k2(byte[] data, int off, int len) throws InvalidProtocolBufferException;

        @x
        a q3(u data) throws InvalidProtocolBufferException;

        @x
        a r7(z input, u0 extensionRegistry) throws IOException;

        @x
        a v5(u data, u0 extensionRegistry) throws InvalidProtocolBufferException;

        @x
        a z8(InputStream input, u0 extensionRegistry) throws IOException;
    }

    void A0(OutputStream output) throws IOException;

    int F1();

    a N1();

    byte[] o0();

    f3<? extends o2> p2();

    a u1();

    void writeTo(OutputStream output) throws IOException;

    void x7(CodedOutputStream output) throws IOException;

    u z1();
}