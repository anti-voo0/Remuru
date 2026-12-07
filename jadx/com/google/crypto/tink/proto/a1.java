package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AesGcmSivKeyFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends com.google.crypto.tink.shaded.protobuf.k1<a1, b> implements b1 {
    private static final a1 DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.f3<a1> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int keySize_;
    private int version_;

    /* JADX INFO: compiled from: AesGcmSivKeyFormat.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86583a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86583a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86583a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86583a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86583a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86583a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86583a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86583a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: AesGcmSivKeyFormat.java */
    public static final class b extends k1.b<a1, b> implements b1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a E0(InputStream input) throws IOException {
            E0(input);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public o2.a F4(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(data, 0, data.length, extensionRegistry);
            return this;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a F5(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return F5(input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(input, offset, length, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 J1() {
            return J1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: N8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a mo4clone() {
            return clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        protected a.AbstractC0915a P8(com.google.crypto.tink.shaded.protobuf.a message) {
            l9((com.google.crypto.tink.shaded.protobuf.k1) message);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: T8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.p2
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
            return U0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public o2.a W0(byte[] data) throws InvalidProtocolBufferException {
            return k2(data, 0, data.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: Y8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a Z7(com.google.crypto.tink.shaded.protobuf.o2 other) {
            return Z7(other);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: Z8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(input, offset, length, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 build() {
            return build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a clear() {
            e9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ o2.a mo4clone() {
            return clone();
        }

        @Override // com.google.crypto.tink.proto.b1
        public int d() {
            return ((a1) this.f86865b).d();
        }

        @Override // com.google.crypto.tink.proto.b1
        public int getVersion() {
            return ((a1) this.f86865b).getVersion();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a q3(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            q3(data);
            return this;
        }

        public b q9() {
            g9();
            a1.R9((a1) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        public b r9() {
            g9();
            a1.T9((a1) this.f86865b);
            return this;
        }

        public b s9(int value) {
            g9();
            a1.Q9((a1) this.f86865b, value);
            return this;
        }

        public b t9(int value) {
            g9();
            a1.S9((a1) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            v5(data, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            z8(input, extensionRegistry);
            return this;
        }

        private b() {
            super(a1.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    static {
        a1 a1Var = new a1();
        DEFAULT_INSTANCE = a1Var;
        com.google.crypto.tink.shaded.protobuf.k1.M9(a1.class, a1Var);
    }

    private a1() {
    }

    static void Q9(a1 a1Var, int i10) {
        a1Var.keySize_ = i10;
    }

    static void R9(a1 a1Var) {
        a1Var.keySize_ = 0;
    }

    static void S9(a1 a1Var, int i10) {
        a1Var.version_ = i10;
    }

    static void T9(a1 a1Var) {
        a1Var.version_ = 0;
    }

    private void U9() {
        this.keySize_ = 0;
    }

    private void V9() {
        this.version_ = 0;
    }

    public static a1 W9() {
        return DEFAULT_INSTANCE;
    }

    public static b X9() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b Y9(a1 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static a1 Z9(InputStream input) throws IOException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
    }

    public static a1 aa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static a1 ba(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
    }

    public static a1 ca(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static a1 da(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
    }

    public static a1 ea(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static a1 fa(InputStream input) throws IOException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
    }

    public static a1 ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static a1 ha(ByteBuffer data) throws InvalidProtocolBufferException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
    }

    public static a1 ia(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static a1 ja(byte[] data) throws InvalidProtocolBufferException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
    }

    public static a1 ka(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (a1) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.f3<a1> la() {
        return DEFAULT_INSTANCE.p2();
    }

    private void ma(int value) {
        this.keySize_ = value;
    }

    private void na(int value) {
        this.version_ = value;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a N1() {
        return N1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        com.google.crypto.tink.shaded.protobuf.f3 cVar;
        a aVar = null;
        switch (a.f86583a[method.ordinal()]) {
            case 1:
                return new a1();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"version_", "keySize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.f3<a1> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (a1.class) {
                    try {
                        cVar = PARSER;
                        if (cVar == null) {
                            cVar = new k1.c(DEFAULT_INSTANCE);
                            PARSER = cVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
        return U0();
    }

    @Override // com.google.crypto.tink.proto.b1
    public int d() {
        return this.keySize_;
    }

    @Override // com.google.crypto.tink.proto.b1
    public int getVersion() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a u1() {
        return u1();
    }
}