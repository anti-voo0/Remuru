package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: EcdsaParams.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends com.google.crypto.tink.shaded.protobuf.k1<t1, b> implements u1 {
    public static final int CURVE_FIELD_NUMBER = 2;
    private static final t1 DEFAULT_INSTANCE;
    public static final int ENCODING_FIELD_NUMBER = 3;
    public static final int HASH_TYPE_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.f3<t1> PARSER;
    private int curve_;
    private int encoding_;
    private int hashType_;

    /* JADX INFO: compiled from: EcdsaParams.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86659a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86659a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86659a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86659a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86659a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86659a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86659a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86659a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: EcdsaParams.java */
    public static final class b extends k1.b<t1, b> implements u1 {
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

        @Override // com.google.crypto.tink.proto.u1
        public z1 I3() {
            return ((t1) this.f86865b).I3();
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

        @Override // com.google.crypto.tink.proto.u1
        public x2 X0() {
            return ((t1) this.f86865b).X0();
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

        @Override // com.google.crypto.tink.proto.u1
        public int f2() {
            return ((t1) this.f86865b).f2();
        }

        @Override // com.google.crypto.tink.proto.u1
        public u2 f7() {
            return ((t1) this.f86865b).f7();
        }

        @Override // com.google.crypto.tink.proto.u1
        public int j4() {
            return ((t1) this.f86865b).j4();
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
            t1.V9((t1) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        public b r9() {
            g9();
            t1.Y9((t1) this.f86865b);
            return this;
        }

        public b s9() {
            g9();
            t1.S9((t1) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.proto.u1
        public int t2() {
            return ((t1) this.f86865b).t2();
        }

        public b t9(u2 value) {
            g9();
            ((t1) this.f86865b).sa(value);
            return this;
        }

        public b u9(int value) {
            g9();
            t1.T9((t1) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            v5(data, extensionRegistry);
            return this;
        }

        public b v9(z1 value) {
            g9();
            ((t1) this.f86865b).ua(value);
            return this;
        }

        public b w9(int value) {
            g9();
            t1.W9((t1) this.f86865b, value);
            return this;
        }

        public b x9(x2 value) {
            g9();
            ((t1) this.f86865b).wa(value);
            return this;
        }

        public b y9(int value) {
            g9();
            t1.Q9((t1) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            z8(input, extensionRegistry);
            return this;
        }

        private b() {
            super(t1.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    static {
        t1 t1Var = new t1();
        DEFAULT_INSTANCE = t1Var;
        com.google.crypto.tink.shaded.protobuf.k1.M9(t1.class, t1Var);
    }

    private t1() {
    }

    static void Q9(t1 t1Var, int i10) {
        t1Var.hashType_ = i10;
    }

    static void S9(t1 t1Var) {
        t1Var.hashType_ = 0;
    }

    static void T9(t1 t1Var, int i10) {
        t1Var.curve_ = i10;
    }

    static void V9(t1 t1Var) {
        t1Var.curve_ = 0;
    }

    static void W9(t1 t1Var, int i10) {
        t1Var.encoding_ = i10;
    }

    static void Y9(t1 t1Var) {
        t1Var.encoding_ = 0;
    }

    private void Z9() {
        this.curve_ = 0;
    }

    private void aa() {
        this.encoding_ = 0;
    }

    private void ba() {
        this.hashType_ = 0;
    }

    public static t1 ca() {
        return DEFAULT_INSTANCE;
    }

    public static b da() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b ea(t1 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static t1 fa(InputStream input) throws IOException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
    }

    public static t1 ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static t1 ha(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
    }

    public static t1 ia(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static t1 ja(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
    }

    public static t1 ka(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static t1 la(InputStream input) throws IOException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
    }

    public static t1 ma(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static t1 na(ByteBuffer data) throws InvalidProtocolBufferException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
    }

    public static t1 oa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static t1 pa(byte[] data) throws InvalidProtocolBufferException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
    }

    public static t1 qa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (t1) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.f3<t1> ra() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sa(u2 value) {
        this.curve_ = value.getNumber();
    }

    private void ta(int value) {
        this.curve_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua(z1 value) {
        this.encoding_ = value.getNumber();
    }

    private void va(int value) {
        this.encoding_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wa(x2 value) {
        this.hashType_ = value.getNumber();
    }

    private void xa(int value) {
        this.hashType_ = value;
    }

    @Override // com.google.crypto.tink.proto.u1
    public z1 I3() {
        z1 z1VarA = z1.a(this.encoding_);
        return z1VarA == null ? z1.UNRECOGNIZED : z1VarA;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a N1() {
        return N1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        com.google.crypto.tink.shaded.protobuf.f3 cVar;
        a aVar = null;
        switch (a.f86659a[method.ordinal()]) {
            case 1:
                return new t1();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"hashType_", "curve_", "encoding_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.f3<t1> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (t1.class) {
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

    @Override // com.google.crypto.tink.proto.u1
    public x2 X0() {
        x2 x2VarA = x2.a(this.hashType_);
        return x2VarA == null ? x2.UNRECOGNIZED : x2VarA;
    }

    @Override // com.google.crypto.tink.proto.u1
    public int f2() {
        return this.hashType_;
    }

    @Override // com.google.crypto.tink.proto.u1
    public u2 f7() {
        u2 u2VarA = u2.a(this.curve_);
        return u2VarA == null ? u2.UNRECOGNIZED : u2VarA;
    }

    @Override // com.google.crypto.tink.proto.u1
    public int j4() {
        return this.curve_;
    }

    @Override // com.google.crypto.tink.proto.u1
    public int t2() {
        return this.encoding_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a u1() {
        return u1();
    }
}