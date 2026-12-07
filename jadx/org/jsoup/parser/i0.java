package org.jsoup.parser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: compiled from: TagSet.java */
/* JADX INFO: loaded from: classes7.dex */
public class i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final i0 f116986d = s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Map<String, t>> f116987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f116988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<Consumer<t>> f116989c;

    public i0() {
        this.f116987a = new HashMap();
        this.f116988b = null;
    }

    public static /* synthetic */ Map k(String str) {
        return new HashMap();
    }

    public static i0 o() {
        return new i0(f116986d);
    }

    private void q(t tVar) {
        ArrayList<Consumer<t>> arrayList = this.f116989c;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Consumer<t> consumer = arrayList.get(i10);
                i10++;
                consumer.accept(tVar);
            }
        }
        this.f116987a.computeIfAbsent(tVar.f117171a, new u()).put(tVar.f117172b, tVar);
    }

    static i0 s() {
        String[] strArr = org.jsoup.internal.l.f116849g;
        i0 i0Var = new i0();
        i0Var.u("http://www.w3.org/1999/xhtml", new String[]{"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "br", "button", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "center", "template", "dir", "applet", "marquee", "listing", "#root"}, new z());
        i0Var.u("http://www.w3.org/1999/xhtml", new String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "rtc", "a", "img", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s", "strike", "nobr", "rb"}, new d0());
        i0Var.u("http://www.w3.org/1999/xhtml", new String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s", "button"}, new e0());
        i0Var.u("http://www.w3.org/1999/xhtml", new String[]{"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"}, new f0());
        i0Var.u("http://www.w3.org/1999/xhtml", new String[]{"pre", "plaintext", "title", "textarea", "script"}, new g0());
        i0Var.u("http://www.w3.org/1999/xhtml", new String[]{"title", "textarea"}, new h0());
        i0Var.u("http://www.w3.org/1999/xhtml", new String[]{"iframe", "noembed", "noframes", "script", "style", "xmp"}, new v());
        i0Var.u("http://www.w3.org/1999/xhtml", strArr, new w());
        i0Var.u("http://www.w3.org/1998/Math/MathML", new String[]{"math"}, new x());
        i0Var.u("http://www.w3.org/1998/Math/MathML", new String[]{"mi", "mo", "msup", "mn", "mtext"}, new y());
        i0Var.u("http://www.w3.org/2000/svg", new String[]{"svg", "femerge", "femergenode"}, new a0());
        i0Var.u("http://www.w3.org/2000/svg", new String[]{"text"}, new b0());
        i0Var.u("http://www.w3.org/2000/svg", new String[]{"script"}, new c0());
        return i0Var;
    }

    private i0 u(String str, String[] strArr, Consumer<t> consumer) {
        for (String str2 : strArr) {
            t tVarR = r(str2, str);
            if (tVarR == null) {
                tVarR = new t(str2, str2, str);
                tVarR.f117174d = 0;
                p(tVarR);
            }
            consumer.accept(tVarR);
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i0) {
            return Objects.equals(this.f116987a, ((i0) obj).f116987a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f116987a);
    }

    public i0 p(t tVar) {
        tVar.u(t.f117161e);
        q(tVar);
        return this;
    }

    public t r(String str, String str2) {
        t tVarR;
        t tVar;
        org.jsoup.helper.k.q(str);
        org.jsoup.helper.k.q(str2);
        Map<String, t> map = this.f116987a.get(str2);
        if (map != null && (tVar = map.get(str)) != null) {
            return tVar;
        }
        i0 i0Var = this.f116988b;
        if (i0Var == null || (tVarR = i0Var.r(str, str2)) == null) {
            return null;
        }
        t tVarClone = tVarR.clone();
        q(tVarClone);
        return tVarClone;
    }

    public i0 t(Consumer<t> consumer) {
        org.jsoup.helper.k.q(consumer);
        if (this.f116989c == null) {
            this.f116989c = new ArrayList<>();
        }
        this.f116989c.add(consumer);
        return this;
    }

    public t v(String str, String str2) {
        return x(str, str2, q.f117133d);
    }

    t w(String str, String str2, String str3, boolean z10) {
        org.jsoup.helper.k.q(str);
        org.jsoup.helper.k.q(str3);
        String strTrim = str.trim();
        org.jsoup.helper.k.n(strTrim);
        t tVarR = r(strTrim, str3);
        if (tVarR != null) {
            return tVarR;
        }
        if (!z10) {
            strTrim = str2;
        }
        t tVarR2 = r(str2, str3);
        if (tVarR2 == null) {
            t tVar = new t(strTrim, str2, str3);
            q(tVar);
            return tVar;
        }
        if (!z10 || strTrim.equals(str2)) {
            return tVarR2;
        }
        t tVarClone = tVarR2.clone();
        tVarClone.f117172b = strTrim;
        q(tVarClone);
        return tVarClone;
    }

    public t x(String str, String str2, q qVar) {
        return w(str, org.jsoup.internal.g.b(str), str2, qVar.f());
    }

    public i0(i0 i0Var) {
        this.f116987a = new HashMap();
        this.f116988b = i0Var;
    }
}