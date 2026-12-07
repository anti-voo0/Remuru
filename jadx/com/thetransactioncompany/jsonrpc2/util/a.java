package com.thetransactioncompany.jsonrpc2.util;

import com.thetransactioncompany.jsonrpc2.JSONRPC2Error;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NamedParamsRetriever.java */
/* JADX INFO: loaded from: classes7.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f95433a;

    public a(Map<String, Object> map) {
        if (map == null) {
            throw new IllegalArgumentException("The parameters map must not be null");
        }
        this.f95433a = map;
    }

    private static JSONRPC2Error a0(String str) {
        return JSONRPC2Error.f95366g.a(": Parameter \"" + str + "\" caused an array exception");
    }

    private static JSONRPC2Error b0(String str) {
        return JSONRPC2Error.f95366g.a(": Parameter \"" + str + "\" has an unexpected JSON type");
    }

    private static <T extends Enum<T>> void c0(String str, Class<T> cls) throws JSONRPC2Error {
        StringBuilder sb2 = new StringBuilder(android.support.v4.media.d.a(": Enumerated parameter \"", str, "\" must have values "));
        T[] enumConstants = cls.getEnumConstants();
        for (int i10 = 0; i10 < enumConstants.length; i10++) {
            if (i10 > 0 && i10 == enumConstants.length - 1) {
                sb2.append(" or ");
            } else if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append('\"');
            sb2.append(enumConstants[i10].toString());
            sb2.append('\"');
        }
        throw JSONRPC2Error.f95366g.a(sb2.toString());
    }

    private static void d0(String str, String[] strArr) throws JSONRPC2Error {
        StringBuilder sb2 = new StringBuilder(android.support.v4.media.d.a(": Enumerated parameter \"", str, "\" must have values "));
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (i10 > 0 && i10 == strArr.length - 1) {
                sb2.append(" or ");
            } else if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append('\"');
            sb2.append(strArr[i10]);
            sb2.append('\"');
        }
        throw JSONRPC2Error.f95366g.a(sb2.toString());
    }

    private static void e0(String... strArr) throws JSONRPC2Error {
        if (strArr.length == 1) {
            throw JSONRPC2Error.f95366g.a(": Missing \"" + strArr[0] + "\" parameter");
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            if (sb2.length() > 0) {
                sb2.append(',');
            }
            sb2.append('\"');
            sb2.append(str);
            sb2.append('\"');
        }
        throw JSONRPC2Error.f95366g.a(": Missing " + ((Object) sb2) + " parameters");
    }

    private static void f0(String str) throws JSONRPC2Error {
        throw JSONRPC2Error.f95366g.a(": Parameter \"" + str + "\" must not be null");
    }

    public <T> T A(String str, Class<T> cls, boolean z10, T t10) throws JSONRPC2Error {
        if (!X(str)) {
            return t10;
        }
        f(str, cls, z10);
        try {
            return (T) this.f95433a.get(str);
        } catch (ClassCastException unused) {
            throw b0(str);
        }
    }

    public boolean B(String str, boolean z10) throws JSONRPC2Error {
        return ((Boolean) z(str, Boolean.class, Boolean.valueOf(z10))).booleanValue();
    }

    public double C(String str, double d10) throws JSONRPC2Error {
        return ((Number) z(str, Number.class, Double.valueOf(d10))).doubleValue();
    }

    public <T extends Enum<T>> T D(String str, Class<T> cls, T t10) throws JSONRPC2Error {
        return (T) E(str, cls, t10, false);
    }

    public <T extends Enum<T>> T E(String str, Class<T> cls, T t10, boolean z10) throws JSONRPC2Error {
        String str2 = t10 != null ? (String) z(str, String.class, t10.toString()) : (String) z(str, String.class, null);
        if (t10 == null && str2 == null) {
            return null;
        }
        T t11 = (T) b.a(str2, cls, z10);
        if (t11 != null) {
            return t11;
        }
        c0(str, cls);
        throw null;
    }

    public String F(String str, String[] strArr, String str2) throws JSONRPC2Error {
        return G(str, strArr, str2, false);
    }

    public String G(String str, String[] strArr, String str2, boolean z10) throws JSONRPC2Error {
        String str3 = (String) z(str, String.class, str2);
        if (str2 == null && str3 == null) {
            return null;
        }
        String strB = b.b(str3, strArr, z10);
        if (strB != null) {
            return strB;
        }
        d0(str, strArr);
        throw null;
    }

    public float H(String str, float f10) throws JSONRPC2Error {
        return ((Number) z(str, Number.class, Float.valueOf(f10))).floatValue();
    }

    public int I(String str, int i10) throws JSONRPC2Error {
        return ((Number) z(str, Number.class, Integer.valueOf(i10))).intValue();
    }

    public List<Object> J(String str, List<Object> list) throws JSONRPC2Error {
        return K(str, false, list);
    }

    public List<Object> K(String str, boolean z10, List<Object> list) throws JSONRPC2Error {
        return (List) A(str, List.class, z10, list);
    }

    public long L(String str, long j10) throws JSONRPC2Error {
        return ((Number) z(str, Number.class, Long.valueOf(j10))).longValue();
    }

    public Map<String, Object> M(String str, Map<String, Object> map) throws JSONRPC2Error {
        return N(str, false, map);
    }

    public Map<String, Object> N(String str, boolean z10, Map<String, Object> map) throws JSONRPC2Error {
        try {
            return (Map) A(str, Map.class, z10, map);
        } catch (ClassCastException unused) {
            throw b0(str);
        }
    }

    public String O(String str, String str2) throws JSONRPC2Error {
        return P(str, false, str2);
    }

    public String P(String str, boolean z10, String str2) throws JSONRPC2Error {
        return (String) A(str, String.class, z10, str2);
    }

    public String[] Q(String str, boolean z10, String[] strArr) throws JSONRPC2Error {
        return !X(str) ? strArr : W(str, z10);
    }

    public String[] R(String str, String[] strArr) throws JSONRPC2Error {
        return Q(str, false, strArr);
    }

    public Map<String, Object> S() {
        return this.f95433a;
    }

    public String T(String str) throws JSONRPC2Error {
        return U(str, false);
    }

    public String U(String str, boolean z10) throws JSONRPC2Error {
        return (String) k(str, String.class, z10);
    }

    public String[] V(String str) throws JSONRPC2Error {
        return W(str, false);
    }

    public String[] W(String str, boolean z10) throws JSONRPC2Error {
        List<Object> listU = u(str, z10);
        if (listU == null) {
            return null;
        }
        try {
            return (String[]) listU.toArray(new String[0]);
        } catch (ArrayStoreException unused) {
            throw a0(str);
        }
    }

    public boolean X(String str) {
        return this.f95433a.containsKey(str);
    }

    public boolean Y(String[] strArr) {
        return Z(strArr, null);
    }

    public boolean Z(String[] strArr, String[] strArr2) {
        Map map = (Map) ((HashMap) this.f95433a).clone();
        for (String str : strArr) {
            if (!map.containsKey(str)) {
                return false;
            }
            map.remove(str);
        }
        if (strArr2 != null) {
            for (String str2 : strArr2) {
                if (map.containsKey(str2)) {
                    map.remove(str2);
                }
            }
        }
        return map.size() == 0;
    }

    @Override // com.thetransactioncompany.jsonrpc2.util.b
    public int c() {
        return this.f95433a.size();
    }

    public void d(String str) throws JSONRPC2Error {
        if (X(str)) {
            return;
        }
        e0(str);
        throw null;
    }

    public <T> void e(String str, Class<T> cls) throws JSONRPC2Error {
        f(str, cls, false);
    }

    public <T> void f(String str, Class<T> cls, boolean z10) throws JSONRPC2Error {
        d(str);
        Object obj = this.f95433a.get(str);
        if (obj != null) {
            if (!cls.isAssignableFrom(obj.getClass())) {
                throw b0(str);
            }
        } else {
            if (z10) {
                return;
            }
            f0(str);
            throw null;
        }
    }

    public void g(String[] strArr) throws JSONRPC2Error {
        h(strArr, null);
    }

    public void h(String[] strArr, String[] strArr2) throws JSONRPC2Error {
        if (Z(strArr, strArr2)) {
            return;
        }
        e0(strArr);
        throw null;
    }

    public Object i(String str) throws JSONRPC2Error {
        d(str);
        return this.f95433a.get(str);
    }

    public <T> T j(String str, Class<T> cls) throws JSONRPC2Error {
        return (T) k(str, cls, false);
    }

    public <T> T k(String str, Class<T> cls, boolean z10) throws JSONRPC2Error {
        f(str, cls, z10);
        try {
            return (T) this.f95433a.get(str);
        } catch (ClassCastException unused) {
            throw b0(str);
        }
    }

    public boolean l(String str) throws JSONRPC2Error {
        return ((Boolean) j(str, Boolean.class)).booleanValue();
    }

    public double m(String str) throws JSONRPC2Error {
        return ((Number) j(str, Number.class)).doubleValue();
    }

    public <T extends Enum<T>> T n(String str, Class<T> cls) throws JSONRPC2Error {
        return (T) o(str, cls, false);
    }

    public <T extends Enum<T>> T o(String str, Class<T> cls, boolean z10) throws JSONRPC2Error {
        T t10 = (T) b.a((String) j(str, String.class), cls, z10);
        if (t10 != null) {
            return t10;
        }
        c0(str, cls);
        throw null;
    }

    public String p(String str, String[] strArr) throws JSONRPC2Error {
        return q(str, strArr, false);
    }

    public String q(String str, String[] strArr, boolean z10) throws JSONRPC2Error {
        String strB = b.b((String) j(str, String.class), strArr, z10);
        if (strB != null) {
            return strB;
        }
        d0(str, strArr);
        throw null;
    }

    public float r(String str) throws JSONRPC2Error {
        return ((Number) j(str, Number.class)).floatValue();
    }

    public int s(String str) throws JSONRPC2Error {
        return ((Number) j(str, Number.class)).intValue();
    }

    public List<Object> t(String str) throws JSONRPC2Error {
        return u(str, false);
    }

    public List<Object> u(String str, boolean z10) throws JSONRPC2Error {
        return (List) k(str, List.class, z10);
    }

    public long v(String str) throws JSONRPC2Error {
        return ((Number) j(str, Number.class)).longValue();
    }

    public Map<String, Object> w(String str) throws JSONRPC2Error {
        return x(str, false);
    }

    public Map<String, Object> x(String str, boolean z10) throws JSONRPC2Error {
        try {
            return (Map) k(str, Map.class, z10);
        } catch (ClassCastException unused) {
            throw b0(str);
        }
    }

    public String[] y() {
        return (String[]) this.f95433a.keySet().toArray(new String[0]);
    }

    public <T> T z(String str, Class<T> cls, T t10) throws JSONRPC2Error {
        return (T) A(str, cls, false, t10);
    }
}