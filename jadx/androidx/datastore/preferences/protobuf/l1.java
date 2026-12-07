package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Int64Value.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l1 extends i1<l1, b> implements m1 {
    private static final l1 DEFAULT_INSTANCE;
    private static volatile d3<l1> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    /* JADX INFO: compiled from: Int64Value.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44909a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44909a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44909a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44909a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44909a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44909a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44909a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44909a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Int64Value.java */
    public static final class b extends i1.b<l1, b> implements m1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.m1
        public long getValue() {
            return ((l1) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            l1.D2((l1) this.f44872b);
            return this;
        }

        public b m1(long j10) {
            S0();
            l1.C2((l1) this.f44872b, j10);
            return this;
        }

        private b() {
            super(l1.DEFAULT_INSTANCE);
        }
    }

    static {
        l1 l1Var = new l1();
        DEFAULT_INSTANCE = l1Var;
        i1.z2(l1.class, l1Var);
    }

    private l1() {
    }

    static void C2(l1 l1Var, long j10) {
        l1Var.value_ = j10;
    }

    static void D2(l1 l1Var) {
        l1Var.value_ = 0L;
    }

    private void E2() {
        this.value_ = 0L;
    }

    public static l1 F2() {
        return DEFAULT_INSTANCE;
    }

    public static b G2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b H2(l1 l1Var) {
        return (b) DEFAULT_INSTANCE.l0(l1Var);
    }

    public static l1 I2(long j10) {
        b bVarG2 = G2();
        bVarG2.m1(j10);
        return (l1) bVarG2.build();
    }

    public static l1 J2(InputStream inputStream) throws IOException {
        return (l1) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static l1 K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (l1) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static l1 L2(w wVar) throws InvalidProtocolBufferException {
        return (l1) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static l1 M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (l1) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static l1 N2(z zVar) throws IOException {
        return (l1) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static l1 O2(z zVar, s0 s0Var) throws IOException {
        return (l1) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static l1 P2(InputStream inputStream) throws IOException {
        return (l1) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static l1 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (l1) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static l1 R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (l1) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static l1 S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (l1) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static l1 T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (l1) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static l1 U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (l1) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<l1> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    private void W2(long j10) {
        this.value_ = j10;
    }

    @Override // androidx.datastore.preferences.protobuf.m1
    public long getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44909a[iVar.ordinal()]) {
            case 1:
                return new l1();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<l1> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (l1.class) {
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