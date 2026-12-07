package com.thetransactioncompany.jsonrpc2.util;

import androidx.camera.camera2.internal.y4;
import com.thetransactioncompany.jsonrpc2.JSONRPC2Error;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PositionalParamsRetriever.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Object> f95434a;

    public c(List<Object> list) {
        if (list == null) {
            throw new IllegalArgumentException("The parameters list must not be null");
        }
        this.f95434a = list;
    }

    private static JSONRPC2Error V(int i10) {
        return JSONRPC2Error.f95366g.a(": Parameter at position " + i10 + " caused an array exception");
    }

    private static JSONRPC2Error W(int i10) {
        return JSONRPC2Error.f95366g.a(": Parameter at position " + i10 + " has an unexpected JSON type");
    }

    private static <T extends Enum<T>> void X(int i10, Class<T> cls) throws JSONRPC2Error {
        StringBuilder sb2 = new StringBuilder(y4.a(": Enumerated parameter at position ", i10, " must have values "));
        T[] enumConstants = cls.getEnumConstants();
        for (int i11 = 0; i11 < enumConstants.length; i11++) {
            if (i11 > 0 && i11 == enumConstants.length - 1) {
                sb2.append(" or ");
            } else if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append('\"');
            sb2.append(enumConstants[i11].toString());
            sb2.append('\"');
        }
        throw JSONRPC2Error.f95366g.a(sb2.toString());
    }

    private static void Y(int i10, String[] strArr) throws JSONRPC2Error {
        StringBuilder sb2 = new StringBuilder(y4.a(": Enumerated parameter at position ", i10, "\" must have values "));
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (i11 > 0 && i11 == strArr.length - 1) {
                sb2.append(" or ");
            } else if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append('\"');
            sb2.append(strArr[i11]);
            sb2.append('\"');
        }
        throw JSONRPC2Error.f95366g.a(sb2.toString());
    }

    private static void Z(int i10) throws JSONRPC2Error {
        throw JSONRPC2Error.f95366g.a(": Missing parameter at position " + i10);
    }

    private static void a0(int i10) throws JSONRPC2Error {
        throw JSONRPC2Error.f95366g.a(": Parameter at position " + i10 + " must not be null");
    }

    public <T extends Enum<T>> T A(int i10, Class<T> cls, String str) throws JSONRPC2Error {
        return (T) B(i10, cls, str, false);
    }

    public <T extends Enum<T>> T B(int i10, Class<T> cls, String str, boolean z10) throws JSONRPC2Error {
        String str2 = (String) w(i10, String.class, str);
        if (str == null && str2 == null) {
            return null;
        }
        T t10 = (T) b.a(str2, cls, z10);
        if (t10 != null) {
            return t10;
        }
        X(i10, cls);
        throw null;
    }

    public String C(int i10, String[] strArr, String str) throws JSONRPC2Error {
        return D(i10, strArr, str, false);
    }

    public String D(int i10, String[] strArr, String str, boolean z10) throws JSONRPC2Error {
        String str2 = (String) w(i10, String.class, str);
        if (str == null && str2 == null) {
            return null;
        }
        String strB = b.b(str2, strArr, z10);
        if (strB != null) {
            return strB;
        }
        Y(i10, strArr);
        throw null;
    }

    public float E(int i10, float f10) throws JSONRPC2Error {
        return ((Number) w(i10, Number.class, Float.valueOf(f10))).floatValue();
    }

    public int F(int i10, int i11) throws JSONRPC2Error {
        return ((Number) w(i10, Number.class, Integer.valueOf(i11))).intValue();
    }

    public List<Object> G(int i10, List<Object> list) throws JSONRPC2Error {
        return H(i10, false, list);
    }

    public List<Object> H(int i10, boolean z10, List<Object> list) throws JSONRPC2Error {
        return (List) x(i10, List.class, z10, list);
    }

    public long I(int i10, long j10) throws JSONRPC2Error {
        return ((Number) w(i10, Number.class, Long.valueOf(j10))).longValue();
    }

    public Map<String, Object> J(int i10, Map<String, Object> map) throws JSONRPC2Error {
        return K(i10, false, map);
    }

    public Map<String, Object> K(int i10, boolean z10, Map<String, Object> map) throws JSONRPC2Error {
        try {
            return (Map) x(i10, Map.class, z10, map);
        } catch (ClassCastException unused) {
            throw W(i10);
        }
    }

    public String L(int i10, String str) throws JSONRPC2Error {
        return M(i10, false, str);
    }

    public String M(int i10, boolean z10, String str) throws JSONRPC2Error {
        return (String) x(i10, String.class, z10, str);
    }

    public String[] N(int i10, boolean z10, String[] strArr) throws JSONRPC2Error {
        return !U(i10) ? strArr : T(i10, z10);
    }

    public String[] O(int i10, String[] strArr) throws JSONRPC2Error {
        return N(i10, false, strArr);
    }

    public List<Object> P() {
        return this.f95434a;
    }

    public String Q(int i10) throws JSONRPC2Error {
        return R(i10, false);
    }

    public String R(int i10, boolean z10) throws JSONRPC2Error {
        return (String) i(i10, String.class, z10);
    }

    public String[] S(int i10) throws JSONRPC2Error {
        return T(i10, false);
    }

    public String[] T(int i10, boolean z10) throws JSONRPC2Error {
        List<Object> listS = s(i10, z10);
        if (listS == null) {
            return null;
        }
        try {
            return (String[]) listS.toArray(new String[0]);
        } catch (ArrayStoreException unused) {
            throw V(i10);
        }
    }

    public boolean U(int i10) {
        return i10 < this.f95434a.size();
    }

    @Override // com.thetransactioncompany.jsonrpc2.util.b
    public int c() {
        return this.f95434a.size();
    }

    public void d(int i10) throws JSONRPC2Error {
        if (i10 < this.f95434a.size()) {
            return;
        }
        Z(i10);
        throw null;
    }

    public <T> void e(int i10, Class<T> cls) throws JSONRPC2Error {
        f(i10, cls, false);
    }

    public <T> void f(int i10, Class<T> cls, boolean z10) throws JSONRPC2Error {
        d(i10);
        Object obj = this.f95434a.get(i10);
        if (obj != null) {
            if (!cls.isAssignableFrom(obj.getClass())) {
                throw W(i10);
            }
        } else {
            if (z10) {
                return;
            }
            a0(i10);
            throw null;
        }
    }

    public Object g(int i10) throws JSONRPC2Error {
        d(i10);
        return this.f95434a.get(i10);
    }

    public <T> T h(int i10, Class<T> cls) throws JSONRPC2Error {
        return (T) i(i10, cls, false);
    }

    public <T> T i(int i10, Class<T> cls, boolean z10) throws JSONRPC2Error {
        f(i10, cls, z10);
        try {
            return (T) this.f95434a.get(i10);
        } catch (ClassCastException unused) {
            throw W(i10);
        }
    }

    public boolean j(int i10) throws JSONRPC2Error {
        return ((Boolean) h(i10, Boolean.class)).booleanValue();
    }

    public double k(int i10) throws JSONRPC2Error {
        return ((Number) h(i10, Number.class)).doubleValue();
    }

    public <T extends Enum<T>> T l(int i10, Class<T> cls) throws JSONRPC2Error {
        return (T) m(i10, cls, false);
    }

    public <T extends Enum<T>> T m(int i10, Class<T> cls, boolean z10) throws JSONRPC2Error {
        T t10 = (T) b.a((String) h(i10, String.class), cls, z10);
        if (t10 != null) {
            return t10;
        }
        X(i10, cls);
        throw null;
    }

    public String n(int i10, String[] strArr) throws JSONRPC2Error {
        return o(i10, strArr, false);
    }

    public String o(int i10, String[] strArr, boolean z10) throws JSONRPC2Error {
        String strB = b.b((String) h(i10, String.class), strArr, z10);
        if (strB != null) {
            return strB;
        }
        Y(i10, strArr);
        throw null;
    }

    public float p(int i10) throws JSONRPC2Error {
        return ((Number) h(i10, Number.class)).floatValue();
    }

    public int q(int i10) throws JSONRPC2Error {
        return ((Number) h(i10, Number.class)).intValue();
    }

    public List<Object> r(int i10) throws JSONRPC2Error {
        return s(i10, false);
    }

    public List<Object> s(int i10, boolean z10) throws JSONRPC2Error {
        return (List) i(i10, List.class, z10);
    }

    public long t(int i10) throws JSONRPC2Error {
        return ((Number) h(i10, Number.class)).longValue();
    }

    public Map<String, Object> u(int i10) throws JSONRPC2Error {
        return v(i10, false);
    }

    public Map<String, Object> v(int i10, boolean z10) throws JSONRPC2Error {
        try {
            return (Map) i(i10, Map.class, z10);
        } catch (ClassCastException unused) {
            throw W(i10);
        }
    }

    public <T> T w(int i10, Class<T> cls, T t10) throws JSONRPC2Error {
        return (T) x(i10, cls, false, t10);
    }

    public <T> T x(int i10, Class<T> cls, boolean z10, T t10) throws JSONRPC2Error {
        if (!U(i10)) {
            return t10;
        }
        f(i10, cls, z10);
        try {
            return (T) this.f95434a.get(i10);
        } catch (ClassCastException unused) {
            throw W(i10);
        }
    }

    public boolean y(int i10, boolean z10) throws JSONRPC2Error {
        return ((Boolean) w(i10, Boolean.class, Boolean.valueOf(z10))).booleanValue();
    }

    public double z(int i10, double d10) throws JSONRPC2Error {
        return ((Number) w(i10, Number.class, Double.valueOf(d10))).doubleValue();
    }
}