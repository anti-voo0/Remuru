package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BytesValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends i1<x, b> implements y {
    private static final x DEFAULT_INSTANCE;
    private static volatile d3<x> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private w value_ = w.f45174e;

    /* JADX INFO: compiled from: BytesValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45203a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45203a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45203a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45203a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45203a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45203a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45203a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45203a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: BytesValue.java */
    public static final class b extends i1.b<x, b> implements y {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.y
        public w getValue() {
            return ((x) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            ((x) this.f44872b).E2();
            return this;
        }

        public b m1(w wVar) {
            S0();
            ((x) this.f44872b).W2(wVar);
            return this;
        }

        private b() {
            super(x.DEFAULT_INSTANCE);
        }
    }

    static {
        x xVar = new x();
        DEFAULT_INSTANCE = xVar;
        i1.z2(x.class, xVar);
    }

    private x() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E2() {
        this.value_ = DEFAULT_INSTANCE.value_;
    }

    public static x F2() {
        return DEFAULT_INSTANCE;
    }

    public static b G2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b H2(x xVar) {
        return (b) DEFAULT_INSTANCE.l0(xVar);
    }

    public static x I2(w wVar) {
        b bVarG2 = G2();
        bVarG2.m1(wVar);
        return (x) bVarG2.build();
    }

    public static x J2(InputStream inputStream) throws IOException {
        return (x) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static x K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (x) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static x L2(w wVar) throws InvalidProtocolBufferException {
        return (x) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static x M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (x) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static x N2(z zVar) throws IOException {
        return (x) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static x O2(z zVar, s0 s0Var) throws IOException {
        return (x) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static x P2(InputStream inputStream) throws IOException {
        return (x) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static x Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (x) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static x R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (x) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static x S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (x) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static x T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (x) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static x U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (x) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<x> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W2(w wVar) {
        wVar.getClass();
        this.value_ = wVar;
    }

    @Override // androidx.datastore.preferences.protobuf.y
    public w getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45203a[iVar.ordinal()]) {
            case 1:
                return new x();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<x> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (x.class) {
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