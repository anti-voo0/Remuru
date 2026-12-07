package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.c1;
import androidx.datastore.preferences.protobuf.p1;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes2.dex */
final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f45032a = D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m4<?, ?> f45033b = F(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m4<?, ?> f45034c = F(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m4<?, ?> f45035d = new o4();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f45036e = 40;

    private p3() {
    }

    static int A(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z1)) {
            int iB1 = 0;
            while (i10 < size) {
                iB1 += CodedOutputStream.b1(list.get(i10).longValue());
                i10++;
            }
            return iB1;
        }
        z1 z1Var = (z1) list;
        int iB12 = 0;
        while (i10 < size) {
            iB12 += CodedOutputStream.b1(z1Var.getLong(i10));
            i10++;
        }
        return iB12;
    }

    private static void A0(int i10, String str, w4 w4Var) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        w4Var.e(i10, str);
    }

    static <UT, UB> UB B(int i10, List<Integer> list, p1.d<?> dVar, UB ub2, m4<UT, UB> m4Var) {
        if (dVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.a(iIntValue) == null) {
                    ub2 = (UB) Q(i10, iIntValue, ub2, m4Var);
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
                ub2 = (UB) Q(i10, iIntValue2, ub2, m4Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static void B0(int i10, List<String> list, w4 w4Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.x(i10, list);
    }

    static <UT, UB> UB C(int i10, List<Integer> list, p1.e eVar, UB ub2, m4<UT, UB> m4Var) {
        if (eVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.a(iIntValue)) {
                    ub2 = (UB) Q(i10, iIntValue, ub2, m4Var);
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
                ub2 = (UB) Q(i10, iIntValue2, ub2, m4Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub2;
    }

    public static void C0(int i10, int i11, w4 w4Var) throws IOException {
        if (i11 != 0) {
            w4Var.l(i10, i11);
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void D0(int i10, List<Integer> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.j(i10, list, z10);
    }

    static Object E(Class<?> cls, String str) {
        try {
            Field[] declaredFields = Class.forName(cls.getName() + "$" + R(str, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return q4.Q(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public static void E0(int i10, long j10, w4 w4Var) throws IOException {
        if (j10 != 0) {
            w4Var.f(i10, j10);
        }
    }

    private static m4<?, ?> F(boolean z10) {
        try {
            Class<?> clsG = G();
            if (clsG == null) {
                return null;
            }
            return (m4) clsG.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void F0(int i10, List<Long> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.m(i10, list, z10);
    }

    private static Class<?> G() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends c1.c<FT>> void H(t0<FT> t0Var, T t10, T t11) {
        c1<T> c1VarC = t0Var.c(t11);
        if (c1VarC.C()) {
            return;
        }
        t0Var.d(t10).J(c1VarC);
    }

    static <T> void I(d2 d2Var, T t10, T t11, long j10) {
        q4.q0(t10, j10, d2Var.a(q4.O(t10, j10), q4.O(t11, j10)));
    }

    static <T, UT, UB> void J(m4<UT, UB> m4Var, T t10, T t11) {
        m4Var.p(t10, m4Var.k(m4Var.g(t10), m4Var.g(t11)));
    }

    public static m4<?, ?> K() {
        return f45033b;
    }

    public static m4<?, ?> L() {
        return f45034c;
    }

    public static void M(Class<?> cls) {
        Class<?> cls2;
        if (!i1.class.isAssignableFrom(cls) && (cls2 = f45032a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean N(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean O(int i10, int i11, int i12) {
        if (i11 < 40) {
            return true;
        }
        long j10 = ((long) i11) - ((long) i10);
        long j11 = i12;
        return j10 + 10 <= ((j11 + 3) * 3) + ((2 * j11) + 3);
    }

    public static boolean P(x0[] x0VarArr) {
        if (x0VarArr.length == 0) {
            return false;
        }
        return O(x0VarArr[0].o(), x0VarArr[x0VarArr.length - 1].o(), x0VarArr.length);
    }

    static <UT, UB> UB Q(int i10, int i11, UB ub2, m4<UT, UB> m4Var) {
        if (ub2 == null) {
            ub2 = m4Var.n();
        }
        m4Var.e(ub2, i10, i11);
        return ub2;
    }

    static String R(String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if ('a' > cCharAt || cCharAt > 'z') {
                if ('A' > cCharAt || cCharAt > 'Z') {
                    if ('0' <= cCharAt && cCharAt <= '9') {
                        sb2.append(cCharAt);
                    }
                    z10 = true;
                } else if (i10 != 0 || z10) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append((char) (cCharAt + StringUtil.SPACE));
                }
            } else if (z10) {
                sb2.append((char) (cCharAt - ' '));
            } else {
                sb2.append(cCharAt);
            }
            z10 = false;
        }
        return sb2.toString();
    }

    public static m4<?, ?> S() {
        return f45035d;
    }

    public static void T(int i10, boolean z10, w4 w4Var) throws IOException {
        if (z10) {
            w4Var.p(i10, true);
        }
    }

    public static void U(int i10, List<Boolean> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.H(i10, list, z10);
    }

    public static void V(int i10, w wVar, w4 w4Var) throws IOException {
        if (wVar == null || wVar.isEmpty()) {
            return;
        }
        w4Var.N(i10, wVar);
    }

    public static void W(int i10, List<w> list, w4 w4Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.w(i10, list);
    }

    public static void X(int i10, double d10, w4 w4Var) throws IOException {
        if (Double.compare(d10, 0.0d) != 0) {
            w4Var.B(i10, d10);
        }
    }

    public static void Y(int i10, List<Double> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.v(i10, list, z10);
    }

    public static void Z(int i10, int i11, w4 w4Var) throws IOException {
        if (i11 != 0) {
            w4Var.K(i10, i11);
        }
    }

    static int a(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z10) {
            return CodedOutputStream.a0(i10, true) * size;
        }
        return CodedOutputStream.Z0(size) + size + CodedOutputStream.X0(i10);
    }

    public static void a0(int i10, List<Integer> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.A(i10, list, z10);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i10, int i11, w4 w4Var) throws IOException {
        if (i11 != 0) {
            w4Var.c(i10, i11);
        }
    }

    static int c(int i10, List<w> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iX0 += CodedOutputStream.h0(list.get(i11));
        }
        return iX0;
    }

    public static void c0(int i10, List<Integer> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.i(i10, list, z10);
    }

    static int d(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        if (!z10) {
            return (CodedOutputStream.X0(i10) * size) + iE;
        }
        return CodedOutputStream.Z0(iE) + iE + CodedOutputStream.X0(i10);
    }

    public static void d0(int i10, long j10, w4 w4Var) throws IOException {
        if (j10 != 0) {
            w4Var.n(i10, j10);
        }
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof n1)) {
            int iL0 = 0;
            while (i10 < size) {
                iL0 += CodedOutputStream.l0(list.get(i10).intValue());
                i10++;
            }
            return iL0;
        }
        n1 n1Var = (n1) list;
        int iL02 = 0;
        while (i10 < size) {
            iL02 += CodedOutputStream.l0(n1Var.getInt(i10));
            i10++;
        }
        return iL02;
    }

    public static void e0(int i10, List<Long> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.s(i10, list, z10);
    }

    static int f(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z10) {
            return CodedOutputStream.m0(i10, 0) * size;
        }
        int i11 = size * 4;
        return CodedOutputStream.Z0(i11) + i11 + CodedOutputStream.X0(i10);
    }

    public static void f0(int i10, float f10, w4 w4Var) throws IOException {
        if (Float.compare(f10, 0.0f) != 0) {
            w4Var.J(i10, f10);
        }
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    public static void g0(int i10, List<Float> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.a(i10, list, z10);
    }

    static int h(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (!z10) {
            return CodedOutputStream.o0(i10, 0L) * size;
        }
        int i11 = size * 8;
        return CodedOutputStream.Z0(i11) + i11 + CodedOutputStream.X0(i10);
    }

    public static void h0(int i10, List<?> list, w4 w4Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.d(i10, list);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    public static void i0(int i10, List<?> list, w4 w4Var, n3 n3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.Q(i10, list, n3Var);
    }

    static int j(int i10, List<i2> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS0 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iS0 += CodedOutputStream.s0(i10, list.get(i11));
        }
        return iS0;
    }

    public static void j0(int i10, int i11, w4 w4Var) throws IOException {
        if (i11 != 0) {
            w4Var.h(i10, i11);
        }
    }

    static int k(int i10, List<i2> list, n3 n3Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT0 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iT0 += CodedOutputStream.t0(i10, list.get(i11), n3Var);
        }
        return iT0;
    }

    public static void k0(int i10, List<Integer> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.g(i10, list, z10);
    }

    static int l(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM = m(list);
        if (!z10) {
            return (CodedOutputStream.X0(i10) * size) + iM;
        }
        return CodedOutputStream.Z0(iM) + iM + CodedOutputStream.X0(i10);
    }

    public static void l0(int i10, long j10, w4 w4Var) throws IOException {
        if (j10 != 0) {
            w4Var.F(i10, j10);
        }
    }

    static int m(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof n1)) {
            int iX0 = 0;
            while (i10 < size) {
                iX0 += CodedOutputStream.x0(list.get(i10).intValue());
                i10++;
            }
            return iX0;
        }
        n1 n1Var = (n1) list;
        int iX02 = 0;
        while (i10 < size) {
            iX02 += CodedOutputStream.x0(n1Var.getInt(i10));
            i10++;
        }
        return iX02;
    }

    public static void m0(int i10, List<Long> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.L(i10, list, z10);
    }

    static int n(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iO = o(list);
        if (z10) {
            return CodedOutputStream.Z0(iO) + iO + CodedOutputStream.X0(i10);
        }
        return (CodedOutputStream.X0(i10) * list.size()) + iO;
    }

    public static void n0(int i10, List<?> list, w4 w4Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            ((t1) it.next()).o(w4Var, i10);
        }
    }

    static int o(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z1)) {
            int iZ0 = 0;
            while (i10 < size) {
                iZ0 += CodedOutputStream.z0(list.get(i10).longValue());
                i10++;
            }
            return iZ0;
        }
        z1 z1Var = (z1) list;
        int iZ02 = 0;
        while (i10 < size) {
            iZ02 += CodedOutputStream.z0(z1Var.getLong(i10));
            i10++;
        }
        return iZ02;
    }

    public static void o0(int i10, Object obj, w4 w4Var) throws IOException {
        if (obj != null) {
            w4Var.E(i10, obj);
        }
    }

    static int p(int i10, Object obj, n3 n3Var) {
        return obj instanceof t1 ? CodedOutputStream.B0(i10, (t1) obj) : CodedOutputStream.G0(i10, (i2) obj, n3Var);
    }

    public static void p0(int i10, List<?> list, w4 w4Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.o(i10, list);
    }

    static int q(int i10, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iX0 = (obj instanceof t1 ? CodedOutputStream.C0((t1) obj) : CodedOutputStream.H0((i2) obj)) + iX0;
        }
        return iX0;
    }

    public static void q0(int i10, List<?> list, w4 w4Var, n3 n3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.S(i10, list, n3Var);
    }

    static int r(int i10, List<?> list, n3 n3Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iX0 = obj instanceof t1 ? CodedOutputStream.C0((t1) obj) + iX0 : iX0 + CodedOutputStream.I0((i2) obj, n3Var);
        }
        return iX0;
    }

    public static void r0(int i10, int i11, w4 w4Var) throws IOException {
        if (i11 != 0) {
            w4Var.q(i10, i11);
        }
    }

    static int s(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        if (!z10) {
            return (CodedOutputStream.X0(i10) * size) + iT;
        }
        return CodedOutputStream.Z0(iT) + iT + CodedOutputStream.X0(i10);
    }

    public static void s0(int i10, List<Integer> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.G(i10, list, z10);
    }

    static int t(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof n1)) {
            int iS0 = 0;
            while (i10 < size) {
                iS0 += CodedOutputStream.S0(list.get(i10).intValue());
                i10++;
            }
            return iS0;
        }
        n1 n1Var = (n1) list;
        int iS02 = 0;
        while (i10 < size) {
            iS02 += CodedOutputStream.S0(n1Var.getInt(i10));
            i10++;
        }
        return iS02;
    }

    public static void t0(int i10, long j10, w4 w4Var) throws IOException {
        if (j10 != 0) {
            w4Var.y(i10, j10);
        }
    }

    static int u(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = v(list);
        if (!z10) {
            return (CodedOutputStream.X0(i10) * size) + iV;
        }
        return CodedOutputStream.Z0(iV) + iV + CodedOutputStream.X0(i10);
    }

    public static void u0(int i10, List<Long> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.C(i10, list, z10);
    }

    static int v(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z1)) {
            int iU0 = 0;
            while (i10 < size) {
                iU0 += CodedOutputStream.U0(list.get(i10).longValue());
                i10++;
            }
            return iU0;
        }
        z1 z1Var = (z1) list;
        int iU02 = 0;
        while (i10 < size) {
            iU02 += CodedOutputStream.U0(z1Var.getLong(i10));
            i10++;
        }
        return iU02;
    }

    public static void v0(int i10, int i11, w4 w4Var) throws IOException {
        if (i11 != 0) {
            w4Var.M(i10, i11);
        }
    }

    static int w(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iX0 = CodedOutputStream.X0(i10) * size;
        if (!(list instanceof v1)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iX0 = (obj instanceof w ? CodedOutputStream.h0((w) obj) : CodedOutputStream.W0((String) obj)) + iX0;
                i11++;
            }
            return iX0;
        }
        v1 v1Var = (v1) list;
        while (i11 < size) {
            Object objK0 = v1Var.k0(i11);
            iX0 = (objK0 instanceof w ? CodedOutputStream.h0((w) objK0) : CodedOutputStream.W0((String) objK0)) + iX0;
            i11++;
        }
        return iX0;
    }

    public static void w0(int i10, List<Integer> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.u(i10, list, z10);
    }

    static int x(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        if (!z10) {
            return (CodedOutputStream.X0(i10) * size) + iY;
        }
        return CodedOutputStream.Z0(iY) + iY + CodedOutputStream.X0(i10);
    }

    public static void x0(int i10, long j10, w4 w4Var) throws IOException {
        if (j10 != 0) {
            w4Var.k(i10, j10);
        }
    }

    static int y(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof n1)) {
            int iZ0 = 0;
            while (i10 < size) {
                iZ0 += CodedOutputStream.Z0(list.get(i10).intValue());
                i10++;
            }
            return iZ0;
        }
        n1 n1Var = (n1) list;
        int iZ02 = 0;
        while (i10 < size) {
            iZ02 += CodedOutputStream.Z0(n1Var.getInt(i10));
            i10++;
        }
        return iZ02;
    }

    public static void y0(int i10, List<Long> list, w4 w4Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        w4Var.z(i10, list, z10);
    }

    static int z(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = A(list);
        if (!z10) {
            return (CodedOutputStream.X0(i10) * size) + iA;
        }
        return CodedOutputStream.Z0(iA) + iA + CodedOutputStream.X0(i10);
    }

    public static void z0(int i10, Object obj, w4 w4Var) throws IOException {
        if (obj instanceof String) {
            A0(i10, (String) obj, w4Var);
        } else {
            V(i10, (w) obj, w4Var);
        }
    }
}