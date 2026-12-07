package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.c1.c;
import androidx.datastore.preferences.protobuf.i2;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.s1;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes2.dex */
final class c1<T extends c<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f44827d = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c1 f44828e = new c1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q3<T, Object> f44829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f44830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f44831c;

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f44833b;

        static {
            int[] iArr = new int[u4.b.values().length];
            f44833b = iArr;
            try {
                iArr[u4.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44833b[u4.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44833b[u4.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44833b[u4.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44833b[u4.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44833b[u4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44833b[u4.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44833b[u4.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44833b[u4.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44833b[u4.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f44833b[u4.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f44833b[u4.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f44833b[u4.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f44833b[u4.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f44833b[u4.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f44833b[u4.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f44833b[u4.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f44833b[u4.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[u4.c.values().length];
            f44832a = iArr2;
            try {
                iArr2[u4.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f44832a[u4.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f44832a[u4.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f44832a[u4.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f44832a[u4.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f44832a[u4.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f44832a[u4.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f44832a[u4.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f44832a[u4.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    static final class b<T extends c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q3<T, Object> f44834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f44835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f44836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f44837d;

        /* synthetic */ b(a aVar) {
            this();
        }

        private void d() {
            if (this.f44836c) {
                return;
            }
            this.f44834a = c1.l(this.f44834a, true);
            this.f44836c = true;
        }

        public static <T extends c<T>> b<T> e(c1<T> c1Var) {
            b<T> bVar = new b<>(c1.l(((c1) c1Var).f44829a, true));
            ((b) bVar).f44835b = ((c1) c1Var).f44831c;
            return bVar;
        }

        private void o(Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof s1) {
                value = ((s1) value).p();
            }
            if (key.o0()) {
                Object objG = g(key);
                if (objG == null) {
                    objG = new ArrayList();
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    ((List) objG).add(c1.n(it.next()));
                }
                this.f44834a.put(key, objG);
                return;
            }
            if (key.n0() != u4.c.MESSAGE) {
                this.f44834a.put(key, c1.n(value));
                return;
            }
            Object objG2 = g(key);
            if (objG2 == null) {
                this.f44834a.put(key, c1.n(value));
            } else if (objG2 instanceof i2.a) {
                key.r1((i2.a) objG2, (i2) value);
            } else {
                this.f44834a.put(key, key.r1(((i2) objG2).u1(), (i2) value).build());
            }
        }

        private static Object p(Object obj) {
            return obj instanceof i2.a ? ((i2.a) obj).build() : obj;
        }

        private static <T extends c<T>> Object q(T t10, Object obj) {
            if (obj == null || t10.n0() != u4.c.MESSAGE) {
                return obj;
            }
            if (!t10.o0()) {
                return p(obj);
            }
            if (!(obj instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            List arrayList = (List) obj;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj2 = arrayList.get(i10);
                Object objP = p(obj2);
                if (objP != obj2) {
                    if (arrayList == obj) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i10, objP);
                }
            }
            return arrayList;
        }

        private static <T extends c<T>> void r(q3<T, Object> q3Var) {
            for (int i10 = 0; i10 < q3Var.l(); i10++) {
                s(q3Var.k(i10));
            }
            Iterator it = q3Var.n().iterator();
            while (it.hasNext()) {
                s((Map.Entry) it.next());
            }
        }

        private static <T extends c<T>> void s(Map.Entry<T, Object> entry) {
            entry.setValue(q(entry.getKey(), entry.getValue()));
        }

        private static void v(u4.b bVar, Object obj) {
            if (c1.G(bVar, obj)) {
                return;
            }
            if (bVar.a() != u4.c.MESSAGE || !(obj instanceof i2.a)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }

        public void a(T t10, Object obj) {
            List arrayList;
            d();
            if (!t10.o0()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f44837d = this.f44837d || (obj instanceof i2.a);
            v(t10.m0(), obj);
            Object objG = g(t10);
            if (objG == null) {
                arrayList = new ArrayList();
                this.f44834a.put(t10, arrayList);
            } else {
                arrayList = (List) objG;
            }
            arrayList.add(obj);
        }

        public c1<T> b() {
            if (this.f44834a.isEmpty()) {
                return c1.s();
            }
            this.f44836c = false;
            q3<T, Object> q3VarL = this.f44834a;
            if (this.f44837d) {
                q3VarL = c1.l(q3VarL, false);
                r(q3VarL);
            }
            c1<T> c1Var = new c1<>(q3VarL, null);
            ((c1) c1Var).f44831c = this.f44835b;
            return c1Var;
        }

        public void c(T t10) {
            d();
            this.f44834a.remove(t10);
            if (this.f44834a.isEmpty()) {
                this.f44835b = false;
            }
        }

        public Map<T, Object> f() {
            if (!this.f44835b) {
                return this.f44834a.q() ? this.f44834a : Collections.unmodifiableMap(this.f44834a);
            }
            q3 q3VarL = c1.l(this.f44834a, false);
            if (this.f44834a.q()) {
                q3VarL.r();
                return q3VarL;
            }
            r(q3VarL);
            return q3VarL;
        }

        public Object g(T t10) {
            return q(t10, h(t10));
        }

        Object h(T t10) {
            Object obj = this.f44834a.get(t10);
            return obj instanceof s1 ? ((s1) obj).p() : obj;
        }

        public Object i(T t10, int i10) {
            if (this.f44837d) {
                d();
            }
            return p(j(t10, i10));
        }

        Object j(T t10, int i10) {
            if (!t10.o0()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objH = h(t10);
            if (objH != null) {
                return ((List) objH).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }

        public int k(T t10) {
            if (!t10.o0()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objG = g(t10);
            if (objG == null) {
                return 0;
            }
            return ((List) objG).size();
        }

        public boolean l(T t10) {
            if (t10.o0()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.f44834a.get(t10) != null;
        }

        public boolean m() {
            for (int i10 = 0; i10 < this.f44834a.l(); i10++) {
                if (!c1.F(this.f44834a.k(i10))) {
                    return false;
                }
            }
            Iterator it = this.f44834a.n().iterator();
            while (it.hasNext()) {
                if (!c1.F((Map.Entry) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void n(c1<T> c1Var) {
            d();
            for (int i10 = 0; i10 < ((c1) c1Var).f44829a.l(); i10++) {
                o(((c1) c1Var).f44829a.k(i10));
            }
            Iterator it = ((c1) c1Var).f44829a.n().iterator();
            while (it.hasNext()) {
                o((Map.Entry) it.next());
            }
        }

        public void t(T t10, Object obj) {
            d();
            if (!t10.o0()) {
                v(t10.m0(), obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    v(t10.m0(), obj2);
                    this.f44837d = this.f44837d || (obj2 instanceof i2.a);
                }
                obj = arrayList;
            }
            if (obj instanceof s1) {
                this.f44835b = true;
            }
            this.f44837d = this.f44837d || (obj instanceof i2.a);
            this.f44834a.put(t10, obj);
        }

        public void u(T t10, int i10, Object obj) {
            d();
            if (!t10.o0()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f44837d = this.f44837d || (obj instanceof i2.a);
            Object objG = g(t10);
            if (objG == null) {
                throw new IndexOutOfBoundsException();
            }
            v(t10.m0(), obj);
            ((List) objG).set(i10, obj);
        }

        private b() {
            this(q3.s(16));
        }

        private b(q3<T, Object> q3Var) {
            this.f44834a = q3Var;
            this.f44836c = true;
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface c<T extends c<T>> extends Comparable<T> {
        int getNumber();

        p1.d<?> l0();

        u4.b m0();

        u4.c n0();

        boolean o0();

        boolean p0();

        i2.a r1(i2.a aVar, i2 i2Var);
    }

    /* synthetic */ c1(q3 q3Var, a aVar) {
        this(q3Var);
    }

    static int A(u4.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean F(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.n0() != u4.c.MESSAGE) {
            return true;
        }
        if (key.o0()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((i2) it.next()).b0()) {
                    return false;
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (value instanceof i2) {
            return ((i2) value).b0();
        }
        if (value instanceof s1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean G(u4.b bVar, Object obj) {
        p1.d(obj);
        switch (a.f44832a[bVar.a().ordinal()]) {
            case 7:
                if ((obj instanceof w) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof p1.c)) {
                }
                break;
            case 9:
                if ((obj instanceof i2) || (obj instanceof s1)) {
                }
                break;
        }
        return true;
    }

    private void K(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof s1) {
            value = ((s1) value).p();
        }
        if (key.o0()) {
            Object objU = u(key);
            if (objU == null) {
                objU = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objU).add(n(it.next()));
            }
            this.f44829a.put(key, objU);
            return;
        }
        if (key.n0() != u4.c.MESSAGE) {
            this.f44829a.put(key, n(value));
            return;
        }
        Object objU2 = u(key);
        if (objU2 == null) {
            this.f44829a.put(key, n(value));
        } else {
            this.f44829a.put(key, key.r1(((i2) objU2).u1(), (i2) value).build());
        }
    }

    public static <T extends c<T>> b<T> L() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> c1<T> M() {
        return new c1<>();
    }

    public static Object N(z zVar, u4.b bVar, boolean z10) throws IOException {
        return z10 ? u4.d(zVar, bVar, u4.d.STRICT) : u4.d(zVar, bVar, u4.d.LOOSE);
    }

    private void Q(u4.b bVar, Object obj) {
        if (!G(bVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    static void R(CodedOutputStream codedOutputStream, u4.b bVar, int i10, Object obj) throws IOException {
        if (bVar == u4.b.GROUP) {
            codedOutputStream.F1(i10, (i2) obj);
        } else {
            codedOutputStream.g2(i10, bVar.b());
            S(codedOutputStream, bVar, obj);
        }
    }

    static void S(CodedOutputStream codedOutputStream, u4.b bVar, Object obj) throws IOException {
        switch (a.f44833b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.A1(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.E1(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.i2(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.i2(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.J1(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.D1(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.C1(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.T(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                codedOutputStream.getClass();
                ((i2) obj).q2(codedOutputStream);
                break;
            case 10:
                codedOutputStream.N1((i2) obj);
                break;
            case 11:
                if (!(obj instanceof w)) {
                    codedOutputStream.f2((String) obj);
                } else {
                    codedOutputStream.z1((w) obj);
                }
                break;
            case 12:
                if (!(obj instanceof w)) {
                    codedOutputStream.w1((byte[]) obj);
                } else {
                    codedOutputStream.z1((w) obj);
                }
                break;
            case 13:
                codedOutputStream.h2(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.C1(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.D1(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.d2(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.e2(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof p1.c)) {
                    codedOutputStream.J1(((Integer) obj).intValue());
                } else {
                    codedOutputStream.J1(((p1.c) obj).getNumber());
                }
                break;
        }
    }

    public static void T(c<?> cVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        u4.b bVarM0 = cVar.m0();
        int number = cVar.getNumber();
        if (!cVar.o0()) {
            if (obj instanceof s1) {
                R(codedOutputStream, bVarM0, number, ((s1) obj).p());
                return;
            } else {
                R(codedOutputStream, bVarM0, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!cVar.p0()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                R(codedOutputStream, bVarM0, number, it.next());
            }
            return;
        }
        codedOutputStream.g2(number, 2);
        Iterator it2 = list.iterator();
        int iP = 0;
        while (it2.hasNext()) {
            iP += p(bVarM0, it2.next());
        }
        codedOutputStream.h2(iP);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            S(codedOutputStream, bVarM0, it3.next());
        }
    }

    private void V(Map.Entry<T, Object> entry, CodedOutputStream codedOutputStream) throws IOException {
        T key = entry.getKey();
        if (key.n0() != u4.c.MESSAGE || key.o0() || key.p0()) {
            T(key, entry.getValue(), codedOutputStream);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof s1) {
            value = ((s1) value).p();
        }
        codedOutputStream.P1(entry.getKey().getNumber(), (i2) value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> q3<T, Object> l(q3<T, Object> q3Var, boolean z10) {
        q3<T, Object> q3VarS = q3.s(16);
        for (int i10 = 0; i10 < q3Var.l(); i10++) {
            m(q3VarS, q3Var.k(i10), z10);
        }
        Iterator it = q3Var.n().iterator();
        while (it.hasNext()) {
            m(q3VarS, (Map.Entry) it.next(), z10);
        }
        return q3VarS;
    }

    private static <T extends c<T>> void m(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z10) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof s1) {
            map.put(key, ((s1) value).p());
        } else if (z10 && (value instanceof List)) {
            map.put(key, new ArrayList((List) value));
        } else {
            map.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object n(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int o(u4.b bVar, int i10, Object obj) {
        int iX0 = CodedOutputStream.X0(i10);
        if (bVar == u4.b.GROUP) {
            iX0 *= 2;
        }
        return iX0 + p(bVar, obj);
    }

    static int p(u4.b bVar, Object obj) {
        switch (a.f44833b[bVar.ordinal()]) {
            case 1:
                CodedOutputStream.j0(((Double) obj).doubleValue());
                return 8;
            case 2:
                CodedOutputStream.r0(((Float) obj).floatValue());
                return 4;
            case 3:
                return CodedOutputStream.z0(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.b1(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.x0(((Integer) obj).intValue());
            case 6:
                CodedOutputStream.p0(((Long) obj).longValue());
                return 8;
            case 7:
                CodedOutputStream.n0(((Integer) obj).intValue());
                return 4;
            case 8:
                CodedOutputStream.b0(((Boolean) obj).booleanValue());
                return 1;
            case 9:
                return CodedOutputStream.u0((i2) obj);
            case 10:
                return obj instanceof s1 ? CodedOutputStream.C0((s1) obj) : CodedOutputStream.H0((i2) obj);
            case 11:
                return obj instanceof w ? CodedOutputStream.h0((w) obj) : CodedOutputStream.W0((String) obj);
            case 12:
                return obj instanceof w ? CodedOutputStream.h0((w) obj) : CodedOutputStream.d0((byte[]) obj);
            case 13:
                return CodedOutputStream.Z0(((Integer) obj).intValue());
            case 14:
                CodedOutputStream.O0(((Integer) obj).intValue());
                return 4;
            case 15:
                CodedOutputStream.Q0(((Long) obj).longValue());
                return 8;
            case 16:
                return CodedOutputStream.S0(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.U0(((Long) obj).longValue());
            case 18:
                return obj instanceof p1.c ? CodedOutputStream.l0(((p1.c) obj).getNumber()) : CodedOutputStream.l0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int q(c<?> cVar, Object obj) {
        u4.b bVarM0 = cVar.m0();
        int number = cVar.getNumber();
        if (!cVar.o0()) {
            return o(bVarM0, number, obj);
        }
        int iO = 0;
        if (!cVar.p0()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iO += o(bVarM0, number, it.next());
            }
            return iO;
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iO += p(bVarM0, it2.next());
        }
        return CodedOutputStream.Z0(iO) + CodedOutputStream.X0(number) + iO;
    }

    public static <T extends c<T>> c1<T> s() {
        return f44828e;
    }

    private int w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.n0() != u4.c.MESSAGE || key.o0() || key.p0()) ? q(key, value) : value instanceof s1 ? CodedOutputStream.A0(entry.getKey().getNumber(), (s1) value) : CodedOutputStream.E0(entry.getKey().getNumber(), (i2) value);
    }

    public boolean B(T t10) {
        if (t10.o0()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f44829a.get(t10) != null;
    }

    boolean C() {
        return this.f44829a.isEmpty();
    }

    public boolean D() {
        return this.f44830b;
    }

    public boolean E() {
        for (int i10 = 0; i10 < this.f44829a.l(); i10++) {
            if (!F(this.f44829a.k(i10))) {
                return false;
            }
        }
        Iterator it = this.f44829a.n().iterator();
        while (it.hasNext()) {
            if (!F((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> H() {
        return this.f44831c ? new s1.c(this.f44829a.entrySet().iterator()) : this.f44829a.entrySet().iterator();
    }

    public void I() {
        if (this.f44830b) {
            return;
        }
        this.f44829a.r();
        this.f44830b = true;
    }

    public void J(c1<T> c1Var) {
        for (int i10 = 0; i10 < c1Var.f44829a.l(); i10++) {
            K(c1Var.f44829a.k(i10));
        }
        Iterator it = c1Var.f44829a.n().iterator();
        while (it.hasNext()) {
            K((Map.Entry) it.next());
        }
    }

    public void O(T t10, Object obj) {
        if (!t10.o0()) {
            Q(t10.m0(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                Q(t10.m0(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof s1) {
            this.f44831c = true;
        }
        this.f44829a.put(t10, obj);
    }

    public void P(T t10, int i10, Object obj) {
        if (!t10.o0()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(t10);
        if (objU == null) {
            throw new IndexOutOfBoundsException();
        }
        Q(t10.m0(), obj);
        ((List) objU).set(i10, obj);
    }

    public void U(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f44829a.l(); i10++) {
            V(this.f44829a.k(i10), codedOutputStream);
        }
        Iterator it = this.f44829a.n().iterator();
        while (it.hasNext()) {
            V((Map.Entry) it.next(), codedOutputStream);
        }
    }

    public void W(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f44829a.l(); i10++) {
            Map.Entry<K, Object> entryK = this.f44829a.k(i10);
            T((c) entryK.getKey(), entryK.getValue(), codedOutputStream);
        }
        Iterator it = this.f44829a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            T((c) entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c1) {
            return this.f44829a.equals(((c1) obj).f44829a);
        }
        return false;
    }

    public void h(T t10, Object obj) {
        List arrayList;
        if (!t10.o0()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        Q(t10.m0(), obj);
        Object objU = u(t10);
        if (objU == null) {
            arrayList = new ArrayList();
            this.f44829a.put(t10, arrayList);
        } else {
            arrayList = (List) objU;
        }
        arrayList.add(obj);
    }

    public int hashCode() {
        return this.f44829a.hashCode();
    }

    public void i() {
        this.f44829a.clear();
        this.f44831c = false;
    }

    public void j(T t10) {
        this.f44829a.remove(t10);
        if (this.f44829a.isEmpty()) {
            this.f44831c = false;
        }
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public c1<T> clone() {
        c1<T> c1Var = new c1<>();
        for (int i10 = 0; i10 < this.f44829a.l(); i10++) {
            Map.Entry<K, Object> entryK = this.f44829a.k(i10);
            c1Var.O((c) entryK.getKey(), entryK.getValue());
        }
        Iterator it = this.f44829a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c1Var.O((c) entry.getKey(), entry.getValue());
        }
        c1Var.f44831c = this.f44831c;
        return c1Var;
    }

    Iterator<Map.Entry<T, Object>> r() {
        return this.f44831c ? new s1.c(this.f44829a.i().iterator()) : this.f44829a.i().iterator();
    }

    public Map<T, Object> t() {
        if (!this.f44831c) {
            return this.f44829a.q() ? this.f44829a : Collections.unmodifiableMap(this.f44829a);
        }
        q3 q3VarL = l(this.f44829a, false);
        if (this.f44829a.q()) {
            q3VarL.r();
        }
        return q3VarL;
    }

    public Object u(T t10) {
        Object obj = this.f44829a.get(t10);
        return obj instanceof s1 ? ((s1) obj).p() : obj;
    }

    public int v() {
        int iW = 0;
        for (int i10 = 0; i10 < this.f44829a.l(); i10++) {
            iW += w(this.f44829a.k(i10));
        }
        Iterator it = this.f44829a.n().iterator();
        while (it.hasNext()) {
            iW += w((Map.Entry) it.next());
        }
        return iW;
    }

    public Object x(T t10, int i10) {
        if (!t10.o0()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(t10);
        if (objU != null) {
            return ((List) objU).get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int y(T t10) {
        if (!t10.o0()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(t10);
        if (objU == null) {
            return 0;
        }
        return ((List) objU).size();
    }

    public int z() {
        int iQ = 0;
        for (int i10 = 0; i10 < this.f44829a.l(); i10++) {
            Map.Entry<K, Object> entryK = this.f44829a.k(i10);
            iQ += q((c) entryK.getKey(), entryK.getValue());
        }
        Iterator it = this.f44829a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iQ += q((c) entry.getKey(), entry.getValue());
        }
        return iQ;
    }

    private c1() {
        this.f44829a = q3.s(16);
    }

    private c1(boolean z10) {
        this(q3.s(0));
        I();
    }

    private c1(q3<T, Object> q3Var) {
        this.f44829a = q3Var;
        I();
    }
}