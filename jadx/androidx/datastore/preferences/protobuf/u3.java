package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: StringValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class u3 extends i1<u3, b> implements v3 {
    private static final u3 DEFAULT_INSTANCE;
    private static volatile d3<u3> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

    /* JADX INFO: compiled from: StringValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45147a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45147a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45147a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45147a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45147a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45147a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45147a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45147a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: StringValue.java */
    public static final class b extends i1.b<u3, b> implements v3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.v3
        public String getValue() {
            return ((u3) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            ((u3) this.f44872b).F2();
            return this;
        }

        public b m1(String str) {
            S0();
            ((u3) this.f44872b).X2(str);
            return this;
        }

        public b o1(w wVar) {
            S0();
            ((u3) this.f44872b).Y2(wVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.v3
        public w x() {
            return ((u3) this.f44872b).x();
        }

        private b() {
            super(u3.DEFAULT_INSTANCE);
        }
    }

    static {
        u3 u3Var = new u3();
        DEFAULT_INSTANCE = u3Var;
        i1.z2(u3.class, u3Var);
    }

    private u3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F2() {
        this.value_ = DEFAULT_INSTANCE.value_;
    }

    public static u3 G2() {
        return DEFAULT_INSTANCE;
    }

    public static b H2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b I2(u3 u3Var) {
        return (b) DEFAULT_INSTANCE.l0(u3Var);
    }

    public static u3 J2(String str) {
        b bVarH2 = H2();
        bVarH2.m1(str);
        return (u3) bVarH2.build();
    }

    public static u3 K2(InputStream inputStream) throws IOException {
        return (u3) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static u3 L2(InputStream inputStream, s0 s0Var) throws IOException {
        return (u3) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static u3 M2(w wVar) throws InvalidProtocolBufferException {
        return (u3) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static u3 N2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (u3) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static u3 O2(z zVar) throws IOException {
        return (u3) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static u3 P2(z zVar, s0 s0Var) throws IOException {
        return (u3) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static u3 Q2(InputStream inputStream) throws IOException {
        return (u3) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static u3 R2(InputStream inputStream, s0 s0Var) throws IOException {
        return (u3) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static u3 S2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (u3) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static u3 T2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (u3) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static u3 U2(byte[] bArr) throws InvalidProtocolBufferException {
        return (u3) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static u3 V2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (u3) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<u3> W2() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2(String str) {
        str.getClass();
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y2(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.value_ = wVar.s0(p1.f45010a);
    }

    @Override // androidx.datastore.preferences.protobuf.v3
    public String getValue() {
        return this.value_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45147a[iVar.ordinal()]) {
            case 1:
                return new u3();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<u3> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (u3.class) {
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

    @Override // androidx.datastore.preferences.protobuf.v3
    public w x() {
        return w.z(this.value_);
    }
}