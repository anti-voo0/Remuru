package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.time4j.format.a;

/* JADX INFO: compiled from: AttributeSet.java */
/* JADX INFO: loaded from: classes7.dex */
final class b implements net.time4j.engine.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final net.time4j.engine.c<String> f113569g = net.time4j.format.a.e("PLUS_SIGN", String.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final net.time4j.engine.c<String> f113570h = net.time4j.format.a.e("MINUS_SIGN", String.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final net.time4j.format.i f113571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final char f113572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ConcurrentMap<String, a> f113573k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a f113574l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f113575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.format.a f113576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f113577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f113578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f113579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final net.time4j.engine.o<net.time4j.engine.p> f113580f;

    /* JADX INFO: compiled from: AttributeSet.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.format.j f113581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f113582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char f113583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f113584d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f113585e;

        a(net.time4j.format.j jVar, char c10, char c11, String str, String str2) {
            this.f113581a = jVar;
            this.f113582b = c10;
            this.f113583c = c11;
            this.f113584d = str;
            this.f113585e = str2;
        }
    }

    static {
        net.time4j.format.i iVar = null;
        int i10 = 0;
        for (net.time4j.format.i iVar2 : net.time4j.base.d.c().g(net.time4j.format.i.class)) {
            int length = iVar2.a().length;
            if (length > i10) {
                iVar = iVar2;
                i10 = length;
            }
        }
        if (iVar == null) {
            iVar = net.time4j.i18n.f.f114028d;
        }
        f113571i = iVar;
        char c10 = Boolean.getBoolean("net.time4j.format.iso.decimal.dot") ? org.apache.commons.io.j.f116242a : ',';
        f113572j = c10;
        f113573k = new ConcurrentHashMap();
        f113574l = new a(net.time4j.format.j.ARABIC, '0', c10, "+", "-");
    }

    b(net.time4j.format.a aVar, Locale locale) {
        this(aVar, locale, 0, 0, null);
    }

    static b d(net.time4j.engine.x<?> xVar, net.time4j.format.a aVar, Locale locale) {
        a.b bVar = new a.b(xVar);
        bVar.e(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        bVar.e(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
        bVar.e(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT);
        bVar.c(net.time4j.format.a.f113534p, ' ');
        bVar.g(aVar);
        return new b(bVar.a(), locale, 0, 0, null).n(locale);
    }

    private static boolean j(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    static b k(b bVar, b bVar2) {
        HashMap map = new HashMap();
        map.putAll(bVar2.f113575a);
        map.putAll(bVar.f113575a);
        a.b bVar3 = new a.b();
        bVar3.g(bVar2.f113576b);
        bVar3.g(bVar.f113576b);
        return new b(bVar3.a(), Locale.ROOT, 0, 0, null, map).n(bVar.f113577c);
    }

    @Override // net.time4j.engine.d
    public <A> A a(net.time4j.engine.c<A> cVar) {
        return this.f113575a.containsKey(cVar.name()) ? (A) cVar.type().cast(this.f113575a.get(cVar.name())) : (A) this.f113576b.a(cVar);
    }

    @Override // net.time4j.engine.d
    public <A> A b(net.time4j.engine.c<A> cVar, A a10) {
        return this.f113575a.containsKey(cVar.name()) ? (A) cVar.type().cast(this.f113575a.get(cVar.name())) : (A) this.f113576b.b(cVar, a10);
    }

    @Override // net.time4j.engine.d
    public boolean c(net.time4j.engine.c<?> cVar) {
        if (this.f113575a.containsKey(cVar.name())) {
            return true;
        }
        return this.f113576b.c(cVar);
    }

    net.time4j.format.a e() {
        return this.f113576b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f113576b.equals(bVar.f113576b) && this.f113577c.equals(bVar.f113577c) && this.f113578d == bVar.f113578d && this.f113579e == bVar.f113579e && j(this.f113580f, bVar.f113580f) && this.f113575a.equals(bVar.f113575a)) {
                return true;
            }
        }
        return false;
    }

    net.time4j.engine.o<net.time4j.engine.p> f() {
        return this.f113580f;
    }

    int g() {
        return this.f113578d;
    }

    Locale h() {
        return this.f113577c;
    }

    public int hashCode() {
        return (this.f113575a.hashCode() * 37) + (this.f113576b.hashCode() * 7);
    }

    int i() {
        return this.f113579e;
    }

    b l(net.time4j.format.a aVar) {
        return new b(aVar, this.f113577c, this.f113578d, this.f113579e, this.f113580f, this.f113575a);
    }

    <A> b m(net.time4j.engine.c<A> cVar, A a10) {
        HashMap map = new HashMap(this.f113575a);
        if (a10 == null) {
            map.remove(cVar.name());
        } else {
            map.put(cVar.name(), a10);
        }
        return new b(this.f113576b, this.f113577c, this.f113578d, this.f113579e, this.f113580f, map);
    }

    b n(Locale locale) {
        String str;
        String str2;
        a.b bVar = new a.b();
        bVar.g(this.f113576b);
        String strA = net.time4j.i18n.d.a(locale);
        String country = locale.getCountry();
        if (strA.isEmpty() && country.isEmpty()) {
            locale = Locale.ROOT;
            bVar.e(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            bVar.c(net.time4j.format.a.f113533o, f113572j);
            str = "+";
            str2 = "-";
        } else {
            if (!country.isEmpty()) {
                strA = androidx.camera.core.impl.utils.i.a(strA, "_", country);
            }
            a aVar = f113573k.get(strA);
            if (aVar == null) {
                try {
                    net.time4j.format.i iVar = f113571i;
                    aVar = new a(iVar.b(locale), iVar.d(locale), iVar.e(locale), iVar.f(locale), iVar.c(locale));
                } catch (RuntimeException unused) {
                    aVar = f113574l;
                }
                a aVarPutIfAbsent = f113573k.putIfAbsent(strA, aVar);
                if (aVarPutIfAbsent != null) {
                    aVar = aVarPutIfAbsent;
                }
            }
            bVar.e(net.time4j.format.a.f113530l, aVar.f113581a);
            bVar.c(net.time4j.format.a.f113531m, aVar.f113582b);
            bVar.c(net.time4j.format.a.f113533o, aVar.f113583c);
            str = aVar.f113584d;
            str2 = aVar.f113585e;
        }
        Locale locale2 = locale;
        bVar.j(locale2);
        HashMap map = new HashMap(this.f113575a);
        map.put(f113569g.name(), str);
        map.put(f113570h.name(), str2);
        return new b(bVar.a(), locale2, this.f113578d, this.f113579e, this.f113580f, map);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        m2.a(b.class, sb2, "[attributes=");
        sb2.append(this.f113576b);
        sb2.append(",locale=");
        sb2.append(this.f113577c);
        sb2.append(",level=");
        sb2.append(this.f113578d);
        sb2.append(",section=");
        sb2.append(this.f113579e);
        sb2.append(",print-condition=");
        sb2.append(this.f113580f);
        sb2.append(",other=");
        sb2.append(this.f113575a);
        sb2.append(']');
        return sb2.toString();
    }

    b(net.time4j.format.a aVar, Locale locale, int i10, int i11, net.time4j.engine.o<net.time4j.engine.p> oVar) {
        if (aVar == null) {
            throw new NullPointerException("Missing format attributes.");
        }
        this.f113576b = aVar;
        this.f113577c = locale == null ? Locale.ROOT : locale;
        this.f113578d = i10;
        this.f113579e = i11;
        this.f113580f = oVar;
        this.f113575a = Collections.EMPTY_MAP;
    }

    private b(net.time4j.format.a aVar, Locale locale, int i10, int i11, net.time4j.engine.o<net.time4j.engine.p> oVar, Map<String, Object> map) {
        if (aVar != null) {
            this.f113576b = aVar;
            this.f113577c = locale == null ? Locale.ROOT : locale;
            this.f113578d = i10;
            this.f113579e = i11;
            this.f113580f = oVar;
            this.f113575a = Collections.unmodifiableMap(map);
            return;
        }
        throw new NullPointerException("Missing format attributes.");
    }
}