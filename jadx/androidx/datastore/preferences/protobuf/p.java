package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BoolValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends i1<p, b> implements q {
    private static final p DEFAULT_INSTANCE;
    private static volatile d3<p> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private boolean value_;

    /* JADX INFO: compiled from: BoolValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45009a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45009a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45009a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45009a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45009a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45009a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45009a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45009a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: BoolValue.java */
    public static final class b extends i1.b<p, b> implements q {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.q
        public boolean getValue() {
            return ((p) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            p.D2((p) this.f44872b);
            return this;
        }

        public b m1(boolean z10) {
            S0();
            p.C2((p) this.f44872b, z10);
            return this;
        }

        private b() {
            super(p.DEFAULT_INSTANCE);
        }
    }

    static {
        p pVar = new p();
        DEFAULT_INSTANCE = pVar;
        i1.z2(p.class, pVar);
    }

    private p() {
    }

    static void C2(p pVar, boolean z10) {
        pVar.value_ = z10;
    }

    static void D2(p pVar) {
        pVar.value_ = false;
    }

    private void E2() {
        this.value_ = false;
    }

    public static p F2() {
        return DEFAULT_INSTANCE;
    }

    public static b G2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b H2(p pVar) {
        return (b) DEFAULT_INSTANCE.l0(pVar);
    }

    public static p I2(boolean z10) {
        b bVarG2 = G2();
        bVarG2.m1(z10);
        return (p) bVarG2.build();
    }

    public static p J2(InputStream inputStream) throws IOException {
        return (p) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static p K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (p) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static p L2(w wVar) throws InvalidProtocolBufferException {
        return (p) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static p M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (p) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static p N2(z zVar) throws IOException {
        return (p) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static p O2(z zVar, s0 s0Var) throws IOException {
        return (p) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static p P2(InputStream inputStream) throws IOException {
        return (p) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static p Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (p) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static p R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (p) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static p S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (p) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static p T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (p) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static p U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (p) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<p> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    private void W2(boolean z10) {
        this.value_ = z10;
    }

    @Override // androidx.datastore.preferences.protobuf.q
    public boolean getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45009a[iVar.ordinal()]) {
            case 1:
                return new p();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<p> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (p.class) {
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