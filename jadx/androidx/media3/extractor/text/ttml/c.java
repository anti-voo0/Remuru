package androidx.media3.extractor.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.q0;
import androidx.media3.common.text.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: TtmlNode.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public final String f56901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f56902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f56904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f56905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    public final g f56906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private final String[] f56907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f56908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    public final String f56909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    public final c f56910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<String, Integer> f56911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap<String, Integer> f56912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<c> f56913m;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final String f56876n0 = "center";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final String f56871j0 = "nounderline";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String f56867f0 = "outside";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f56863b0 = "textContainer";
    public static final String A0 = "circle";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final String f56894w0 = "none";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f56886s0 = "all";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final String f56878o0 = "right";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final String f56872k0 = "italic";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f56868g0 = "linethrough";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final String f56864c0 = "delimiter";
    public static final String B0 = "filled";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final String f56896x0 = "auto";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f56888t0 = "tb";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final String f56880p0 = "start";
    public static final String A = "data";
    public static final String B = "information";
    public static final String C = "";
    public static final String D = "id";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final String f56873l0 = "bold";
    public static final String E = "style";
    public static final String F = "origin";
    public static final String G = "extent";
    public static final String H = "displayAlign";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f56869h0 = "nolinethrough";
    public static final String I = "backgroundColor";
    public static final String J = "fontStyle";
    public static final String K = "fontSize";
    public static final String L = "fontFamily";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final String f56865d0 = "before";
    public static final String C0 = "open";
    public static final String M = "fontWeight";
    public static final String N = "color";
    public static final String O = "ruby";
    public static final String P = "rubyPosition";
    public static final String Q = "textDecoration";
    public static final String R = "textAlign";
    public static final String S = "textCombine";
    public static final String T = "textEmphasis";
    public static final String U = "writingMode";
    public static final String V = "shear";
    public static final String W = "multiRowAlign";

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final String f56898y0 = "dot";
    public static final String X = "container";
    public static final String Y = "base";
    public static final String Z = "baseContainer";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final String f56890u0 = "tblr";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final String f56882q0 = "end";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f56874m0 = "left";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final String f56870i0 = "underline";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String f56866e0 = "after";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f56875n = "tt";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String f56862a0 = "text";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f56877o = "head";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f56879p = "body";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f56881q = "div";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f56883r = "p";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f56885s = "span";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f56887t = "br";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f56889u = "style";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f56891v = "styling";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final String f56900z0 = "sesame";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f56893w = "layout";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f56895x = "region";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f56897y = "metadata";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final String f56892v0 = "tbrl";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f56899z = "image";

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final String f56884r0 = "none";

    private c(@q0 String str, @q0 String str2, long j10, long j11, @q0 g gVar, @q0 String[] strArr, String str3, @q0 String str4, @q0 c cVar) {
        this.f56901a = str;
        this.f56902b = str2;
        this.f56909i = str4;
        this.f56906f = gVar;
        this.f56907g = strArr;
        this.f56903c = str2 != null;
        this.f56904d = j10;
        this.f56905e = j11;
        str3.getClass();
        this.f56908h = str3;
        this.f56910j = cVar;
        this.f56911k = new HashMap<>();
        this.f56912l = new HashMap<>();
    }

    private void b(Map<String, g> map, a.c cVar, int i10, int i11, int i12) {
        g gVarF = f.f(this.f56906f, this.f56907g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) cVar.k();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            cVar.B(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarF != null) {
            f.a(spannableStringBuilder2, i10, i11, gVarF, this.f56910j, map, i12);
            if ("p".equals(this.f56901a)) {
                if (gVarF.m() != Float.MAX_VALUE) {
                    cVar.z((gVarF.m() * (-90.0f)) / 100.0f);
                }
                if (gVarF.o() != null) {
                    cVar.C(gVarF.o());
                }
                if (gVarF.i() != null) {
                    cVar.w(gVarF.i());
                }
            }
        }
    }

    public static c c(@q0 String str, long j10, long j11, @q0 g gVar, @q0 String[] strArr, String str2, @q0 String str3, @q0 c cVar) {
        return new c(str, null, j10, j11, gVar, strArr, str2, str3, cVar);
    }

    public static c d(String str) {
        return new c(null, f.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 > 0) {
                    spannableStringBuilder.delete(i10, i13 + i10);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == '\n') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
            if (spannableStringBuilder.charAt(i16) == ' ') {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet<Long> treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f56901a);
        boolean zEquals2 = "div".equals(this.f56901a);
        if (z10 || zEquals || (zEquals2 && this.f56909i != null)) {
            long j10 = this.f56904d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f56905e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f56913m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f56913m.size(); i10++) {
            this.f56913m.get(i10).i(treeSet, z10 || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map<String, a.c> map) {
        if (!map.containsKey(str)) {
            a.c cVar = new a.c();
            cVar.B(new SpannableStringBuilder());
            map.put(str, cVar);
        }
        CharSequence charSequenceK = map.get(str).k();
        charSequenceK.getClass();
        return (SpannableStringBuilder) charSequenceK;
    }

    private void n(long j10, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f56908h)) {
            str = this.f56908h;
        }
        if (m(j10) && "div".equals(this.f56901a) && this.f56909i != null) {
            list.add(new Pair<>(str, this.f56909i));
            return;
        }
        for (int i10 = 0; i10 < g(); i10++) {
            f(i10).n(j10, str, list);
        }
    }

    private void o(long j10, Map<String, g> map, Map<String, e> map2, String str, Map<String, a.c> map3) {
        if (m(j10)) {
            String str2 = "".equals(this.f56908h) ? str : this.f56908h;
            Iterator<Map.Entry<String, Integer>> it = this.f56912l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f56911k.containsKey(key) ? this.f56911k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    a.c cVar = map3.get(key);
                    cVar.getClass();
                    e eVar = map2.get(str2);
                    eVar.getClass();
                    b(map, cVar, iIntValue, iIntValue2, eVar.f56948j);
                }
            }
            for (int i10 = 0; i10 < g(); i10++) {
                f(i10).o(j10, map, map2, str2, map3);
            }
        }
    }

    private void p(long j10, boolean z10, String str, Map<String, a.c> map) {
        boolean z11;
        Map<String, a.c> map2;
        long j11;
        this.f56911k.clear();
        this.f56912l.clear();
        if ("metadata".equals(this.f56901a)) {
            return;
        }
        if (!"".equals(this.f56908h)) {
            str = this.f56908h;
        }
        String str2 = str;
        if (this.f56903c && z10) {
            SpannableStringBuilder spannableStringBuilderK = k(str2, map);
            String str3 = this.f56902b;
            str3.getClass();
            spannableStringBuilderK.append((CharSequence) str3);
            return;
        }
        if ("br".equals(this.f56901a) && z10) {
            k(str2, map).append('\n');
            return;
        }
        if (m(j10)) {
            for (Map.Entry<String, a.c> entry : map.entrySet()) {
                HashMap<String, Integer> map3 = this.f56911k;
                String key = entry.getKey();
                CharSequence charSequenceK = entry.getValue().k();
                charSequenceK.getClass();
                map3.put(key, Integer.valueOf(charSequenceK.length()));
            }
            boolean zEquals = "p".equals(this.f56901a);
            int i10 = 0;
            while (i10 < g()) {
                c cVarF = f(i10);
                if (z10 || zEquals) {
                    z11 = true;
                    map2 = map;
                    j11 = j10;
                } else {
                    z11 = false;
                    j11 = j10;
                    map2 = map;
                }
                cVarF.p(j11, z11, str2, map2);
                i10++;
                j10 = j11;
                map = map2;
            }
            Map<String, a.c> map4 = map;
            if (zEquals) {
                f.c(k(str2, map4));
            }
            for (Map.Entry<String, a.c> entry2 : map4.entrySet()) {
                HashMap<String, Integer> map5 = this.f56912l;
                String key2 = entry2.getKey();
                CharSequence charSequenceK2 = entry2.getValue().k();
                charSequenceK2.getClass();
                map5.put(key2, Integer.valueOf(charSequenceK2.length()));
            }
        }
    }

    public void a(c cVar) {
        if (this.f56913m == null) {
            this.f56913m = new ArrayList();
        }
        this.f56913m.add(cVar);
    }

    public c f(int i10) {
        List<c> list = this.f56913m;
        if (list != null) {
            return list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<c> list = this.f56913m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<androidx.media3.common.text.a> h(long j10, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        ArrayList arrayList = new ArrayList();
        n(j10, this.f56908h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j10, false, this.f56908h, treeMap);
        o(j10, map, map2, this.f56908h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Pair pair = (Pair) obj;
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = map2.get(pair.first);
                eVar.getClass();
                a.c cVar = new a.c();
                cVar.s(bitmapDecodeByteArray);
                cVar.x(eVar.f56940b);
                cVar.y(0);
                cVar.u(eVar.f56941c, 0);
                cVar.v(eVar.f56943e);
                cVar.A(eVar.f56944f);
                cVar.t(eVar.f56945g);
                cVar.E(eVar.f56948j);
                arrayList2.add(cVar.a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = map2.get(entry.getKey());
            eVar2.getClass();
            a.c cVar2 = (a.c) entry.getValue();
            CharSequence charSequenceK = cVar2.k();
            charSequenceK.getClass();
            e((SpannableStringBuilder) charSequenceK);
            cVar2.u(eVar2.f56941c, eVar2.f56942d);
            cVar2.v(eVar2.f56943e);
            cVar2.x(eVar2.f56940b);
            cVar2.A(eVar2.f56944f);
            cVar2.D(eVar2.f56947i, eVar2.f56946h);
            cVar2.E(eVar2.f56948j);
            arrayList2.add(cVar2.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    @q0
    public String[] l() {
        return this.f56907g;
    }

    public boolean m(long j10) {
        long j11 = this.f56904d;
        if (j11 == -9223372036854775807L && this.f56905e == -9223372036854775807L) {
            return true;
        }
        if (j11 <= j10 && this.f56905e == -9223372036854775807L) {
            return true;
        }
        if (j11 != -9223372036854775807L || j10 >= this.f56905e) {
            return j11 <= j10 && j10 < this.f56905e;
        }
        return true;
    }
}