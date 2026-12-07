package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public interface i2 extends j2 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends j2, Cloneable {
        a D5(w wVar) throws InvalidProtocolBufferException;

        a E0(InputStream inputStream) throws IOException;

        a E5(z zVar) throws IOException;

        i2 J1();

        a K5(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException;

        a K6(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException;

        a L3(InputStream inputStream, s0 s0Var) throws IOException;

        a N6(w wVar, s0 s0Var) throws InvalidProtocolBufferException;

        a W0(byte[] bArr) throws InvalidProtocolBufferException;

        boolean X1(InputStream inputStream) throws IOException;

        i2 build();

        a clear();

        /* JADX INFO: renamed from: clone */
        a mo0clone();

        a k2(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException;

        a u2(i2 i2Var);

        a x6(z zVar, s0 s0Var) throws IOException;

        boolean y8(InputStream inputStream, s0 s0Var) throws IOException;
    }

    void A0(OutputStream outputStream) throws IOException;

    int F1();

    a N1();

    byte[] o0();

    d3<? extends i2> p2();

    void q2(CodedOutputStream codedOutputStream) throws IOException;

    a u1();

    void writeTo(OutputStream outputStream) throws IOException;

    w z1();
}