package org.jsoup.safety;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.jsoup.helper.k;
import org.jsoup.internal.f;
import org.jsoup.internal.g;
import org.jsoup.nodes.o;

/* JADX INFO: compiled from: Safelist.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f117182f = ":all";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<d> f117183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<d, Set<a>> f117184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<d, Map<a, C1289b>> f117185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<d, Map<a, Set<c>>> f117186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f117187e;

    /* JADX INFO: compiled from: Safelist.java */
    static class a extends e {
        a(String str) {
            super(str);
        }

        static a a(String str) {
            return new a(g.a(str));
        }
    }

    /* JADX INFO: renamed from: org.jsoup.safety.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Safelist.java */
    static class C1289b extends e {
        C1289b(String str) {
            super(str);
        }

        static C1289b a(String str) {
            return new C1289b(str);
        }
    }

    /* JADX INFO: compiled from: Safelist.java */
    static class c extends e {
        c(String str) {
            super(str);
        }

        static c a(String str) {
            return new c(str);
        }
    }

    /* JADX INFO: compiled from: Safelist.java */
    static class d extends e {
        d(String str) {
            super(str);
        }

        static d a(String str) {
            return new d(g.a(str));
        }
    }

    /* JADX INFO: compiled from: Safelist.java */
    static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f117188a;

        e(String str) {
            k.q(str);
            this.f117188a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return Objects.equals(this.f117188a, ((e) obj).f117188a);
        }

        public int hashCode() {
            return this.f117188a.hashCode();
        }

        public String toString() {
            return this.f117188a;
        }
    }

    public b() {
        this.f117183a = new HashSet();
        this.f117184b = new HashMap();
        this.f117185c = new HashMap();
        this.f117186d = new HashMap();
        this.f117187e = false;
    }

    public static b e() {
        b bVar = new b();
        bVar.d("a", "b", "blockquote", "br", "cite", "code", "dd", "dl", "dt", "em", "i", "li", "ol", "p", "pre", "q", "small", "span", "strike", "strong", "sub", "sup", "u", "ul");
        bVar.a("a", "href");
        bVar.a("blockquote", "cite");
        bVar.a("q", "cite");
        bVar.c("a", "href", "ftp", "http", "https", "mailto");
        bVar.c("blockquote", "cite", "http", "https");
        bVar.c("cite", "cite", "http", "https");
        bVar.b("a", "rel", "nofollow");
        return bVar;
    }

    public static b f() {
        b bVarE = e();
        bVarE.d("img");
        bVarE.a("img", "align", "alt", "height", "src", "title", "width");
        bVarE.c("img", "src", "http", "https");
        return bVarE;
    }

    private static boolean j(String str) {
        return str.startsWith("#") && !str.matches(".*\\s.*");
    }

    public static b k() {
        return new b();
    }

    public static b n() {
        b bVar = new b();
        bVar.d("a", "b", "blockquote", "br", "caption", "cite", "code", "col", "colgroup", "dd", "div", "dl", "dt", "em", "h1", "h2", "h3", "h4", "h5", "h6", "i", "img", "li", "ol", "p", "pre", "q", "small", "span", "strike", "strong", "sub", "sup", "table", "tbody", "td", "tfoot", "th", "thead", "tr", "u", "ul");
        bVar.a("a", "href", "title");
        bVar.a("blockquote", "cite");
        bVar.a("col", "span", "width");
        bVar.a("colgroup", "span", "width");
        bVar.a("img", "align", "alt", "height", "src", "title", "width");
        bVar.a("ol", "start", "type");
        bVar.a("q", "cite");
        bVar.a("table", "summary", "width");
        bVar.a("td", "abbr", "axis", "colspan", "rowspan", "width");
        bVar.a("th", "abbr", "axis", "colspan", "rowspan", "scope", "width");
        bVar.a("ul", "type");
        bVar.c("a", "href", "ftp", "http", "https", "mailto");
        bVar.c("blockquote", "cite", "http", "https");
        bVar.c("cite", "cite", "http", "https");
        bVar.c("img", "src", "http", "https");
        bVar.c("q", "cite", "http", "https");
        return bVar;
    }

    public static b s() {
        b bVar = new b();
        bVar.d("b", "em", "i", "strong", "u");
        return bVar;
    }

    private boolean t(o oVar, org.jsoup.nodes.a aVar, Set<c> set) {
        String strB = oVar.b(aVar.getKey());
        if (strB.length() == 0) {
            strB = aVar.getValue();
        }
        if (!this.f117187e) {
            aVar.setValue(strB);
        }
        Iterator<c> it = set.iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            if (!string.equals("#")) {
                if (g.a(strB).startsWith(string.concat(":"))) {
                    return true;
                }
            } else if (j(strB)) {
                return true;
            }
        }
        return false;
    }

    public b a(String str, String... strArr) {
        k.n(str);
        k.q(strArr);
        k.k(strArr.length > 0, "No attribute names supplied.");
        d(str);
        d dVarA = d.a(str);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            k.n(str2);
            hashSet.add(a.a(str2));
        }
        this.f117184b.computeIfAbsent(dVarA, f.h()).addAll(hashSet);
        return this;
    }

    public b b(String str, String str2, String str3) {
        k.n(str);
        k.n(str2);
        k.n(str3);
        d dVarA = d.a(str);
        this.f117183a.add(dVarA);
        this.f117185c.computeIfAbsent(dVarA, f.g()).put(a.a(str2), new C1289b(str3));
        return this;
    }

    public b c(String str, String str2, String... strArr) {
        k.n(str);
        k.n(str2);
        k.q(strArr);
        Set<c> setComputeIfAbsent = this.f117186d.computeIfAbsent(d.a(str), f.g()).computeIfAbsent(a.a(str2), f.h());
        for (String str3 : strArr) {
            k.n(str3);
            setComputeIfAbsent.add(new c(str3));
        }
        return this;
    }

    public b d(String... strArr) {
        k.q(strArr);
        for (String str : strArr) {
            k.n(str);
            k.i(str.equalsIgnoreCase("noscript"), "noscript is unsupported in Safelists, due to incompatibilities between parsers with and without script-mode enabled");
            this.f117183a.add(d.a(str));
        }
        return this;
    }

    public org.jsoup.nodes.b g(String str) {
        org.jsoup.nodes.b bVar = new org.jsoup.nodes.b();
        d dVarA = d.a(str);
        if (this.f117185c.containsKey(dVarA)) {
            for (Map.Entry<a, C1289b> entry : this.f117185c.get(dVarA).entrySet()) {
                bVar.c0(entry.getKey().toString(), entry.getValue().toString());
            }
        }
        return bVar;
    }

    public boolean h(String str, o oVar, org.jsoup.nodes.a aVar) {
        d dVarA = d.a(str);
        a aVarA = a.a(aVar.getKey());
        Set<a> set = this.f117184b.get(dVarA);
        if (set != null && set.contains(aVarA)) {
            if (!this.f117186d.containsKey(dVarA)) {
                return true;
            }
            Map<a, Set<c>> map = this.f117186d.get(dVarA);
            return !map.containsKey(aVarA) || t(oVar, aVar, map.get(aVarA));
        }
        if (this.f117185c.get(dVarA) != null) {
            org.jsoup.nodes.b bVarG = g(str);
            String strC = aVar.getKey();
            if (bVarG.O(strC)) {
                return bVarG.B(strC).equals(aVar.getValue());
            }
        }
        return !str.equals(":all") && h(":all", oVar, aVar);
    }

    public boolean i(String str) {
        return this.f117183a.contains(d.a(str));
    }

    public b l(boolean z10) {
        this.f117187e = z10;
        return this;
    }

    public boolean m() {
        return this.f117187e;
    }

    public b o(String str, String... strArr) {
        k.n(str);
        k.q(strArr);
        k.k(strArr.length > 0, "No attribute names supplied.");
        d dVarA = d.a(str);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            k.n(str2);
            hashSet.add(a.a(str2));
        }
        if (this.f117183a.contains(dVarA) && this.f117184b.containsKey(dVarA)) {
            Set<a> set = this.f117184b.get(dVarA);
            set.removeAll(hashSet);
            if (set.isEmpty()) {
                this.f117184b.remove(dVarA);
            }
        }
        if (str.equals(":all")) {
            Iterator<Map.Entry<d, Set<a>>> it = this.f117184b.entrySet().iterator();
            while (it.hasNext()) {
                Set<a> value = it.next().getValue();
                value.removeAll(hashSet);
                if (value.isEmpty()) {
                    it.remove();
                }
            }
        }
        return this;
    }

    public b p(String str, String str2) {
        k.n(str);
        k.n(str2);
        d dVarA = d.a(str);
        if (this.f117183a.contains(dVarA) && this.f117185c.containsKey(dVarA)) {
            a aVarA = a.a(str2);
            Map<a, C1289b> map = this.f117185c.get(dVarA);
            map.remove(aVarA);
            if (map.isEmpty()) {
                this.f117185c.remove(dVarA);
            }
        }
        return this;
    }

    public b q(String str, String str2, String... strArr) {
        k.n(str);
        k.n(str2);
        k.q(strArr);
        d dVarA = d.a(str);
        a aVarA = a.a(str2);
        k.k(this.f117186d.containsKey(dVarA), "Cannot remove a protocol that is not set.");
        Map<a, Set<c>> map = this.f117186d.get(dVarA);
        k.k(map.containsKey(aVarA), "Cannot remove a protocol that is not set.");
        Set<c> set = map.get(aVarA);
        for (String str3 : strArr) {
            k.n(str3);
            set.remove(new c(str3));
        }
        if (set.isEmpty()) {
            map.remove(aVarA);
            if (map.isEmpty()) {
                this.f117186d.remove(dVarA);
            }
        }
        return this;
    }

    public b r(String... strArr) {
        k.q(strArr);
        for (String str : strArr) {
            k.n(str);
            d dVarA = d.a(str);
            if (this.f117183a.remove(dVarA)) {
                this.f117184b.remove(dVarA);
                this.f117185c.remove(dVarA);
                this.f117186d.remove(dVarA);
            }
        }
        return this;
    }

    public b(b bVar) {
        this();
        this.f117183a.addAll(bVar.f117183a);
        for (Map.Entry<d, Set<a>> entry : bVar.f117184b.entrySet()) {
            this.f117184b.put(entry.getKey(), new HashSet(entry.getValue()));
        }
        for (Map.Entry<d, Map<a, C1289b>> entry2 : bVar.f117185c.entrySet()) {
            this.f117185c.put(entry2.getKey(), new HashMap(entry2.getValue()));
        }
        for (Map.Entry<d, Map<a, Set<c>>> entry3 : bVar.f117186d.entrySet()) {
            HashMap map = new HashMap();
            for (Map.Entry<a, Set<c>> entry4 : entry3.getValue().entrySet()) {
                map.put(entry4.getKey(), new HashSet(entry4.getValue()));
            }
            this.f117186d.put(entry3.getKey(), map);
        }
        this.f117187e = bVar.f117187e;
    }
}