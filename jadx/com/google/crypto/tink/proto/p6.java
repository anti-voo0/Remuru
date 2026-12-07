package com.google.crypto.tink.proto;

import com.google.crypto.tink.proto.r6;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: RsaSsaPkcs1KeyFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p6 extends com.google.crypto.tink.shaded.protobuf.k1<p6, b> implements q6 {
    private static final p6 DEFAULT_INSTANCE;
    public static final int MODULUS_SIZE_IN_BITS_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.f3<p6> PARSER = null;
    public static final int PUBLIC_EXPONENT_FIELD_NUMBER = 3;
    private int bitField0_;
    private int modulusSizeInBits_;
    private r6 params_;
    private com.google.crypto.tink.shaded.protobuf.u publicExponent_ = com.google.crypto.tink.shaded.protobuf.u.f87125f;

    /* JADX INFO: compiled from: RsaSsaPkcs1KeyFormat.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86647a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86647a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86647a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86647a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86647a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86647a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86647a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86647a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: RsaSsaPkcs1KeyFormat.java */
    public static final class b extends k1.b<p6, b> implements q6 {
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

        @Override // com.google.crypto.tink.proto.q6
        public int N() {
            return ((p6) this.f86865b).N();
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

        @Override // com.google.crypto.tink.proto.q6
        public com.google.crypto.tink.shaded.protobuf.u R() {
            return ((p6) this.f86865b).R();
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

        @Override // com.google.crypto.tink.proto.q6
        public boolean a() {
            return ((p6) this.f86865b).a();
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

        @Override // com.google.crypto.tink.proto.q6
        public r6 getParams() {
            return ((p6) this.f86865b).getParams();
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
            p6.U9((p6) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        public b r9() {
            g9();
            ((p6) this.f86865b).Y9();
            return this;
        }

        public b s9() {
            g9();
            ((p6) this.f86865b).Z9();
            return this;
        }

        public b t9(r6 value) {
            g9();
            ((p6) this.f86865b).ba(value);
            return this;
        }

        public b u9(int value) {
            g9();
            p6.T9((p6) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            v5(data, extensionRegistry);
            return this;
        }

        public b v9(r6.b builderForValue) {
            g9();
            ((p6) this.f86865b).sa(builderForValue.build());
            return this;
        }

        public b w9(r6 value) {
            g9();
            ((p6) this.f86865b).sa(value);
            return this;
        }

        public b x9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((p6) this.f86865b).ta(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            z8(input, extensionRegistry);
            return this;
        }

        private b() {
            super(p6.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    static {
        p6 p6Var = new p6();
        DEFAULT_INSTANCE = p6Var;
        com.google.crypto.tink.shaded.protobuf.k1.M9(p6.class, p6Var);
    }

    private p6() {
    }

    static void T9(p6 p6Var, int i10) {
        p6Var.modulusSizeInBits_ = i10;
    }

    static void U9(p6 p6Var) {
        p6Var.modulusSizeInBits_ = 0;
    }

    private void X9() {
        this.modulusSizeInBits_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y9() {
        this.params_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z9() {
        this.publicExponent_ = DEFAULT_INSTANCE.publicExponent_;
    }

    public static p6 aa() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ba(r6 value) {
        value.getClass();
        r6 r6Var = this.params_;
        if (r6Var == null || r6Var == r6.U9()) {
            this.params_ = value;
        } else {
            r6.b bVarW9 = r6.W9(this.params_);
            bVarW9.l9(value);
            this.params_ = bVarW9.J1();
        }
        this.bitField0_ |= 1;
    }

    public static b ca() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b da(p6 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static p6 ea(InputStream input) throws IOException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
    }

    public static p6 fa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static p6 ga(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
    }

    public static p6 ha(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static p6 ia(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
    }

    public static p6 ja(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static p6 ka(InputStream input) throws IOException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
    }

    public static p6 la(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static p6 ma(ByteBuffer data) throws InvalidProtocolBufferException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
    }

    public static p6 na(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static p6 oa(byte[] data) throws InvalidProtocolBufferException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
    }

    public static p6 pa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (p6) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.f3<p6> qa() {
        return DEFAULT_INSTANCE.p2();
    }

    private void ra(int value) {
        this.modulusSizeInBits_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sa(r6 value) {
        value.getClass();
        this.params_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ta(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.publicExponent_ = value;
    }

    @Override // com.google.crypto.tink.proto.q6
    public int N() {
        return this.modulusSizeInBits_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a N1() {
        return N1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        com.google.crypto.tink.shaded.protobuf.f3 cVar;
        a aVar = null;
        switch (a.f86647a[method.ordinal()]) {
            case 1:
                return new p6();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\n", new Object[]{"bitField0_", "params_", "modulusSizeInBits_", "publicExponent_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.f3<p6> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (p6.class) {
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

    @Override // com.google.crypto.tink.proto.q6
    public com.google.crypto.tink.shaded.protobuf.u R() {
        return this.publicExponent_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
        return U0();
    }

    @Override // com.google.crypto.tink.proto.q6
    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.crypto.tink.proto.q6
    public r6 getParams() {
        r6 r6Var = this.params_;
        return r6Var == null ? r6.U9() : r6Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a u1() {
        return u1();
    }
}