package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Entities.java */
/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f116946a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f116947b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f116948c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f116949d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f116950e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116951f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f116953h = 36;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f116956k = 106;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f116952g = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char[] f116954i = {',', ';'};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final HashMap<String, String> f116955j = new HashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ArrayList<String> f116957l = new ArrayList<>(106);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ThreadLocal<char[]> f116958m = ThreadLocal.withInitial(new p());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadLocal<CharsetEncoder> f116959n = new ThreadLocal<>();

    /* JADX INFO: compiled from: Entities.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f116960a;

        static {
            int[] iArr = new int[b.values().length];
            f116960a = iArr;
            try {
                iArr[b.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f116960a[b.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Entities.java */
    enum b {
        ascii,
        utf,
        fallback;

        static b b(String str) {
            return str.equals("US-ASCII") ? ascii : str.startsWith("UTF-") ? utf : fallback;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 org.jsoup.nodes.q$c, still in use, count: 1, list:
      (r0v1 org.jsoup.nodes.q$c) from 0x0033: IGET (r0v1 org.jsoup.nodes.q$c) A[WRAPPED] (LINE:52) org.jsoup.nodes.q.c.nameKeys java.lang.String[]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Entities.java */
    public static final class c {
        xhtml(s.f116961a, 4),
        base(s.f116962b, 106),
        extended(s.f116963c, 2125);

        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        static {
            Collections.addAll(q.f116957l, new c(s.f116962b, 106).nameKeys);
            q.f116957l.sort(new r());
        }

        private c(String str, int i10) {
            q.u(this, str, i10);
        }

        public static /* synthetic */ int a(String str, String str2) {
            return str2.length() - str.length();
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        int k(String str) {
            int iBinarySearch = Arrays.binarySearch(this.nameKeys, str);
            if (iBinarySearch >= 0) {
                return this.codeVals[iBinarySearch];
            }
            return -1;
        }

        String l(int i10) {
            int iBinarySearch = Arrays.binarySearch(this.codeKeys, i10);
            if (iBinarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (iBinarySearch < strArr.length - 1) {
                int i11 = iBinarySearch + 1;
                if (this.codeKeys[i11] == i10) {
                    return strArr[i11];
                }
            }
            return strArr[iBinarySearch];
        }
    }

    private q() {
    }

    public static /* synthetic */ char[] a() {
        return new char[2];
    }

    private static void d(org.jsoup.internal.h hVar, int i10, c cVar) {
        if ((i10 & 2) == 0 || (i10 & 1) == 0) {
            hVar.a('\'');
        } else if (cVar == c.xhtml) {
            hVar.b("&#x27;");
        } else {
            hVar.b("&apos;");
        }
    }

    private static void e(org.jsoup.internal.h hVar, c cVar, int i10) {
        String strL = cVar.l(i10);
        if ("".equals(strL)) {
            hVar.b("&#x").b(Integer.toHexString(i10)).a(';');
        } else {
            hVar.a('&').b(strL).a(';');
        }
    }

    private static void f(int i10, org.jsoup.internal.h hVar, int i11, c cVar, b bVar, CharsetEncoder charsetEncoder) {
        if (c.xhtml != cVar || t(i10)) {
            char c10 = (char) i10;
            if (i10 >= 65536) {
                if (!h(bVar, c10, charsetEncoder)) {
                    e(hVar, cVar, i10);
                    return;
                } else {
                    char[] cArr = f116958m.get();
                    hVar.c(cArr, 0, Character.toChars(i10, cArr, 0));
                    return;
                }
            }
            if (c10 == '\t' || c10 == '\n' || c10 == '\r') {
                hVar.a(c10);
                return;
            }
            if (c10 == '\"') {
                if ((i11 & 2) != 0) {
                    hVar.b("&quot;");
                    return;
                } else {
                    hVar.a(c10);
                    return;
                }
            }
            if (c10 == '<') {
                hVar.b("&lt;");
                return;
            }
            if (c10 == '>') {
                hVar.b("&gt;");
                return;
            }
            if (c10 == 160) {
                g(hVar, cVar);
                return;
            }
            if (c10 == '&') {
                hVar.b("&amp;");
                return;
            }
            if (c10 == '\'') {
                d(hVar, i11, cVar);
            } else if (c10 < ' ' || !h(bVar, c10, charsetEncoder)) {
                e(hVar, cVar, i10);
            } else {
                hVar.a(c10);
            }
        }
    }

    private static void g(org.jsoup.internal.h hVar, c cVar) {
        if (cVar != c.xhtml) {
            hVar.b("&nbsp;");
        } else {
            hVar.b("&#xa0;");
        }
    }

    private static boolean h(b bVar, char c10, CharsetEncoder charsetEncoder) {
        int i10 = a.f116960a[bVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? charsetEncoder.canEncode(c10) : c10 < 55296 || c10 >= 57344 : c10 < 128;
    }

    public static int i(String str, int[] iArr) {
        String str2 = f116955j.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int iK = c.extended.k(str);
        if (iK == -1) {
            return 0;
        }
        iArr[0] = iK;
        return 1;
    }

    private static void j(String str, org.jsoup.internal.h hVar, c cVar, Charset charset, int i10) {
        boolean z10;
        org.jsoup.internal.h hVar2;
        boolean z11;
        c cVar2;
        boolean z12;
        int i11;
        b bVarB = b.b(charset.name());
        CharsetEncoder charsetEncoderK = k(charset);
        int length = str.length();
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        int iCharCount = 0;
        while (iCharCount < length) {
            boolean z16 = z13;
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((i10 & 4) != 0) {
                z10 = true;
                if (org.jsoup.internal.w.p(iCodePointAt)) {
                    if (((i10 & 8) != 0 && !z14) || z15) {
                        z10 = z14;
                        hVar2 = hVar;
                        z11 = z16;
                    } else if ((i10 & 16) != 0) {
                        boolean z17 = z14;
                        hVar2 = hVar;
                        z11 = true;
                        z10 = z17;
                    } else {
                        hVar.a(' ');
                        boolean z18 = z14;
                        hVar2 = hVar;
                        z11 = z16;
                        cVar2 = cVar;
                        z12 = true;
                        z10 = z18;
                        i11 = i10;
                        iCharCount += Character.charCount(iCodePointAt);
                        z13 = z11;
                        hVar = hVar2;
                        i10 = i11;
                        z14 = z10;
                        z15 = z12;
                        cVar = cVar2;
                    }
                    cVar2 = cVar;
                    z12 = z15;
                    i11 = i10;
                    iCharCount += Character.charCount(iCodePointAt);
                    z13 = z11;
                    hVar = hVar2;
                    i10 = i11;
                    z14 = z10;
                    z15 = z12;
                    cVar = cVar2;
                } else if (z16) {
                    hVar.a(' ');
                    hVar2 = hVar;
                    cVar2 = cVar;
                    i11 = i10;
                    z11 = false;
                    z12 = false;
                } else {
                    hVar2 = hVar;
                    i11 = i10;
                    z11 = z16;
                    cVar2 = cVar;
                    z12 = false;
                }
            } else {
                z10 = z14;
                hVar2 = hVar;
                z11 = z16;
                cVar2 = cVar;
                z12 = z15;
                i11 = i10;
            }
            f(iCodePointAt, hVar2, i11, cVar2, bVarB, charsetEncoderK);
            iCharCount += Character.charCount(iCodePointAt);
            z13 = z11;
            hVar = hVar2;
            i10 = i11;
            z14 = z10;
            z15 = z12;
            cVar = cVar2;
        }
    }

    private static CharsetEncoder k(Charset charset) {
        ThreadLocal<CharsetEncoder> threadLocal = f116959n;
        CharsetEncoder charsetEncoder = threadLocal.get();
        if (charsetEncoder != null && charsetEncoder.charset().equals(charset)) {
            return charsetEncoder;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        threadLocal.set(charsetEncoderNewEncoder);
        return charsetEncoderNewEncoder;
    }

    public static String l(String str) {
        return o(str, c.base, org.jsoup.helper.c.f116728b);
    }

    public static String m(String str, f.a aVar) {
        return o(str, aVar.f(), aVar.a());
    }

    static void n(org.jsoup.internal.h hVar, String str, f.a aVar, int i10) {
        j(str, hVar, aVar.f(), aVar.a(), i10);
    }

    private static String o(String str, c cVar, Charset charset) {
        if (str == null) {
            return "";
        }
        StringBuilder sbE = org.jsoup.internal.w.e();
        j(str, org.jsoup.internal.h.d(sbE), cVar, charset, 3);
        return org.jsoup.internal.w.x(sbE);
    }

    public static String p(String str) {
        ArrayList<String> arrayList = f116957l;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            String str2 = arrayList.get(i10);
            i10++;
            String str3 = str2;
            if (str.startsWith(str3)) {
                return str3;
            }
        }
        return "";
    }

    public static String q(String str) {
        String str2 = f116955j.get(str);
        if (str2 != null) {
            return str2;
        }
        int iK = c.extended.k(str);
        return iK != -1 ? new String(new int[]{iK}, 0, 1) : "";
    }

    public static boolean r(String str) {
        return c.base.k(str) != -1;
    }

    public static boolean s(String str) {
        return c.extended.k(str) != -1;
    }

    private static boolean t(int i10) {
        if (i10 == 9 || i10 == 10 || i10 == 13) {
            return true;
        }
        if (i10 >= 32 && i10 <= 55295) {
            return true;
        }
        if (i10 < 57344 || i10 > 65533) {
            return i10 >= 65536 && i10 <= 1114111;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u(c cVar, String str, int i10) {
        int i11;
        cVar.nameKeys = new String[i10];
        cVar.codeVals = new int[i10];
        cVar.codeKeys = new int[i10];
        cVar.nameVals = new String[i10];
        org.jsoup.parser.l lVar = new org.jsoup.parser.l(str);
        int i12 = 0;
        while (!lVar.a0()) {
            try {
                String strN = lVar.N(org.objectweb.asm.signature.b.f117579d);
                lVar.k();
                int i13 = Integer.parseInt(lVar.Q(f116954i), 36);
                char cW = lVar.W();
                lVar.k();
                if (cW == ',') {
                    i11 = Integer.parseInt(lVar.N(';'), 36);
                    lVar.k();
                } else {
                    i11 = -1;
                }
                int i14 = Integer.parseInt(lVar.N('&'), 36);
                lVar.k();
                cVar.nameKeys[i12] = strN;
                cVar.codeVals[i12] = i13;
                cVar.codeKeys[i14] = i13;
                cVar.nameVals[i14] = strN;
                if (i11 != -1) {
                    f116955j.put(strN, new String(new int[]{i13, i11}, 0, 2));
                }
                i12++;
            } catch (Throwable th) {
                try {
                    lVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        org.jsoup.helper.k.k(i12 == i10, "Unexpected count of entities loaded");
        lVar.close();
    }

    public static String v(String str) {
        return org.jsoup.parser.r.x(str, false);
    }

    static String w(String str, boolean z10) {
        return org.jsoup.parser.r.x(str, z10);
    }
}