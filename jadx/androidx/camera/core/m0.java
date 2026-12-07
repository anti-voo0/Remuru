package androidx.camera.core;

import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: DynamicRange.java */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5138c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5139d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5140e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5141f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5142g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f5143h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f5144i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f5145j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f5146k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f5147l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5148m = new m0(0, 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5149n = new m0(1, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5150o = new m0(2, 10);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5151p = new m0(3, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5152q = new m0(4, 10);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5153r = new m0(5, 10);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5154s = new m0(6, 10);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.o0
    public static final m0 f5155t = new m0(6, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5157b;

    /* JADX INFO: compiled from: DynamicRange.java */
    @androidx.annotation.c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: DynamicRange.java */
    @androidx.annotation.c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public m0(int i10, int i11) {
        this.f5156a = i10;
        this.f5157b = i11;
    }

    @androidx.annotation.o0
    private static String c(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int a() {
        return this.f5157b;
    }

    public int b() {
        return this.f5156a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean d() {
        return e() && this.f5156a != 1 && this.f5157b == 10;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean e() {
        int i10 = this.f5156a;
        return (i10 == 0 || i10 == 2 || this.f5157b == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (this.f5156a == m0Var.f5156a && this.f5157b == m0Var.f5157b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f5156a ^ 1000003) * 1000003) ^ this.f5157b;
    }

    @androidx.annotation.o0
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DynamicRange@");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("{encoding=");
        sb2.append(c(this.f5156a));
        sb2.append(", bitDepth=");
        return android.support.v4.media.b.a(sb2, this.f5157b, "}");
    }
}