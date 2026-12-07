package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.b2;
import androidx.datastore.preferences.protobuf.c2;
import androidx.datastore.preferences.protobuf.d3;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.j2;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.u4;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PreferencesProto.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: compiled from: PreferencesProto.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44746a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44746a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44746a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44746a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44746a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44746a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44746a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44746a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class b extends i1<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        private static volatile d3<b> PARSER = null;
        public static final int PREFERENCES_FIELD_NUMBER = 1;
        private c2<String, f> preferences_ = c2.g();

        /* JADX INFO: compiled from: PreferencesProto.java */
        public static final class a extends i1.b<b, a> implements c {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // androidx.datastore.preferences.e.c
            public boolean B(String str) {
                str.getClass();
                return ((b) this.f44872b).W().containsKey(str);
            }

            @Override // androidx.datastore.preferences.e.c
            @Deprecated
            public Map<String, f> S() {
                return W();
            }

            @Override // androidx.datastore.preferences.e.c
            public Map<String, f> W() {
                return Collections.unmodifiableMap(((b) this.f44872b).W());
            }

            @Override // androidx.datastore.preferences.e.c
            public int c() {
                return ((b) this.f44872b).W().size();
            }

            public a l1() {
                S0();
                ((c2) b.C2((b) this.f44872b)).clear();
                return this;
            }

            public a m1(Map<String, f> map) {
                S0();
                ((c2) b.C2((b) this.f44872b)).putAll(map);
                return this;
            }

            @Override // androidx.datastore.preferences.e.c
            public f o(String str, f fVar) {
                str.getClass();
                Map<String, f> mapW = ((b) this.f44872b).W();
                return mapW.containsKey(str) ? mapW.get(str) : fVar;
            }

            public a o1(String str, f fVar) {
                str.getClass();
                fVar.getClass();
                S0();
                ((c2) b.C2((b) this.f44872b)).put(str, fVar);
                return this;
            }

            public a s1(String str) {
                str.getClass();
                S0();
                ((c2) b.C2((b) this.f44872b)).remove(str);
                return this;
            }

            @Override // androidx.datastore.preferences.e.c
            public f u(String str) {
                str.getClass();
                Map<String, f> mapW = ((b) this.f44872b).W();
                if (mapW.containsKey(str)) {
                    return mapW.get(str);
                }
                throw new IllegalArgumentException();
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PreferencesProto.java */
        private static final class C0390b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final b2<String, f> f44747a = b2.f(u4.b.STRING, "", u4.b.MESSAGE, f.c3());

            private C0390b() {
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            i1.z2(b.class, bVar);
        }

        private b() {
        }

        static Map C2(b bVar) {
            return bVar.F2();
        }

        public static b D2() {
            return DEFAULT_INSTANCE;
        }

        private Map<String, f> E2() {
            return F2();
        }

        private c2<String, f> F2() {
            if (!this.preferences_.k()) {
                this.preferences_ = this.preferences_.n();
            }
            return this.preferences_;
        }

        private c2<String, f> G2() {
            return this.preferences_;
        }

        public static a H2() {
            return DEFAULT_INSTANCE.j0();
        }

        public static a I2(b bVar) {
            return DEFAULT_INSTANCE.l0(bVar);
        }

        public static b J2(InputStream inputStream) throws IOException {
            return (b) i1.L1(DEFAULT_INSTANCE, inputStream);
        }

        public static b K2(InputStream inputStream, s0 s0Var) throws IOException {
            return (b) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
        }

        public static b L2(w wVar) throws InvalidProtocolBufferException {
            return (b) i1.T1(DEFAULT_INSTANCE, wVar);
        }

        public static b M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
            return (b) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
        }

        public static b N2(z zVar) throws IOException {
            return (b) i1.V1(DEFAULT_INSTANCE, zVar);
        }

        public static b O2(z zVar, s0 s0Var) throws IOException {
            return (b) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
        }

        public static b P2(InputStream inputStream) throws IOException {
            return (b) i1.d2(DEFAULT_INSTANCE, inputStream);
        }

        public static b Q2(InputStream inputStream, s0 s0Var) throws IOException {
            return (b) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
        }

        public static b R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (b) i1.f2(DEFAULT_INSTANCE, byteBuffer);
        }

        public static b S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
            return (b) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
        }

        public static b T2(byte[] bArr) throws InvalidProtocolBufferException {
            return (b) i1.l2(DEFAULT_INSTANCE, bArr);
        }

        public static b U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
            return (b) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
        }

        public static d3<b> V2() {
            return DEFAULT_INSTANCE.p2();
        }

        @Override // androidx.datastore.preferences.e.c
        public boolean B(String str) {
            str.getClass();
            return this.preferences_.containsKey(str);
        }

        @Override // androidx.datastore.preferences.e.c
        @Deprecated
        public Map<String, f> S() {
            return Collections.unmodifiableMap(this.preferences_);
        }

        @Override // androidx.datastore.preferences.e.c
        public Map<String, f> W() {
            return Collections.unmodifiableMap(this.preferences_);
        }

        @Override // androidx.datastore.preferences.e.c
        public int c() {
            return this.preferences_.size();
        }

        @Override // androidx.datastore.preferences.e.c
        public f o(String str, f fVar) {
            str.getClass();
            c2<String, f> c2Var = this.preferences_;
            return c2Var.containsKey(str) ? c2Var.get(str) : fVar;
        }

        @Override // androidx.datastore.preferences.protobuf.i1
        protected final Object q0(i1.i iVar, Object obj, Object obj2) {
            d3 cVar;
            a aVar = null;
            switch (a.f44746a[iVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return i1.y1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", C0390b.f44747a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d3<b> d3Var = PARSER;
                    if (d3Var != null) {
                        return d3Var;
                    }
                    synchronized (b.class) {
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

        @Override // androidx.datastore.preferences.e.c
        public f u(String str) {
            str.getClass();
            c2<String, f> c2Var = this.preferences_;
            if (c2Var.containsKey(str)) {
                return c2Var.get(str);
            }
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    public interface c extends j2 {
        boolean B(String str);

        @Deprecated
        Map<String, f> S();

        Map<String, f> W();

        int c();

        f o(String str, f fVar);

        f u(String str);
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class d extends i1<d, a> implements InterfaceC0391e {
        private static final d DEFAULT_INSTANCE;
        private static volatile d3<d> PARSER = null;
        public static final int STRINGS_FIELD_NUMBER = 1;
        private p1.k<String> strings_ = i1.K0();

        /* JADX INFO: compiled from: PreferencesProto.java */
        public static final class a extends i1.b<d, a> implements InterfaceC0391e {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // androidx.datastore.preferences.e.InterfaceC0391e
            public w N(int i10) {
                return ((d) this.f44872b).N(i10);
            }

            @Override // androidx.datastore.preferences.e.InterfaceC0391e
            public String T(int i10) {
                return ((d) this.f44872b).T(i10);
            }

            public a l1(Iterable<String> iterable) {
                S0();
                ((d) this.f44872b).H2(iterable);
                return this;
            }

            @Override // androidx.datastore.preferences.e.InterfaceC0391e
            public int m() {
                return ((d) this.f44872b).m();
            }

            public a m1(String str) {
                S0();
                ((d) this.f44872b).I2(str);
                return this;
            }

            public a o1(w wVar) {
                S0();
                ((d) this.f44872b).J2(wVar);
                return this;
            }

            public a s1() {
                S0();
                ((d) this.f44872b).K2();
                return this;
            }

            @Override // androidx.datastore.preferences.e.InterfaceC0391e
            public List<String> t() {
                return Collections.unmodifiableList(((d) this.f44872b).t());
            }

            public a v1(int i10, String str) {
                S0();
                ((d) this.f44872b).c3(i10, str);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            i1.z2(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void H2(Iterable<String> iterable) {
            L2();
            androidx.datastore.preferences.protobuf.a.F(iterable, this.strings_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I2(String str) {
            str.getClass();
            L2();
            this.strings_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J2(w wVar) {
            wVar.getClass();
            L2();
            this.strings_.add(wVar.v0());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void K2() {
            this.strings_ = i1.K0();
        }

        private void L2() {
            if (this.strings_.b0()) {
                return;
            }
            this.strings_ = i1.v1(this.strings_);
        }

        public static d M2() {
            return DEFAULT_INSTANCE;
        }

        public static a N2() {
            return DEFAULT_INSTANCE.j0();
        }

        public static a O2(d dVar) {
            return DEFAULT_INSTANCE.l0(dVar);
        }

        public static d P2(InputStream inputStream) throws IOException {
            return (d) i1.L1(DEFAULT_INSTANCE, inputStream);
        }

        public static d Q2(InputStream inputStream, s0 s0Var) throws IOException {
            return (d) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
        }

        public static d R2(w wVar) throws InvalidProtocolBufferException {
            return (d) i1.T1(DEFAULT_INSTANCE, wVar);
        }

        public static d S2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
            return (d) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
        }

        public static d T2(z zVar) throws IOException {
            return (d) i1.V1(DEFAULT_INSTANCE, zVar);
        }

        public static d U2(z zVar, s0 s0Var) throws IOException {
            return (d) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
        }

        public static d V2(InputStream inputStream) throws IOException {
            return (d) i1.d2(DEFAULT_INSTANCE, inputStream);
        }

        public static d W2(InputStream inputStream, s0 s0Var) throws IOException {
            return (d) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
        }

        public static d X2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (d) i1.f2(DEFAULT_INSTANCE, byteBuffer);
        }

        public static d Y2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
            return (d) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
        }

        public static d Z2(byte[] bArr) throws InvalidProtocolBufferException {
            return (d) i1.l2(DEFAULT_INSTANCE, bArr);
        }

        public static d a3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
            return (d) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
        }

        public static d3<d> b3() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c3(int i10, String str) {
            str.getClass();
            L2();
            this.strings_.set(i10, str);
        }

        @Override // androidx.datastore.preferences.e.InterfaceC0391e
        public w N(int i10) {
            return w.z(this.strings_.get(i10));
        }

        @Override // androidx.datastore.preferences.e.InterfaceC0391e
        public String T(int i10) {
            return this.strings_.get(i10);
        }

        @Override // androidx.datastore.preferences.e.InterfaceC0391e
        public int m() {
            return this.strings_.size();
        }

        @Override // androidx.datastore.preferences.protobuf.i1
        protected final Object q0(i1.i iVar, Object obj, Object obj2) {
            d3 cVar;
            a aVar = null;
            switch (a.f44746a[iVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(aVar);
                case 3:
                    return i1.y1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d3<d> d3Var = PARSER;
                    if (d3Var != null) {
                        return d3Var;
                    }
                    synchronized (d.class) {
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

        @Override // androidx.datastore.preferences.e.InterfaceC0391e
        public List<String> t() {
            return this.strings_;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreferencesProto.java */
    public interface InterfaceC0391e extends j2 {
        w N(int i10);

        String T(int i10);

        int m();

        List<String> t();
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class f extends i1<f, a> implements g {
        public static final int BOOLEAN_FIELD_NUMBER = 1;
        private static final f DEFAULT_INSTANCE;
        public static final int DOUBLE_FIELD_NUMBER = 7;
        public static final int FLOAT_FIELD_NUMBER = 2;
        public static final int INTEGER_FIELD_NUMBER = 3;
        public static final int LONG_FIELD_NUMBER = 4;
        private static volatile d3<f> PARSER = null;
        public static final int STRING_FIELD_NUMBER = 5;
        public static final int STRING_SET_FIELD_NUMBER = 6;
        private int bitField0_;
        private int valueCase_ = 0;
        private Object value_;

        /* JADX INFO: compiled from: PreferencesProto.java */
        public static final class a extends i1.b<f, a> implements g {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // androidx.datastore.preferences.e.g
            public b C() {
                return ((f) this.f44872b).C();
            }

            @Override // androidx.datastore.preferences.e.g
            public float E() {
                return ((f) this.f44872b).E();
            }

            public a E1() {
                S0();
                ((f) this.f44872b).a3();
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean G() {
                return ((f) this.f44872b).G();
            }

            @Override // androidx.datastore.preferences.e.g
            public double H() {
                return ((f) this.f44872b).H();
            }

            public a H1() {
                S0();
                ((f) this.f44872b).b3();
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public String L() {
                return ((f) this.f44872b).L();
            }

            public a L1(d dVar) {
                S0();
                ((f) this.f44872b).d3(dVar);
                return this;
            }

            public a O1(boolean z10) {
                S0();
                ((f) this.f44872b).t3(z10);
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean P() {
                return ((f) this.f44872b).P();
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean R() {
                return ((f) this.f44872b).R();
            }

            public a T1(double d10) {
                S0();
                ((f) this.f44872b).u3(d10);
                return this;
            }

            public a U1(float f10) {
                S0();
                ((f) this.f44872b).v3(f10);
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean V() {
                return ((f) this.f44872b).V();
            }

            public a V1(int i10) {
                S0();
                ((f) this.f44872b).w3(i10);
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public w a() {
                return ((f) this.f44872b).a();
            }

            public a a2(long j10) {
                S0();
                ((f) this.f44872b).x3(j10);
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean d() {
                return ((f) this.f44872b).d();
            }

            public a d2(String str) {
                S0();
                ((f) this.f44872b).y3(str);
                return this;
            }

            public a e2(w wVar) {
                S0();
                ((f) this.f44872b).z3(wVar);
                return this;
            }

            public a f2(d.a aVar) {
                S0();
                ((f) this.f44872b).A3(aVar);
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean h() {
                return ((f) this.f44872b).h();
            }

            public a h2(d dVar) {
                S0();
                ((f) this.f44872b).B3(dVar);
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public int k() {
                return ((f) this.f44872b).k();
            }

            @Override // androidx.datastore.preferences.e.g
            public d l() {
                return ((f) this.f44872b).l();
            }

            public a l1() {
                S0();
                ((f) this.f44872b).U2();
                return this;
            }

            public a m1() {
                S0();
                ((f) this.f44872b).V2();
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public long n() {
                return ((f) this.f44872b).n();
            }

            public a o1() {
                S0();
                ((f) this.f44872b).W2();
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean p() {
                return ((f) this.f44872b).p();
            }

            public a s1() {
                S0();
                ((f) this.f44872b).X2();
                return this;
            }

            @Override // androidx.datastore.preferences.e.g
            public boolean v() {
                return ((f) this.f44872b).v();
            }

            public a v1() {
                S0();
                ((f) this.f44872b).Y2();
                return this;
            }

            public a x1() {
                S0();
                ((f) this.f44872b).Z2();
                return this;
            }

            private a() {
                super(f.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: PreferencesProto.java */
        public enum b {
            BOOLEAN(1),
            FLOAT(2),
            INTEGER(3),
            LONG(4),
            STRING(5),
            STRING_SET(6),
            DOUBLE(7),
            VALUE_NOT_SET(0);

            private final int value;

            b(int i10) {
                this.value = i10;
            }

            public static b a(int i10) {
                switch (i10) {
                    case 0:
                        return VALUE_NOT_SET;
                    case 1:
                        return BOOLEAN;
                    case 2:
                        return FLOAT;
                    case 3:
                        return INTEGER;
                    case 4:
                        return LONG;
                    case 5:
                        return STRING;
                    case 6:
                        return STRING_SET;
                    case 7:
                        return DOUBLE;
                    default:
                        return null;
                }
            }

            @Deprecated
            public static b b(int i10) {
                return a(i10);
            }

            public int getNumber() {
                return this.value;
            }
        }

        static {
            f fVar = new f();
            DEFAULT_INSTANCE = fVar;
            i1.z2(f.class, fVar);
        }

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A3(d.a aVar) {
            this.value_ = aVar.build();
            this.valueCase_ = 6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B3(d dVar) {
            dVar.getClass();
            this.value_ = dVar;
            this.valueCase_ = 6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void U2() {
            if (this.valueCase_ == 1) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void V2() {
            if (this.valueCase_ == 7) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W2() {
            if (this.valueCase_ == 2) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X2() {
            if (this.valueCase_ == 3) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y2() {
            if (this.valueCase_ == 4) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z2() {
            if (this.valueCase_ == 5) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a3() {
            if (this.valueCase_ == 6) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b3() {
            this.valueCase_ = 0;
            this.value_ = null;
        }

        public static f c3() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d3(d dVar) {
            dVar.getClass();
            if (this.valueCase_ != 6 || this.value_ == d.M2()) {
                this.value_ = dVar;
            } else {
                d.a aVarO2 = d.O2((d) this.value_);
                aVarO2.Y0(dVar);
                this.value_ = aVarO2.J1();
            }
            this.valueCase_ = 6;
        }

        public static a e3() {
            return DEFAULT_INSTANCE.j0();
        }

        public static a f3(f fVar) {
            return DEFAULT_INSTANCE.l0(fVar);
        }

        public static f g3(InputStream inputStream) throws IOException {
            return (f) i1.L1(DEFAULT_INSTANCE, inputStream);
        }

        public static f h3(InputStream inputStream, s0 s0Var) throws IOException {
            return (f) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
        }

        public static f i3(w wVar) throws InvalidProtocolBufferException {
            return (f) i1.T1(DEFAULT_INSTANCE, wVar);
        }

        public static f j3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
            return (f) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
        }

        public static f k3(z zVar) throws IOException {
            return (f) i1.V1(DEFAULT_INSTANCE, zVar);
        }

        public static f l3(z zVar, s0 s0Var) throws IOException {
            return (f) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
        }

        public static f m3(InputStream inputStream) throws IOException {
            return (f) i1.d2(DEFAULT_INSTANCE, inputStream);
        }

        public static f n3(InputStream inputStream, s0 s0Var) throws IOException {
            return (f) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
        }

        public static f o3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (f) i1.f2(DEFAULT_INSTANCE, byteBuffer);
        }

        public static f p3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
            return (f) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
        }

        public static f q3(byte[] bArr) throws InvalidProtocolBufferException {
            return (f) i1.l2(DEFAULT_INSTANCE, bArr);
        }

        public static f r3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
            return (f) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
        }

        public static d3<f> s3() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t3(boolean z10) {
            this.valueCase_ = 1;
            this.value_ = Boolean.valueOf(z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u3(double d10) {
            this.valueCase_ = 7;
            this.value_ = Double.valueOf(d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v3(float f10) {
            this.valueCase_ = 2;
            this.value_ = Float.valueOf(f10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w3(int i10) {
            this.valueCase_ = 3;
            this.value_ = Integer.valueOf(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x3(long j10) {
            this.valueCase_ = 4;
            this.value_ = Long.valueOf(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y3(String str) {
            str.getClass();
            this.valueCase_ = 5;
            this.value_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z3(w wVar) {
            wVar.getClass();
            this.valueCase_ = 5;
            this.value_ = wVar.v0();
        }

        @Override // androidx.datastore.preferences.e.g
        public b C() {
            return b.a(this.valueCase_);
        }

        @Override // androidx.datastore.preferences.e.g
        public float E() {
            if (this.valueCase_ == 2) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        @Override // androidx.datastore.preferences.e.g
        public boolean G() {
            return this.valueCase_ == 3;
        }

        @Override // androidx.datastore.preferences.e.g
        public double H() {
            if (this.valueCase_ == 7) {
                return ((Double) this.value_).doubleValue();
            }
            return 0.0d;
        }

        @Override // androidx.datastore.preferences.e.g
        public String L() {
            return this.valueCase_ == 5 ? (String) this.value_ : "";
        }

        @Override // androidx.datastore.preferences.e.g
        public boolean P() {
            return this.valueCase_ == 4;
        }

        @Override // androidx.datastore.preferences.e.g
        public boolean R() {
            if (this.valueCase_ == 1) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        @Override // androidx.datastore.preferences.e.g
        public boolean V() {
            return this.valueCase_ == 6;
        }

        @Override // androidx.datastore.preferences.e.g
        public w a() {
            return w.z(this.valueCase_ == 5 ? (String) this.value_ : "");
        }

        @Override // androidx.datastore.preferences.e.g
        public boolean d() {
            return this.valueCase_ == 5;
        }

        @Override // androidx.datastore.preferences.e.g
        public boolean h() {
            return this.valueCase_ == 2;
        }

        @Override // androidx.datastore.preferences.e.g
        public int k() {
            if (this.valueCase_ == 3) {
                return ((Integer) this.value_).intValue();
            }
            return 0;
        }

        @Override // androidx.datastore.preferences.e.g
        public d l() {
            return this.valueCase_ == 6 ? (d) this.value_ : d.M2();
        }

        @Override // androidx.datastore.preferences.e.g
        public long n() {
            if (this.valueCase_ == 4) {
                return ((Long) this.value_).longValue();
            }
            return 0L;
        }

        @Override // androidx.datastore.preferences.e.g
        public boolean p() {
            return this.valueCase_ == 7;
        }

        @Override // androidx.datastore.preferences.protobuf.i1
        protected final Object q0(i1.i iVar, Object obj, Object obj2) {
            d3 cVar;
            a aVar = null;
            switch (a.f44746a[iVar.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return new a(aVar);
                case 3:
                    return i1.y1(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000", new Object[]{"value_", "valueCase_", "bitField0_", d.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d3<f> d3Var = PARSER;
                    if (d3Var != null) {
                        return d3Var;
                    }
                    synchronized (f.class) {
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

        @Override // androidx.datastore.preferences.e.g
        public boolean v() {
            return this.valueCase_ == 1;
        }
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    public interface g extends j2 {
        f.b C();

        float E();

        boolean G();

        double H();

        String L();

        boolean P();

        boolean R();

        boolean V();

        w a();

        boolean d();

        boolean h();

        int k();

        d l();

        long n();

        boolean p();

        boolean v();
    }

    private e() {
    }

    public static void a(s0 s0Var) {
    }
}