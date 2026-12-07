package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Int32Value.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends i1<j1, b> implements k1 {
    private static final j1 DEFAULT_INSTANCE;
    private static volatile d3<j1> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;

    /* JADX INFO: compiled from: Int32Value.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44893a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44893a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44893a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44893a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44893a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44893a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44893a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44893a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Int32Value.java */
    public static final class b extends i1.b<j1, b> implements k1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.k1
        public int getValue() {
            return ((j1) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            j1.D2((j1) this.f44872b);
            return this;
        }

        public b m1(int i10) {
            S0();
            j1.C2((j1) this.f44872b, i10);
            return this;
        }

        private b() {
            super(j1.DEFAULT_INSTANCE);
        }
    }

    static {
        j1 j1Var = new j1();
        DEFAULT_INSTANCE = j1Var;
        i1.z2(j1.class, j1Var);
    }

    private j1() {
    }

    static void C2(j1 j1Var, int i10) {
        j1Var.value_ = i10;
    }

    static void D2(j1 j1Var) {
        j1Var.value_ = 0;
    }

    private void E2() {
        this.value_ = 0;
    }

    public static j1 F2() {
        return DEFAULT_INSTANCE;
    }

    public static b G2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b H2(j1 j1Var) {
        return (b) DEFAULT_INSTANCE.l0(j1Var);
    }

    public static j1 I2(int i10) {
        b bVarG2 = G2();
        bVarG2.m1(i10);
        return (j1) bVarG2.build();
    }

    public static j1 J2(InputStream inputStream) throws IOException {
        return (j1) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static j1 K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (j1) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static j1 L2(w wVar) throws InvalidProtocolBufferException {
        return (j1) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static j1 M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (j1) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static j1 N2(z zVar) throws IOException {
        return (j1) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static j1 O2(z zVar, s0 s0Var) throws IOException {
        return (j1) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static j1 P2(InputStream inputStream) throws IOException {
        return (j1) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static j1 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (j1) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static j1 R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (j1) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static j1 S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (j1) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static j1 T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (j1) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static j1 U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (j1) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<j1> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    private void W2(int i10) {
        this.value_ = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.k1
    public int getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44893a[iVar.ordinal()]) {
            case 1:
                return new j1();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<j1> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (j1.class) {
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