package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.annotation.q0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.o;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttCssParser.java */
/* JADX INFO: loaded from: classes3.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57050c = "WebvttCssParser";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57051d = "{";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57052e = "}";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57053f = "color";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f57054g = "background-color";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f57055h = "font-family";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f57056i = "font-weight";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f57057j = "font-size";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f57058k = "ruby-position";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f57059l = "over";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f57060m = "under";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f57061n = "text-combine-upright";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f57062o = "all";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f57063p = "digits";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f57064q = "text-decoration";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f57065r = "bold";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f57066s = "underline";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f57067t = "font-style";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f57068u = "italic";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pattern f57069v = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Pattern f57070w = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f57071a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f57072b = new StringBuilder();

    private void a(c cVar, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f57069v.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                cVar.A(strGroup);
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrZ2 = r1.z2(str, "\\.");
        String str2 = strArrZ2[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.z(str2.substring(0, iIndexOf2));
            cVar.y(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.z(str2);
        }
        if (strArrZ2.length > 1) {
            cVar.x((String[]) r1.U1(strArrZ2, 1, strArrZ2.length));
        }
    }

    private static boolean b(s0 s0Var) {
        int iG = s0Var.g();
        int iJ = s0Var.j();
        byte[] bArrF = s0Var.f();
        if (iG + 2 > iJ) {
            return false;
        }
        int i10 = iG + 1;
        if (bArrF[iG] != 47) {
            return false;
        }
        int i11 = iG + 2;
        if (bArrF[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iJ) {
                s0Var.l0(iJ - s0Var.g());
                return true;
            }
            if (((char) bArrF[i11]) == '*' && ((char) bArrF[i12]) == '/') {
                i11 += 2;
                iJ = i11;
            } else {
                i11 = i12;
            }
        }
    }

    private static boolean c(s0 s0Var) {
        char c10 = (char) s0Var.f()[s0Var.g()];
        if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
            return false;
        }
        s0Var.l0(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = f57070w.matcher(com.google.common.base.c.g(str));
        if (!matcher.matches()) {
            c0.n("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String strGroup = matcher.group(2);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                cVar.t(3);
                break;
            case "em":
                cVar.t(2);
                break;
            case "px":
                cVar.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        cVar.s(Float.parseFloat(strGroup2));
    }

    private static String f(s0 s0Var, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iG = s0Var.g();
        int iJ = s0Var.j();
        while (iG < iJ && !z10) {
            char c10 = (char) s0Var.f()[iG];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                iG++;
                sb2.append(c10);
            }
        }
        s0Var.l0(iG - s0Var.g());
        return sb2.toString();
    }

    @q0
    static String g(s0 s0Var, StringBuilder sb2) {
        n(s0Var);
        if (s0Var.a() == 0) {
            return null;
        }
        String strF = f(s0Var, sb2);
        if (!strF.isEmpty()) {
            return strF;
        }
        return "" + ((char) s0Var.U());
    }

    @q0
    private static String h(s0 s0Var, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iG = s0Var.g();
            String strG = g(s0Var, sb2);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                s0Var.j0(iG);
                z10 = true;
            } else {
                sb3.append(strG);
            }
        }
        return sb3.toString();
    }

    @q0
    private static String i(s0 s0Var, StringBuilder sb2) {
        n(s0Var);
        if (s0Var.a() < 5 || !"::cue".equals(s0Var.S(5, StandardCharsets.UTF_8))) {
            return null;
        }
        int iG = s0Var.g();
        String strG = g(s0Var, sb2);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            s0Var.j0(iG);
            return "";
        }
        String strL = "(".equals(strG) ? l(s0Var) : null;
        if (")".equals(g(s0Var, sb2))) {
            return strL;
        }
        return null;
    }

    private static void j(s0 s0Var, c cVar, StringBuilder sb2) {
        n(s0Var);
        String strF = f(s0Var, sb2);
        if (!strF.isEmpty() && ":".equals(g(s0Var, sb2))) {
            n(s0Var);
            String strH = h(s0Var, sb2);
            if (strH == null || strH.isEmpty()) {
                return;
            }
            int iG = s0Var.g();
            String strG = g(s0Var, sb2);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    s0Var.j0(iG);
                }
            }
            if ("color".equals(strF)) {
                cVar.q(o.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(o.b(strH));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    cVar.w(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        cVar.w(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z10 = false;
                }
                cVar.p(z10);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    cVar.B(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                cVar.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    cVar.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    cVar.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, cVar);
            }
        }
    }

    private static char k(s0 s0Var, int i10) {
        return (char) s0Var.f()[i10];
    }

    private static String l(s0 s0Var) {
        int iG = s0Var.g();
        int iJ = s0Var.j();
        boolean z10 = false;
        while (iG < iJ && !z10) {
            int i10 = iG + 1;
            z10 = ((char) s0Var.f()[iG]) == ')';
            iG = i10;
        }
        return s0Var.S((iG - 1) - s0Var.g(), StandardCharsets.UTF_8).trim();
    }

    static void m(s0 s0Var) {
        do {
            s0Var.getClass();
        } while (!TextUtils.isEmpty(s0Var.E(StandardCharsets.UTF_8)));
    }

    static void n(s0 s0Var) {
        while (true) {
            for (boolean z10 = true; s0Var.a() > 0 && z10; z10 = false) {
                if (c(s0Var) || b(s0Var)) {
                    break;
                }
            }
            return;
        }
    }

    public List<c> d(s0 s0Var) {
        this.f57072b.setLength(0);
        int iG = s0Var.g();
        m(s0Var);
        this.f57071a.h0(s0Var.f(), s0Var.g());
        this.f57071a.j0(iG);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f57071a, this.f57072b);
            if (strI == null || !"{".equals(g(this.f57071a, this.f57072b))) {
                break;
            }
            c cVar = new c();
            a(cVar, strI);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iG2 = this.f57071a.g();
                String strG = g(this.f57071a, this.f57072b);
                boolean z11 = strG == null || "}".equals(strG);
                if (!z11) {
                    this.f57071a.j0(iG2);
                    j(this.f57071a, cVar, this.f57072b);
                }
                str = strG;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }
}