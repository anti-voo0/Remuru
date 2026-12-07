package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.e1;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f86987a = D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n4<?, ?> f86988b = F();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n4<?, ?> f86989c = new p4();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f86990d = 40;

    private q3() {
    }

    static int A(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f2)) {
            int iB1 = 0;
            while (i10 < size) {
                iB1 += CodedOutputStream.b1(list.get(i10).longValue());
                i10++;
            }
            return iB1;
        }
        f2 f2Var = (f2) list;
        int iB12 = 0;
        while (i10 < size) {
            iB12 += CodedOutputStream.b1(f2Var.getLong(i10));
            i10++;
        }
        return iB12;
    }

    public static void A0(int fieldNumber, List<String> value, y4 writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.x(fieldNumber, value);
    }

    @x
    static <UT, UB> UB B(Object obj, int i10, List<Integer> list, r1.d<?> dVar, UB ub2, n4<UT, UB> n4Var) {
        if (dVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.a(iIntValue) == null) {
                    ub2 = (UB) O(obj, i10, iIntValue, ub2, n4Var);
                    it.remove();
                }
            }
            return ub2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = list.get(i12);
            int iIntValue2 = num.intValue();
            if (dVar.a(iIntValue2) != null) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) O(obj, i10, iIntValue2, ub2, n4Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static void B0(int fieldNumber, int value, y4 writer) throws IOException {
        if (value != 0) {
            writer.l(fieldNumber, value);
        }
    }

    @x
    static <UT, UB> UB C(Object obj, int i10, List<Integer> list, r1.e eVar, UB ub2, n4<UT, UB> n4Var) {
        if (eVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.a(iIntValue)) {
                    ub2 = (UB) O(obj, i10, iIntValue, ub2, n4Var);
                    it.remove();
                }
            }
            return ub2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = list.get(i12);
            int iIntValue2 = num.intValue();
            if (eVar.a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub2 = (UB) O(obj, i10, iIntValue2, ub2, n4Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static void C0(int fieldNumber, List<Integer> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.j(fieldNumber, value, packed);
    }

    private static Class<?> D() {
        if (i3.f86854d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void D0(int fieldNumber, long value, y4 writer) throws IOException {
        if (value != 0) {
            writer.f(fieldNumber, value);
        }
    }

    static Object E(Class<?> clazz, String name) {
        try {
            Field[] declaredFields = Class.forName(clazz.getName() + "$" + P(name, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return s4.S(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + name + " in " + clazz.getName());
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public static void E0(int fieldNumber, List<Long> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.m(fieldNumber, value, packed);
    }

    private static n4<?, ?> F() {
        try {
            Class<?> clsG = G();
            if (clsG == null) {
                return null;
            }
            return (n4) clsG.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> G() {
        if (i3.f86854d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends e1.c<FT>> void H(v0<FT> schema, T message, T other) {
        e1<T> e1VarC = schema.c(other);
        if (e1VarC.C()) {
            return;
        }
        schema.d(message).K(e1VarC);
    }

    static <T> void I(j2 mapFieldSchema, T message, T o10, long offset) {
        s4.t0(message, offset, mapFieldSchema.a(s4.Q(message, offset), s4.Q(o10, offset)));
    }

    static <T, UT, UB> void J(n4<UT, UB> schema, T message, T other) {
        schema.q(message, schema.k(schema.g(message), schema.g(other)));
    }

    public static void K(Class<?> messageType) {
        Class<?> cls;
        if (!k1.class.isAssignableFrom(messageType) && !i3.f86854d && (cls = f86987a) != null && !cls.isAssignableFrom(messageType)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean L(Object a10, Object b10) {
        if (a10 != b10) {
            return a10 != null && a10.equals(b10);
        }
        return true;
    }

    public static boolean M(int lo, int hi, int numFields) {
        if (hi < 40) {
            return true;
        }
        long j10 = ((long) hi) - ((long) lo);
        long j11 = numFields;
        return j10 + 10 <= ((j11 + 3) * 3) + ((2 * j11) + 3);
    }

    public static boolean N(z0[] fields) {
        if (fields.length == 0) {
            return false;
        }
        return M(fields[0].o(), fields[fields.length - 1].o(), fields.length);
    }

    @x
    static <UT, UB> UB O(Object obj, int i10, int i11, UB ub2, n4<UT, UB> n4Var) {
        if (ub2 == null) {
            ub2 = n4Var.f(obj);
        }
        n4Var.e(ub2, i10, i11);
        return ub2;
    }

    static String P(String name, boolean capNext) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < name.length(); i10++) {
            char cCharAt = name.charAt(i10);
            if ('a' > cCharAt || cCharAt > 'z') {
                if ('A' > cCharAt || cCharAt > 'Z') {
                    if ('0' <= cCharAt && cCharAt <= '9') {
                        sb2.append(cCharAt);
                    }
                    capNext = true;
                } else if (i10 != 0 || capNext) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append((char) (cCharAt + StringUtil.SPACE));
                }
            } else if (capNext) {
                sb2.append((char) (cCharAt - ' '));
            } else {
                sb2.append(cCharAt);
            }
            capNext = false;
        }
        return sb2.toString();
    }

    public static n4<?, ?> Q() {
        return f86988b;
    }

    public static n4<?, ?> R() {
        return f86989c;
    }

    public static void S(int fieldNumber, boolean value, y4 writer) throws IOException {
        if (value) {
            writer.p(fieldNumber, true);
        }
    }

    public static void T(int fieldNumber, List<Boolean> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.H(fieldNumber, value, packed);
    }

    public static void U(int fieldNumber, u value, y4 writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.S(fieldNumber, value);
    }

    public static void V(int fieldNumber, List<u> value, y4 writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.w(fieldNumber, value);
    }

    public static void W(int fieldNumber, double value, y4 writer) throws IOException {
        if (Double.doubleToRawLongBits(value) != 0) {
            writer.B(fieldNumber, value);
        }
    }

    public static void X(int fieldNumber, List<Double> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.v(fieldNumber, value, packed);
    }

    public static void Y(int fieldNumber, int value, y4 writer) throws IOException {
        if (value != 0) {
            writer.K(fieldNumber, value);
        }
    }

    public static void Z(int fieldNumber, List<Integer> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.A(fieldNumber, value, packed);
    }

    static int a(int fieldNumber, List<?> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!packed) {
            return CodedOutputStream.a0(fieldNumber, true) * size;
        }
        return CodedOutputStream.Z0(size) + size + CodedOutputStream.X0(fieldNumber);
    }

    public static void a0(int fieldNumber, int value, y4 writer) throws IOException {
        if (value != 0) {
            writer.c(fieldNumber, value);
        }
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int fieldNumber, List<Integer> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.i(fieldNumber, value, packed);
    }

    static int c(int fieldNumber, List<u> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(fieldNumber) * size;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iX0 += CodedOutputStream.h0(list.get(i10));
        }
        return iX0;
    }

    public static void c0(int fieldNumber, long value, y4 writer) throws IOException {
        if (value != 0) {
            writer.n(fieldNumber, value);
        }
    }

    static int d(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        if (!packed) {
            return (CodedOutputStream.X0(fieldNumber) * size) + iE;
        }
        return CodedOutputStream.Z0(iE) + iE + CodedOutputStream.X0(fieldNumber);
    }

    public static void d0(int fieldNumber, List<Long> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.s(fieldNumber, value, packed);
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q1)) {
            int iL0 = 0;
            while (i10 < size) {
                iL0 += CodedOutputStream.l0(list.get(i10).intValue());
                i10++;
            }
            return iL0;
        }
        q1 q1Var = (q1) list;
        int iL02 = 0;
        while (i10 < size) {
            iL02 += CodedOutputStream.l0(q1Var.getInt(i10));
            i10++;
        }
        return iL02;
    }

    public static void e0(int fieldNumber, float value, y4 writer) throws IOException {
        if (Float.floatToRawIntBits(value) != 0) {
            writer.J(fieldNumber, value);
        }
    }

    static int f(int fieldNumber, List<?> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!packed) {
            return CodedOutputStream.m0(fieldNumber, 0) * size;
        }
        int i10 = size * 4;
        return CodedOutputStream.Z0(i10) + i10 + CodedOutputStream.X0(fieldNumber);
    }

    public static void f0(int fieldNumber, List<Float> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.a(fieldNumber, value, packed);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    public static void g0(int fieldNumber, List<?> value, y4 writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.d(fieldNumber, value);
    }

    static int h(int fieldNumber, List<?> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!packed) {
            return CodedOutputStream.o0(fieldNumber, 0L) * size;
        }
        int i10 = size * 8;
        return CodedOutputStream.Z0(i10) + i10 + CodedOutputStream.X0(fieldNumber);
    }

    public static void h0(int fieldNumber, List<?> value, y4 writer, o3 schema) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.R(fieldNumber, value, schema);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    public static void i0(int fieldNumber, int value, y4 writer) throws IOException {
        if (value != 0) {
            writer.h(fieldNumber, value);
        }
    }

    static int j(int fieldNumber, List<o2> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS0 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iS0 += CodedOutputStream.s0(fieldNumber, list.get(i10));
        }
        return iS0;
    }

    public static void j0(int fieldNumber, List<Integer> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.g(fieldNumber, value, packed);
    }

    static int k(int fieldNumber, List<o2> list, o3 schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT0 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iT0 += CodedOutputStream.t0(fieldNumber, list.get(i10), schema);
        }
        return iT0;
    }

    public static void k0(int fieldNumber, long value, y4 writer) throws IOException {
        if (value != 0) {
            writer.F(fieldNumber, value);
        }
    }

    static int l(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM = m(list);
        if (!packed) {
            return (CodedOutputStream.X0(fieldNumber) * size) + iM;
        }
        return CodedOutputStream.Z0(iM) + iM + CodedOutputStream.X0(fieldNumber);
    }

    public static void l0(int fieldNumber, List<Long> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.L(fieldNumber, value, packed);
    }

    static int m(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q1)) {
            int iX0 = 0;
            while (i10 < size) {
                iX0 += CodedOutputStream.x0(list.get(i10).intValue());
                i10++;
            }
            return iX0;
        }
        q1 q1Var = (q1) list;
        int iX02 = 0;
        while (i10 < size) {
            iX02 += CodedOutputStream.x0(q1Var.getInt(i10));
            i10++;
        }
        return iX02;
    }

    public static void m0(int fieldNumber, List<?> value, y4 writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        Iterator<?> it = value.iterator();
        while (it.hasNext()) {
            ((x1) it.next()).o(writer, fieldNumber);
        }
    }

    static int n(int fieldNumber, List<Long> list, boolean packed) {
        if (list.size() == 0) {
            return 0;
        }
        int iO = o(list);
        if (packed) {
            return CodedOutputStream.Z0(iO) + iO + CodedOutputStream.X0(fieldNumber);
        }
        return (CodedOutputStream.X0(fieldNumber) * list.size()) + iO;
    }

    public static void n0(int fieldNumber, Object value, y4 writer) throws IOException {
        if (value != null) {
            writer.E(fieldNumber, value);
        }
    }

    static int o(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f2)) {
            int iZ0 = 0;
            while (i10 < size) {
                iZ0 += CodedOutputStream.z0(list.get(i10).longValue());
                i10++;
            }
            return iZ0;
        }
        f2 f2Var = (f2) list;
        int iZ02 = 0;
        while (i10 < size) {
            iZ02 += CodedOutputStream.z0(f2Var.getLong(i10));
            i10++;
        }
        return iZ02;
    }

    public static void o0(int fieldNumber, List<?> value, y4 writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.o(fieldNumber, value);
    }

    static int p(int fieldNumber, Object value, o3 schema) {
        return value instanceof x1 ? CodedOutputStream.B0(fieldNumber, (x1) value) : CodedOutputStream.G0(fieldNumber, (o2) value, schema);
    }

    public static void p0(int fieldNumber, List<?> value, y4 writer, o3 schema) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.P(fieldNumber, value, schema);
    }

    static int q(int fieldNumber, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(fieldNumber) * size;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            iX0 = (obj instanceof x1 ? CodedOutputStream.C0((x1) obj) : CodedOutputStream.H0((o2) obj)) + iX0;
        }
        return iX0;
    }

    public static void q0(int fieldNumber, int value, y4 writer) throws IOException {
        if (value != 0) {
            writer.q(fieldNumber, value);
        }
    }

    static int r(int fieldNumber, List<?> list, o3 schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(fieldNumber) * size;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            iX0 = obj instanceof x1 ? CodedOutputStream.C0((x1) obj) + iX0 : iX0 + CodedOutputStream.I0((o2) obj, schema);
        }
        return iX0;
    }

    public static void r0(int fieldNumber, List<Integer> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.G(fieldNumber, value, packed);
    }

    static int s(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        if (!packed) {
            return (CodedOutputStream.X0(fieldNumber) * size) + iT;
        }
        return CodedOutputStream.Z0(iT) + iT + CodedOutputStream.X0(fieldNumber);
    }

    public static void s0(int fieldNumber, long value, y4 writer) throws IOException {
        if (value != 0) {
            writer.y(fieldNumber, value);
        }
    }

    static int t(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q1)) {
            int iS0 = 0;
            while (i10 < size) {
                iS0 += CodedOutputStream.S0(list.get(i10).intValue());
                i10++;
            }
            return iS0;
        }
        q1 q1Var = (q1) list;
        int iS02 = 0;
        while (i10 < size) {
            iS02 += CodedOutputStream.S0(q1Var.getInt(i10));
            i10++;
        }
        return iS02;
    }

    public static void t0(int fieldNumber, List<Long> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.C(fieldNumber, value, packed);
    }

    static int u(int fieldNumber, List<Long> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = v(list);
        if (!packed) {
            return (CodedOutputStream.X0(fieldNumber) * size) + iV;
        }
        return CodedOutputStream.Z0(iV) + iV + CodedOutputStream.X0(fieldNumber);
    }

    public static void u0(int fieldNumber, int value, y4 writer) throws IOException {
        if (value != 0) {
            writer.M(fieldNumber, value);
        }
    }

    static int v(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f2)) {
            int iU0 = 0;
            while (i10 < size) {
                iU0 += CodedOutputStream.U0(list.get(i10).longValue());
                i10++;
            }
            return iU0;
        }
        f2 f2Var = (f2) list;
        int iU02 = 0;
        while (i10 < size) {
            iU02 += CodedOutputStream.U0(f2Var.getLong(i10));
            i10++;
        }
        return iU02;
    }

    public static void v0(int fieldNumber, List<Integer> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.u(fieldNumber, value, packed);
    }

    static int w(int fieldNumber, List<?> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(fieldNumber) * size;
        if (!(list instanceof z1)) {
            while (i10 < size) {
                Object obj = list.get(i10);
                iX0 = (obj instanceof u ? CodedOutputStream.h0((u) obj) : CodedOutputStream.W0((String) obj)) + iX0;
                i10++;
            }
            return iX0;
        }
        z1 z1Var = (z1) list;
        while (i10 < size) {
            Object objK0 = z1Var.k0(i10);
            iX0 = (objK0 instanceof u ? CodedOutputStream.h0((u) objK0) : CodedOutputStream.W0((String) objK0)) + iX0;
            i10++;
        }
        return iX0;
    }

    public static void w0(int fieldNumber, long value, y4 writer) throws IOException {
        if (value != 0) {
            writer.k(fieldNumber, value);
        }
    }

    static int x(int fieldNumber, List<Integer> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        if (!packed) {
            return (CodedOutputStream.X0(fieldNumber) * size) + iY;
        }
        return CodedOutputStream.Z0(iY) + iY + CodedOutputStream.X0(fieldNumber);
    }

    public static void x0(int fieldNumber, List<Long> value, y4 writer, boolean packed) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.z(fieldNumber, value, packed);
    }

    static int y(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q1)) {
            int iZ0 = 0;
            while (i10 < size) {
                iZ0 += CodedOutputStream.Z0(list.get(i10).intValue());
                i10++;
            }
            return iZ0;
        }
        q1 q1Var = (q1) list;
        int iZ02 = 0;
        while (i10 < size) {
            iZ02 += CodedOutputStream.Z0(q1Var.getInt(i10));
            i10++;
        }
        return iZ02;
    }

    public static void y0(int fieldNumber, Object value, y4 writer) throws IOException {
        if (value instanceof String) {
            z0(fieldNumber, (String) value, writer);
        } else {
            U(fieldNumber, (u) value, writer);
        }
    }

    static int z(int fieldNumber, List<Long> list, boolean packed) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = A(list);
        if (!packed) {
            return (CodedOutputStream.X0(fieldNumber) * size) + iA;
        }
        return CodedOutputStream.Z0(iA) + iA + CodedOutputStream.X0(fieldNumber);
    }

    private static void z0(int fieldNumber, String value, y4 writer) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        writer.e(fieldNumber, value);
    }
}