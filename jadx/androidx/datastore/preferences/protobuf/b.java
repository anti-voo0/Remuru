package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.i2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<MessageType extends i2> implements d3<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s0 f44806a = s0.d();

    private MessageType A(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.b0()) {
            return messagetype;
        }
        InvalidProtocolBufferException invalidProtocolBufferExceptionA = B(messagetype).a();
        invalidProtocolBufferExceptionA.j(messagetype);
        throw invalidProtocolBufferExceptionA;
    }

    private UninitializedMessageException B(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).a0() : new UninitializedMessageException(messagetype);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public MessageType g(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) s(inputStream, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public MessageType s(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) q(inputStream, s0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public MessageType o(w wVar) throws InvalidProtocolBufferException {
        return (MessageType) u(wVar, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public MessageType u(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) w(wVar, s0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public MessageType z(z zVar) throws InvalidProtocolBufferException {
        return (MessageType) m(zVar, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public MessageType m(z zVar, s0 s0Var) throws InvalidProtocolBufferException {
        MessageType messagetypeR = r(zVar, s0Var);
        A(messagetypeR);
        return messagetypeR;
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public MessageType d(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) t(inputStream, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public MessageType t(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) x(inputStream, s0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public MessageType f(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MessageType) y(byteBuffer, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public MessageType y(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        z zVarO = z.o(byteBuffer, false);
        MessageType messagetypeR = r(zVarO, s0Var);
        try {
            zVarO.a(0);
            A(messagetypeR);
            return messagetypeR;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.j(messagetypeR);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public MessageType a(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) j(bArr, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public MessageType e(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return (MessageType) v(bArr, i10, i11, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public MessageType v(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException {
        MessageType messagetype = (MessageType) n(bArr, i10, i11, s0Var);
        A(messagetype);
        return messagetype;
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public MessageType j(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (MessageType) v(bArr, 0, bArr.length, s0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public MessageType c(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) q(inputStream, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public MessageType q(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return (MessageType) x(new a.AbstractC0392a.C0393a(inputStream, z.O(i10, inputStream)), s0Var);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException(e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public MessageType p(w wVar) throws InvalidProtocolBufferException {
        return (MessageType) w(wVar, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public MessageType w(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        z zVarU = wVar.U();
        MessageType messagetypeR = r(zVarU, s0Var);
        try {
            zVarU.a(0);
            return messagetypeR;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.j(messagetypeR);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public MessageType l(z zVar) throws InvalidProtocolBufferException {
        return r(zVar, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public MessageType h(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) x(inputStream, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public MessageType x(InputStream inputStream, s0 s0Var) throws InvalidProtocolBufferException {
        z zVarK = z.k(inputStream, 4096);
        MessageType messagetypeR = r(zVarK, s0Var);
        try {
            zVarK.a(0);
            return messagetypeR;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.j(messagetypeR);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public MessageType b(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) n(bArr, 0, bArr.length, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public MessageType i(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return (MessageType) n(bArr, i10, i11, f44806a);
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: Z */
    public MessageType n(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException {
        z zVarR = z.r(bArr, i10, i11, false);
        MessageType messagetypeR = r(zVarR, s0Var);
        try {
            zVarR.a(0);
            return messagetypeR;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.j(messagetypeR);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d3
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public MessageType k(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (MessageType) n(bArr, 0, bArr.length, s0Var);
    }
}