package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d3<MessageType> {
    MessageType a(byte[] bArr) throws InvalidProtocolBufferException;

    MessageType b(byte[] bArr) throws InvalidProtocolBufferException;

    MessageType c(InputStream inputStream) throws InvalidProtocolBufferException;

    MessageType d(InputStream inputStream) throws InvalidProtocolBufferException;

    MessageType e(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException;

    MessageType f(ByteBuffer byteBuffer) throws InvalidProtocolBufferException;

    MessageType g(InputStream inputStream) throws InvalidProtocolBufferException;

    MessageType h(InputStream inputStream) throws InvalidProtocolBufferException;

    MessageType i(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException;

    MessageType j(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType k(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType l(z zVar) throws InvalidProtocolBufferException;

    MessageType m(z zVar, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType n(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType o(w wVar) throws InvalidProtocolBufferException;

    MessageType p(w wVar) throws InvalidProtocolBufferException;

    MessageType q(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType r(z zVar, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType s(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType t(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType u(w wVar, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType v(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType w(w wVar, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType x(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType y(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException;

    MessageType z(z zVar) throws InvalidProtocolBufferException;
}