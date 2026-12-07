package androidx.media3.extractor.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.text.a;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.d;
import androidx.media3.extractor.text.q;
import com.google.common.collect.k6;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SubripParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f56828d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f56829e = 0.08f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f56830f = 0.92f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f56831g = 0.5f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f56846a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f56847b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0 f56848c = new s0();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f56840p = "{\\an4}";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f56841q = "{\\an5}";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f56842r = "{\\an6}";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f56843s = "{\\an7}";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f56844t = "{\\an8}";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f56845u = "{\\an9}";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f56832h = "SubripParser";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f56833i = "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f56836l = "\\{\\\\an[1-9]\\}";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f56837m = "{\\an1}";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f56838n = "{\\an2}";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f56839o = "{\\an3}";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f56834j = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f56835k = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private androidx.media3.common.text.a e(Spanned spanned, @q0 String str) {
        byte b10;
        byte b11;
        a.c cVar = new a.c();
        cVar.B(spanned);
        if (str == null) {
            return cVar.a();
        }
        switch (str.hashCode()) {
            case -685620710:
                b10 = !str.equals("{\\an1}") ? (byte) -1 : (byte) 0;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    b10 = 6;
                    break;
                }
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    b10 = 3;
                    break;
                }
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    b10 = 1;
                    break;
                }
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    b10 = 7;
                    break;
                }
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    b10 = 4;
                    break;
                }
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    b10 = 2;
                    break;
                }
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    b10 = 8;
                    break;
                }
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    b10 = 5;
                    break;
                }
                break;
        }
        if (b10 == 0 || b10 == 1 || b10 == 2) {
            cVar.y(0);
        } else if (b10 == 3 || b10 == 4 || b10 == 5) {
            cVar.y(2);
        } else {
            cVar.y(1);
        }
        switch (str.hashCode()) {
            case -685620710:
                b11 = !str.equals("{\\an1}") ? (byte) -1 : (byte) 0;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    b11 = 1;
                    break;
                }
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    b11 = 2;
                    break;
                }
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    b11 = 6;
                    break;
                }
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    b11 = 7;
                    break;
                }
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    b11 = 8;
                    break;
                }
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    b11 = 3;
                    break;
                }
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    b11 = 4;
                    break;
                }
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    b11 = 5;
                    break;
                }
                break;
        }
        if (b11 == 0 || b11 == 1 || b11 == 2) {
            cVar.v(2);
        } else if (b11 == 3 || b11 == 4 || b11 == 5) {
            cVar.v(0);
        } else {
            cVar.v(1);
        }
        cVar.x(g(cVar.i()));
        cVar.u(g(cVar.f()), 0);
        return cVar.a();
    }

    private Charset f(s0 s0Var) {
        Charset charsetE0 = s0Var.e0();
        return charsetE0 != null ? charsetE0 : StandardCharsets.UTF_8;
    }

    @m1(otherwise = 2)
    public static float g(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return f56830f;
        }
        throw new IllegalArgumentException();
    }

    private static long h(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i10 + 2);
        strGroup2.getClass();
        long j11 = (Long.parseLong(strGroup2) * 60000) + j10;
        String strGroup3 = matcher.group(i10 + 3);
        strGroup3.getClass();
        long j12 = (Long.parseLong(strGroup3) * 1000) + j11;
        String strGroup4 = matcher.group(i10 + 4);
        if (strGroup4 != null) {
            j12 += Long.parseLong(strGroup4);
        }
        return j12 * 1000;
    }

    private String i(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f56835k.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<d> rVar) {
        int i12;
        String str;
        this.f56848c.h0(bArr, i10 + i11);
        this.f56848c.j0(i10);
        Charset charsetF = f(this.f56848c);
        long j10 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f56757a == -9223372036854775807L || !bVar.f56758b) ? null : new ArrayList();
        while (true) {
            String strE = this.f56848c.E(charsetF);
            i12 = 0;
            if (strE == null) {
                break;
            }
            if (!strE.isEmpty()) {
                try {
                    Integer.parseInt(strE);
                    String strE2 = this.f56848c.E(charsetF);
                    if (strE2 == null) {
                        c0.n("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f56834j.matcher(strE2);
                    if (matcher.matches()) {
                        long jH = h(matcher, 1);
                        long jH2 = h(matcher, 6);
                        this.f56846a.setLength(0);
                        this.f56847b.clear();
                        String strE3 = this.f56848c.E(charsetF);
                        while (!TextUtils.isEmpty(strE3)) {
                            if (this.f56846a.length() > 0) {
                                this.f56846a.append("<br>");
                            }
                            this.f56846a.append(i(strE3, this.f56847b));
                            strE3 = this.f56848c.E(charsetF);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f56846a.toString());
                        while (true) {
                            if (i12 >= this.f56847b.size()) {
                                str = null;
                                break;
                            }
                            str = this.f56847b.get(i12);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                        long j11 = j10;
                        long j12 = bVar.f56757a;
                        if (j12 == j11 || jH2 >= j12) {
                            rVar.accept(new d(k6.J(e(spannedFromHtml, str)), jH, jH2 - jH));
                        } else if (arrayList != null) {
                            arrayList.add(new d(k6.J(e(spannedFromHtml, str)), jH, jH2 - jH));
                        }
                        j10 = j11;
                    } else {
                        c0.n("SubripParser", "Skipping invalid timing: ".concat(strE2));
                    }
                } catch (NumberFormatException unused) {
                    c0.n("SubripParser", "Skipping invalid index: ".concat(strE));
                }
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                rVar.accept((d) obj);
            }
        }
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 1;
    }
}