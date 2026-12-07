package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.e1.c;
import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.w1;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes5.dex */
final class e1<T extends c<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e1<?> f86812d = new e1<>(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r3<T, Object> f86813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86815c;

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f86817b;

        static {
            int[] iArr = new int[w4.b.values().length];
            f86817b = iArr;
            try {
                iArr[w4.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86817b[w4.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86817b[w4.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86817b[w4.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86817b[w4.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86817b[w4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86817b[w4.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86817b[w4.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86817b[w4.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86817b[w4.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86817b[w4.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86817b[w4.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f86817b[w4.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f86817b[w4.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f86817b[w4.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f86817b[w4.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f86817b[w4.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f86817b[w4.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[w4.c.values().length];
            f86816a = iArr2;
            try {
                iArr2[w4.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f86816a[w4.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f86816a[w4.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f86816a[w4.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f86816a[w4.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f86816a[w4.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f86816a[w4.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f86816a[w4.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f86816a[w4.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    static final class b<T extends c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r3<T, Object> f86818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f86819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f86820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f86821d;

        /* synthetic */ b(a aVar) {
            this();
        }

        private e1<T> c(boolean partial) {
            if (this.f86818a.isEmpty()) {
                return e1.s();
            }
            this.f86820c = false;
            r3<T, Object> r3VarL = this.f86818a;
            if (this.f86821d) {
                r3VarL = e1.l(r3VarL, false, false);
                t(r3VarL, partial);
            }
            e1<T> e1Var = new e1<>(r3VarL, null);
            ((e1) e1Var).f86815c = this.f86819b;
            return e1Var;
        }

        private void f() {
            if (this.f86820c) {
                return;
            }
            this.f86818a = e1.l(this.f86818a, true, false);
            this.f86820c = true;
        }

        public static <T extends c<T>> b<T> g(e1<T> fieldSet) {
            b<T> bVar = new b<>(e1.l(((e1) fieldSet).f86813a, true, false));
            ((b) bVar).f86819b = ((e1) fieldSet).f86815c;
            return bVar;
        }

        private void q(final Map.Entry<T, Object> entry) {
            T key = entry.getKey();
            Object value = entry.getValue();
            boolean z10 = value instanceof w1;
            if (key.o0()) {
                if (z10) {
                    throw new IllegalStateException("Lazy fields can not be repeated");
                }
                List arrayList = (List) j(key);
                List list = (List) value;
                int size = list.size();
                if (arrayList == null) {
                    arrayList = new ArrayList(size);
                    this.f86818a.put(key, arrayList);
                }
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(e1.n(list.get(i10)));
                }
                return;
            }
            if (key.n0() != w4.c.MESSAGE) {
                if (z10) {
                    throw new IllegalStateException("Lazy fields must be message-valued");
                }
                this.f86818a.put(key, e1.n(value));
                return;
            }
            Object objJ = j(key);
            if (objJ == null) {
                this.f86818a.put(key, e1.n(value));
                if (z10) {
                    this.f86819b = true;
                    return;
                }
                return;
            }
            if (z10) {
                value = ((w1) value).p();
            }
            if (objJ instanceof o2.a) {
                key.U0((o2.a) objJ, (o2) value);
            } else {
                this.f86818a.put(key, key.U0(((o2) objJ).u1(), (o2) value).build());
            }
        }

        private static Object r(Object value, boolean partial) {
            if (!(value instanceof o2.a)) {
                return value;
            }
            o2.a aVar = (o2.a) value;
            return partial ? aVar.J1() : aVar.build();
        }

        private static <T extends c<T>> Object s(T descriptor, Object value, boolean partial) {
            if (value == null || descriptor.n0() != w4.c.MESSAGE) {
                return value;
            }
            if (!descriptor.o0()) {
                return r(value, partial);
            }
            if (!(value instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + value.getClass());
            }
            List arrayList = (List) value;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                Object objR = r(obj, partial);
                if (objR != obj) {
                    if (arrayList == value) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i10, objR);
                }
            }
            return arrayList;
        }

        private static <T extends c<T>> void t(r3<T, Object> fieldMap, boolean partial) {
            int iL = fieldMap.l();
            for (int i10 = 0; i10 < iL; i10++) {
                u(fieldMap.k(i10), partial);
            }
            Iterator it = fieldMap.n().iterator();
            while (it.hasNext()) {
                u((Map.Entry) it.next(), partial);
            }
        }

        private static <T extends c<T>> void u(Map.Entry<T, Object> entry, boolean partial) {
            entry.setValue(s(entry.getKey(), entry.getValue(), partial));
        }

        private void x(final T descriptor, final Object value) {
            if (e1.H(descriptor.m0(), value)) {
                return;
            }
            if (descriptor.m0().a() != w4.c.MESSAGE || !(value instanceof o2.a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(descriptor.getNumber()), descriptor.m0().a(), value.getClass().getName()));
            }
        }

        public void a(final T descriptor, final Object value) {
            List arrayList;
            f();
            if (!descriptor.o0()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f86821d = this.f86821d || (value instanceof o2.a);
            x(descriptor, value);
            Object objJ = j(descriptor);
            if (objJ == null) {
                arrayList = new ArrayList();
                this.f86818a.put(descriptor, arrayList);
            } else {
                arrayList = (List) objJ;
            }
            arrayList.add(value);
        }

        public e1<T> b() {
            return c(false);
        }

        public e1<T> d() {
            return c(true);
        }

        public void e(final T descriptor) {
            f();
            this.f86818a.remove(descriptor);
            if (this.f86818a.isEmpty()) {
                this.f86819b = false;
            }
        }

        public Map<T, Object> h() {
            if (!this.f86819b) {
                return this.f86818a.p() ? this.f86818a : Collections.unmodifiableMap(this.f86818a);
            }
            r3 r3VarL = e1.l(this.f86818a, false, true);
            if (this.f86818a.p()) {
                r3VarL.q();
                return r3VarL;
            }
            t(r3VarL, true);
            return r3VarL;
        }

        public Object i(final T descriptor) {
            return s(descriptor, j(descriptor), true);
        }

        Object j(final T descriptor) {
            Object obj = this.f86818a.get(descriptor);
            return obj instanceof w1 ? ((w1) obj).p() : obj;
        }

        public Object k(final T descriptor, final int index) {
            if (this.f86821d) {
                f();
            }
            return r(l(descriptor, index), true);
        }

        Object l(final T descriptor, final int index) {
            if (!descriptor.o0()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objJ = j(descriptor);
            if (objJ != null) {
                return ((List) objJ).get(index);
            }
            throw new IndexOutOfBoundsException();
        }

        public int m(final T descriptor) {
            if (!descriptor.o0()) {
                throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            Object objJ = j(descriptor);
            if (objJ == null) {
                return 0;
            }
            return ((List) objJ).size();
        }

        public boolean n(final T descriptor) {
            if (descriptor.o0()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.f86818a.get(descriptor) != null;
        }

        public boolean o() {
            int iL = this.f86818a.l();
            int i10 = 0;
            while (true) {
                if (i10 >= iL) {
                    Iterator it = this.f86818a.n().iterator();
                    while (it.hasNext()) {
                        if (!e1.F((Map.Entry) it.next())) {
                        }
                    }
                    return true;
                }
                if (!e1.F(this.f86818a.k(i10))) {
                    break;
                }
                i10++;
            }
            return false;
        }

        public void p(final e1<T> other) {
            f();
            int iL = ((e1) other).f86813a.l();
            for (int i10 = 0; i10 < iL; i10++) {
                q(((e1) other).f86813a.k(i10));
            }
            Iterator it = ((e1) other).f86813a.n().iterator();
            while (it.hasNext()) {
                q((Map.Entry) it.next());
            }
        }

        public void v(T t10, Object obj) {
            f();
            if (!t10.o0()) {
                x(t10, obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList((List) obj);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj2 = arrayList.get(i10);
                    x(t10, obj2);
                    this.f86821d = this.f86821d || (obj2 instanceof o2.a);
                }
                obj = arrayList;
            }
            if (obj instanceof w1) {
                this.f86819b = true;
            }
            this.f86821d = this.f86821d || (obj instanceof o2.a);
            this.f86818a.put(t10, obj);
        }

        public void w(final T descriptor, final int index, final Object value) {
            f();
            if (!descriptor.o0()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f86821d = this.f86821d || (value instanceof o2.a);
            Object objJ = j(descriptor);
            if (objJ == null) {
                throw new IndexOutOfBoundsException();
            }
            x(descriptor, value);
            ((List) objJ).set(index, value);
        }

        private b() {
            this(r3.r());
        }

        private b(r3<T, Object> fields) {
            this.f86818a = fields;
            this.f86820c = true;
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface c<T extends c<T>> extends Comparable<T> {
        o2.a U0(o2.a to, o2 from);

        int getNumber();

        r1.d<?> l0();

        w4.b m0();

        w4.c n0();

        boolean o0();

        boolean p0();
    }

    /* synthetic */ e1(r3 r3Var, a aVar) {
        this(r3Var);
    }

    static int A(final w4.b type, boolean isPacked) {
        if (isPacked) {
            return 2;
        }
        return type.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> boolean F(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.n0() != w4.c.MESSAGE) {
            return true;
        }
        if (!key.o0()) {
            return G(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!G(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private static boolean G(Object value) {
        if (value instanceof p2) {
            return ((p2) value).b0();
        }
        if (value instanceof w1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean H(final w4.b type, final Object value) {
        r1.d(value);
        switch (a.f86816a[type.a().ordinal()]) {
            case 7:
                if ((value instanceof u) || (value instanceof byte[])) {
                }
                break;
            case 8:
                if ((value instanceof Integer) || (value instanceof r1.c)) {
                }
                break;
            case 9:
                if ((value instanceof o2) || (value instanceof w1)) {
                }
                break;
        }
        return true;
    }

    private void L(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof w1;
        if (key.o0()) {
            if (z10) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objU = u(key);
            if (objU == null) {
                objU = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objU).add(n(it.next()));
            }
            this.f86813a.put(key, objU);
            return;
        }
        if (key.n0() != w4.c.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f86813a.put(key, n(value));
            return;
        }
        Object objU2 = u(key);
        if (objU2 == null) {
            this.f86813a.put(key, n(value));
            if (z10) {
                this.f86815c = true;
                return;
            }
            return;
        }
        if (z10) {
            value = ((w1) value).p();
        }
        this.f86813a.put(key, key.U0(((o2) objU2).u1(), (o2) value).build());
    }

    public static <T extends c<T>> b<T> M() {
        return new b<>((a) null);
    }

    public static <T extends c<T>> e1<T> N() {
        return new e1<>();
    }

    public static Object O(z input, final w4.b type, boolean checkUtf8) throws IOException {
        return checkUtf8 ? w4.d(input, type, w4.d.STRICT) : w4.d(input, type, w4.d.LOOSE);
    }

    private void R(final T descriptor, final Object value) {
        if (!H(descriptor.m0(), value)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(descriptor.getNumber()), descriptor.m0().a(), value.getClass().getName()));
        }
    }

    static void S(final CodedOutputStream output, final w4.b type, final int number, final Object value) throws IOException {
        if (type == w4.b.GROUP) {
            output.F1(number, (o2) value);
        } else {
            output.g2(number, type.b());
            T(output, type, value);
        }
    }

    static void T(CodedOutputStream codedOutputStream, w4.b bVar, Object obj) throws IOException {
        switch (a.f86817b[bVar.ordinal()]) {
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
                ((o2) obj).x7(codedOutputStream);
                break;
            case 10:
                codedOutputStream.N1((o2) obj);
                break;
            case 11:
                if (!(obj instanceof u)) {
                    codedOutputStream.f2((String) obj);
                } else {
                    codedOutputStream.z1((u) obj);
                }
                break;
            case 12:
                if (!(obj instanceof u)) {
                    codedOutputStream.w1((byte[]) obj);
                } else {
                    codedOutputStream.z1((u) obj);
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
                if (!(obj instanceof r1.c)) {
                    codedOutputStream.J1(((Integer) obj).intValue());
                } else {
                    codedOutputStream.J1(((r1.c) obj).getNumber());
                }
                break;
        }
    }

    public static void U(final c<?> descriptor, final Object value, final CodedOutputStream output) throws IOException {
        w4.b bVarM0 = descriptor.m0();
        int number = descriptor.getNumber();
        if (!descriptor.o0()) {
            if (value instanceof w1) {
                S(output, bVarM0, number, ((w1) value).p());
                return;
            } else {
                S(output, bVarM0, number, value);
                return;
            }
        }
        List list = (List) value;
        int size = list.size();
        int i10 = 0;
        if (!descriptor.p0()) {
            while (i10 < size) {
                S(output, bVarM0, number, list.get(i10));
                i10++;
            }
        } else {
            if (list.isEmpty()) {
                return;
            }
            output.g2(number, 2);
            int iP = 0;
            for (int i11 = 0; i11 < size; i11++) {
                iP += p(bVarM0, list.get(i11));
            }
            output.h2(iP);
            while (i10 < size) {
                T(output, bVarM0, list.get(i10));
                i10++;
            }
        }
    }

    private void W(final Map.Entry<T, Object> entry, final CodedOutputStream output) throws IOException {
        T key = entry.getKey();
        if (key.n0() != w4.c.MESSAGE || key.o0() || key.p0()) {
            U(key, entry.getValue(), output);
            return;
        }
        Object value = entry.getValue();
        if (!(value instanceof w1)) {
            output.P1(entry.getKey().getNumber(), (o2) value);
        } else {
            output.Y1(entry.getKey().getNumber(), ((w1) value).n());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends c<T>> r3<T, Object> l(r3<T, Object> fields, boolean copyList, boolean resolveLazyFields) {
        r3<T, Object> r3VarR = r3.r();
        int iL = fields.l();
        for (int i10 = 0; i10 < iL; i10++) {
            m(r3VarR, fields.k(i10), copyList, resolveLazyFields);
        }
        Iterator it = fields.n().iterator();
        while (it.hasNext()) {
            m(r3VarR, (Map.Entry) it.next(), copyList, resolveLazyFields);
        }
        return r3VarR;
    }

    private static <T extends c<T>> void m(Map<T, Object> map, Map.Entry<T, Object> entry, boolean copyList, boolean resolveLazyFields) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (resolveLazyFields && (value instanceof w1)) {
            map.put(key, ((w1) value).p());
        } else if (copyList && (value instanceof List)) {
            map.put(key, new ArrayList((List) value));
        } else {
            map.put(key, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object n(Object value) {
        if (!(value instanceof byte[])) {
            return value;
        }
        byte[] bArr = (byte[]) value;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int o(final w4.b type, final int number, final Object value) {
        int iX0 = CodedOutputStream.X0(number);
        if (type == w4.b.GROUP) {
            iX0 *= 2;
        }
        return iX0 + p(type, value);
    }

    static int p(final w4.b type, final Object value) {
        switch (a.f86817b[type.ordinal()]) {
            case 1:
                CodedOutputStream.j0(((Double) value).doubleValue());
                return 8;
            case 2:
                CodedOutputStream.r0(((Float) value).floatValue());
                return 4;
            case 3:
                return CodedOutputStream.z0(((Long) value).longValue());
            case 4:
                return CodedOutputStream.b1(((Long) value).longValue());
            case 5:
                return CodedOutputStream.x0(((Integer) value).intValue());
            case 6:
                CodedOutputStream.p0(((Long) value).longValue());
                return 8;
            case 7:
                CodedOutputStream.n0(((Integer) value).intValue());
                return 4;
            case 8:
                CodedOutputStream.b0(((Boolean) value).booleanValue());
                return 1;
            case 9:
                return CodedOutputStream.u0((o2) value);
            case 10:
                return value instanceof w1 ? CodedOutputStream.C0((w1) value) : CodedOutputStream.H0((o2) value);
            case 11:
                return value instanceof u ? CodedOutputStream.h0((u) value) : CodedOutputStream.W0((String) value);
            case 12:
                return value instanceof u ? CodedOutputStream.h0((u) value) : CodedOutputStream.d0((byte[]) value);
            case 13:
                return CodedOutputStream.Z0(((Integer) value).intValue());
            case 14:
                CodedOutputStream.O0(((Integer) value).intValue());
                return 4;
            case 15:
                CodedOutputStream.Q0(((Long) value).longValue());
                return 8;
            case 16:
                return CodedOutputStream.S0(((Integer) value).intValue());
            case 17:
                return CodedOutputStream.U0(((Long) value).longValue());
            case 18:
                return value instanceof r1.c ? CodedOutputStream.l0(((r1.c) value).getNumber()) : CodedOutputStream.l0(((Integer) value).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int q(final c<?> descriptor, final Object value) {
        w4.b bVarM0 = descriptor.m0();
        int number = descriptor.getNumber();
        if (!descriptor.o0()) {
            return o(bVarM0, number, value);
        }
        List list = (List) value;
        int size = list.size();
        int i10 = 0;
        if (!descriptor.p0()) {
            int iO = 0;
            while (i10 < size) {
                iO += o(bVarM0, number, list.get(i10));
                i10++;
            }
            return iO;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iP = 0;
        while (i10 < size) {
            iP += p(bVarM0, list.get(i10));
            i10++;
        }
        return CodedOutputStream.Z0(iP) + CodedOutputStream.X0(number) + iP;
    }

    public static <T extends c<T>> e1<T> s() {
        return (e1<T>) f86812d;
    }

    private int w(final Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.n0() != w4.c.MESSAGE || key.o0() || key.p0()) ? q(key, value) : value instanceof w1 ? CodedOutputStream.A0(entry.getKey().getNumber(), (w1) value) : CodedOutputStream.E0(entry.getKey().getNumber(), (o2) value);
    }

    public boolean B(final T descriptor) {
        if (descriptor.o0()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f86813a.get(descriptor) != null;
    }

    boolean C() {
        return this.f86813a.isEmpty();
    }

    public boolean D() {
        return this.f86814b;
    }

    public boolean E() {
        int iL = this.f86813a.l();
        int i10 = 0;
        while (true) {
            if (i10 >= iL) {
                Iterator it = this.f86813a.n().iterator();
                while (it.hasNext()) {
                    if (!F((Map.Entry) it.next())) {
                    }
                }
                return true;
            }
            if (!F(this.f86813a.k(i10))) {
                break;
            }
            i10++;
        }
        return false;
    }

    public Iterator<Map.Entry<T, Object>> I() {
        return this.f86813a.isEmpty() ? Collections.emptyIterator() : this.f86815c ? new w1.c(this.f86813a.entrySet().iterator()) : this.f86813a.entrySet().iterator();
    }

    public void J() {
        if (this.f86814b) {
            return;
        }
        int iL = this.f86813a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            Map.Entry<K, Object> entryK = this.f86813a.k(i10);
            if (entryK.getValue() instanceof k1) {
                ((k1) entryK.getValue()).e9();
            }
        }
        this.f86813a.q();
        this.f86814b = true;
    }

    public void K(final e1<T> other) {
        int iL = other.f86813a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            L(other.f86813a.k(i10));
        }
        Iterator it = other.f86813a.n().iterator();
        while (it.hasNext()) {
            L((Map.Entry) it.next());
        }
    }

    public void P(T t10, Object obj) {
        if (!t10.o0()) {
            R(t10, obj);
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
                R(t10, obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof w1) {
            this.f86815c = true;
        }
        this.f86813a.put(t10, obj);
    }

    public void Q(final T descriptor, final int index, final Object value) {
        if (!descriptor.o0()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(descriptor);
        if (objU == null) {
            throw new IndexOutOfBoundsException();
        }
        R(descriptor, value);
        ((List) objU).set(index, value);
    }

    public void V(final CodedOutputStream output) throws IOException {
        int iL = this.f86813a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            W(this.f86813a.k(i10), output);
        }
        Iterator it = this.f86813a.n().iterator();
        while (it.hasNext()) {
            W((Map.Entry) it.next(), output);
        }
    }

    public void X(final CodedOutputStream output) throws IOException {
        int iL = this.f86813a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            Map.Entry<K, Object> entryK = this.f86813a.k(i10);
            U((c) entryK.getKey(), entryK.getValue(), output);
        }
        Iterator it = this.f86813a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            U((c) entry.getKey(), entry.getValue(), output);
        }
    }

    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (o10 instanceof e1) {
            return this.f86813a.equals(((e1) o10).f86813a);
        }
        return false;
    }

    public void h(final T descriptor, final Object value) {
        List arrayList;
        if (!descriptor.o0()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        R(descriptor, value);
        Object objU = u(descriptor);
        if (objU == null) {
            arrayList = new ArrayList();
            this.f86813a.put(descriptor, arrayList);
        } else {
            arrayList = (List) objU;
        }
        arrayList.add(value);
    }

    public int hashCode() {
        return this.f86813a.hashCode();
    }

    public void i() {
        this.f86813a.clear();
        this.f86815c = false;
    }

    public void j(final T descriptor) {
        this.f86813a.remove(descriptor);
        if (this.f86813a.isEmpty()) {
            this.f86815c = false;
        }
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public e1<T> clone() {
        e1<T> e1Var = new e1<>();
        int iL = this.f86813a.l();
        for (int i10 = 0; i10 < iL; i10++) {
            Map.Entry<K, Object> entryK = this.f86813a.k(i10);
            e1Var.P((c) entryK.getKey(), entryK.getValue());
        }
        Iterator it = this.f86813a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            e1Var.P((c) entry.getKey(), entry.getValue());
        }
        e1Var.f86815c = this.f86815c;
        return e1Var;
    }

    Iterator<Map.Entry<T, Object>> r() {
        return this.f86813a.isEmpty() ? Collections.emptyIterator() : this.f86815c ? new w1.c(this.f86813a.i().iterator()) : this.f86813a.i().iterator();
    }

    public Map<T, Object> t() {
        if (!this.f86815c) {
            return this.f86813a.p() ? this.f86813a : Collections.unmodifiableMap(this.f86813a);
        }
        r3 r3VarL = l(this.f86813a, false, true);
        if (this.f86813a.p()) {
            r3VarL.q();
        }
        return r3VarL;
    }

    public Object u(final T descriptor) {
        Object obj = this.f86813a.get(descriptor);
        return obj instanceof w1 ? ((w1) obj).p() : obj;
    }

    public int v() {
        int iL = this.f86813a.l();
        int iW = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            iW += w(this.f86813a.k(i10));
        }
        Iterator it = this.f86813a.n().iterator();
        while (it.hasNext()) {
            iW += w((Map.Entry) it.next());
        }
        return iW;
    }

    public Object x(final T descriptor, final int index) {
        if (!descriptor.o0()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(descriptor);
        if (objU != null) {
            return ((List) objU).get(index);
        }
        throw new IndexOutOfBoundsException();
    }

    public int y(final T descriptor) {
        if (!descriptor.o0()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objU = u(descriptor);
        if (objU == null) {
            return 0;
        }
        return ((List) objU).size();
    }

    public int z() {
        int iL = this.f86813a.l();
        int iQ = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            Map.Entry<K, Object> entryK = this.f86813a.k(i10);
            iQ += q((c) entryK.getKey(), entryK.getValue());
        }
        Iterator it = this.f86813a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iQ += q((c) entry.getKey(), entry.getValue());
        }
        return iQ;
    }

    private e1() {
        this.f86813a = r3.r();
    }

    private e1(final boolean dummy) {
        this(r3.r());
        J();
    }

    private e1(r3<T, Object> fields) {
        this.f86813a = fields;
        J();
    }
}