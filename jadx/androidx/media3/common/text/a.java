package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: Cue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 1;
    public static final int E = 2;
    private static final String F;
    private static final String G;
    private static final String H;
    private static final String I;
    private static final String J;
    private static final String K;
    private static final String L;
    private static final String M;
    private static final String N;
    private static final String O;
    private static final String P;
    private static final String Q;
    private static final String R;
    private static final String S;
    private static final String T;
    private static final String U;
    private static final String V;
    private static final String W;
    private static final String X;
    private static final String Y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Deprecated
    public static final a f48689s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float f48690t = -3.4028235E38f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f48691u = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f48692v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f48693w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f48694x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f48695y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f48696z = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public final CharSequence f48697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final Layout.Alignment f48698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final Layout.Alignment f48699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final Bitmap f48700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f48701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f48702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f48703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f48704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f48705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f48706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f48707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f48708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f48709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f48710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f48711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f48712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f48713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @h1
    public final int f48714r;

    /* JADX INFO: compiled from: Cue.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: Cue.java */
    @h1
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private CharSequence f48715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private Bitmap f48716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private Layout.Alignment f48717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private Layout.Alignment f48718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f48719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f48720f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f48721g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f48722h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f48723i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f48724j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f48725k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f48726l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f48727m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f48728n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @androidx.annotation.l
        private int f48729o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f48730p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f48731q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f48732r;

        @y5.a
        public c A(float f10) {
            this.f48726l = f10;
            return this;
        }

        @y5.a
        public c B(CharSequence charSequence) {
            this.f48715a = charSequence;
            this.f48716b = null;
            return this;
        }

        @y5.a
        public c C(@q0 Layout.Alignment alignment) {
            this.f48717c = alignment;
            return this;
        }

        @y5.a
        public c D(float f10, int i10) {
            this.f48725k = f10;
            this.f48724j = i10;
            return this;
        }

        @y5.a
        public c E(int i10) {
            this.f48730p = i10;
            return this;
        }

        @y5.a
        public c F(@androidx.annotation.l int i10) {
            this.f48729o = i10;
            this.f48728n = true;
            return this;
        }

        @y5.a
        public c G(int i10) {
            this.f48732r = i10;
            return this;
        }

        public a a() {
            return new a(this.f48715a, this.f48717c, this.f48718d, this.f48716b, this.f48719e, this.f48720f, this.f48721g, this.f48722h, this.f48723i, this.f48724j, this.f48725k, this.f48726l, this.f48727m, this.f48728n, this.f48729o, this.f48730p, this.f48731q, this.f48732r);
        }

        @y5.a
        public c b() {
            this.f48728n = false;
            return this;
        }

        @q0
        @md.d
        public Bitmap c() {
            return this.f48716b;
        }

        @md.d
        public float d() {
            return this.f48727m;
        }

        @md.d
        public float e() {
            return this.f48719e;
        }

        @md.d
        public int f() {
            return this.f48721g;
        }

        @md.d
        public int g() {
            return this.f48720f;
        }

        @md.d
        public float h() {
            return this.f48722h;
        }

        @md.d
        public int i() {
            return this.f48723i;
        }

        @md.d
        public float j() {
            return this.f48726l;
        }

        @q0
        @md.d
        public CharSequence k() {
            return this.f48715a;
        }

        @q0
        @md.d
        public Layout.Alignment l() {
            return this.f48717c;
        }

        @md.d
        public float m() {
            return this.f48725k;
        }

        @md.d
        public int n() {
            return this.f48724j;
        }

        @md.d
        public int o() {
            return this.f48730p;
        }

        @androidx.annotation.l
        @md.d
        public int p() {
            return this.f48729o;
        }

        @md.d
        public int q() {
            return this.f48732r;
        }

        public boolean r() {
            return this.f48728n;
        }

        @y5.a
        public c s(Bitmap bitmap) {
            this.f48716b = bitmap;
            this.f48715a = null;
            return this;
        }

        @y5.a
        public c t(float f10) {
            this.f48727m = f10;
            return this;
        }

        @y5.a
        public c u(float f10, int i10) {
            this.f48719e = f10;
            this.f48720f = i10;
            return this;
        }

        @y5.a
        public c v(int i10) {
            this.f48721g = i10;
            return this;
        }

        @y5.a
        public c w(@q0 Layout.Alignment alignment) {
            this.f48718d = alignment;
            return this;
        }

        @y5.a
        public c x(float f10) {
            this.f48722h = f10;
            return this;
        }

        @y5.a
        public c y(int i10) {
            this.f48723i = i10;
            return this;
        }

        @y5.a
        public c z(float f10) {
            this.f48731q = f10;
            return this;
        }

        public c() {
            this.f48715a = null;
            this.f48716b = null;
            this.f48717c = null;
            this.f48718d = null;
            this.f48719e = -3.4028235E38f;
            this.f48720f = Integer.MIN_VALUE;
            this.f48721g = Integer.MIN_VALUE;
            this.f48722h = -3.4028235E38f;
            this.f48723i = Integer.MIN_VALUE;
            this.f48724j = Integer.MIN_VALUE;
            this.f48725k = -3.4028235E38f;
            this.f48726l = -3.4028235E38f;
            this.f48727m = -3.4028235E38f;
            this.f48728n = false;
            this.f48729o = -16777216;
            this.f48730p = Integer.MIN_VALUE;
        }

        private c(a aVar) {
            this.f48715a = aVar.f48697a;
            this.f48716b = aVar.f48700d;
            this.f48717c = aVar.f48698b;
            this.f48718d = aVar.f48699c;
            this.f48719e = aVar.f48701e;
            this.f48720f = aVar.f48702f;
            this.f48721g = aVar.f48703g;
            this.f48722h = aVar.f48704h;
            this.f48723i = aVar.f48705i;
            this.f48724j = aVar.f48710n;
            this.f48725k = aVar.f48711o;
            this.f48726l = aVar.f48706j;
            this.f48727m = aVar.f48707k;
            this.f48728n = aVar.f48708l;
            this.f48729o = aVar.f48709m;
            this.f48730p = aVar.f48712p;
            this.f48731q = aVar.f48713q;
            this.f48732r = aVar.f48714r;
        }
    }

    /* JADX INFO: compiled from: Cue.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: Cue.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX INFO: compiled from: Cue.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    static {
        c cVar = new c();
        cVar.B("");
        f48689s = cVar.a();
        F = r1.k1(0);
        G = Integer.toString(17, 36);
        H = Integer.toString(1, 36);
        I = Integer.toString(2, 36);
        J = Integer.toString(3, 36);
        K = Integer.toString(18, 36);
        L = Integer.toString(4, 36);
        M = Integer.toString(5, 36);
        N = Integer.toString(6, 36);
        O = Integer.toString(7, 36);
        P = Integer.toString(8, 36);
        Q = Integer.toString(9, 36);
        R = Integer.toString(10, 36);
        S = Integer.toString(11, 36);
        T = Integer.toString(12, 36);
        U = Integer.toString(13, 36);
        V = Integer.toString(14, 36);
        W = Integer.toString(15, 36);
        X = Integer.toString(16, 36);
        Y = Integer.toString(19, 36);
    }

    @h1
    public static a b(Bundle bundle) {
        c cVar = new c();
        CharSequence charSequence = bundle.getCharSequence(F);
        if (charSequence != null) {
            cVar.B(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(G);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                int size = parcelableArrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = parcelableArrayList.get(i10);
                    i10++;
                    androidx.media3.common.text.f.c((Bundle) obj, spannableStringValueOf);
                }
                cVar.B(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(H);
        if (alignment != null) {
            cVar.C(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(I);
        if (alignment2 != null) {
            cVar.w(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(J);
        if (bitmap != null) {
            cVar.s(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(K);
            if (byteArray != null) {
                cVar.s(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = L;
        if (bundle.containsKey(str)) {
            String str2 = M;
            if (bundle.containsKey(str2)) {
                cVar.u(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = N;
        if (bundle.containsKey(str3)) {
            cVar.v(bundle.getInt(str3));
        }
        String str4 = O;
        if (bundle.containsKey(str4)) {
            cVar.x(bundle.getFloat(str4));
        }
        String str5 = P;
        if (bundle.containsKey(str5)) {
            cVar.y(bundle.getInt(str5));
        }
        String str6 = R;
        if (bundle.containsKey(str6)) {
            String str7 = Q;
            if (bundle.containsKey(str7)) {
                cVar.D(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = S;
        if (bundle.containsKey(str8)) {
            cVar.A(bundle.getFloat(str8));
        }
        String str9 = T;
        if (bundle.containsKey(str9)) {
            cVar.t(bundle.getFloat(str9));
        }
        String str10 = U;
        if (bundle.containsKey(str10)) {
            cVar.F(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(V, false)) {
            cVar.b();
        }
        String str11 = W;
        if (bundle.containsKey(str11)) {
            cVar.E(bundle.getInt(str11));
        }
        String str12 = X;
        if (bundle.containsKey(str12)) {
            cVar.z(bundle.getFloat(str12));
        }
        String str13 = Y;
        if (bundle.containsKey(str13)) {
            cVar.G(bundle.getInt(str13));
        }
        return cVar.a();
    }

    private Bundle e() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f48697a;
        if (charSequence != null) {
            bundle.putCharSequence(F, charSequence);
            CharSequence charSequence2 = this.f48697a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListA = androidx.media3.common.text.f.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(G, arrayListA);
                }
            }
        }
        bundle.putSerializable(H, this.f48698b);
        bundle.putSerializable(I, this.f48699c);
        bundle.putFloat(L, this.f48701e);
        bundle.putInt(M, this.f48702f);
        bundle.putInt(N, this.f48703g);
        bundle.putFloat(O, this.f48704h);
        bundle.putInt(P, this.f48705i);
        bundle.putInt(Q, this.f48710n);
        bundle.putFloat(R, this.f48711o);
        bundle.putFloat(S, this.f48706j);
        bundle.putFloat(T, this.f48707k);
        bundle.putBoolean(V, this.f48708l);
        bundle.putInt(U, this.f48709m);
        bundle.putInt(W, this.f48712p);
        bundle.putFloat(X, this.f48713q);
        bundle.putInt(Y, this.f48714r);
        return bundle;
    }

    @h1
    public c a() {
        return new c();
    }

    @h1
    public Bundle c() {
        Bundle bundleE = e();
        Bitmap bitmap = this.f48700d;
        if (bitmap != null) {
            bundleE.putParcelable(J, bitmap);
        }
        return bundleE;
    }

    @h1
    @Deprecated
    public Bundle d() {
        return c();
    }

    public boolean equals(@q0 Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (TextUtils.equals(this.f48697a, aVar.f48697a) && this.f48698b == aVar.f48698b && this.f48699c == aVar.f48699c && ((bitmap = this.f48700d) != null ? !((bitmap2 = aVar.f48700d) == null || !bitmap.sameAs(bitmap2)) : aVar.f48700d == null) && this.f48701e == aVar.f48701e && this.f48702f == aVar.f48702f && this.f48703g == aVar.f48703g && this.f48704h == aVar.f48704h && this.f48705i == aVar.f48705i && this.f48706j == aVar.f48706j && this.f48707k == aVar.f48707k && this.f48708l == aVar.f48708l && this.f48709m == aVar.f48709m && this.f48710n == aVar.f48710n && this.f48711o == aVar.f48711o && this.f48712p == aVar.f48712p && this.f48713q == aVar.f48713q && this.f48714r == aVar.f48714r) {
                return true;
            }
        }
        return false;
    }

    @h1
    public Bundle f() {
        Bundle bundleE = e();
        if (this.f48700d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            j0.g0(this.f48700d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleE.putByteArray(K, byteArrayOutputStream.toByteArray());
        }
        return bundleE;
    }

    public int hashCode() {
        return Objects.hash(this.f48697a, this.f48698b, this.f48699c, this.f48700d, Float.valueOf(this.f48701e), Integer.valueOf(this.f48702f), Integer.valueOf(this.f48703g), Float.valueOf(this.f48704h), Integer.valueOf(this.f48705i), Float.valueOf(this.f48706j), Float.valueOf(this.f48707k), Boolean.valueOf(this.f48708l), Integer.valueOf(this.f48709m), Integer.valueOf(this.f48710n), Float.valueOf(this.f48711o), Integer.valueOf(this.f48712p), Float.valueOf(this.f48713q), Integer.valueOf(this.f48714r));
    }

    private a(@q0 CharSequence charSequence, @q0 Layout.Alignment alignment, @q0 Layout.Alignment alignment2, @q0 Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15, int i16) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            j0.d(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f48697a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f48697a = charSequence.toString();
        } else {
            this.f48697a = null;
        }
        this.f48698b = alignment;
        this.f48699c = alignment2;
        this.f48700d = bitmap;
        this.f48701e = f10;
        this.f48702f = i10;
        this.f48703g = i11;
        this.f48704h = f11;
        this.f48705i = i12;
        this.f48706j = f13;
        this.f48707k = f14;
        this.f48708l = z10;
        this.f48709m = i14;
        this.f48710n = i13;
        this.f48711o = f12;
        this.f48712p = i15;
        this.f48713q = f15;
        this.f48714r = i16;
    }
}