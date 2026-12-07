package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.CodedOutputStream;
import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.a.AbstractC0392a;
import androidx.datastore.preferences.protobuf.i2;
import androidx.datastore.preferences.protobuf.w;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0392a<MessageType, BuilderType>> implements i2 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: compiled from: AbstractMessageLite.java */
    protected interface b {
        int getNumber();
    }

    protected static <T> void F(Iterable<T> iterable, List<? super T> list) {
        AbstractC0392a.Y(iterable, list);
    }

    protected static void I(w wVar) throws IllegalArgumentException {
        if (!wVar.Q()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String Z(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Deprecated
    protected static <T> void z(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC0392a.Y(iterable, (List) collection);
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    public void A0(OutputStream outputStream) throws IOException {
        int iF1 = F1();
        int iL0 = CodedOutputStream.L0(iF1) + iF1;
        if (iL0 > 4096) {
            iL0 = 4096;
        }
        CodedOutputStream.f fVar = new CodedOutputStream.f(outputStream, iL0);
        fVar.h2(iF1);
        q2(fVar);
        fVar.e1();
    }

    int X() {
        throw new UnsupportedOperationException();
    }

    int Y(n3 n3Var) {
        int iX = X();
        if (iX != -1) {
            return iX;
        }
        int iD = n3Var.d(this);
        e0(iD);
        return iD;
    }

    UninitializedMessageException a0() {
        return new UninitializedMessageException(this);
    }

    void e0(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    public byte[] o0() {
        try {
            byte[] bArr = new byte[F1()];
            CodedOutputStream codedOutputStreamN1 = CodedOutputStream.n1(bArr);
            q2(codedOutputStreamN1);
            codedOutputStreamN1.Z();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(Z("byte array"), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    public void writeTo(OutputStream outputStream) throws IOException {
        CodedOutputStream.f fVar = new CodedOutputStream.f(outputStream, CodedOutputStream.J0(F1()));
        q2(fVar);
        fVar.e1();
    }

    @Override // androidx.datastore.preferences.protobuf.i2
    public w z1() {
        try {
            w.h hVarT = w.T(F1());
            q2(hVarT.b());
            return hVarT.a();
        } catch (IOException e10) {
            throw new RuntimeException(Z("ByteString"), e10);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0392a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0392a<MessageType, BuilderType>> implements i2.a {
        protected static UninitializedMessageException B0(i2 i2Var) {
            return new UninitializedMessageException(i2Var);
        }

        @Deprecated
        protected static <T> void X(Iterable<T> iterable, Collection<? super T> collection) {
            Y(iterable, (List) collection);
        }

        protected static <T> void Y(Iterable<T> iterable, List<? super T> list) {
            p1.d(iterable);
            if (!(iterable instanceof v1)) {
                if (iterable instanceof e3) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    Z(iterable, list);
                    return;
                }
            }
            List<?> listV = ((v1) iterable).V();
            v1 v1Var = (v1) list;
            int size = list.size();
            for (Object obj : listV) {
                if (obj == null) {
                    String str = "Element at index " + (v1Var.size() - size) + " is null.";
                    for (int size2 = v1Var.size() - 1; size2 >= size; size2--) {
                        v1Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof w) {
                    v1Var.T1((w) obj);
                } else {
                    v1Var.add((String) obj);
                }
            }
        }

        private static <T> void Z(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size = list.size();
            for (T t10 : iterable) {
                if (t10 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t10);
            }
        }

        private String e0(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        public boolean X1(InputStream inputStream) throws IOException {
            return y8(inputStream, s0.d());
        }

        @Override // 
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public abstract BuilderType mo0clone();

        protected abstract BuilderType f0(MessageType messagetype);

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public BuilderType D5(w wVar) throws InvalidProtocolBufferException {
            try {
                z zVarU = wVar.U();
                E5(zVarU);
                zVarU.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(e0("ByteString"), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public BuilderType N6(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
            try {
                z zVarU = wVar.U();
                x6(zVarU, s0Var);
                zVarU.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(e0("ByteString"), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public BuilderType E5(z zVar) throws IOException {
            return (BuilderType) x6(zVar, s0.d());
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType x6(z zVar, s0 s0Var) throws IOException;

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public BuilderType u2(i2 i2Var) {
            if (U0().getClass().isInstance(i2Var)) {
                return (BuilderType) f0((a) i2Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public BuilderType E0(InputStream inputStream) throws IOException {
            z zVarK = z.k(inputStream, 4096);
            E5(zVarK);
            zVarK.a(0);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public BuilderType L3(InputStream inputStream, s0 s0Var) throws IOException {
            z zVarK = z.k(inputStream, 4096);
            x6(zVarK, s0Var);
            zVarK.a(0);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public BuilderType W0(byte[] bArr) throws InvalidProtocolBufferException {
            return (BuilderType) k2(bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public BuilderType k2(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                z zVarR = z.r(bArr, i10, i11, false);
                E5(zVarR);
                zVarR.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(e0("byte array"), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public BuilderType K5(byte[] bArr, int i10, int i11, s0 s0Var) throws InvalidProtocolBufferException {
            try {
                z zVarR = z.r(bArr, i10, i11, false);
                x6(zVarR, s0Var);
                zVarR.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(e0("byte array"), e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        public boolean y8(InputStream inputStream, s0 s0Var) throws IOException {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return false;
            }
            L3(new C0393a(inputStream, z.O(i10, inputStream)), s0Var);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.i2.a
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public BuilderType K6(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
            return (BuilderType) K5(bArr, 0, bArr.length, s0Var);
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMessageLite.java */
        static final class C0393a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f44790a;

            C0393a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f44790a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.f44790a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f44790a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f44790a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f44790a));
                if (jSkip >= 0) {
                    this.f44790a = (int) (((long) this.f44790a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f44790a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f44790a -= i13;
                }
                return i13;
            }
        }
    }
}