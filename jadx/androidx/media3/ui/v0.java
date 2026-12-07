package androidx.media3.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import androidx.media3.common.util.r1;
import com.google.common.collect.m6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SpannedToHtmlConverter.java */
/* JADX INFO: loaded from: classes3.dex */
final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f58552a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f58553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f58554b;

        private b(String str, Map<String, String> map) {
            this.f58553a = str;
            this.f58554b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Comparator<c> f58555e = new w0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Comparator<c> f58556f = new x0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f58559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f58560d;

        public static /* synthetic */ int a(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f58557a, cVar.f58557a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f58559c.compareTo(cVar.f58559c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f58560d.compareTo(cVar.f58560d);
        }

        public static /* synthetic */ int b(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f58558b, cVar.f58558b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f58559c.compareTo(cVar2.f58559c);
            return iCompareTo != 0 ? iCompareTo : cVar.f58560d.compareTo(cVar2.f58560d);
        }

        private c(int i10, int i11, String str, String str2) {
            this.f58557a = i10;
            this.f58558b = i11;
            this.f58559c = str;
            this.f58560d = str2;
        }
    }

    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c> f58561a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<c> f58562b = new ArrayList();
    }

    private v0() {
    }

    public static b a(@androidx.annotation.q0 CharSequence charSequence, float f10) {
        if (charSequence == null) {
            return new b("", m6.r());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(b(charSequence), m6.r());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(i.a(android.support.v4.media.a.a("bg_", iIntValue)), String.format(Locale.US, "background-color:%s;", i.b(iIntValue)));
        }
        SparseArray<d> sparseArrayC = c(spanned, f10);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i11 = 0;
        while (i10 < sparseArrayC.size()) {
            int iKeyAt = sparseArrayC.keyAt(i10);
            sb2.append(b(spanned.subSequence(i11, iKeyAt)));
            d dVar = sparseArrayC.get(iKeyAt);
            Collections.sort(dVar.f58562b, c.f58556f);
            Iterator it2 = dVar.f58562b.iterator();
            while (it2.hasNext()) {
                sb2.append(((c) it2.next()).f58560d);
            }
            Collections.sort(dVar.f58561a, c.f58555e);
            Iterator it3 = dVar.f58561a.iterator();
            while (it3.hasNext()) {
                sb2.append(((c) it3.next()).f58559c);
            }
            i10++;
            i11 = iKeyAt;
        }
        sb2.append(b(spanned.subSequence(i11, spanned.length())));
        return new b(sb2.toString(), map);
    }

    private static String b(CharSequence charSequence) {
        return f58552a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    private static SparseArray<d> c(Spanned spanned, float f10) {
        SparseArray<d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strE = e(obj, f10);
            String strD = d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strE != null) {
                strD.getClass();
                c cVar = new c(spanStart, spanEnd, strE, strD);
                f(sparseArray, spanStart).f58561a.add(cVar);
                f(sparseArray, spanEnd).f58562b.add(cVar);
            }
        }
        return sparseArray;
    }

    @androidx.annotation.q0
    private static String d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof androidx.media3.common.text.g) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof androidx.media3.common.text.l)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof androidx.media3.common.text.i) {
                return android.support.v4.media.c.a(new StringBuilder("<rt>"), b(((androidx.media3.common.text.i) obj).f48751a), "</rt></ruby>");
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    @androidx.annotation.q0
    private static String e(Object obj, float f10) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return String.format(Locale.US, "<span style='color:%s;'>", i.b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return r1.V("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof androidx.media3.common.text.g) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            return r1.V("<span style='font-size:%.2fpx;'>", Float.valueOf(((AbsoluteSizeSpan) obj).getDip() ? r3.getSize() : r3.getSize() / f10));
        }
        if (obj instanceof RelativeSizeSpan) {
            return r1.V("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return r1.V("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof androidx.media3.common.text.i)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof androidx.media3.common.text.l)) {
                return null;
            }
            androidx.media3.common.text.l lVar = (androidx.media3.common.text.l) obj;
            return String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", h(lVar.f48766a, lVar.f48767b), g(lVar.f48768c));
        }
        int i10 = ((androidx.media3.common.text.i) obj).f48752b;
        if (i10 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i10 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i10 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    private static d f(SparseArray<d> sparseArray, int i10) {
        d dVar = sparseArray.get(i10);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i10, dVar2);
        return dVar2;
    }

    private static String g(int i10) {
        return i10 != 2 ? "over right" : "under left";
    }

    private static String h(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 1) {
            sb2.append("filled ");
        } else if (i11 == 2) {
            sb2.append("open ");
        }
        if (i10 == 0) {
            sb2.append("none");
        } else if (i10 == 1) {
            sb2.append("circle");
        } else if (i10 == 2) {
            sb2.append("dot");
        } else if (i10 != 3) {
            sb2.append("unset");
        } else {
            sb2.append("sesame");
        }
        return sb2.toString();
    }
}