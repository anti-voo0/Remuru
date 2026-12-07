package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.CodedOutputStream;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a;
import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.shaded.protobuf.u;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0915a<MessageType, BuilderType>> implements o2 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: compiled from: AbstractMessageLite.java */
    protected interface b {
        int getNumber();
    }

    protected static void F(u byteString) throws IllegalArgumentException {
        if (!byteString.X()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String y1(String target) {
        return "Serializing " + getClass().getName() + " to a " + target + " threw an IOException (should never happen).";
    }

    protected static <T> void z(final Iterable<T> values, final List<? super T> list) {
        AbstractC0915a.L8(values, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    public void A0(final OutputStream output) throws IOException {
        int iF1 = F1();
        int iZ0 = CodedOutputStream.Z0(iF1) + iF1;
        if (iZ0 > 4096) {
            iZ0 = 4096;
        }
        CodedOutputStream.f fVar = new CodedOutputStream.f(output, iZ0);
        fVar.h2(iF1);
        x7(fVar);
        fVar.e1();
    }

    int I() {
        throw new UnsupportedOperationException();
    }

    void V2(int size) {
        throw new UnsupportedOperationException();
    }

    int g1(o3 schema) {
        int I = I();
        if (I != -1) {
            return I;
        }
        int iD = schema.d(this);
        V2(iD);
        return iD;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    public byte[] o0() {
        try {
            byte[] bArr = new byte[F1()];
            CodedOutputStream codedOutputStreamN1 = CodedOutputStream.n1(bArr);
            x7(codedOutputStreamN1);
            codedOutputStreamN1.Z();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(y1("byte array"), e10);
        }
    }

    UninitializedMessageException u2() {
        return new UninitializedMessageException(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    public void writeTo(final OutputStream output) throws IOException {
        CodedOutputStream.f fVar = new CodedOutputStream.f(output, CodedOutputStream.J0(F1()));
        x7(fVar);
        fVar.e1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o2
    public u z1() {
        try {
            u.h hVarA0 = u.a0(F1());
            x7(hVarA0.b());
            return hVarA0.a();
        } catch (IOException e10) {
            throw new RuntimeException(y1("ByteString"), e10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0915a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0915a<MessageType, BuilderType>> implements o2.a {
        @Deprecated
        protected static <T> void K8(final Iterable<T> values, final Collection<? super T> list) {
            L8(values, (List) list);
        }

        protected static <T> void L8(final Iterable<T> values, final List<? super T> list) {
            r1.d(values);
            if (!(values instanceof z1)) {
                if (values instanceof g3) {
                    list.addAll((Collection) values);
                    return;
                } else {
                    M8(values, list);
                    return;
                }
            }
            List<?> listV = ((z1) values).V();
            z1 z1Var = (z1) list;
            int size = list.size();
            for (Object obj : listV) {
                if (obj == null) {
                    String str = "Element at index " + (z1Var.size() - size) + " is null.";
                    for (int size2 = z1Var.size() - 1; size2 >= size; size2--) {
                        z1Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof u) {
                    z1Var.p2((u) obj);
                } else if (obj instanceof byte[]) {
                    z1Var.p2(u.w((byte[]) obj));
                } else {
                    z1Var.add((String) obj);
                }
            }
        }

        private static <T> void M8(Iterable<T> values, List<? super T> list) {
            if ((list instanceof ArrayList) && (values instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) values).size() + list.size());
            }
            int size = list.size();
            for (T t10 : values) {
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

        private String O8(String target) {
            return "Reading " + getClass().getName() + " from a " + target + " threw an IOException (should never happen).";
        }

        protected static UninitializedMessageException b9(o2 message) {
            return new UninitializedMessageException(message);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        public boolean K3(final InputStream input, final u0 extensionRegistry) throws IOException {
            int i10 = input.read();
            if (i10 == -1) {
                return false;
            }
            z8(new C0916a(input, z.P(i10, input)), extensionRegistry);
            return true;
        }

        @Override // 
        /* JADX INFO: renamed from: N8, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public abstract BuilderType mo4clone();

        protected abstract BuilderType P8(MessageType message);

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: Q8, reason: merged with bridge method [inline-methods] */
        public BuilderType q3(final u data) throws InvalidProtocolBufferException {
            try {
                z zVarC0 = data.c0();
                F5(zVarC0);
                zVarC0.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(O8("ByteString"), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: R8, reason: merged with bridge method [inline-methods] */
        public BuilderType v5(final u data, final u0 extensionRegistry) throws InvalidProtocolBufferException {
            try {
                z zVarC0 = data.c0();
                r7(zVarC0, extensionRegistry);
                zVarC0.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(O8("ByteString"), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: S8, reason: merged with bridge method [inline-methods] */
        public BuilderType F5(z zVar) throws IOException {
            return (BuilderType) r7(zVar, u0.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: T8, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType r7(final z input, final u0 extensionRegistry) throws IOException;

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: U8, reason: merged with bridge method [inline-methods] */
        public BuilderType Z7(o2 o2Var) {
            if (U0().getClass().isInstance(o2Var)) {
                return (BuilderType) P8((a) o2Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: V8, reason: merged with bridge method [inline-methods] */
        public BuilderType E0(final InputStream input) throws IOException {
            z zVarL = z.l(input, 4096);
            F5(zVarL);
            zVarL.a(0);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: W8, reason: merged with bridge method [inline-methods] */
        public BuilderType z8(final InputStream input, final u0 extensionRegistry) throws IOException {
            z zVarL = z.l(input, 4096);
            r7(zVarL, extensionRegistry);
            zVarL.a(0);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        public boolean X1(final InputStream input) throws IOException {
            return K3(input, u0.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: X8, reason: merged with bridge method [inline-methods] */
        public BuilderType W0(byte[] bArr) throws InvalidProtocolBufferException {
            return (BuilderType) k2(bArr, 0, bArr.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: Y8, reason: merged with bridge method [inline-methods] */
        public BuilderType k2(final byte[] data, final int off, final int len) throws InvalidProtocolBufferException {
            try {
                z zVarS = z.s(data, off, len, false);
                F5(zVarS);
                zVarS.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(O8("byte array"), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: Z8, reason: merged with bridge method [inline-methods] */
        public BuilderType I4(final byte[] data, final int off, final int len, final u0 extensionRegistry) throws InvalidProtocolBufferException {
            try {
                z zVarS = z.s(data, off, len, false);
                r7(zVarS, extensionRegistry);
                zVarS.a(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException(O8("byte array"), e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: a9, reason: merged with bridge method [inline-methods] */
        public BuilderType F4(byte[] bArr, u0 u0Var) throws InvalidProtocolBufferException {
            return (BuilderType) I4(bArr, 0, bArr.length, u0Var);
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMessageLite.java */
        static final class C0916a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f86743a;

            C0916a(InputStream in, int limit) {
                super(in);
                this.f86743a = limit;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.f86743a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f86743a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f86743a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(final long n10) throws IOException {
                int iSkip = (int) super.skip(Math.min(n10, this.f86743a));
                if (iSkip >= 0) {
                    this.f86743a -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(final byte[] b10, final int off, int len) throws IOException {
                int i10 = this.f86743a;
                if (i10 <= 0) {
                    return -1;
                }
                int i11 = super.read(b10, off, Math.min(len, i10));
                if (i11 >= 0) {
                    this.f86743a -= i11;
                }
                return i11;
            }
        }
    }
}