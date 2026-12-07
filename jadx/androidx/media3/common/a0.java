package androidx.media3.common;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: ColorInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class a0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0 f47578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a0 f47579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f47580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f47582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f47583m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f47584n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f47585o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    public final byte[] f47589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f47592g;

    /* JADX INFO: compiled from: ColorInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f47593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f47594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f47595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private byte[] f47596d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f47597e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f47598f;

        public a0 a() {
            return new a0(this.f47593a, this.f47594b, this.f47595c, this.f47596d, this.f47597e, this.f47598f);
        }

        @y5.a
        public b b(int i10) {
            this.f47598f = i10;
            return this;
        }

        @y5.a
        public b c(int i10) {
            this.f47594b = i10;
            return this;
        }

        @y5.a
        public b d(int i10) {
            this.f47593a = i10;
            return this;
        }

        @y5.a
        public b e(int i10) {
            this.f47595c = i10;
            return this;
        }

        @y5.a
        public b f(@androidx.annotation.q0 byte[] bArr) {
            this.f47596d = bArr;
            return this;
        }

        @y5.a
        public b g(int i10) {
            this.f47597e = i10;
            return this;
        }

        public b() {
            this.f47593a = -1;
            this.f47594b = -1;
            this.f47595c = -1;
            this.f47597e = -1;
            this.f47598f = -1;
        }

        private b(a0 a0Var) {
            this.f47593a = a0Var.f47586a;
            this.f47594b = a0Var.f47587b;
            this.f47595c = a0Var.f47588c;
            this.f47596d = a0Var.f47589d;
            this.f47597e = a0Var.f47590e;
            this.f47598f = a0Var.f47591f;
        }
    }

    static {
        b bVar = new b();
        bVar.d(1);
        bVar.c(2);
        bVar.e(3);
        f47578h = bVar.a();
        b bVar2 = new b();
        bVar2.d(1);
        bVar2.c(1);
        bVar2.e(2);
        f47579i = bVar2.a();
        f47580j = androidx.media3.common.util.r1.k1(0);
        f47581k = Integer.toString(1, 36);
        f47582l = Integer.toString(2, 36);
        f47583m = Integer.toString(3, 36);
        f47584n = Integer.toString(4, 36);
        f47585o = Integer.toString(5, 36);
    }

    private static String b(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Chroma";
    }

    private static String c(int i10) {
        return i10 != -1 ? i10 != 1 ? i10 != 2 ? android.support.v4.media.a.a("Undefined color range ", i10) : "Limited range" : "Full range" : "Unset color range";
    }

    public static int d(int i10) {
        if (i10 != 2) {
            return i10 != 6 ? 1 : 9;
        }
        return 5;
    }

    public static int e(int i10) {
        if (i10 != 2) {
            return i10 != 6 ? 1 : 9;
        }
        return 6;
    }

    private static String f(int i10) {
        return i10 != -1 ? i10 != 6 ? i10 != 1 ? i10 != 2 ? android.support.v4.media.a.a("Undefined color space ", i10) : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    public static int g(int i10) {
        if (i10 == 1) {
            return 8;
        }
        if (i10 == 2) {
            return 13;
        }
        if (i10 == 6) {
            return 16;
        }
        if (i10 != 7) {
            return i10 != 10 ? 1 : 4;
        }
        return 18;
    }

    private static String h(int i10) {
        return i10 != -1 ? i10 != 10 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 6 ? i10 != 7 ? android.support.v4.media.a.a("Undefined color transfer ", i10) : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public static a0 i(Bundle bundle) {
        return new a0(bundle.getInt(f47580j, -1), bundle.getInt(f47581k, -1), bundle.getInt(f47582l, -1), bundle.getByteArray(f47583m), bundle.getInt(f47584n, -1), bundle.getInt(f47585o, -1));
    }

    @xc.e(expression = {"#1"}, result = false)
    public static boolean l(@androidx.annotation.q0 a0 a0Var) {
        if (a0Var == null) {
            return true;
        }
        int i10 = a0Var.f47586a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = a0Var.f47587b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = a0Var.f47588c;
        if ((i12 != -1 && i12 != 3) || a0Var.f47589d != null) {
            return false;
        }
        int i13 = a0Var.f47591f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = a0Var.f47590e;
        return i14 == -1 || i14 == 8;
    }

    public static boolean m(@androidx.annotation.q0 a0 a0Var) {
        if (a0Var == null) {
            return false;
        }
        int i10 = a0Var.f47588c;
        return i10 == 7 || i10 == 6;
    }

    @md.d
    public static int o(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    @md.d
    public static int p(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String q(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a0.class == obj.getClass()) {
            a0 a0Var = (a0) obj;
            if (this.f47586a == a0Var.f47586a && this.f47587b == a0Var.f47587b && this.f47588c == a0Var.f47588c && Arrays.equals(this.f47589d, a0Var.f47589d) && this.f47590e == a0Var.f47590e && this.f47591f == a0Var.f47591f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f47592g == 0) {
            this.f47592g = ((((Arrays.hashCode(this.f47589d) + ((((((527 + this.f47586a) * 31) + this.f47587b) * 31) + this.f47588c) * 31)) * 31) + this.f47590e) * 31) + this.f47591f;
        }
        return this.f47592g;
    }

    public boolean j() {
        return (this.f47590e == -1 || this.f47591f == -1) ? false : true;
    }

    public boolean k() {
        return (this.f47586a == -1 || this.f47587b == -1 || this.f47588c == -1) ? false : true;
    }

    public boolean n() {
        return j() || k();
    }

    public Bundle r() {
        Bundle bundle = new Bundle();
        bundle.putInt(f47580j, this.f47586a);
        bundle.putInt(f47581k, this.f47587b);
        bundle.putInt(f47582l, this.f47588c);
        bundle.putByteArray(f47583m, this.f47589d);
        bundle.putInt(f47584n, this.f47590e);
        bundle.putInt(f47585o, this.f47591f);
        return bundle;
    }

    public String s() {
        String str;
        String str2;
        if (k()) {
            str = String.format(Locale.US, "%s/%s/%s", f(this.f47586a), c(this.f47587b), h(this.f47588c));
        } else {
            str = "NA/NA/NA";
        }
        if (j()) {
            str2 = this.f47590e + "/" + this.f47591f;
        } else {
            str2 = "NA/NA";
        }
        return androidx.camera.core.impl.utils.i.a(str, "/", str2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(f(this.f47586a));
        sb2.append(", ");
        sb2.append(c(this.f47587b));
        sb2.append(", ");
        sb2.append(h(this.f47588c));
        sb2.append(", ");
        sb2.append(this.f47589d != null);
        sb2.append(", ");
        sb2.append(q(this.f47590e));
        sb2.append(", ");
        return android.support.v4.media.c.a(sb2, b(this.f47591f), ")");
    }

    private a0(int i10, int i11, int i12, @androidx.annotation.q0 byte[] bArr, int i13, int i14) {
        this.f47586a = i10;
        this.f47587b = i11;
        this.f47588c = i12;
        this.f47589d = bArr;
        this.f47590e = i13;
        this.f47591f = i14;
    }
}