package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jsoup.nodes.a0;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Attribute.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements Map.Entry<String, String>, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f116877d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f116878e = Pattern.compile("[^-a-zA-Z0-9_:.]+");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f116879f = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f116880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f116881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f116882c;

    public a(String str, String str2) {
        this(str, str2, null);
    }

    public static a b(String str, String str2) {
        return new a(str, q.w(str2, true), null);
    }

    public static String d(String str, f.a.EnumC1285a enumC1285a) {
        if (enumC1285a == f.a.EnumC1285a.xml && !q(str)) {
            String strReplaceAll = f116878e.matcher(str).replaceAll("_");
            if (q(strReplaceAll)) {
                return strReplaceAll;
            }
            return null;
        }
        if (enumC1285a != f.a.EnumC1285a.html || p(str)) {
            return str;
        }
        String strReplaceAll2 = f116879f.matcher(str).replaceAll("_");
        if (p(strReplaceAll2)) {
            return strReplaceAll2;
        }
        return null;
    }

    @Deprecated
    protected static void i(String str, String str2, Appendable appendable, f.a aVar) throws IOException {
        j(str, str2, org.jsoup.internal.h.d(appendable), aVar);
    }

    static void j(String str, String str2, org.jsoup.internal.h hVar, f.a aVar) {
        String strD = d(str, aVar.o());
        if (strD == null) {
            return;
        }
        l(strD, str2, hVar, aVar);
    }

    static void l(String str, String str2, org.jsoup.internal.h hVar, f.a aVar) {
        hVar.b(str);
        if (w(str, str2, aVar)) {
            return;
        }
        hVar.b("=\"");
        if (str2 == null) {
            str2 = "";
        }
        q.n(hVar, str2, aVar, 2);
        hVar.a('\"');
    }

    public static boolean m(String str) {
        return Arrays.binarySearch(f116877d, org.jsoup.internal.g.a(str)) >= 0;
    }

    protected static boolean o(String str) {
        return str.startsWith("data-") && str.length() > 5;
    }

    private static boolean p(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt <= 31 || ((cCharAt >= 127 && cCharAt <= 159) || cCharAt == ' ' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == '/' || cCharAt == '=')) {
                return false;
            }
        }
        return true;
    }

    private static boolean q(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == '_' || cCharAt == ':')) {
            return false;
        }
        for (int i10 = 1; i10 < length; i10++) {
            char cCharAt2 = str.charAt(i10);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '-' || cCharAt2 == '_' || cCharAt2 == ':' || cCharAt2 == '.'))) {
                return false;
            }
        }
        return true;
    }

    protected static boolean w(String str, String str2, f.a aVar) {
        if (aVar.o() != f.a.EnumC1285a.html) {
            return false;
        }
        if (str2 != null) {
            return (str2.isEmpty() || str2.equalsIgnoreCase(str)) && m(str);
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.f116880a;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        String str = this.f116881b;
        return str == null ? "" : str;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (Objects.equals(this.f116880a, aVar.f116880a) && Objects.equals(this.f116881b, aVar.f116881b)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f116881b != null;
    }

    public String g() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        k(org.jsoup.internal.h.d(sbE), new f.a());
        return org.jsoup.internal.w.x(sbE);
    }

    @Deprecated
    protected void h(Appendable appendable, f.a aVar) throws IOException {
        i(this.f116880a, this.f116881b, appendable, aVar);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return Objects.hash(this.f116880a, this.f116881b);
    }

    void k(org.jsoup.internal.h hVar, f.a aVar) {
        j(this.f116880a, this.f116881b, hVar, aVar);
    }

    protected boolean n() {
        return o(this.f116880a);
    }

    public String r() {
        int iIndexOf = this.f116880a.indexOf(58);
        return iIndexOf == -1 ? this.f116880a : this.f116880a.substring(iIndexOf + 1);
    }

    public String s() {
        b bVar = this.f116882c;
        if (bVar == null) {
            return "";
        }
        String str = (String) bVar.o0("jsoup.xmlns-" + t());
        return str != null ? str : "";
    }

    public String t() {
        int iIndexOf = this.f116880a.indexOf(58);
        return iIndexOf == -1 ? "" : this.f116880a.substring(0, iIndexOf);
    }

    public String toString() {
        return g();
    }

    public void u(String str) {
        int iT;
        org.jsoup.helper.k.q(str);
        String strTrim = str.trim();
        org.jsoup.helper.k.n(strTrim);
        b bVar = this.f116882c;
        if (bVar != null && (iT = bVar.T(this.f116880a)) != -1) {
            b bVar2 = this.f116882c;
            String[] strArr = bVar2.f116901b;
            String str2 = strArr[iT];
            strArr[iT] = strTrim;
            Map<String, a0.a> mapE = bVar2.E();
            if (mapE != null) {
                mapE.put(strTrim, mapE.remove(str2));
            }
        }
        this.f116880a = strTrim;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        int iT;
        String strX = this.f116881b;
        b bVar = this.f116882c;
        if (bVar != null && (iT = bVar.T(this.f116880a)) != -1) {
            strX = this.f116882c.x(this.f116880a);
            this.f116882c.f116902c[iT] = str;
        }
        this.f116881b = str;
        return strX == null ? "" : strX;
    }

    protected final boolean x(f.a aVar) {
        return w(this.f116880a, this.f116881b, aVar);
    }

    public a0.a y() {
        b bVar = this.f116882c;
        return bVar == null ? a0.a.f116887c : bVar.n0(this.f116880a);
    }

    public a(String str, String str2, b bVar) {
        org.jsoup.helper.k.q(str);
        String strTrim = str.trim();
        org.jsoup.helper.k.n(strTrim);
        this.f116880a = strTrim;
        this.f116881b = str2;
        this.f116882c = bVar;
    }
}