package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: DoubleValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends i1<d0, b> implements e0 {
    private static final d0 DEFAULT_INSTANCE;
    private static volatile d3<d0> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private double value_;

    /* JADX INFO: compiled from: DoubleValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44846a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44846a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44846a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44846a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44846a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44846a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44846a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44846a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: DoubleValue.java */
    public static final class b extends i1.b<d0, b> implements e0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.e0
        public double getValue() {
            return ((d0) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            d0.D2((d0) this.f44872b);
            return this;
        }

        public b m1(double d10) {
            S0();
            d0.C2((d0) this.f44872b, d10);
            return this;
        }

        private b() {
            super(d0.DEFAULT_INSTANCE);
        }
    }

    static {
        d0 d0Var = new d0();
        DEFAULT_INSTANCE = d0Var;
        i1.z2(d0.class, d0Var);
    }

    private d0() {
    }

    static void C2(d0 d0Var, double d10) {
        d0Var.value_ = d10;
    }

    static void D2(d0 d0Var) {
        d0Var.value_ = 0.0d;
    }

    private void E2() {
        this.value_ = 0.0d;
    }

    public static d0 F2() {
        return DEFAULT_INSTANCE;
    }

    public static b G2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b H2(d0 d0Var) {
        return DEFAULT_INSTANCE.l0(d0Var);
    }

    public static d0 I2(double d10) {
        b bVarG2 = G2();
        bVarG2.m1(d10);
        return bVarG2.build();
    }

    public static d0 J2(InputStream inputStream) throws IOException {
        return (d0) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static d0 K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (d0) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static d0 L2(w wVar) throws InvalidProtocolBufferException {
        return (d0) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static d0 M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (d0) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static d0 N2(z zVar) throws IOException {
        return (d0) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static d0 O2(z zVar, s0 s0Var) throws IOException {
        return (d0) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static d0 P2(InputStream inputStream) throws IOException {
        return (d0) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static d0 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (d0) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static d0 R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (d0) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static d0 S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (d0) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static d0 T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (d0) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static d0 U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (d0) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<d0> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    private void W2(double d10) {
        this.value_ = d10;
    }

    @Override // androidx.datastore.preferences.protobuf.e0
    public double getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44846a[iVar.ordinal()]) {
            case 1:
                return new d0();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<d0> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (d0.class) {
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