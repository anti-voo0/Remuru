package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: FloatValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 extends i1<f1, b> implements g1 {
    private static final f1 DEFAULT_INSTANCE;
    private static volatile d3<f1> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private float value_;

    /* JADX INFO: compiled from: FloatValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44857a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44857a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44857a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44857a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44857a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44857a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44857a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44857a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: FloatValue.java */
    public static final class b extends i1.b<f1, b> implements g1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.g1
        public float getValue() {
            return ((f1) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            f1.D2((f1) this.f44872b);
            return this;
        }

        public b m1(float f10) {
            S0();
            f1.C2((f1) this.f44872b, f10);
            return this;
        }

        private b() {
            super(f1.DEFAULT_INSTANCE);
        }
    }

    static {
        f1 f1Var = new f1();
        DEFAULT_INSTANCE = f1Var;
        i1.z2(f1.class, f1Var);
    }

    private f1() {
    }

    static void C2(f1 f1Var, float f10) {
        f1Var.value_ = f10;
    }

    static void D2(f1 f1Var) {
        f1Var.value_ = 0.0f;
    }

    private void E2() {
        this.value_ = 0.0f;
    }

    public static f1 F2() {
        return DEFAULT_INSTANCE;
    }

    public static b G2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b H2(f1 f1Var) {
        return DEFAULT_INSTANCE.l0(f1Var);
    }

    public static f1 I2(float f10) {
        b bVarG2 = G2();
        bVarG2.m1(f10);
        return bVarG2.build();
    }

    public static f1 J2(InputStream inputStream) throws IOException {
        return (f1) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static f1 K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (f1) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f1 L2(w wVar) throws InvalidProtocolBufferException {
        return (f1) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static f1 M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (f1) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static f1 N2(z zVar) throws IOException {
        return (f1) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static f1 O2(z zVar, s0 s0Var) throws IOException {
        return (f1) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static f1 P2(InputStream inputStream) throws IOException {
        return (f1) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static f1 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (f1) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f1 R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f1) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f1 S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (f1) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static f1 T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (f1) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static f1 U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (f1) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<f1> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    private void W2(float f10) {
        this.value_ = f10;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public float getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44857a[iVar.ordinal()]) {
            case 1:
                return new f1();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<f1> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (f1.class) {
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
}