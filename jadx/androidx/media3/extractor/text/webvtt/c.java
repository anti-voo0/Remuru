package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.annotation.l;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: WebvttCssStyle.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {
    private static final int A = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f57073r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f57074s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f57075t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f57076u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f57077v = 3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f57078w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f57079x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f57080y = 3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f57081z = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private int f57087f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57089h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f57096o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57082a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57083b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f57084c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57085d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private String f57086e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f57088g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f57090i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f57091j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57092k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f57093l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57094m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f57095n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57097p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f57098q = false;

    /* JADX INFO: compiled from: WebvttCssStyle.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: WebvttCssStyle.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private static int C(int i10, String str, @q0 String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public void A(String str) {
        this.f57085d = str;
    }

    @y5.a
    public c B(boolean z10) {
        this.f57092k = z10 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f57090i) {
            return this.f57089h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f57098q;
    }

    public int c() {
        if (this.f57088g) {
            return this.f57087f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @q0
    public String d() {
        return this.f57086e;
    }

    public float e() {
        return this.f57096o;
    }

    public int f() {
        return this.f57095n;
    }

    public int g() {
        return this.f57097p;
    }

    public int h(@q0 String str, @q0 String str2, Set<String> set, @q0 String str3) {
        if (this.f57082a.isEmpty() && this.f57083b.isEmpty() && this.f57084c.isEmpty() && this.f57085d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iC = C(C(C(0, this.f57082a, str, 1073741824), this.f57083b, str2, 2), this.f57085d, str3, 4);
        if (iC == -1 || !set.containsAll(this.f57084c)) {
            return 0;
        }
        return (this.f57084c.size() * 4) + iC;
    }

    public int i() {
        int i10 = this.f57093l;
        if (i10 == -1 && this.f57094m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f57094m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f57090i;
    }

    public boolean k() {
        return this.f57088g;
    }

    public boolean l() {
        return this.f57091j == 1;
    }

    public boolean m() {
        return this.f57092k == 1;
    }

    @y5.a
    public c n(int i10) {
        this.f57089h = i10;
        this.f57090i = true;
        return this;
    }

    @y5.a
    public c o(boolean z10) {
        this.f57093l = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public c p(boolean z10) {
        this.f57098q = z10;
        return this;
    }

    @y5.a
    public c q(int i10) {
        this.f57087f = i10;
        this.f57088g = true;
        return this;
    }

    @y5.a
    public c r(@q0 String str) {
        this.f57086e = str == null ? null : com.google.common.base.c.g(str);
        return this;
    }

    @y5.a
    public c s(float f10) {
        this.f57096o = f10;
        return this;
    }

    @y5.a
    public c t(int i10) {
        this.f57095n = i10;
        return this;
    }

    @y5.a
    public c u(boolean z10) {
        this.f57094m = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public c v(boolean z10) {
        this.f57091j = z10 ? 1 : 0;
        return this;
    }

    @y5.a
    public c w(int i10) {
        this.f57097p = i10;
        return this;
    }

    public void x(String[] strArr) {
        this.f57084c = new HashSet(Arrays.asList(strArr));
    }

    public void y(String str) {
        this.f57082a = str;
    }

    public void z(String str) {
        this.f57083b = str;
    }
}