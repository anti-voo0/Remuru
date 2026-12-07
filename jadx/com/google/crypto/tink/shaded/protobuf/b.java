package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b<MessageType extends o2> implements f3<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u0 f86766a = u0.d();

    private MessageType A(MessageType message) throws InvalidProtocolBufferException {
        if (message == null || message.b0()) {
            return message;
        }
        InvalidProtocolBufferException invalidProtocolBufferExceptionA = B(message).a();
        invalidProtocolBufferExceptionA.l(message);
        throw invalidProtocolBufferExceptionA;
    }

    private UninitializedMessageException B(MessageType message) {
        return message instanceof a ? ((a) message).u2() : new UninitializedMessageException(message);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public MessageType g(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) s(inputStream, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public MessageType s(InputStream inputStream, u0 u0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) v(inputStream, u0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public MessageType o(u uVar) throws InvalidProtocolBufferException {
        return (MessageType) n(uVar, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public MessageType n(u uVar, u0 u0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) w(uVar, u0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public MessageType y(z zVar) throws InvalidProtocolBufferException {
        return (MessageType) r(zVar, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public MessageType r(z input, u0 extensionRegistry) throws InvalidProtocolBufferException {
        MessageType messagetypeU = u(input, extensionRegistry);
        A(messagetypeU);
        return messagetypeU;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public MessageType d(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) q(inputStream, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public MessageType q(InputStream inputStream, u0 u0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) k(inputStream, u0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public MessageType f(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MessageType) l(byteBuffer, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public MessageType l(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        z zVarP = z.p(data, false);
        MessageType messagetypeU = u(zVarP, extensionRegistry);
        try {
            zVarP.a(0);
            A(messagetypeU);
            return messagetypeU;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.l(messagetypeU);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public MessageType a(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) z(bArr, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public MessageType e(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return (MessageType) x(bArr, i10, i11, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public MessageType x(byte[] bArr, int i10, int i11, u0 u0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) t(bArr, i10, i11, u0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public MessageType z(byte[] bArr, u0 u0Var) throws InvalidProtocolBufferException {
        return (MessageType) x(bArr, 0, bArr.length, u0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public MessageType c(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) v(inputStream, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public MessageType v(InputStream inputStream, u0 u0Var) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return (MessageType) k(new a.AbstractC0915a.C0916a(inputStream, z.P(i10, inputStream)), u0Var);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException(e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public MessageType p(u uVar) throws InvalidProtocolBufferException {
        return (MessageType) w(uVar, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public MessageType w(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        z zVarC0 = data.c0();
        MessageType messagetypeU = u(zVarC0, extensionRegistry);
        try {
            zVarC0.a(0);
            return messagetypeU;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.l(messagetypeU);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public MessageType m(z input) throws InvalidProtocolBufferException {
        return u(input, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public MessageType h(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) k(inputStream, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public MessageType k(InputStream input, u0 extensionRegistry) throws InvalidProtocolBufferException {
        z zVarL = z.l(input, 4096);
        MessageType messagetypeU = u(zVarL, extensionRegistry);
        try {
            zVarL.a(0);
            return messagetypeU;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.l(messagetypeU);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public MessageType b(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) t(bArr, 0, bArr.length, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public MessageType i(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return (MessageType) t(bArr, i10, i11, f86766a);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: Z */
    public MessageType t(byte[] data, int off, int len, u0 extensionRegistry) throws InvalidProtocolBufferException {
        z zVarS = z.s(data, off, len, false);
        MessageType messagetypeU = u(zVarS, extensionRegistry);
        try {
            zVarS.a(0);
            return messagetypeU;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.l(messagetypeU);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f3
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public MessageType j(byte[] bArr, u0 u0Var) throws InvalidProtocolBufferException {
        return (MessageType) t(bArr, 0, bArr.length, u0Var);
    }
}