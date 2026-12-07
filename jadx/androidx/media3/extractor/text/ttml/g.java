package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import androidx.annotation.q0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: TtmlStyle.java */
/* JADX INFO: loaded from: classes3.dex */
final class g {
    public static final int A = 3;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 3;
    private static final int E = 0;
    private static final int F = 1;
    public static final int G = 1;
    public static final int H = 2;
    public static final int I = 3;
    public static final int J = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f56950v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final float f56951w = Float.MAX_VALUE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f56952x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f56953y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f56954z = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private String f56955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f56957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f56959e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f56965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private String f56966l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private Layout.Alignment f56969o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private Layout.Alignment f56970p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private androidx.media3.extractor.text.ttml.b f56972r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private String f56974t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private String f56975u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56960f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56961g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56962h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56963i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f56964j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f56967m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f56968n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f56971q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f56973s = Float.MAX_VALUE;

    /* JADX INFO: compiled from: TtmlStyle.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: TtmlStyle.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: TtmlStyle.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @y5.a
    private g u(@q0 g gVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f56957c && gVar.f56957c) {
                A(gVar.f56956b);
            }
            if (this.f56962h == -1) {
                this.f56962h = gVar.f56962h;
            }
            if (this.f56963i == -1) {
                this.f56963i = gVar.f56963i;
            }
            if (this.f56955a == null && (str = gVar.f56955a) != null) {
                this.f56955a = str;
            }
            if (this.f56960f == -1) {
                this.f56960f = gVar.f56960f;
            }
            if (this.f56961g == -1) {
                this.f56961g = gVar.f56961g;
            }
            if (this.f56968n == -1) {
                this.f56968n = gVar.f56968n;
            }
            if (this.f56969o == null && (alignment2 = gVar.f56969o) != null) {
                this.f56969o = alignment2;
            }
            if (this.f56970p == null && (alignment = gVar.f56970p) != null) {
                this.f56970p = alignment;
            }
            if (this.f56971q == -1) {
                this.f56971q = gVar.f56971q;
            }
            if (this.f56964j == -1) {
                this.f56964j = gVar.f56964j;
                this.f56965k = gVar.f56965k;
            }
            if (this.f56972r == null) {
                this.f56972r = gVar.f56972r;
            }
            if (this.f56973s == Float.MAX_VALUE) {
                this.f56973s = gVar.f56973s;
            }
            if (this.f56974t == null) {
                this.f56974t = gVar.f56974t;
            }
            if (this.f56975u == null) {
                this.f56975u = gVar.f56975u;
            }
            if (z10 && !this.f56959e && gVar.f56959e) {
                x(gVar.f56958d);
            }
            if (z10 && this.f56967m == -1 && (i10 = gVar.f56967m) != -1) {
                this.f56967m = i10;
            }
        }
        return this;
    }

    @y5.a
    public g A(int i10) {
        this.f56956b = i10;
        this.f56957c = true;
        return this;
    }

    @y5.a
    public g B(@q0 String str) {
        this.f56955a = str;
        return this;
    }

    @y5.a
    public g C(float f10) {
        this.f56965k = f10;
        return this;
    }

    @y5.a
    public g D(int i10) {
        this.f56964j = i10;
        return this;
    }

    @y5.a
    public g E(@q0 String str) {
        this.f56966l = str;
        return this;
    }

    @y5.a
    public g F(boolean z10) {
        this.f56963i = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public g G(boolean z10) {
        this.f56960f = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public g H(@q0 Layout.Alignment alignment) {
        this.f56970p = alignment;
        return this;
    }

    @y5.a
    public g I(@q0 String str) {
        this.f56974t = str;
        return this;
    }

    @y5.a
    public g J(int i10) {
        this.f56968n = i10;
        return this;
    }

    @y5.a
    public g K(int i10) {
        this.f56967m = i10;
        return this;
    }

    @y5.a
    public g L(float f10) {
        this.f56973s = f10;
        return this;
    }

    @y5.a
    public g M(@q0 Layout.Alignment alignment) {
        this.f56969o = alignment;
        return this;
    }

    @y5.a
    public g N(boolean z10) {
        this.f56971q = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public g O(@q0 androidx.media3.extractor.text.ttml.b bVar) {
        this.f56972r = bVar;
        return this;
    }

    @y5.a
    public g P(boolean z10) {
        this.f56961g = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public g a(@q0 g gVar) {
        u(gVar, true);
        return this;
    }

    public int b() {
        if (this.f56959e) {
            return this.f56958d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    @q0
    public String c() {
        return this.f56975u;
    }

    public int d() {
        if (this.f56957c) {
            return this.f56956b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @q0
    public String e() {
        return this.f56955a;
    }

    public float f() {
        return this.f56965k;
    }

    public int g() {
        return this.f56964j;
    }

    @q0
    public String h() {
        return this.f56966l;
    }

    @q0
    public Layout.Alignment i() {
        return this.f56970p;
    }

    @q0
    public String j() {
        return this.f56974t;
    }

    public int k() {
        return this.f56968n;
    }

    public int l() {
        return this.f56967m;
    }

    public float m() {
        return this.f56973s;
    }

    public int n() {
        int i10 = this.f56962h;
        if (i10 == -1 && this.f56963i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f56963i == 1 ? 2 : 0);
    }

    @q0
    public Layout.Alignment o() {
        return this.f56969o;
    }

    public boolean p() {
        return this.f56971q == 1;
    }

    @q0
    public androidx.media3.extractor.text.ttml.b q() {
        return this.f56972r;
    }

    public boolean r() {
        return this.f56959e;
    }

    public boolean s() {
        return this.f56957c;
    }

    @y5.a
    public g t(@q0 g gVar) {
        u(gVar, false);
        return this;
    }

    public boolean v() {
        return this.f56960f == 1;
    }

    public boolean w() {
        return this.f56961g == 1;
    }

    @y5.a
    public g x(int i10) {
        this.f56958d = i10;
        this.f56959e = true;
        return this;
    }

    @y5.a
    public g y(boolean z10) {
        this.f56962h = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public g z(@q0 String str) {
        this.f56975u = str;
        return this;
    }
}