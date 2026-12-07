package org.objectweb.asm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f117306e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f117307f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f117308g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f117309h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f117310i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f117311j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f117312k = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f117313l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f117314m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f117315n = 9;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f117316o = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f117317p = 11;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f117318q = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f117328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f117329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f117330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f117331d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f117319r = "VZCBSIFJD";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b0 f117320s = new b0(0, "VZCBSIFJD", 0, 1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b0 f117321t = new b0(1, "VZCBSIFJD", 1, 2);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b0 f117322u = new b0(2, "VZCBSIFJD", 2, 3);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b0 f117323v = new b0(3, "VZCBSIFJD", 3, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b0 f117324w = new b0(4, "VZCBSIFJD", 4, 5);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b0 f117325x = new b0(5, "VZCBSIFJD", 5, 6);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b0 f117326y = new b0(6, "VZCBSIFJD", 6, 7);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b0 f117327z = new b0(7, "VZCBSIFJD", 7, 8);
    public static final b0 A = new b0(8, "VZCBSIFJD", 8, 9);

    private b0(int i10, String str, int i11, int i12) {
        this.f117328a = i10;
        this.f117329b = str;
        this.f117330c = i11;
        this.f117331d = i12;
    }

    public static b0 B(Class<?> cls) {
        if (!cls.isPrimitive()) {
            return C(k(cls));
        }
        if (cls == Integer.TYPE) {
            return f117325x;
        }
        if (cls == Void.TYPE) {
            return f117320s;
        }
        if (cls == Boolean.TYPE) {
            return f117321t;
        }
        if (cls == Byte.TYPE) {
            return f117323v;
        }
        if (cls == Character.TYPE) {
            return f117322u;
        }
        if (cls == Short.TYPE) {
            return f117324w;
        }
        if (cls == Double.TYPE) {
            return A;
        }
        if (cls == Float.TYPE) {
            return f117326y;
        }
        if (cls == Long.TYPE) {
            return f117327z;
        }
        throw new AssertionError();
    }

    public static b0 C(String str) {
        return F(str, 0, str.length());
    }

    public static b0 D(Constructor<?> constructor) {
        return C(i(constructor));
    }

    public static b0 E(Method method) {
        return C(p(method));
    }

    private static b0 F(String str, int i10, int i11) {
        char cCharAt = str.charAt(i10);
        if (cCharAt == '(') {
            return new b0(11, str, i10, i11);
        }
        if (cCharAt == 'F') {
            return f117326y;
        }
        if (cCharAt == 'L') {
            return new b0(10, str, i10 + 1, i11 - 1);
        }
        if (cCharAt == 'S') {
            return f117324w;
        }
        if (cCharAt == 'V') {
            return f117320s;
        }
        if (cCharAt == 'I') {
            return f117325x;
        }
        if (cCharAt == 'J') {
            return f117327z;
        }
        if (cCharAt == 'Z') {
            return f117321t;
        }
        if (cCharAt == '[') {
            return new b0(9, str, i10, i11);
        }
        switch (cCharAt) {
            case 'B':
                return f117323v;
            case 'C':
                return f117322u;
            case d0.f117360p /* 68 */:
                return A;
            default:
                throw new IllegalArgumentException("Invalid descriptor: ".concat(str));
        }
    }

    private static void a(Class<?> cls, StringBuilder sb2) {
        char c10;
        while (cls.isArray()) {
            sb2.append('[');
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            sb2.append('L');
            sb2.append(o(cls));
            sb2.append(';');
            return;
        }
        if (cls == Integer.TYPE) {
            c10 = 'I';
        } else if (cls == Void.TYPE) {
            c10 = 'V';
        } else if (cls == Boolean.TYPE) {
            c10 = 'Z';
        } else if (cls == Byte.TYPE) {
            c10 = 'B';
        } else if (cls == Character.TYPE) {
            c10 = 'C';
        } else if (cls == Short.TYPE) {
            c10 = 'S';
        } else if (cls == Double.TYPE) {
            c10 = 'D';
        } else if (cls == Float.TYPE) {
            c10 = 'F';
        } else {
            if (cls != Long.TYPE) {
                throw new AssertionError();
            }
            c10 = 'J';
        }
        sb2.append(c10);
    }

    private void b(StringBuilder sb2) {
        int i10 = this.f117328a;
        if (i10 == 10) {
            sb2.append((CharSequence) this.f117329b, this.f117330c - 1, this.f117331d + 1);
        } else {
            if (i10 != 12) {
                sb2.append((CharSequence) this.f117329b, this.f117330c, this.f117331d);
                return;
            }
            sb2.append('L');
            sb2.append((CharSequence) this.f117329b, this.f117330c, this.f117331d);
            sb2.append(';');
        }
    }

    public static b0[] d(String str) {
        int i10 = 0;
        int i11 = 0;
        int iMax = 1;
        while (str.charAt(iMax) != ')') {
            while (str.charAt(iMax) == '[') {
                iMax++;
            }
            int i12 = iMax + 1;
            iMax = str.charAt(iMax) == 'L' ? Math.max(i12, str.indexOf(59, i12) + 1) : i12;
            i11++;
        }
        b0[] b0VarArr = new b0[i11];
        int i13 = 1;
        while (str.charAt(i13) != ')') {
            int i14 = i13;
            while (str.charAt(i14) == '[') {
                i14++;
            }
            int iMax2 = i14 + 1;
            if (str.charAt(i14) == 'L') {
                iMax2 = Math.max(iMax2, str.indexOf(59, iMax2) + 1);
            }
            b0VarArr[i10] = F(str, i13, iMax2);
            i10++;
            i13 = iMax2;
        }
        return b0VarArr;
    }

    public static b0[] e(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        b0[] b0VarArr = new b0[parameterTypes.length];
        for (int length = parameterTypes.length - 1; length >= 0; length--) {
            b0VarArr[length] = B(parameterTypes[length]);
        }
        return b0VarArr;
    }

    public static int g(String str) {
        char cCharAt = str.charAt(1);
        int i10 = 1;
        int i11 = 1;
        while (cCharAt != ')') {
            if (cCharAt == 'J' || cCharAt == 'D') {
                i10++;
                i11 += 2;
            } else {
                while (str.charAt(i10) == '[') {
                    i10++;
                }
                int iMax = i10 + 1;
                if (str.charAt(i10) == 'L') {
                    iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
                }
                i11++;
                i10 = iMax;
            }
            cCharAt = str.charAt(i10);
        }
        char cCharAt2 = str.charAt(i10 + 1);
        if (cCharAt2 == 'V') {
            return i11 << 2;
        }
        return (i11 << 2) | ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
    }

    public static String i(Constructor<?> constructor) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        for (Class<?> cls : constructor.getParameterTypes()) {
            a(cls, sb2);
        }
        sb2.append(")V");
        return sb2.toString();
    }

    public static String k(Class<?> cls) {
        StringBuilder sb2 = new StringBuilder();
        a(cls, sb2);
        return sb2.toString();
    }

    public static String o(Class<?> cls) {
        return cls.getName().replace(org.apache.commons.io.j.f116242a, '/');
    }

    public static String p(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        for (Class<?> cls : method.getParameterTypes()) {
            a(cls, sb2);
        }
        sb2.append(')');
        a(method.getReturnType(), sb2);
        return sb2.toString();
    }

    public static String q(b0 b0Var, b0... b0VarArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        for (b0 b0Var2 : b0VarArr) {
            b0Var2.b(sb2);
        }
        sb2.append(')');
        b0Var.b(sb2);
        return sb2.toString();
    }

    public static b0 r(String str) {
        return new b0(11, str, 0, str.length());
    }

    public static b0 s(b0 b0Var, b0... b0VarArr) {
        return C(q(b0Var, b0VarArr));
    }

    public static b0 t(String str) {
        return new b0(str.charAt(0) == '[' ? 9 : 12, str, 0, str.length());
    }

    public static b0 w(String str) {
        return F(str, y(str), str.length());
    }

    public static b0 x(Method method) {
        return B(method.getReturnType());
    }

    static int y(String str) {
        int iMax = 1;
        while (str.charAt(iMax) != ')') {
            while (str.charAt(iMax) == '[') {
                iMax++;
            }
            int i10 = iMax + 1;
            iMax = str.charAt(iMax) == 'L' ? Math.max(i10, str.indexOf(59, i10) + 1) : i10;
        }
        return iMax + 1;
    }

    public int A() {
        int i10 = this.f117328a;
        if (i10 == 12) {
            return 10;
        }
        return i10;
    }

    public b0[] c() {
        return d(j());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        int i10 = this.f117328a;
        if (i10 == 12) {
            i10 = 10;
        }
        int i11 = b0Var.f117328a;
        if (i10 != (i11 != 12 ? i11 : 10)) {
            return false;
        }
        int i12 = this.f117330c;
        int i13 = this.f117331d;
        int i14 = b0Var.f117330c;
        if (i13 - i12 != b0Var.f117331d - i14) {
            return false;
        }
        while (i12 < i13) {
            if (this.f117329b.charAt(i12) != b0Var.f117329b.charAt(i14)) {
                return false;
            }
            i12++;
            i14++;
        }
        return true;
    }

    public int f() {
        return g(j());
    }

    public String h() {
        switch (this.f117328a) {
            case 0:
                return "void";
            case 1:
                return "boolean";
            case 2:
                return "char";
            case 3:
                return "byte";
            case 4:
                return "short";
            case 5:
                return "int";
            case 6:
                return "float";
            case 7:
                return "long";
            case 8:
                return "double";
            case 9:
                StringBuilder sb2 = new StringBuilder(m().h());
                for (int iL = l(); iL > 0; iL--) {
                    sb2.append("[]");
                }
                return sb2.toString();
            case 10:
            case 12:
                return this.f117329b.substring(this.f117330c, this.f117331d).replace('/', org.apache.commons.io.j.f116242a);
            case 11:
            default:
                throw new AssertionError();
        }
    }

    public int hashCode() {
        int i10 = this.f117328a;
        int iCharAt = (i10 == 12 ? 10 : i10) * 13;
        if (i10 >= 9) {
            int i11 = this.f117331d;
            for (int i12 = this.f117330c; i12 < i11; i12++) {
                iCharAt = (this.f117329b.charAt(i12) + iCharAt) * 17;
            }
        }
        return iCharAt;
    }

    public String j() {
        int i10 = this.f117328a;
        if (i10 == 10) {
            return this.f117329b.substring(this.f117330c - 1, this.f117331d + 1);
        }
        if (i10 != 12) {
            return this.f117329b.substring(this.f117330c, this.f117331d);
        }
        return "L" + this.f117329b.substring(this.f117330c, this.f117331d) + ';';
    }

    public int l() {
        int i10 = 1;
        while (this.f117329b.charAt(this.f117330c + i10) == '[') {
            i10++;
        }
        return i10;
    }

    public b0 m() {
        return F(this.f117329b, this.f117330c + l(), this.f117331d);
    }

    public String n() {
        return this.f117329b.substring(this.f117330c, this.f117331d);
    }

    public String toString() {
        return j();
    }

    public int u(int i10) {
        if (i10 == 46 || i10 == 79) {
            switch (this.f117328a) {
                case 0:
                case 11:
                    throw new UnsupportedOperationException();
                case 1:
                case 3:
                    return i10 + 5;
                case 2:
                    return i10 + 6;
                case 4:
                    return i10 + 7;
                case 5:
                    return i10;
                case 6:
                    return i10 + 2;
                case 7:
                    return i10 + 1;
                case 8:
                    return i10 + 3;
                case 9:
                case 10:
                case 12:
                    return i10 + 4;
                default:
                    throw new AssertionError();
            }
        }
        switch (this.f117328a) {
            case 0:
                if (i10 == 172) {
                    return w.f117696l3;
                }
                throw new UnsupportedOperationException();
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return i10;
            case 6:
                return i10 + 2;
            case 7:
                return i10 + 1;
            case 8:
                return i10 + 3;
            case 9:
            case 10:
            case 12:
                if (i10 == 21 || i10 == 54 || i10 == 172) {
                    return i10 + 4;
                }
                throw new UnsupportedOperationException();
            case 11:
                throw new UnsupportedOperationException();
            default:
                throw new AssertionError();
        }
    }

    public b0 v() {
        return w(j());
    }

    public int z() {
        switch (this.f117328a) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 12:
                return 1;
            case 7:
            case 8:
                return 2;
            case 11:
            default:
                throw new AssertionError();
        }
    }
}