package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Trace;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.l1;
import androidx.annotation.x0;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: PrecomputedTextCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements Spannable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f43515e = '\n';

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f43516f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("sLock")
    private static Executor f43517g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f43518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f43519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f43520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PrecomputedText f43521d;

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    @x0(28)
    static class a {
        private a() {
        }

        static Spannable a(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    private static class c extends FutureTask<p> {

        /* JADX INFO: compiled from: PrecomputedTextCompat.java */
        private static class a implements Callable<p> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private b f43531a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f43532b;

            a(b bVar, CharSequence charSequence) {
                this.f43531a = bVar;
                this.f43532b = charSequence;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public p call() throws Exception {
                return p.a(this.f43532b, this.f43531a);
            }
        }

        c(b bVar, CharSequence charSequence) {
            super(new a(bVar, charSequence));
        }
    }

    private p(CharSequence charSequence, b bVar, int[] iArr) {
        this.f43518a = new SpannableString(charSequence);
        this.f43519b = bVar;
        this.f43520c = iArr;
        this.f43521d = null;
    }

    @SuppressLint({"WrongConstant"})
    public static p a(CharSequence charSequence, b bVar) {
        PrecomputedText.Params params;
        charSequence.getClass();
        bVar.getClass();
        try {
            Trace.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params = bVar.f43526e) != null) {
                return new p(PrecomputedText.create(charSequence, params), bVar);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i10 = 0;
            while (i10 < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i10, length);
                i10 = iIndexOf < 0 ? length : iIndexOf + 1;
                arrayList.add(Integer.valueOf(i10));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
            }
            StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), bVar.e(), Integer.MAX_VALUE).setBreakStrategy(bVar.b()).setHyphenationFrequency(bVar.c()).setTextDirection(bVar.d()).build();
            return new p(charSequence, bVar, iArr);
        } finally {
            Trace.endSection();
        }
    }

    @l1
    public static Future<p> g(CharSequence charSequence, b bVar, Executor executor) {
        c cVar = new c(bVar, charSequence);
        if (executor == null) {
            synchronized (f43516f) {
                try {
                    if (f43517g == null) {
                        f43517g = Executors.newFixedThreadPool(1);
                    }
                    executor = f43517g;
                } finally {
                }
            }
        }
        executor.execute(cVar);
        return cVar;
    }

    @g0(from = 0)
    public int b() {
        return Build.VERSION.SDK_INT >= 29 ? this.f43521d.getParagraphCount() : this.f43520c.length;
    }

    @g0(from = 0)
    public int c(@g0(from = 0) int i10) {
        androidx.core.util.t.g(i10, 0, b(), "paraIndex");
        return Build.VERSION.SDK_INT >= 29 ? this.f43521d.getParagraphEnd(i10) : this.f43520c[i10];
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f43518a.charAt(i10);
    }

    @g0(from = 0)
    public int d(@g0(from = 0) int i10) {
        androidx.core.util.t.g(i10, 0, b(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f43521d.getParagraphStart(i10);
        }
        if (i10 == 0) {
            return 0;
        }
        return this.f43520c[i10 - 1];
    }

    public b e() {
        return this.f43519b;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(28)
    public PrecomputedText f() {
        if (h.a(this.f43518a)) {
            return i.a(this.f43518a);
        }
        return null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f43518a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f43518a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f43518a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f43521d.getSpans(i10, i11, cls) : (T[]) this.f43518a.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f43518a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f43518a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f43521d.removeSpan(obj);
        } else {
            this.f43518a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f43521d.setSpan(obj, i10, i11, i12);
        } else {
            this.f43518a.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f43518a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f43518a.toString();
    }

    @x0(28)
    private p(PrecomputedText precomputedText, b bVar) {
        this.f43518a = precomputedText;
        this.f43519b = bVar;
        this.f43520c = null;
        this.f43521d = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f43522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f43523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f43524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f43525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f43526e;

        /* JADX INFO: compiled from: PrecomputedTextCompat.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f43527a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f43529c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f43530d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f43528b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public a(TextPaint textPaint) {
                this.f43527a = textPaint;
            }

            public b a() {
                return new b(this.f43527a, this.f43528b, this.f43529c, this.f43530d);
            }

            @x0(23)
            public a b(int i10) {
                this.f43529c = i10;
                return this;
            }

            @x0(23)
            public a c(int i10) {
                this.f43530d = i10;
                return this;
            }

            public a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f43528b = textDirectionHeuristic;
                return this;
            }
        }

        b(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f43526e = y.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f43526e = null;
            }
            this.f43522a = textPaint;
            this.f43523b = textDirectionHeuristic;
            this.f43524c = i10;
            this.f43525d = i11;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public boolean a(b bVar) {
            if (this.f43524c == bVar.f43524c && this.f43525d == bVar.f43525d && this.f43522a.getTextSize() == bVar.f43522a.getTextSize() && this.f43522a.getTextScaleX() == bVar.f43522a.getTextScaleX() && this.f43522a.getTextSkewX() == bVar.f43522a.getTextSkewX() && this.f43522a.getLetterSpacing() == bVar.f43522a.getLetterSpacing() && TextUtils.equals(this.f43522a.getFontFeatureSettings(), bVar.f43522a.getFontFeatureSettings()) && this.f43522a.getFlags() == bVar.f43522a.getFlags() && this.f43522a.getTextLocales().equals(bVar.f43522a.getTextLocales())) {
                return this.f43522a.getTypeface() == null ? bVar.f43522a.getTypeface() == null : this.f43522a.getTypeface().equals(bVar.f43522a.getTypeface());
            }
            return false;
        }

        @x0(23)
        public int b() {
            return this.f43524c;
        }

        @x0(23)
        public int c() {
            return this.f43525d;
        }

        public TextDirectionHeuristic d() {
            return this.f43523b;
        }

        public TextPaint e() {
            return this.f43522a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return a(bVar) && this.f43523b == bVar.f43523b;
        }

        public int hashCode() {
            return Objects.hash(Float.valueOf(this.f43522a.getTextSize()), Float.valueOf(this.f43522a.getTextScaleX()), Float.valueOf(this.f43522a.getTextSkewX()), Float.valueOf(this.f43522a.getLetterSpacing()), Integer.valueOf(this.f43522a.getFlags()), this.f43522a.getTextLocales(), this.f43522a.getTypeface(), Boolean.valueOf(this.f43522a.isElegantTextHeight()), this.f43523b, Integer.valueOf(this.f43524c), Integer.valueOf(this.f43525d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f43522a.getTextSize());
            sb2.append(", textScaleX=" + this.f43522a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f43522a.getTextSkewX());
            sb2.append(", letterSpacing=" + this.f43522a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f43522a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f43522a.getTextLocales());
            sb2.append(", typeface=" + this.f43522a.getTypeface());
            sb2.append(", variationSettings=" + this.f43522a.getFontVariationSettings());
            sb2.append(", textDir=" + this.f43523b);
            sb2.append(", breakStrategy=" + this.f43524c);
            sb2.append(", hyphenationFrequency=" + this.f43525d);
            sb2.append("}");
            return sb2.toString();
        }

        @x0(28)
        public b(PrecomputedText.Params params) {
            this.f43522a = params.getTextPaint();
            this.f43523b = params.getTextDirection();
            this.f43524c = params.getBreakStrategy();
            this.f43525d = params.getHyphenationFrequency();
            this.f43526e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}