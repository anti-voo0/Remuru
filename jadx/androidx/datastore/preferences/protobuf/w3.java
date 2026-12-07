package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Struct.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w3 extends i1<w3, b> implements x3 {
    private static final w3 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile d3<w3> PARSER;
    private c2<String, s4> fields_ = c2.g();

    /* JADX INFO: compiled from: Struct.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45201a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45201a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45201a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45201a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45201a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45201a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45201a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45201a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Struct.java */
    public static final class b extends i1.b<w3, b> implements x3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.x3
        @Deprecated
        public Map<String, s4> I1() {
            return d1();
        }

        @Override // androidx.datastore.preferences.protobuf.x3
        public int J() {
            return ((w3) this.f44872b).d1().size();
        }

        @Override // androidx.datastore.preferences.protobuf.x3
        public boolean Y1(String str) {
            str.getClass();
            return ((w3) this.f44872b).d1().containsKey(str);
        }

        @Override // androidx.datastore.preferences.protobuf.x3
        public s4 Z1(String str, s4 s4Var) {
            str.getClass();
            Map<String, s4> mapD1 = ((w3) this.f44872b).d1();
            return mapD1.containsKey(str) ? mapD1.get(str) : s4Var;
        }

        @Override // androidx.datastore.preferences.protobuf.x3
        public Map<String, s4> d1() {
            return Collections.unmodifiableMap(((w3) this.f44872b).d1());
        }

        public b l1() {
            S0();
            ((c2) w3.C2((w3) this.f44872b)).clear();
            return this;
        }

        public b m1(Map<String, s4> map) {
            S0();
            ((c2) w3.C2((w3) this.f44872b)).putAll(map);
            return this;
        }

        public b o1(String str, s4 s4Var) {
            str.getClass();
            s4Var.getClass();
            S0();
            ((c2) w3.C2((w3) this.f44872b)).put(str, s4Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.x3
        public s4 r1(String str) {
            str.getClass();
            Map<String, s4> mapD1 = ((w3) this.f44872b).d1();
            if (mapD1.containsKey(str)) {
                return mapD1.get(str);
            }
            throw new IllegalArgumentException();
        }

        public b s1(String str) {
            str.getClass();
            S0();
            ((c2) w3.C2((w3) this.f44872b)).remove(str);
            return this;
        }

        private b() {
            super(w3.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Struct.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b2<String, s4> f45202a = b2.f(u4.b.STRING, "", u4.b.MESSAGE, s4.c3());

        private c() {
        }
    }

    static {
        w3 w3Var = new w3();
        DEFAULT_INSTANCE = w3Var;
        i1.z2(w3.class, w3Var);
    }

    private w3() {
    }

    static Map C2(w3 w3Var) {
        return w3Var.G2();
    }

    public static w3 D2() {
        return DEFAULT_INSTANCE;
    }

    private Map<String, s4> E2() {
        return G2();
    }

    private c2<String, s4> F2() {
        return this.fields_;
    }

    private c2<String, s4> G2() {
        if (!this.fields_.k()) {
            this.fields_ = this.fields_.n();
        }
        return this.fields_;
    }

    public static b H2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b I2(w3 w3Var) {
        return (b) DEFAULT_INSTANCE.l0(w3Var);
    }

    public static w3 J2(InputStream inputStream) throws IOException {
        return (w3) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static w3 K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (w3) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static w3 L2(w wVar) throws InvalidProtocolBufferException {
        return (w3) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static w3 M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (w3) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static w3 N2(z zVar) throws IOException {
        return (w3) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static w3 O2(z zVar, s0 s0Var) throws IOException {
        return (w3) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static w3 P2(InputStream inputStream) throws IOException {
        return (w3) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static w3 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (w3) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static w3 R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (w3) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static w3 S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (w3) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static w3 T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (w3) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static w3 U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (w3) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<w3> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    @Override // androidx.datastore.preferences.protobuf.x3
    @Deprecated
    public Map<String, s4> I1() {
        return Collections.unmodifiableMap(this.fields_);
    }

    @Override // androidx.datastore.preferences.protobuf.x3
    public int J() {
        return this.fields_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.x3
    public boolean Y1(String str) {
        str.getClass();
        return this.fields_.containsKey(str);
    }

    @Override // androidx.datastore.preferences.protobuf.x3
    public s4 Z1(String str, s4 s4Var) {
        str.getClass();
        c2<String, s4> c2Var = this.fields_;
        return c2Var.containsKey(str) ? c2Var.get(str) : s4Var;
    }

    @Override // androidx.datastore.preferences.protobuf.x3
    public Map<String, s4> d1() {
        return Collections.unmodifiableMap(this.fields_);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45201a[iVar.ordinal()]) {
            case 1:
                return new w3();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.f45202a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<w3> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (w3.class) {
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

    @Override // androidx.datastore.preferences.protobuf.x3
    public s4 r1(String str) {
        str.getClass();
        c2<String, s4> c2Var = this.fields_;
        if (c2Var.containsKey(str)) {
            return c2Var.get(str);
        }
        throw new IllegalArgumentException();
    }
}