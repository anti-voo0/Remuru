package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Duration.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends i1<f0, b> implements g0 {
    private static final f0 DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile d3<f0> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    /* JADX INFO: compiled from: Duration.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44856a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44856a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44856a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44856a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44856a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44856a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44856a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44856a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Duration.java */
    public static final class b extends i1.b<f0, b> implements g0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.g0
        public int D() {
            return ((f0) this.f44872b).D();
        }

        @Override // androidx.datastore.preferences.protobuf.g0
        public long M() {
            return ((f0) this.f44872b).M();
        }

        public b l1() {
            S0();
            f0.F2((f0) this.f44872b);
            return this;
        }

        public b m1() {
            S0();
            f0.D2((f0) this.f44872b);
            return this;
        }

        public b o1(int i10) {
            S0();
            f0.E2((f0) this.f44872b, i10);
            return this;
        }

        public b s1(long j10) {
            S0();
            f0.C2((f0) this.f44872b, j10);
            return this;
        }

        private b() {
            super(f0.DEFAULT_INSTANCE);
        }
    }

    static {
        f0 f0Var = new f0();
        DEFAULT_INSTANCE = f0Var;
        i1.z2(f0.class, f0Var);
    }

    private f0() {
    }

    static void C2(f0 f0Var, long j10) {
        f0Var.seconds_ = j10;
    }

    static void D2(f0 f0Var) {
        f0Var.seconds_ = 0L;
    }

    static void E2(f0 f0Var, int i10) {
        f0Var.nanos_ = i10;
    }

    static void F2(f0 f0Var) {
        f0Var.nanos_ = 0;
    }

    private void G2() {
        this.nanos_ = 0;
    }

    private void H2() {
        this.seconds_ = 0L;
    }

    public static f0 I2() {
        return DEFAULT_INSTANCE;
    }

    public static b J2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b K2(f0 f0Var) {
        return DEFAULT_INSTANCE.l0(f0Var);
    }

    public static f0 L2(InputStream inputStream) throws IOException {
        return (f0) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static f0 M2(InputStream inputStream, s0 s0Var) throws IOException {
        return (f0) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f0 N2(w wVar) throws InvalidProtocolBufferException {
        return (f0) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static f0 O2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (f0) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static f0 P2(z zVar) throws IOException {
        return (f0) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static f0 Q2(z zVar, s0 s0Var) throws IOException {
        return (f0) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static f0 R2(InputStream inputStream) throws IOException {
        return (f0) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static f0 S2(InputStream inputStream, s0 s0Var) throws IOException {
        return (f0) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f0 T2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f0) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f0 U2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (f0) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static f0 V2(byte[] bArr) throws InvalidProtocolBufferException {
        return (f0) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static f0 W2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (f0) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<f0> X2() {
        return DEFAULT_INSTANCE.p2();
    }

    private void Y2(int i10) {
        this.nanos_ = i10;
    }

    private void Z2(long j10) {
        this.seconds_ = j10;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public int D() {
        return this.nanos_;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public long M() {
        return this.seconds_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44856a[iVar.ordinal()]) {
            case 1:
                return new f0();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<f0> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (f0.class) {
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