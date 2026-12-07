package androidx.media3.extractor.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.q0;
import androidx.media3.common.audio.g;
import androidx.media3.common.text.a;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.text.ssa.c;
import com.google.common.base.j0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SsaParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f56772g = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f56778m = 0.05f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f56779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final a f56780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0 f56781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, c> f56782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f56783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f56784f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f56773h = "SsaParser";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f56775j = "Format:";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f56776k = "Style:";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f56777l = "Dialogue:";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f56774i = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    public b() {
        this(null);
    }

    private static int e(long j10, List<Long> list, List<List<androidx.media3.common.text.a>> list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (list.get(size).longValue() == j10) {
                return size;
            }
            if (list.get(size).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList(list2.get(i10 - 1)));
        return i10;
    }

    private static float f(int i10) {
        if (i10 == 0) {
            return f56778m;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static androidx.media3.common.text.a g(String str, int i10, @q0 c cVar, c.b bVar, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        a.c cVar2 = new a.c();
        cVar2.B(spannableString);
        cVar2.G(i10);
        if (cVar != null) {
            if (cVar.f56801c != null) {
                spannableString.setSpan(new ForegroundColorSpan(cVar.f56801c.intValue()), 0, spannableString.length(), 33);
            }
            if (cVar.f56808j == 3 && cVar.f56802d != null) {
                spannableString.setSpan(new BackgroundColorSpan(cVar.f56802d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = cVar.f56803e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                cVar2.D(f12 / f11, 1);
            }
            boolean z10 = cVar.f56804f;
            if (z10 && cVar.f56805g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (cVar.f56805g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (cVar.f56806h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (cVar.f56807i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i11 = bVar.f56826a;
        if (i11 == -1) {
            i11 = cVar != null ? cVar.f56800b : -1;
        }
        cVar2.C(q(i11));
        cVar2.y(p(i11));
        cVar2.v(o(i11));
        PointF pointF = bVar.f56827b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            cVar2.x(f(cVar2.i()));
            cVar2.u(f(cVar2.f()), 0);
        } else {
            cVar2.x(pointF.x / f10);
            cVar2.u(bVar.f56827b.y / f11, 0);
        }
        return cVar2.a();
    }

    private Charset h(s0 s0Var) {
        Charset charsetE0 = s0Var.e0();
        return charsetE0 != null ? charsetE0 : StandardCharsets.UTF_8;
    }

    private void i(String str, a aVar, List<List<androidx.media3.common.text.a>> list, List<Long> list2) {
        int i10;
        int i11;
        j0.d(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", aVar.f56771f);
        if (strArrSplit.length != aVar.f56771f) {
            c0.n("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(str));
            return;
        }
        int i12 = aVar.f56766a;
        if (i12 != -1) {
            try {
                i10 = Integer.parseInt(strArrSplit[i12].trim());
            } catch (RuntimeException unused) {
                c0.n("SsaParser", "Fail to parse layer: " + strArrSplit[aVar.f56766a]);
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        int i13 = i10;
        long jN = n(strArrSplit[aVar.f56767b]);
        if (jN == -9223372036854775807L) {
            c0.n("SsaParser", "Skipping invalid timing: ".concat(str));
            return;
        }
        long jN2 = n(strArrSplit[aVar.f56768c]);
        if (jN2 == -9223372036854775807L || jN2 <= jN) {
            c0.n("SsaParser", "Skipping invalid timing: ".concat(str));
            return;
        }
        Map<String, c> map = this.f56782d;
        c cVar = (map == null || (i11 = aVar.f56769d) == -1) ? null : map.get(strArrSplit[i11].trim());
        String str2 = strArrSplit[aVar.f56770e];
        androidx.media3.common.text.a aVarG = g(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), i13, cVar, c.b.b(str2), this.f56783e, this.f56784f);
        int iE = e(jN2, list2, list);
        for (int iE2 = e(jN, list2, list); iE2 < iE; iE2++) {
            list.get(iE2).add(aVarG);
        }
    }

    private void j(s0 s0Var, List<List<androidx.media3.common.text.a>> list, List<Long> list2, Charset charset) {
        a aVarA = this.f56779a ? this.f56780b : null;
        while (true) {
            String strE = s0Var.E(charset);
            if (strE == null) {
                return;
            }
            if (strE.startsWith("Format:")) {
                aVarA = a.a(strE);
            } else if (strE.startsWith("Dialogue:")) {
                if (aVarA == null) {
                    c0.n("SsaParser", "Skipping dialogue line before complete format: ".concat(strE));
                } else {
                    i(strE, aVarA, list, list2);
                }
            }
        }
    }

    private void k(s0 s0Var, Charset charset) {
        while (true) {
            String strE = s0Var.E(charset);
            if (strE == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strE)) {
                l(s0Var, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strE)) {
                this.f56782d = m(s0Var, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strE)) {
                c0.h("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strE)) {
                return;
            }
        }
    }

    private void l(s0 s0Var, Charset charset) {
        while (true) {
            String strE = s0Var.E(charset);
            if (strE == null) {
                return;
            }
            if (s0Var.a() != 0 && s0Var.o(charset) == 91) {
                return;
            }
            String[] strArrSplit = strE.split(":");
            if (strArrSplit.length == 2) {
                String strG = com.google.common.base.c.g(strArrSplit[0].trim());
                strG.getClass();
                if (strG.equals("playresx")) {
                    this.f56783e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strG.equals("playresy")) {
                    try {
                        this.f56784f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, c> m(s0 s0Var, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strE = s0Var.E(charset);
            if (strE == null || (s0Var.a() != 0 && s0Var.o(charset) == 91)) {
                break;
            }
            if (strE.startsWith("Format:")) {
                aVarA = c.a.a(strE);
            } else if (strE.startsWith("Style:")) {
                if (aVarA == null) {
                    c0.n("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strE));
                } else {
                    c cVarB = c.b(strE, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f56799a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long n(String str) {
        Matcher matcher = f56774i.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        r1.o(strGroup);
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    private static int o(int i10) {
        switch (i10) {
            case -1:
                break;
            case 0:
            default:
                g.a("Unknown alignment: ", i10, "SsaParser");
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static int p(int i10) {
        switch (i10) {
            case -1:
                break;
            case 0:
            default:
                g.a("Unknown alignment: ", i10, "SsaParser");
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    @q0
    private static Layout.Alignment q(int i10) {
        switch (i10) {
            case -1:
                return null;
            case 0:
            default:
                g.a("Unknown alignment: ", i10, "SsaParser");
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<androidx.media3.extractor.text.d> rVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f56781c.h0(bArr, i10 + i11);
        this.f56781c.j0(i10);
        Charset charsetH = h(this.f56781c);
        if (!this.f56779a) {
            k(this.f56781c, charsetH);
        }
        j(this.f56781c, arrayList, arrayList2, charsetH);
        ArrayList arrayList3 = (bVar.f56757a == -9223372036854775807L || !bVar.f56758b) ? null : new ArrayList();
        int i12 = 0;
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            List list = (List) arrayList.get(i13);
            if (!list.isEmpty() || i13 == 0) {
                if (i13 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = ((Long) arrayList2.get(i13)).longValue();
                long jLongValue2 = ((Long) arrayList2.get(i13 + 1)).longValue();
                androidx.media3.extractor.text.d dVar = new androidx.media3.extractor.text.d(list, jLongValue, jLongValue2 - jLongValue);
                long j10 = bVar.f56757a;
                if (j10 == -9223372036854775807L || jLongValue2 >= j10) {
                    rVar.accept(dVar);
                } else if (arrayList3 != null) {
                    arrayList3.add(dVar);
                }
            }
        }
        if (arrayList3 != null) {
            int size = arrayList3.size();
            while (i12 < size) {
                Object obj = arrayList3.get(i12);
                i12++;
                rVar.accept((androidx.media3.extractor.text.d) obj);
            }
        }
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 1;
    }

    public b(@q0 List<byte[]> list) {
        this.f56783e = -3.4028235E38f;
        this.f56784f = -3.4028235E38f;
        this.f56781c = new s0();
        if (list == null || list.isEmpty()) {
            this.f56779a = false;
            this.f56780b = null;
            return;
        }
        this.f56779a = true;
        String strW = r1.W(list.get(0));
        j0.d(strW.startsWith("Format:"));
        a aVarA = a.a(strW);
        aVarA.getClass();
        this.f56780b = aVarA;
        k(new s0(list.get(1)), StandardCharsets.UTF_8);
    }
}