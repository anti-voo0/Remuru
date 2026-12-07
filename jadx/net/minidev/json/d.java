package net.minidev.json;

import androidx.camera.camera2.internal.q2;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: compiled from: JSONNavi.java */
/* JADX INFO: loaded from: classes7.dex */
public class d<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final h f112345j = new h(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.minidev.json.writer.j<? super T> f112346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f112347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Stack<Object> f112348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Stack<Object> f112349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f112350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f112351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f112352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f112353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f112354i;

    public d(net.minidev.json.writer.j<? super T> jVar) {
        this.f112348c = new Stack<>();
        this.f112349d = new Stack<>();
        this.f112351f = false;
        this.f112353h = false;
        this.f112354i = null;
        this.f112346a = jVar;
    }

    private boolean G(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj instanceof List;
    }

    private boolean I(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj instanceof Map;
    }

    public static d<c> J() {
        return new d<>(j.f112374c.f112528c);
    }

    public static d<a> K() {
        d<a> dVar = new d<>((net.minidev.json.writer.j<? super a>) j.f112374c.a(a.class));
        dVar.c();
        return dVar;
    }

    public static d<e> L() {
        d<e> dVar = new d<>((net.minidev.json.writer.j<? super e>) j.f112374c.a(e.class));
        dVar.N();
        return dVar;
    }

    private Map<String, Object> M(Object obj) {
        return (Map) obj;
    }

    private void Y() {
        Object objPeek = this.f112348c.peek();
        if (objPeek == null ? false : objPeek instanceof Map) {
            ((Map) objPeek).put((String) this.f112354i, this.f112350e);
            return;
        }
        if (objPeek != null ? objPeek instanceof List : false) {
            int iIntValue = ((Number) this.f112354i).intValue();
            List list = (List) objPeek;
            while (list.size() <= iIntValue) {
                list.add(null);
            }
            list.set(iIntValue, this.f112350e);
        }
    }

    private List<Object> a(Object obj) {
        return (List) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d<?> r(String str, Object obj) {
        this.f112351f = true;
        StringBuilder sbA = androidx.appcompat.view.g.a("Error: ", str, " at ");
        sbA.append(y());
        if (obj != null) {
            if (obj instanceof Integer) {
                sbA.append('[');
                sbA.append(obj);
                sbA.append(']');
            } else {
                sbA.append('/');
                sbA.append(obj);
            }
        }
        this.f112352g = sbA.toString();
        return this;
    }

    public T A() {
        return this.f112347b;
    }

    public int B() {
        if (this.f112350e == null) {
            return 0;
        }
        if (F()) {
            return ((List) this.f112350e).size();
        }
        if (H()) {
            return ((Map) this.f112350e).size();
        }
        return 1;
    }

    public String C(String str) {
        if (!E(str)) {
            return null;
        }
        p(str);
        String strN = n();
        a0();
        return strN;
    }

    public boolean D() {
        return this.f112351f;
    }

    public boolean E(String str) {
        if (H()) {
            return ((Map) this.f112350e).containsKey(str);
        }
        return false;
    }

    public boolean F() {
        Object obj = this.f112350e;
        if (obj == null) {
            return false;
        }
        return obj instanceof List;
    }

    public boolean H() {
        Object obj = this.f112350e;
        if (obj == null) {
            return false;
        }
        return obj instanceof Map;
    }

    public d<T> N() {
        if (!this.f112351f) {
            if (this.f112350e == null && this.f112353h) {
                r("Can not create Object child in readonly", null);
            }
            if (this.f112350e == null) {
                this.f112350e = this.f112346a.d();
            } else if (!H()) {
                if (F()) {
                    r("can not use Object feature on Array.", null);
                }
                r("Can not use current position as Object", null);
            }
            if (this.f112347b == null) {
                this.f112347b = (T) this.f112350e;
                return this;
            }
            Y();
            return this;
        }
        return this;
    }

    public d<T> O() {
        this.f112350e = this.f112347b;
        this.f112348c.clear();
        this.f112349d.clear();
        this.f112351f = false;
        this.f112354i = null;
        this.f112352g = null;
        return this;
    }

    public d<T> P(Boolean bool) {
        if (this.f112351f) {
            return this;
        }
        this.f112350e = bool;
        Y();
        return this;
    }

    public d<T> Q(Number number) {
        if (this.f112351f) {
            return this;
        }
        this.f112350e = number;
        Y();
        return this;
    }

    public d<T> R(String str) {
        if (this.f112351f) {
            return this;
        }
        this.f112350e = str;
        Y();
        return this;
    }

    public d<T> S(String str, double d10) {
        return W(str, Double.valueOf(d10));
    }

    public d<T> T(String str, float f10) {
        return W(str, Float.valueOf(f10));
    }

    public d<T> U(String str, int i10) {
        return W(str, Integer.valueOf(i10));
    }

    public d<T> V(String str, long j10) {
        return W(str, Long.valueOf(j10));
    }

    public d<T> W(String str, Number number) {
        N();
        if (this.f112351f) {
            return this;
        }
        ((Map) this.f112350e).put(str, number);
        return this;
    }

    public d<T> X(String str, String str2) {
        N();
        if (this.f112351f) {
            return this;
        }
        ((Map) this.f112350e).put(str, str2);
        return this;
    }

    public String Z(h hVar) {
        return this.f112351f ? j.L(this.f112352g, hVar) : j.L(this.f112347b, hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d<?> a0() {
        if (this.f112348c.size() > 0) {
            this.f112350e = this.f112348c.pop();
            this.f112349d.pop();
        }
        return this;
    }

    public d<T> b(Object... objArr) {
        c();
        if (!this.f112351f) {
            List list = (List) this.f112350e;
            for (Object obj : objArr) {
                list.add(obj);
            }
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d<?> b0(int i10) {
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0 || this.f112348c.size() <= 0) {
                break;
            }
            this.f112350e = this.f112348c.pop();
            this.f112349d.pop();
            i10 = i11;
        }
        return this;
    }

    public d<T> c() {
        if (!this.f112351f) {
            if (this.f112350e == null && this.f112353h) {
                r("Can not create Array child in readonly", null);
            }
            if (this.f112350e == null) {
                this.f112350e = this.f112346a.c();
            } else if (!F()) {
                if (H()) {
                    r("can not use Object feature on Array.", null);
                }
                r("Can not use current position as Object", null);
            }
            if (this.f112347b == null) {
                this.f112347b = (T) this.f112350e;
                return this;
            }
            Y();
            return this;
        }
        return this;
    }

    public boolean d() {
        Object obj = this.f112350e;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public Boolean e() {
        Object obj = this.f112350e;
        if (obj != null && (obj instanceof Boolean)) {
            return (Boolean) obj;
        }
        return null;
    }

    public double f() {
        Object obj = this.f112350e;
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        return Double.NaN;
    }

    public Double g() {
        Object obj = this.f112350e;
        if (obj == null) {
            return null;
        }
        return obj instanceof Number ? obj instanceof Double ? (Double) obj : Double.valueOf(((Number) obj).doubleValue()) : Double.valueOf(Double.NaN);
    }

    public float h() {
        Object obj = this.f112350e;
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        return Float.NaN;
    }

    public Float i() {
        Object obj = this.f112350e;
        if (obj == null) {
            return null;
        }
        return obj instanceof Number ? obj instanceof Float ? (Float) obj : Float.valueOf(((Number) obj).floatValue()) : Float.valueOf(Float.NaN);
    }

    public int j() {
        Object obj = this.f112350e;
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return 0;
    }

    public Integer k() {
        Object obj = this.f112350e;
        if (obj != null && (obj instanceof Number)) {
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
            if (obj instanceof Long) {
                Long l10 = (Long) obj;
                if (l10.longValue() == l10.intValue()) {
                    return Integer.valueOf(l10.intValue());
                }
            }
        }
        return null;
    }

    public long l() {
        Object obj = this.f112350e;
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        return 0L;
    }

    public Long m() {
        Object obj = this.f112350e;
        if (obj != null && (obj instanceof Number)) {
            if (obj instanceof Long) {
                return (Long) obj;
            }
            if (obj instanceof Integer) {
                return Long.valueOf(((Number) obj).longValue());
            }
        }
        return null;
    }

    public String n() {
        Object obj = this.f112350e;
        if (obj == null) {
            return null;
        }
        return obj instanceof String ? (String) obj : obj.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d<?> o(int i10) {
        if (this.f112351f) {
            return this;
        }
        Object obj = this.f112350e;
        if (!(obj instanceof List)) {
            r("current node is not an Array", Integer.valueOf(i10));
            return this;
        }
        List list = (List) obj;
        if (i10 < 0 && (i10 = i10 + list.size()) < 0) {
            i10 = 0;
        }
        if (i10 < list.size()) {
            Object obj2 = list.get(i10);
            this.f112348c.add(this.f112350e);
            this.f112349d.add(Integer.valueOf(i10));
            this.f112350e = obj2;
            return this;
        }
        if (this.f112353h) {
            r("Out of bound exception for index", Integer.valueOf(i10));
            return this;
        }
        this.f112348c.add(this.f112350e);
        this.f112349d.add(Integer.valueOf(i10));
        this.f112350e = null;
        this.f112354i = Integer.valueOf(i10);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d<?> p(String str) {
        if (this.f112351f) {
            return this;
        }
        if (!H()) {
            N();
        }
        Object obj = this.f112350e;
        if (!(obj instanceof Map)) {
            r("current node is not an Object", str);
            return this;
        }
        if (((Map) obj).containsKey(str)) {
            Object obj2 = ((Map) this.f112350e).get(str);
            this.f112348c.add(this.f112350e);
            this.f112349d.add(str);
            this.f112350e = obj2;
            return this;
        }
        if (this.f112353h) {
            r(q2.a("current Object have no key named ", str), str);
            return this;
        }
        this.f112348c.add(this.f112350e);
        this.f112349d.add(str);
        this.f112350e = null;
        this.f112354i = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d<?> q() {
        if (this.f112351f) {
            return this;
        }
        Object obj = this.f112350e;
        if (obj instanceof List) {
            return o(((List) obj).size());
        }
        r("current node is not an Array", null);
        return this;
    }

    public Object s(int i10) {
        if (this.f112351f) {
            return this;
        }
        if (!F()) {
            c();
        }
        Object obj = this.f112350e;
        if (obj instanceof List) {
            return ((List) obj).get(i10);
        }
        r("current node is not an List", Integer.valueOf(i10));
        return this;
    }

    public Object t(String str) {
        if (this.f112351f) {
            return this;
        }
        if (!H()) {
            N();
        }
        Object obj = this.f112350e;
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        r("current node is not an Object", str);
        return this;
    }

    public String toString() {
        return this.f112351f ? j.L(this.f112352g, f112345j) : j.K(this.f112347b);
    }

    public Object u() {
        return this.f112350e;
    }

    public double v(String str) {
        if (!E(str)) {
            return 0.0d;
        }
        p(str);
        double dF = f();
        a0();
        return dF;
    }

    public int w(String str) {
        if (!E(str)) {
            return 0;
        }
        p(str);
        int iJ = j();
        a0();
        return iJ;
    }

    public Integer x(String str) {
        if (!E(str)) {
            return null;
        }
        p(str);
        Integer numK = k();
        a0();
        return numK;
    }

    public String y() {
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : this.f112349d) {
            if (obj instanceof String) {
                sb2.append('/');
                sb2.append(obj.toString());
            } else {
                sb2.append('[');
                sb2.append(obj.toString());
                sb2.append(']');
            }
        }
        return sb2.toString();
    }

    public Collection<String> z() {
        Object obj = this.f112350e;
        if (obj instanceof Map) {
            return ((Map) obj).keySet();
        }
        return null;
    }

    public d(String str) {
        this.f112348c = new Stack<>();
        this.f112349d = new Stack<>();
        this.f112351f = false;
        this.f112353h = false;
        this.f112354i = null;
        T t10 = (T) j.r(str);
        this.f112347b = t10;
        this.f112350e = t10;
        this.f112353h = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(String str, net.minidev.json.writer.j<T> jVar) {
        this.f112348c = new Stack<>();
        this.f112349d = new Stack<>();
        this.f112351f = false;
        this.f112353h = false;
        this.f112354i = null;
        T t10 = (T) j.u(str, jVar);
        this.f112347b = t10;
        this.f112346a = jVar;
        this.f112350e = t10;
        this.f112353h = true;
    }

    public d(String str, Class<T> cls) {
        this.f112348c = new Stack<>();
        this.f112349d = new Stack<>();
        this.f112351f = false;
        this.f112353h = false;
        this.f112354i = null;
        this.f112347b = (T) j.s(str, cls);
        this.f112346a = j.f112374c.a(cls);
        this.f112350e = this.f112347b;
        this.f112353h = true;
    }
}