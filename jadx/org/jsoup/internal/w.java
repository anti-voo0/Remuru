package org.jsoup.internal;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collector;

/* JADX INFO: compiled from: StringUtil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f116871e = 1024;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116872f = 8192;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f116867a = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f116868b = Pattern.compile("^/(?>(?>\\.\\.?/)+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f116869c = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f116870d = Pattern.compile("[\\x00-\\x1f]*");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final q<StringBuilder> f116873g = new q<>(new v());

    /* JADX INFO: compiled from: StringUtil.java */
    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f116875b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        StringBuilder f116874a = w.e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f116876c = true;

        public a(String str) {
            this.f116875b = str;
        }

        public a a(Object obj) {
            org.jsoup.helper.k.q(this.f116874a);
            if (!this.f116876c) {
                this.f116874a.append(this.f116875b);
            }
            this.f116874a.append(obj);
            this.f116876c = false;
            return this;
        }

        public a b(Object obj) {
            org.jsoup.helper.k.q(this.f116874a);
            this.f116874a.append(obj);
            return this;
        }

        public String c() {
            String strX = w.x(this.f116874a);
            this.f116874a = null;
            return strX;
        }
    }

    public static URL A(URL url, String str) throws MalformedURLException {
        String strC = C(str);
        if (strC.startsWith("?")) {
            strC = url.getPath() + strC;
        }
        URL url2 = new URL(url, strC);
        String strReplaceFirst = f116868b.matcher(url2.getFile()).replaceFirst("/");
        if (url2.getRef() != null) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(strReplaceFirst, "#");
            sbA.append(url2.getRef());
            strReplaceFirst = sbA.toString();
        }
        return new URL(url2.getProtocol(), url2.getHost(), url2.getPort(), strReplaceFirst);
    }

    public static boolean B(String str) {
        return (str == null || str.length() == 0 || str.charAt(0) != '\n') ? false : true;
    }

    private static String C(String str) {
        return f116870d.matcher(str).replaceAll("");
    }

    public static /* synthetic */ a a(a aVar, a aVar2) {
        aVar.b(aVar2.c());
        return aVar;
    }

    public static /* synthetic */ a b(String str) {
        return new a(str);
    }

    public static /* synthetic */ StringBuilder c() {
        return new StringBuilder(1024);
    }

    public static void d(StringBuilder sb2, String str, boolean z10) {
        int length = str.length();
        int iCharCount = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (h(iCodePointAt)) {
                if ((!z10 || z11) && !z12) {
                    sb2.append(' ');
                    z12 = true;
                }
            } else if (!n(iCodePointAt)) {
                sb2.appendCodePoint(iCodePointAt);
                z12 = false;
                z11 = true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    public static StringBuilder e() {
        return f116873g.b();
    }

    public static boolean f(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean h(int i10) {
        return i10 == 32 || i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 160;
    }

    public static boolean i(String str) {
        org.jsoup.helper.k.q(str);
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) > 127) {
                return false;
            }
        }
        return true;
    }

    public static boolean j(char c10) {
        if (c10 < 'a' || c10 > 'z') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    public static boolean k(String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (!p(str.codePointAt(i10))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean l(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public static boolean m(char c10) {
        if (l(c10)) {
            return true;
        }
        if (c10 < 'a' || c10 > 'f') {
            return c10 >= 'A' && c10 <= 'F';
        }
        return true;
    }

    public static boolean n(int i10) {
        return i10 == 8203 || i10 == 173;
    }

    public static boolean o(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!l(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(int i10) {
        return i10 == 32 || i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13;
    }

    public static String q(Collection<?> collection, String str) {
        return r(collection.iterator(), str);
    }

    public static String r(Iterator<?> it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String string = it.next().toString();
        if (!it.hasNext()) {
            return string;
        }
        a aVar = new a(str);
        aVar.a(string);
        while (it.hasNext()) {
            aVar.a(it.next());
        }
        return aVar.c();
    }

    public static String s(String[] strArr, String str) {
        return q(Arrays.asList(strArr), str);
    }

    public static Collector<CharSequence, ?, String> t(final String str) {
        return Collector.of(new Supplier() { // from class: org.jsoup.internal.r
            @Override // java.util.function.Supplier
            public final Object get() {
                return w.b(str);
            }
        }, new s(), new t(), new u(), new Collector.Characteristics[0]);
    }

    public static String u(String str) {
        StringBuilder sbE = e();
        d(sbE, str, false);
        return x(sbE);
    }

    public static String v(int i10) {
        return w(i10, 30);
    }

    public static String w(int i10, int i11) {
        org.jsoup.helper.k.k(i10 >= 0, "width must be >= 0");
        org.jsoup.helper.k.j(i11 >= -1);
        if (i11 != -1) {
            i10 = Math.min(i10, i11);
        }
        String[] strArr = f116867a;
        if (i10 < strArr.length) {
            return strArr[i10];
        }
        char[] cArr = new char[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            cArr[i12] = ' ';
        }
        return String.valueOf(cArr);
    }

    public static String x(StringBuilder sb2) {
        org.jsoup.helper.k.q(sb2);
        String string = sb2.toString();
        y(sb2);
        return string;
    }

    public static void y(StringBuilder sb2) {
        if (sb2.length() <= 8192) {
            sb2.delete(0, sb2.length());
            f116873g.d(sb2);
        }
    }

    public static String z(String str, String str2) {
        String strC = C(str);
        String strC2 = C(str2);
        try {
            try {
                return A(new URL(strC), strC2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strC2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return f116869c.matcher(strC2).find() ? strC2 : "";
        }
    }
}