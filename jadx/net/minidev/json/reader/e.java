package net.minidev.json.reader;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final net.minidev.json.reader.f<net.minidev.json.g> f112444c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final net.minidev.json.reader.f<net.minidev.json.g> f112445d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final net.minidev.json.reader.f<net.minidev.json.c> f112446e = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final net.minidev.json.reader.f<net.minidev.json.b> f112447f = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final net.minidev.json.reader.f<Iterable<? extends Object>> f112448g = new n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final net.minidev.json.reader.f<Enum<?>> f112449h = new o();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final net.minidev.json.reader.f<Map<String, ? extends Object>> f112450i = new p();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final net.minidev.json.reader.f<Object> f112451j = new net.minidev.json.reader.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final net.minidev.json.reader.f<Object> f112452k = new net.minidev.json.reader.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final net.minidev.json.reader.f<Object> f112453l = new net.minidev.json.reader.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final net.minidev.json.reader.f<Object> f112454m = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Class<?>, net.minidev.json.reader.f<?>> f112455a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedList<s> f112456b = new LinkedList<>();

    /* JADX INFO: compiled from: JsonWriter.java */
    class a implements net.minidev.json.reader.f<Double> {
        a() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Double d10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            if (d10.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(d10.toString());
            }
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class b implements net.minidev.json.reader.f<Date> {
        b() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            appendable.append('\"');
            net.minidev.json.j.f(date.toString(), appendable, hVar);
            appendable.append('\"');
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class c implements net.minidev.json.reader.f<Float> {
        c() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Float f10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            if (f10.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(f10.toString());
            }
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class d implements net.minidev.json.reader.f<int[]> {
        d() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.c(appendable);
            boolean z10 = false;
            for (int i10 : iArr) {
                if (z10) {
                    hVar.n(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Integer.toString(i10));
            }
            hVar.d(appendable);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.reader.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonWriter.java */
    class C1216e implements net.minidev.json.reader.f<short[]> {
        C1216e() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(short[] sArr, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.c(appendable);
            boolean z10 = false;
            for (short s10 : sArr) {
                if (z10) {
                    hVar.n(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Short.toString(s10));
            }
            hVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class f implements net.minidev.json.reader.f<long[]> {
        f() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long[] jArr, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.c(appendable);
            boolean z10 = false;
            for (long j10 : jArr) {
                if (z10) {
                    hVar.n(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Long.toString(j10));
            }
            hVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class g implements net.minidev.json.reader.f<float[]> {
        g() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(float[] fArr, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.c(appendable);
            boolean z10 = false;
            for (float f10 : fArr) {
                if (z10) {
                    hVar.n(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Float.toString(f10));
            }
            hVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class h implements net.minidev.json.reader.f<double[]> {
        h() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(double[] dArr, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.c(appendable);
            boolean z10 = false;
            for (double d10 : dArr) {
                if (z10) {
                    hVar.n(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Double.toString(d10));
            }
            hVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class i implements net.minidev.json.reader.f<boolean[]> {
        i() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(boolean[] zArr, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.c(appendable);
            boolean z10 = false;
            for (boolean z11 : zArr) {
                if (z10) {
                    hVar.n(appendable);
                } else {
                    z10 = true;
                }
                appendable.append(Boolean.toString(z11));
            }
            hVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class j implements net.minidev.json.reader.f<net.minidev.json.g> {
        j() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.g> void a(E e10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            e10.b(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class k implements net.minidev.json.reader.f<net.minidev.json.g> {
        k() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.g> void a(E e10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            e10.i(appendable, hVar);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class l implements net.minidev.json.reader.f<net.minidev.json.c> {
        l() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.c> void a(E e10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            appendable.append(e10.c(hVar));
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class m implements net.minidev.json.reader.f<net.minidev.json.b> {
        m() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends net.minidev.json.b> void a(E e10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            appendable.append(e10.e());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class n implements net.minidev.json.reader.f<Iterable<? extends Object>> {
        n() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Iterable<? extends Object>> void a(E e10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.c(appendable);
            boolean z10 = true;
            for (Object obj : e10) {
                if (z10) {
                    z10 = false;
                } else {
                    hVar.a(appendable);
                }
                if (obj == null) {
                    appendable.append("null");
                } else {
                    net.minidev.json.j.O(obj, appendable, hVar);
                }
            }
            hVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class o implements net.minidev.json.reader.f<Enum<?>> {
        o() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Enum<?>> void a(E e10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.t(appendable, e10.name());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class p implements net.minidev.json.reader.f<Map<String, ? extends Object>> {
        p() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Map<String, ? extends Object>> void a(E e10, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.o(appendable);
            boolean z10 = true;
            for (Map.Entry entry : e10.entrySet()) {
                Object value = entry.getValue();
                if (value != null || !hVar.g()) {
                    if (z10) {
                        z10 = false;
                    } else {
                        hVar.n(appendable);
                    }
                    e.k(entry.getKey().toString(), value, appendable, hVar);
                }
            }
            hVar.p(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class q implements net.minidev.json.reader.f<Object> {
        q() {
        }

        @Override // net.minidev.json.reader.f
        public void a(Object obj, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            appendable.append(obj.toString());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class r implements net.minidev.json.reader.f<String> {
        r() {
        }

        @Override // net.minidev.json.reader.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String str, Appendable appendable, net.minidev.json.h hVar) throws IOException {
            hVar.t(appendable, str);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Class<?> f112467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public net.minidev.json.reader.f<?> f112468b;

        public s(Class<?> cls, net.minidev.json.reader.f<?> fVar) {
            this.f112467a = cls;
            this.f112468b = fVar;
        }
    }

    public e() {
        e();
    }

    public static void k(String str, Object obj, Appendable appendable, net.minidev.json.h hVar) throws IOException {
        if (str == null) {
            appendable.append("null");
        } else if (hVar.i(str)) {
            appendable.append('\"');
            net.minidev.json.j.f(str, appendable, hVar);
            appendable.append('\"');
        } else {
            appendable.append(str);
        }
        hVar.l(appendable);
        if (obj instanceof String) {
            hVar.t(appendable, (String) obj);
        } else {
            net.minidev.json.j.O(obj, appendable, hVar);
        }
    }

    public void a(Class<?> cls, net.minidev.json.reader.f<?> fVar) {
        h(cls, fVar);
    }

    public void b(Class<?> cls, net.minidev.json.reader.f<?> fVar) {
        i(cls, fVar);
    }

    public net.minidev.json.reader.f c(Class cls) {
        return this.f112455a.get(cls);
    }

    public net.minidev.json.reader.f d(Class<?> cls) {
        for (s sVar : this.f112456b) {
            if (sVar.f112467a.isAssignableFrom(cls)) {
                return sVar.f112468b;
            }
        }
        return null;
    }

    public void e() {
        f(new r(), String.class);
        f(new a(), Double.class);
        f(new b(), Date.class);
        f(new c(), Float.class);
        net.minidev.json.reader.f<?> fVar = f112454m;
        f(fVar, Integer.class, Long.class, Byte.class, Short.class, BigInteger.class, BigDecimal.class);
        f(fVar, Boolean.class);
        f(new d(), int[].class);
        f(new C1216e(), short[].class);
        f(new f(), long[].class);
        f(new g(), float[].class);
        f(new h(), double[].class);
        f(new i(), boolean[].class);
        g(net.minidev.json.g.class, f112445d);
        g(net.minidev.json.f.class, f112444c);
        g(net.minidev.json.c.class, f112446e);
        g(net.minidev.json.b.class, f112447f);
        g(Map.class, f112450i);
        g(Iterable.class, f112448g);
        g(Enum.class, f112449h);
        g(Number.class, fVar);
    }

    public <T> void f(net.minidev.json.reader.f<T> fVar, Class<?>... clsArr) {
        for (Class<?> cls : clsArr) {
            this.f112455a.put(cls, fVar);
        }
    }

    public void g(Class<?> cls, net.minidev.json.reader.f<?> fVar) {
        i(cls, fVar);
    }

    public void h(Class<?> cls, net.minidev.json.reader.f<?> fVar) {
        this.f112456b.addFirst(new s(cls, fVar));
    }

    public void i(Class<?> cls, net.minidev.json.reader.f<?> fVar) {
        this.f112456b.addLast(new s(cls, fVar));
    }

    public <T> void j(Class<T> cls, String str, String str2) {
        net.minidev.json.reader.f fVarC = c(cls);
        if (!(fVarC instanceof net.minidev.json.reader.d)) {
            fVarC = new net.minidev.json.reader.d();
            f(fVarC, cls);
        }
        ((net.minidev.json.reader.d) fVarC).c(str, str2);
    }
}