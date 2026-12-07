package androidx.media3.extractor.text.webvtt;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.text.a;
import androidx.media3.common.text.m;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import com.google.common.base.j0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttCueParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e {
    private static final int A = 2;
    static final float B = 0.5f;
    private static final Map<String, Integer> D;
    private static final Map<String, Integer> E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f57102a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f57103b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f57104c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f57105d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f57106e = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final char f57109h = '<';

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char f57110i = '>';

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final char f57111j = '/';

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final char f57112k = '&';

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char f57113l = ';';

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final char f57114m = ' ';

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f57127z = 1;
    private static final String C = "WebvttCueParser";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f57115n = "lt";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f57116o = "gt";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f57117p = "amp";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f57118q = "nbsp";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f57119r = "b";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f57120s = "c";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f57121t = "i";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f57122u = "lang";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f57123v = "ruby";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f57124w = "rt";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f57125x = "u";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f57126y = "v";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f57107f = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f57108g = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebvttCueParser.java */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<b> f57128c = new f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f57129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f57130b;

        private b(c cVar, int i10) {
            this.f57129a = cVar;
            this.f57130b = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebvttCueParser.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f57131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f57133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<String> f57134d;

        private c(String str, int i10, String str2, Set<String> set) {
            this.f57132b = i10;
            this.f57131a = str;
            this.f57133c = str2;
            this.f57134d = set;
        }

        public static c a(String str, int i10) {
            String str2;
            String strTrim = str.trim();
            j0.d(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrZ2 = r1.z2(strTrim, "\\.");
            String str3 = strArrZ2[0];
            HashSet hashSet = new HashSet();
            for (int i11 = 1; i11 < strArrZ2.length; i11++) {
                hashSet.add(strArrZ2[i11]);
            }
            return new c(str3, i10, str2, hashSet);
        }

        public static c b() {
            return new c("", 0, "", Collections.EMPTY_SET);
        }
    }

    /* JADX INFO: compiled from: WebvttCueParser.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.extractor.text.webvtt.c f57136b;

        public d(int i10, androidx.media3.extractor.text.webvtt.c cVar) {
            this.f57135a = i10;
            this.f57136b = cVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f57135a, dVar.f57135a);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.text.webvtt.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WebvttCueParser.java */
    private static final class C0478e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f57139c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f57137a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f57138b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57140d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f57141e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f57142f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f57143g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f57144h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f57145i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f57146j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f57147k = Integer.MIN_VALUE;

        private static float b(float f10, int i10) {
            if (f10 == -3.4028235E38f || i10 != 0 || (f10 >= 0.0f && f10 <= 1.0f)) {
                return f10 != -3.4028235E38f ? f10 : i10 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        @q0
        private static Layout.Alignment c(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            androidx.media3.common.audio.g.a("Unknown textAlignment: ", i10, "WebvttCueParser");
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float d(int i10, float f10) {
            if (i10 == 0) {
                return 1.0f - f10;
            }
            if (i10 == 1) {
                return f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
            }
            if (i10 == 2) {
                return f10;
            }
            throw new IllegalStateException(String.valueOf(i10));
        }

        private static float e(int i10) {
            if (i10 != 4) {
                return i10 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int f(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 3) {
                return 2;
            }
            if (i10 != 4) {
                return i10 != 5 ? 1 : 2;
            }
            return 0;
        }

        public androidx.media3.extractor.text.webvtt.d a() {
            return new androidx.media3.extractor.text.webvtt.d(g().a(), this.f57137a, this.f57138b);
        }

        public a.c g() {
            float fE = this.f57144h;
            if (fE == -3.4028235E38f) {
                fE = e(this.f57140d);
            }
            int iF = this.f57145i;
            if (iF == Integer.MIN_VALUE) {
                iF = f(this.f57140d);
            }
            a.c cVar = new a.c();
            cVar.C(c(this.f57140d));
            cVar.u(b(this.f57141e, this.f57142f), this.f57142f);
            cVar.v(this.f57143g);
            cVar.x(fE);
            cVar.y(iF);
            cVar.A(Math.min(this.f57146j, d(iF, fE)));
            cVar.E(this.f57147k);
            CharSequence charSequence = this.f57139c;
            if (charSequence != null) {
                cVar.B(charSequence);
            }
            return cVar;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        D = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        E = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i10, int i11) {
        for (String str : set) {
            Map<String, Integer> map = D;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i10, i11, 33);
            } else {
                Map<String, Integer> map2 = E;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i10, i11, 33);
                }
            }
        }
    }

    private static void b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                c0.n("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, @q0 String str, c cVar, List<b> list, List<androidx.media3.extractor.text.webvtt.c> list2) {
        int iJ = j(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f57128c);
        int i10 = cVar.f57132b;
        int length = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if ("rt".equals(((b) arrayList.get(i11)).f57129a.f57131a)) {
                b bVar = (b) arrayList.get(i11);
                int iH = h(j(list2, str, bVar.f57129a), iJ, 1);
                int i12 = bVar.f57129a.f57132b - length;
                int i13 = bVar.f57130b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i12, i13);
                spannableStringBuilder.delete(i12, i13);
                spannableStringBuilder.setSpan(new androidx.media3.common.text.i(charSequenceSubSequence.toString(), iH), i10, i12, 33);
                length = charSequenceSubSequence.length() + length;
                i10 = i12;
            }
        }
    }

    private static void d(@q0 String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<androidx.media3.extractor.text.webvtt.c> list2) {
        int i10;
        int length;
        int i11 = 0;
        i10 = cVar.f57132b;
        length = spannableStringBuilder.length();
        String str2 = cVar.f57131a;
        str2.getClass();
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                break;
            case "c":
                a(spannableStringBuilder, cVar.f57134d, i10, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                break;
            case "v":
                f(spannableStringBuilder, cVar.f57133c, i10, length);
                break;
            case "ruby":
                c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> listI = i(list2, str, cVar);
        while (true) {
            ArrayList arrayList = (ArrayList) listI;
            if (i11 >= arrayList.size()) {
                return;
            }
            e(spannableStringBuilder, ((d) arrayList.get(i11)).f57136b, i10, length);
            i11++;
        }
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, androidx.media3.extractor.text.webvtt.c cVar, int i10, int i11) {
        if (cVar == null) {
            return;
        }
        if (cVar.i() != -1) {
            androidx.media3.common.text.j.b(spannableStringBuilder, new StyleSpan(cVar.i()), i10, i11, 33);
        }
        if (cVar.l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (cVar.m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (cVar.k()) {
            androidx.media3.common.text.j.b(spannableStringBuilder, new ForegroundColorSpan(cVar.c()), i10, i11, 33);
        }
        if (cVar.j()) {
            androidx.media3.common.text.j.b(spannableStringBuilder, new BackgroundColorSpan(cVar.a()), i10, i11, 33);
        }
        if (cVar.d() != null) {
            androidx.media3.common.text.j.b(spannableStringBuilder, new TypefaceSpan(cVar.d()), i10, i11, 33);
        }
        int iF = cVar.f();
        if (iF == 1) {
            androidx.media3.common.text.j.b(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.e(), true), i10, i11, 33);
        } else if (iF == 2) {
            androidx.media3.common.text.j.b(spannableStringBuilder, new RelativeSizeSpan(cVar.e()), i10, i11, 33);
        } else if (iF == 3) {
            androidx.media3.common.text.j.b(spannableStringBuilder, new RelativeSizeSpan(cVar.e() / 100.0f), i10, i11, 33);
        }
        if (cVar.b()) {
            spannableStringBuilder.setSpan(new androidx.media3.common.text.g(), i10, i11, 33);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        spannableStringBuilder.setSpan(new m(str), i10, i11, 33);
    }

    private static int g(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int h(int i10, int i11, int i12) {
        if (i10 != -1) {
            return i10;
        }
        if (i11 != -1) {
            return i11;
        }
        if (i12 != -1) {
            return i12;
        }
        throw new IllegalArgumentException();
    }

    private static List<d> i(List<androidx.media3.extractor.text.webvtt.c> list, @q0 String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            androidx.media3.extractor.text.webvtt.c cVar2 = list.get(i10);
            int iH = cVar2.h(str, cVar.f57131a, cVar.f57134d, cVar.f57133c);
            if (iH > 0) {
                arrayList.add(new d(iH, cVar2));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int j(List<androidx.media3.extractor.text.webvtt.c> list, @q0 String str, c cVar) {
        List<d> listI = i(list, str, cVar);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listI;
            if (i10 >= arrayList.size()) {
                return -1;
            }
            androidx.media3.extractor.text.webvtt.c cVar2 = ((d) arrayList.get(i10)).f57136b;
            if (cVar2.g() != -1) {
                return cVar2.g();
            }
            i10++;
        }
    }

    private static String k(String str) {
        String strTrim = str.trim();
        j0.d(!strTrim.isEmpty());
        return r1.A2(strTrim, "[ \\.]")[0];
    }

    private static boolean l(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    @m1(otherwise = 3)
    public static androidx.media3.common.text.a m(CharSequence charSequence) {
        C0478e c0478e = new C0478e();
        c0478e.f57139c = charSequence;
        return c0478e.g().a();
    }

    @q0
    public static androidx.media3.extractor.text.webvtt.d n(s0 s0Var, List<androidx.media3.extractor.text.webvtt.c> list) {
        s0Var.getClass();
        Charset charset = StandardCharsets.UTF_8;
        String strE = s0Var.E(charset);
        if (strE == null) {
            return null;
        }
        Pattern pattern = f57107f;
        Matcher matcher = pattern.matcher(strE);
        if (matcher.matches()) {
            return o(null, matcher, s0Var, list);
        }
        String strE2 = s0Var.E(charset);
        if (strE2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strE2);
        if (matcher2.matches()) {
            return o(strE.trim(), matcher2, s0Var, list);
        }
        return null;
    }

    @q0
    private static androidx.media3.extractor.text.webvtt.d o(@q0 String str, Matcher matcher, s0 s0Var, List<androidx.media3.extractor.text.webvtt.c> list) {
        C0478e c0478e = new C0478e();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            c0478e.f57137a = h.d(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            c0478e.f57138b = h.d(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            q(strGroup3, c0478e);
            StringBuilder sb2 = new StringBuilder();
            s0Var.getClass();
            String strE = s0Var.E(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strE)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strE.trim());
                strE = s0Var.E(StandardCharsets.UTF_8);
            }
            c0478e.f57139c = r(str, sb2.toString(), list);
            return c0478e.a();
        } catch (IllegalArgumentException unused) {
            c0.n("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    static a.c p(String str) {
        C0478e c0478e = new C0478e();
        q(str, c0478e);
        return c0478e.g();
    }

    private static void q(String str, C0478e c0478e) {
        Matcher matcher = f57108g.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    t(strGroup2, c0478e);
                } else if ("align".equals(strGroup)) {
                    c0478e.f57140d = w(strGroup2);
                } else if ("position".equals(strGroup)) {
                    v(strGroup2, c0478e);
                } else if ("size".equals(strGroup)) {
                    c0478e.f57146j = h.c(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    c0478e.f57147k = x(strGroup2);
                } else {
                    c0.n("WebvttCueParser", "Unknown cue setting " + strGroup + ":" + strGroup2);
                }
            } catch (NumberFormatException unused) {
                c0.n("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    static SpannedString r(@q0 String str, String str2, List<androidx.media3.extractor.text.webvtt.c> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < str2.length()) {
            char cCharAt = str2.charAt(i10);
            if (cCharAt == '&') {
                i10++;
                int iIndexOf = str2.indexOf(59, i10);
                int iIndexOf2 = str2.indexOf(32, i10);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    b(str2.substring(i10, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i10 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i10++;
            } else {
                int iG = i10 + 1;
                if (iG < str2.length()) {
                    boolean z10 = str2.charAt(iG) == '/';
                    iG = g(str2, iG);
                    int i11 = iG - 2;
                    boolean z11 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z10 ? 2 : 1);
                    if (!z11) {
                        i11 = iG - 1;
                    }
                    String strSubstring = str2.substring(i12, i11);
                    if (!strSubstring.trim().isEmpty()) {
                        String strK = k(strSubstring);
                        if (l(strK)) {
                            if (z10) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f57131a.equals(strK)) {
                                        break;
                                    }
                                }
                            } else if (!z11) {
                                arrayDeque.push(c.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i10 = iG;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, c.b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int s(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                c0.n("WebvttCueParser", "Invalid anchor value: ".concat(str));
                return Integer.MIN_VALUE;
        }
    }

    private static void t(String str, C0478e c0478e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            c0478e.f57143g = s(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            c0478e.f57141e = h.c(str);
            c0478e.f57142f = 0;
        } else {
            c0478e.f57141e = Integer.parseInt(str);
            c0478e.f57142f = 1;
        }
    }

    private static int u(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                c0.n("WebvttCueParser", "Invalid anchor value: ".concat(str));
                return Integer.MIN_VALUE;
        }
    }

    private static void v(String str, C0478e c0478e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            c0478e.f57145i = u(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        c0478e.f57144h = h.c(str);
    }

    private static int w(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                c0.n("WebvttCueParser", "Invalid alignment value: ".concat(str));
                return 2;
        }
    }

    private static int x(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        c0.n("WebvttCueParser", "Invalid 'vertical' value: ".concat(str));
        return Integer.MIN_VALUE;
    }
}