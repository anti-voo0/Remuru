package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: UInt64Value.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k4 extends i1<k4, b> implements l4 {
    private static final k4 DEFAULT_INSTANCE;
    private static volatile d3<k4> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    /* JADX INFO: compiled from: UInt64Value.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44902a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44902a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44902a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44902a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44902a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44902a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44902a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44902a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: UInt64Value.java */
    public static final class b extends i1.b<k4, b> implements l4 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.l4
        public long getValue() {
            return ((k4) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            k4.D2((k4) this.f44872b);
            return this;
        }

        public b m1(long j10) {
            S0();
            k4.C2((k4) this.f44872b, j10);
            return this;
        }

        private b() {
            super(k4.DEFAULT_INSTANCE);
        }
    }

    static {
        k4 k4Var = new k4();
        DEFAULT_INSTANCE = k4Var;
        i1.z2(k4.class, k4Var);
    }

    private k4() {
    }

    static void C2(k4 k4Var, long j10) {
        k4Var.value_ = j10;
    }

    static void D2(k4 k4Var) {
        k4Var.value_ = 0L;
    }

    private void E2() {
        this.value_ = 0L;
    }

    public static k4 F2() {
        return DEFAULT_INSTANCE;
    }

    public static b G2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b H2(k4 k4Var) {
        return (b) DEFAULT_INSTANCE.l0(k4Var);
    }

    public static k4 I2(long j10) {
        b bVarG2 = G2();
        bVarG2.m1(j10);
        return (k4) bVarG2.build();
    }

    public static k4 J2(InputStream inputStream) throws IOException {
        return (k4) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static k4 K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (k4) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static k4 L2(w wVar) throws InvalidProtocolBufferException {
        return (k4) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static k4 M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (k4) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static k4 N2(z zVar) throws IOException {
        return (k4) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static k4 O2(z zVar, s0 s0Var) throws IOException {
        return (k4) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static k4 P2(InputStream inputStream) throws IOException {
        return (k4) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static k4 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (k4) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static k4 R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (k4) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static k4 S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (k4) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static k4 T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (k4) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static k4 U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (k4) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<k4> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    private void W2(long j10) {
        this.value_ = j10;
    }

    @Override // androidx.datastore.preferences.protobuf.l4
    public long getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44902a[iVar.ordinal()]) {
            case 1:
                return new k4();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0003", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<k4> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (k4.class) {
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