package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.f;
import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b3 extends i1<b3, b> implements c3 {
    private static final b3 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile d3<b3> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String name_ = "";
    private f value_;

    /* JADX INFO: compiled from: Option.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44819a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44819a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44819a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44819a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44819a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44819a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44819a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44819a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Option.java */
    public static final class b extends i1.b<b3, b> implements c3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b E1(f fVar) {
            S0();
            ((b3) this.f44872b).f3(fVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.c3
        public w b() {
            return ((b3) this.f44872b).b();
        }

        @Override // androidx.datastore.preferences.protobuf.c3
        public String getName() {
            return ((b3) this.f44872b).getName();
        }

        @Override // androidx.datastore.preferences.protobuf.c3
        public f getValue() {
            return ((b3) this.f44872b).getValue();
        }

        public b l1() {
            S0();
            ((b3) this.f44872b).J2();
            return this;
        }

        public b m1() {
            S0();
            b3.I2((b3) this.f44872b);
            return this;
        }

        public b o1(f fVar) {
            S0();
            ((b3) this.f44872b).M2(fVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.c3
        public boolean r0() {
            return ((b3) this.f44872b).r0();
        }

        public b s1(String str) {
            S0();
            ((b3) this.f44872b).c3(str);
            return this;
        }

        public b v1(w wVar) {
            S0();
            ((b3) this.f44872b).d3(wVar);
            return this;
        }

        public b x1(f.b bVar) {
            S0();
            ((b3) this.f44872b).e3(bVar);
            return this;
        }

        private b() {
            super(b3.DEFAULT_INSTANCE);
        }
    }

    static {
        b3 b3Var = new b3();
        DEFAULT_INSTANCE = b3Var;
        i1.z2(b3.class, b3Var);
    }

    private b3() {
    }

    static void I2(b3 b3Var) {
        b3Var.value_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J2() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    private void K2() {
        this.value_ = null;
    }

    public static b3 L2() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2(f fVar) {
        fVar.getClass();
        f fVar2 = this.value_;
        if (fVar2 == null || fVar2 == f.J2()) {
            this.value_ = fVar;
            return;
        }
        f.b bVarL2 = f.L2(this.value_);
        bVarL2.Y0(fVar);
        this.value_ = bVarL2.J1();
    }

    public static b N2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b O2(b3 b3Var) {
        return DEFAULT_INSTANCE.l0(b3Var);
    }

    public static b3 P2(InputStream inputStream) throws IOException {
        return (b3) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static b3 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (b3) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static b3 R2(w wVar) throws InvalidProtocolBufferException {
        return (b3) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static b3 S2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (b3) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static b3 T2(z zVar) throws IOException {
        return (b3) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static b3 U2(z zVar, s0 s0Var) throws IOException {
        return (b3) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static b3 V2(InputStream inputStream) throws IOException {
        return (b3) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static b3 W2(InputStream inputStream, s0 s0Var) throws IOException {
        return (b3) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static b3 X2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (b3) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static b3 Y2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (b3) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static b3 Z2(byte[] bArr) throws InvalidProtocolBufferException {
        return (b3) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static b3 a3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (b3) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<b3> b3() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.name_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3(f.b bVar) {
        this.value_ = bVar.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f3(f fVar) {
        fVar.getClass();
        this.value_ = fVar;
    }

    @Override // androidx.datastore.preferences.protobuf.c3
    public w b() {
        return w.z(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.c3
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.c3
    public f getValue() {
        f fVar = this.value_;
        return fVar == null ? f.J2() : fVar;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44819a[iVar.ordinal()]) {
            case 1:
                return new b3();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"name_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<b3> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (b3.class) {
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

    @Override // androidx.datastore.preferences.protobuf.c3
    public boolean r0() {
        return this.value_ != null;
    }
}