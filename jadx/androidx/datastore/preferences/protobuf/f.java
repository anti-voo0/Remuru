package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Any.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends i1<f, b> implements g {
    private static final f DEFAULT_INSTANCE;
    private static volatile d3<f> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = "";
    private w value_ = w.f45174e;

    /* JADX INFO: compiled from: Any.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44855a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44855a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44855a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44855a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44855a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44855a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44855a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44855a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Any.java */
    public static final class b extends i1.b<f, b> implements g {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public w getValue() {
            return ((f) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            ((f) this.f44872b).H2();
            return this;
        }

        public b m1() {
            S0();
            ((f) this.f44872b).I2();
            return this;
        }

        public b o1(String str) {
            S0();
            ((f) this.f44872b).Z2(str);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public w q() {
            return ((f) this.f44872b).q();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String r() {
            return ((f) this.f44872b).r();
        }

        public b s1(w wVar) {
            S0();
            ((f) this.f44872b).a3(wVar);
            return this;
        }

        public b v1(w wVar) {
            S0();
            ((f) this.f44872b).b3(wVar);
            return this;
        }

        private b() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        i1.z2(f.class, fVar);
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H2() {
        this.typeUrl_ = DEFAULT_INSTANCE.typeUrl_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I2() {
        this.value_ = DEFAULT_INSTANCE.value_;
    }

    public static f J2() {
        return DEFAULT_INSTANCE;
    }

    public static b K2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b L2(f fVar) {
        return DEFAULT_INSTANCE.l0(fVar);
    }

    public static f M2(InputStream inputStream) throws IOException {
        return (f) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static f N2(InputStream inputStream, s0 s0Var) throws IOException {
        return (f) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f O2(w wVar) throws InvalidProtocolBufferException {
        return (f) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static f P2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (f) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static f Q2(z zVar) throws IOException {
        return (f) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static f R2(z zVar, s0 s0Var) throws IOException {
        return (f) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static f S2(InputStream inputStream) throws IOException {
        return (f) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static f T2(InputStream inputStream, s0 s0Var) throws IOException {
        return (f) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f U2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f V2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (f) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static f W2(byte[] bArr) throws InvalidProtocolBufferException {
        return (f) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static f X2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (f) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<f> Y2() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.typeUrl_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3(w wVar) {
        wVar.getClass();
        this.value_ = wVar;
    }

    @Override // androidx.datastore.preferences.protobuf.g
    public w getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.g
    public w q() {
        return w.z(this.typeUrl_);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44855a[iVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<f> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (f.class) {
                    try {
                        cVar = PARSER;
                        if (cVar == null) {
                            cVar = new i1.c(DEFAULT_INSTANCE);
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

    @Override // androidx.datastore.preferences.protobuf.g
    public String r() {
        return this.typeUrl_;
    }
}