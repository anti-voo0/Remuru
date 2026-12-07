package androidx.media3.exoplayer;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: DecoderReuseEvaluation.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f51850f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f51851g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f51852h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f51853i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f51854j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f51855k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f51856l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f51857m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f51858n = 16;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f51859o = 32;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f51860p = 64;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f51861q = 128;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f51862r = 256;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f51863s = 512;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f51864t = 1024;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f51865u = 2048;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f51866v = 4096;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f51867w = 8192;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f51868x = 16384;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f51869y = 32768;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f51870z = 65536;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.m0 f51872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.m0 f51873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f51874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f51875e;

    /* JADX INFO: compiled from: DecoderReuseEvaluation.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: DecoderReuseEvaluation.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public f(String str, androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2, int i10, int i11) {
        com.google.common.base.j0.d(i10 == 0 || i11 == 0);
        com.google.common.base.j0.d(true ^ TextUtils.isEmpty(str));
        this.f51871a = str;
        m0Var.getClass();
        this.f51872b = m0Var;
        m0Var2.getClass();
        this.f51873c = m0Var2;
        this.f51874d = i10;
        this.f51875e = i11;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (this.f51874d == fVar.f51874d && this.f51875e == fVar.f51875e && this.f51871a.equals(fVar.f51871a) && this.f51872b.equals(fVar.f51872b) && this.f51873c.equals(fVar.f51873c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f51873c.hashCode() + ((this.f51872b.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f51871a, (((527 + this.f51874d) * 31) + this.f51875e) * 31, 31)) * 31);
    }
}