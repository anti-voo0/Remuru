package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.common.z0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: AdPlaybackState.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f47780g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f47781h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f47782i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f47783j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f47784k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f47785l = new b(null, new C0428b[0], 0, z.f49203b, 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final C0428b f47786m = new C0428b(0).u(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f47787n = Integer.toString(1, 36);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f47788o = Integer.toString(2, 36);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f47789p = Integer.toString(3, 36);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f47790q = Integer.toString(4, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    public final Object f47791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f47793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f47794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0428b[] f47796f;

    /* JADX INFO: renamed from: androidx.media3.common.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdPlaybackState.java */
    public static final class C0428b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f47797m = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f47798n = Integer.toString(1, 36);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f47799o = Integer.toString(2, 36);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f47800p = Integer.toString(3, 36);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f47801q = Integer.toString(4, 36);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f47802r = Integer.toString(5, 36);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f47803s = Integer.toString(6, 36);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f47804t = Integer.toString(7, 36);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f47805u = Integer.toString(8, 36);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final String f47806v = Integer.toString(9, 36);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final String f47807w = Integer.toString(10, 36);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f47808x = Integer.toString(11, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f47809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f47811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final Uri[] f47812d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final z0[] f47813e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f47814f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f47815g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String[] f47816h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final d[] f47817i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f47818j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f47819k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f47820l;

        /* JADX INFO: Access modifiers changed from: private */
        public C0428b E(boolean z10, boolean z11) {
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, this.f47814f, this.f47813e, this.f47815g, this.f47818j, z11, this.f47816h, this.f47817i, z10);
        }

        @androidx.annotation.j
        private static long[] c(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, z.f49203b);
            return jArrCopyOf;
        }

        @androidx.annotation.j
        private static d[] d(d[] dVarArr, int i10) {
            return (d[]) Arrays.copyOf(dVarArr, Math.max(i10, dVarArr.length));
        }

        @androidx.annotation.j
        private static int[] e(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        @Deprecated
        public static C0428b f(Bundle bundle) {
            return g(bundle, 9);
        }

        public static C0428b g(Bundle bundle, int i10) {
            long j10 = bundle.getLong(f47797m);
            int i11 = bundle.getInt(f47798n);
            int i12 = bundle.getInt(f47804t);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f47799o);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f47805u);
            int[] intArray = bundle.getIntArray(f47800p);
            long[] longArray = bundle.getLongArray(f47801q);
            long j11 = bundle.getLong(f47802r);
            boolean z10 = bundle.getBoolean(f47803s);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(f47806v);
            ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(f47808x);
            boolean z11 = bundle.getBoolean(f47807w);
            if (intArray == null) {
                intArray = new int[0];
            }
            z0[] z0VarArrK = k(parcelableArrayList2, parcelableArrayList, i10);
            if (longArray == null) {
                longArray = new long[0];
            }
            return new C0428b(j10, i11, i12, intArray, z0VarArrK, longArray, j11, z10, stringArrayList == null ? new String[0] : (String[]) stringArrayList.toArray(new String[0]), parcelableArrayList3 == null ? new d[0] : n(parcelableArrayList3), z11);
        }

        private ArrayList<Bundle> j(int i10) {
            ArrayList<Bundle> arrayList = new ArrayList<>();
            z0[] z0VarArr = this.f47813e;
            int length = z0VarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                z0 z0Var = z0VarArr[i11];
                arrayList.add(z0Var == null ? null : z0Var.j(i10));
            }
            return arrayList;
        }

        private static z0[] k(@androidx.annotation.q0 ArrayList<Bundle> arrayList, @androidx.annotation.q0 ArrayList<Uri> arrayList2, int i10) {
            int i11 = 0;
            if (arrayList != null) {
                z0[] z0VarArr = new z0[arrayList.size()];
                while (i11 < arrayList.size()) {
                    Bundle bundle = arrayList.get(i11);
                    z0VarArr[i11] = bundle == null ? null : z0.c(bundle, i10);
                    i11++;
                }
                return z0VarArr;
            }
            if (arrayList2 == null) {
                return new z0[0];
            }
            z0[] z0VarArr2 = new z0[arrayList2.size()];
            while (i11 < arrayList2.size()) {
                Uri uri = arrayList2.get(i11);
                z0VarArr2[i11] = uri == null ? null : z0.d(uri);
                i11++;
            }
            return z0VarArr2;
        }

        private ArrayList<Bundle> m() {
            ArrayList<Bundle> arrayList = new ArrayList<>();
            d[] dVarArr = this.f47817i;
            int length = dVarArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                d dVar = dVarArr[i10];
                arrayList.add(dVar == null ? null : dVar.b());
            }
            return arrayList;
        }

        private static d[] n(List<Bundle> list) {
            d[] dVarArr = new d[list.size()];
            for (int i10 = 0; i10 < list.size(); i10++) {
                Bundle bundle = list.get(i10);
                dVarArr[i10] = bundle == null ? null : d.a(bundle);
            }
            return dVarArr;
        }

        @androidx.annotation.j
        @Deprecated
        public C0428b A(Uri uri, @androidx.annotation.g0(from = 0) int i10) {
            return x(z0.d(uri), i10);
        }

        @androidx.annotation.j
        public C0428b B() {
            if (this.f47810b == -1) {
                return this;
            }
            int[] iArr = this.f47814f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArrCopyOf[i10];
                if (i11 == 3 || i11 == 2 || i11 == 4) {
                    iArrCopyOf[i10] = this.f47813e[i10] == null ? 0 : 1;
                }
            }
            return new C0428b(this.f47809a, length, this.f47811c, iArrCopyOf, this.f47813e, this.f47815g, this.f47818j, this.f47819k, this.f47816h, this.f47817i, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b C() {
            if (this.f47810b == -1) {
                return new C0428b(this.f47809a, 0, this.f47811c, new int[0], new z0[0], new long[0], this.f47818j, this.f47819k, this.f47816h, this.f47817i, this.f47820l);
            }
            int[] iArr = this.f47814f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArrCopyOf[i10];
                if (i11 == 1 || i11 == 0) {
                    iArrCopyOf[i10] = 2;
                }
            }
            return new C0428b(this.f47809a, length, this.f47811c, iArrCopyOf, this.f47813e, this.f47815g, this.f47818j, this.f47819k, this.f47816h, this.f47817i, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b D(long j10) {
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, this.f47814f, this.f47813e, this.f47815g, j10, this.f47819k, this.f47816h, this.f47817i, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b F(boolean z10) {
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, this.f47814f, this.f47813e, this.f47815g, this.f47818j, z10, this.f47816h, this.f47817i, this.f47820l);
        }

        public C0428b G() {
            int[] iArr = this.f47814f;
            int length = iArr.length - 1;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            z0[] z0VarArr = (z0[]) Arrays.copyOf(this.f47813e, length);
            long[] jArrCopyOf = this.f47815g;
            if (jArrCopyOf.length > length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, length);
            }
            long[] jArr = jArrCopyOf;
            return new C0428b(this.f47809a, length, this.f47811c, iArrCopyOf, z0VarArr, jArr, androidx.media3.common.util.r1.F2(jArr), this.f47819k, (String[]) Arrays.copyOf(this.f47816h, length), (d[]) Arrays.copyOf(this.f47817i, length), this.f47820l);
        }

        public C0428b H(int i10) {
            return new C0428b(this.f47809a, this.f47810b, i10, this.f47814f, this.f47813e, this.f47815g, this.f47818j, this.f47819k, this.f47816h, this.f47817i, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b I(long j10) {
            return new C0428b(j10, this.f47810b, this.f47811c, this.f47814f, this.f47813e, this.f47815g, this.f47818j, this.f47819k, this.f47816h, this.f47817i, this.f47820l);
        }

        public C0428b b() {
            long j10 = this.f47809a;
            int i10 = this.f47810b;
            int i11 = this.f47811c;
            int[] iArr = this.f47814f;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            z0[] z0VarArr = this.f47813e;
            z0[] z0VarArr2 = (z0[]) Arrays.copyOf(z0VarArr, z0VarArr.length);
            long[] jArr = this.f47815g;
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            long j11 = this.f47818j;
            boolean z10 = this.f47819k;
            String[] strArr = this.f47816h;
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
            d[] dVarArr = this.f47817i;
            return new C0428b(j10, i10, i11, iArrCopyOf, z0VarArr2, jArrCopyOf, j11, z10, strArr2, (d[]) Arrays.copyOf(dVarArr, dVarArr.length), this.f47820l);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0428b.class == obj.getClass()) {
                C0428b c0428b = (C0428b) obj;
                if (this.f47809a == c0428b.f47809a && this.f47810b == c0428b.f47810b && this.f47811c == c0428b.f47811c && Arrays.equals(this.f47813e, c0428b.f47813e) && Arrays.equals(this.f47814f, c0428b.f47814f) && Arrays.equals(this.f47815g, c0428b.f47815g) && this.f47818j == c0428b.f47818j && this.f47819k == c0428b.f47819k && Arrays.equals(this.f47816h, c0428b.f47816h) && Arrays.equals(this.f47817i, c0428b.f47817i) && this.f47820l == c0428b.f47820l) {
                    return true;
                }
            }
            return false;
        }

        public int h() {
            return l(-1);
        }

        public int hashCode() {
            int i10 = ((this.f47810b * 31) + this.f47811c) * 31;
            long j10 = this.f47809a;
            int iHashCode = (Arrays.hashCode(this.f47815g) + ((Arrays.hashCode(this.f47814f) + ((Arrays.hashCode(this.f47813e) + ((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31)) * 31)) * 31;
            long j11 = this.f47818j;
            return ((Arrays.hashCode(this.f47817i) + ((((((iHashCode + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f47819k ? 1 : 0)) * 31) + Arrays.hashCode(this.f47816h)) * 31)) * 31) + (this.f47820l ? 1 : 0);
        }

        public int i(String str) {
            int i10 = 0;
            while (true) {
                String[] strArr = this.f47816h;
                if (i10 >= strArr.length) {
                    return -1;
                }
                if (Objects.equals(strArr[i10], str)) {
                    return i10;
                }
                i10++;
            }
        }

        public int l(@androidx.annotation.g0(from = -1) int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f47814f;
                if (i12 >= iArr.length || this.f47819k || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean o() {
            if (this.f47810b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f47810b; i10++) {
                int i11 = this.f47814f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean p() {
            return this.f47820l && this.f47809a == Long.MIN_VALUE && this.f47810b == -1;
        }

        public boolean q(boolean z10) {
            return this.f47819k == z10 && p();
        }

        public boolean r() {
            return this.f47810b == -1 || l(-1) < this.f47810b;
        }

        @Deprecated
        public Bundle s() {
            return t(9);
        }

        public Bundle t(int i10) {
            Bundle bundle = new Bundle();
            bundle.putLong(f47797m, this.f47809a);
            bundle.putInt(f47798n, this.f47810b);
            bundle.putInt(f47804t, this.f47811c);
            bundle.putParcelableArrayList(f47799o, new ArrayList<>(Arrays.asList(this.f47812d)));
            bundle.putParcelableArrayList(f47805u, j(i10));
            bundle.putIntArray(f47800p, this.f47814f);
            bundle.putLongArray(f47801q, this.f47815g);
            bundle.putLong(f47802r, this.f47818j);
            bundle.putBoolean(f47803s, this.f47819k);
            bundle.putStringArrayList(f47806v, new ArrayList<>(Arrays.asList(this.f47816h)));
            bundle.putParcelableArrayList(f47808x, m());
            bundle.putBoolean(f47807w, this.f47820l);
            return bundle;
        }

        @androidx.annotation.j
        public C0428b u(int i10) {
            int[] iArrE = e(this.f47814f, i10);
            long[] jArrC = c(this.f47815g, i10);
            return new C0428b(this.f47809a, i10, this.f47811c, iArrE, (z0[]) Arrays.copyOf(this.f47813e, i10), jArrC, this.f47818j, this.f47819k, (String[]) Arrays.copyOf(this.f47816h, i10), d(this.f47817i, i10), this.f47820l);
        }

        @androidx.annotation.j
        public C0428b v(long[] jArr) {
            int length = jArr.length;
            z0[] z0VarArr = this.f47813e;
            if (length < z0VarArr.length) {
                jArr = c(jArr, z0VarArr.length);
            } else if (this.f47810b != -1 && jArr.length > z0VarArr.length) {
                jArr = Arrays.copyOf(jArr, z0VarArr.length);
            }
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, this.f47814f, this.f47813e, jArr, this.f47818j, this.f47819k, this.f47816h, this.f47817i, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b w(String str, @androidx.annotation.g0(from = 0) int i10) {
            int[] iArrE = e(this.f47814f, i10 + 1);
            long[] jArrC = this.f47815g;
            if (jArrC.length != iArrE.length) {
                jArrC = c(jArrC, iArrE.length);
            }
            long[] jArr = jArrC;
            z0[] z0VarArr = this.f47813e;
            if (z0VarArr.length != iArrE.length) {
                z0VarArr = (z0[]) Arrays.copyOf(z0VarArr, iArrE.length);
            }
            z0[] z0VarArr2 = z0VarArr;
            String[] strArr = (String[]) Arrays.copyOf(this.f47816h, iArrE.length);
            strArr[i10] = str;
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, iArrE, z0VarArr2, jArr, this.f47818j, this.f47819k, strArr, this.f47817i, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b x(z0 z0Var, @androidx.annotation.g0(from = 0) int i10) {
            int[] iArrE = e(this.f47814f, i10 + 1);
            long[] jArrC = this.f47815g;
            if (jArrC.length != iArrE.length) {
                jArrC = c(jArrC, iArrE.length);
            }
            long[] jArr = jArrC;
            z0[] z0VarArr = (z0[]) Arrays.copyOf(this.f47813e, iArrE.length);
            z0VarArr[i10] = z0Var;
            iArrE[i10] = 1;
            String[] strArr = this.f47816h;
            if (strArr.length != iArrE.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrE.length);
            }
            String[] strArr2 = strArr;
            d[] dVarArrD = this.f47817i;
            if (dVarArrD.length != iArrE.length) {
                dVarArrD = d(dVarArrD, iArrE.length);
            }
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, iArrE, z0VarArr, jArr, this.f47818j, this.f47819k, strArr2, dVarArrD, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b y(d dVar, @androidx.annotation.g0(from = 0) int i10) {
            int[] iArrE = e(this.f47814f, i10 + 1);
            long[] jArrC = this.f47815g;
            if (jArrC.length != iArrE.length) {
                jArrC = c(jArrC, iArrE.length);
            }
            long[] jArr = jArrC;
            z0[] z0VarArr = this.f47813e;
            if (z0VarArr.length != iArrE.length) {
                z0VarArr = (z0[]) Arrays.copyOf(z0VarArr, iArrE.length);
            }
            z0[] z0VarArr2 = z0VarArr;
            String[] strArr = this.f47816h;
            if (strArr.length != iArrE.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrE.length);
            }
            String[] strArr2 = strArr;
            d[] dVarArrD = d(this.f47817i, iArrE.length);
            dVarArrD[i10] = dVar;
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, iArrE, z0VarArr2, jArr, this.f47818j, this.f47819k, strArr2, dVarArrD, this.f47820l);
        }

        @androidx.annotation.j
        public C0428b z(int i10, @androidx.annotation.g0(from = 0) int i11) {
            int i12 = this.f47810b;
            com.google.common.base.j0.d(i12 == -1 || i11 < i12);
            int[] iArrE = e(this.f47814f, i11 + 1);
            int i13 = iArrE[i11];
            com.google.common.base.j0.d(i13 == 0 || i13 == 1 || i13 == i10);
            long[] jArrC = this.f47815g;
            if (jArrC.length != iArrE.length) {
                jArrC = c(jArrC, iArrE.length);
            }
            long[] jArr = jArrC;
            z0[] z0VarArr = this.f47813e;
            if (z0VarArr.length != iArrE.length) {
                z0VarArr = (z0[]) Arrays.copyOf(z0VarArr, iArrE.length);
            }
            z0[] z0VarArr2 = z0VarArr;
            String[] strArr = this.f47816h;
            if (strArr.length != iArrE.length) {
                strArr = (String[]) Arrays.copyOf(strArr, iArrE.length);
            }
            String[] strArr2 = strArr;
            iArrE[i11] = i10;
            d[] dVarArrD = this.f47817i;
            if (dVarArrD.length != iArrE.length) {
                dVarArrD = d(dVarArrD, iArrE.length);
            }
            return new C0428b(this.f47809a, this.f47810b, this.f47811c, iArrE, z0VarArr2, jArr, this.f47818j, this.f47819k, strArr2, dVarArrD, this.f47820l);
        }

        public C0428b(long j10) {
            this(j10, -1, -1, new int[0], new z0[0], new long[0], 0L, false, new String[0], new d[0], false);
        }

        private C0428b(long j10, int i10, int i11, int[] iArr, z0[] z0VarArr, long[] jArr, long j11, boolean z10, String[] strArr, d[] dVarArr, boolean z11) {
            Uri uri;
            int i12 = 0;
            com.google.common.base.j0.d(iArr.length == z0VarArr.length);
            com.google.common.base.j0.d(iArr.length == dVarArr.length);
            this.f47809a = j10;
            this.f47810b = i10;
            this.f47811c = i11;
            this.f47814f = iArr;
            this.f47813e = z0VarArr;
            this.f47815g = jArr;
            this.f47818j = j11;
            this.f47819k = z10;
            this.f47812d = new Uri[z0VarArr.length];
            while (true) {
                Uri[] uriArr = this.f47812d;
                if (i12 < uriArr.length) {
                    z0 z0Var = z0VarArr[i12];
                    if (z0Var == null) {
                        uri = null;
                    } else {
                        z0.h hVar = z0Var.f49337b;
                        hVar.getClass();
                        uri = hVar.f49438a;
                    }
                    uriArr[i12] = uri;
                    i12++;
                } else {
                    this.f47816h = strArr;
                    this.f47817i = dVarArr;
                    this.f47820l = z11;
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: AdPlaybackState.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: AdPlaybackState.java */
    public static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f47821d = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f47822e = Integer.toString(1, 36);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f47823f = Integer.toString(2, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f47824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f47825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f47826c;

        public d(long j10, long j11, @androidx.annotation.q0 String str) {
            com.google.common.base.j0.d((j10 == z.f49203b && j11 == z.f49203b && str == null) ? false : true);
            this.f47824a = j10 == z.f49203b ? 0L : j10;
            this.f47825b = j11;
            this.f47826c = str;
        }

        public static d a(Bundle bundle) {
            return new d(bundle.getLong(f47821d), bundle.getLong(f47822e), bundle.getString(f47823f));
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putLong(f47821d, this.f47824a);
            bundle.putLong(f47822e, this.f47825b);
            bundle.putString(f47823f, this.f47826c);
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f47824a == dVar.f47824a && this.f47825b == dVar.f47825b && Objects.equals(this.f47826c, dVar.f47826c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f47824a), Long.valueOf(this.f47825b), this.f47826c);
        }
    }

    public b(Object obj, long... jArr) {
        this(obj, b(jArr), 0L, z.f49203b, 0);
    }

    private static C0428b[] b(long[] jArr) {
        int length = jArr.length;
        C0428b[] c0428bArr = new C0428b[length];
        for (int i10 = 0; i10 < length; i10++) {
            c0428bArr[i10] = new C0428b(jArr[i10]);
        }
        return c0428bArr;
    }

    public static b e(Object obj, b bVar) {
        int i10 = bVar.f47792b - bVar.f47795e;
        C0428b[] c0428bArr = new C0428b[i10];
        int i11 = 0;
        while (i11 < i10) {
            C0428b c0428b = bVar.f47796f[i11];
            long j10 = c0428b.f47809a;
            int i12 = c0428b.f47810b;
            int i13 = c0428b.f47811c;
            int[] iArr = c0428b.f47814f;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            z0[] z0VarArr = c0428b.f47813e;
            z0[] z0VarArr2 = (z0[]) Arrays.copyOf(z0VarArr, z0VarArr.length);
            long[] jArr = c0428b.f47815g;
            c0428bArr[i11] = new C0428b(j10, i12, i13, iArrCopyOf, z0VarArr2, Arrays.copyOf(jArr, jArr.length), c0428b.f47818j, c0428b.f47819k, c0428b.f47816h, c0428b.f47817i, c0428b.f47820l);
            i11++;
            i10 = i10;
        }
        return new b(obj, c0428bArr, bVar.f47793c, bVar.f47794d, bVar.f47795e);
    }

    @Deprecated
    public static b f(Bundle bundle) {
        return g(bundle, 9);
    }

    public static b g(Bundle bundle, int i10) {
        C0428b[] c0428bArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f47787n);
        if (parcelableArrayList == null) {
            c0428bArr = new C0428b[0];
        } else {
            C0428b[] c0428bArr2 = new C0428b[parcelableArrayList.size()];
            for (int i11 = 0; i11 < parcelableArrayList.size(); i11++) {
                c0428bArr2[i11] = C0428b.g((Bundle) parcelableArrayList.get(i11), i10);
            }
            c0428bArr = c0428bArr2;
        }
        String str = f47788o;
        b bVar = f47785l;
        return new b(null, c0428bArr, bundle.getLong(str, bVar.f47793c), bundle.getLong(f47789p, bVar.f47794d), bundle.getInt(f47790q, bVar.f47795e));
    }

    private boolean o(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        C0428b c0428bH = h(i10);
        long j12 = c0428bH.f47809a;
        return j12 == Long.MIN_VALUE ? j11 == z.f49203b || c0428bH.p() || j10 < j11 : j10 < j12;
    }

    @androidx.annotation.j
    public b A(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        return B(i10, i11, z0.d(Uri.EMPTY));
    }

    @androidx.annotation.j
    public b B(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, z0 z0Var) {
        z0.h hVar;
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        com.google.common.base.j0.g0(c0428bArr2[i12].f47819k || !((hVar = z0Var.f49337b) == null || hVar.f49438a.equals(Uri.EMPTY)));
        c0428bArr2[i12] = c0428bArr2[i12].x(z0Var, i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    @Deprecated
    public b C(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, Uri uri) {
        return B(i10, i11, z0.d(uri));
    }

    @androidx.annotation.j
    public b D(long j10) {
        return this.f47794d == j10 ? this : new b(this.f47791a, this.f47796f, this.f47793c, j10, this.f47795e);
    }

    @androidx.annotation.j
    public b E(@androidx.annotation.g0(from = 0) int i10, long j10) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        if (c0428bArr[i11].f47818j == j10) {
            return this;
        }
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = c0428bArr2[i11].D(j10);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.m1
    b F(int i10, boolean z10, boolean z11) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b c0428b = c0428bArr[i11];
        if (c0428b.f47820l == z10 && c0428b.f47819k == z11) {
            return this;
        }
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = c0428bArr2[i11].E(z10, z11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b G(@androidx.annotation.g0(from = 0) int i10, boolean z10) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        if (c0428bArr[i11].f47819k == z10) {
            return this;
        }
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = c0428bArr2[i11].F(z10);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b H(@androidx.annotation.g0(from = 0) int i10) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = c0428bArr2[i11].G();
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @y5.l(replacement = "this.withLivePostrollPlaceholderAppended(true)")
    @Deprecated
    public b I() {
        return J(true);
    }

    public b J(boolean z10) {
        return K(this.f47792b, Long.MIN_VALUE).F(this.f47792b, true, z10);
    }

    @androidx.annotation.j
    public b K(@androidx.annotation.g0(from = 0) int i10, long j10) {
        int i11 = i10 - this.f47795e;
        C0428b c0428b = new C0428b(j10);
        C0428b[] c0428bArr = (C0428b[]) androidx.media3.common.util.r1.R1(this.f47796f, c0428b);
        System.arraycopy(c0428bArr, i11, c0428bArr, i11 + 1, this.f47796f.length - i11);
        c0428bArr[i11] = c0428b;
        return new b(this.f47791a, c0428bArr, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b L(@androidx.annotation.g0(from = 0) int i10, int i11) {
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        if (c0428bArr[i12].f47811c == i11) {
            return this;
        }
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i12] = c0428bArr2[i12].H(i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b M(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i12] = c0428bArr2[i12].z(3, i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b N(@androidx.annotation.g0(from = 0) int i10) {
        int i11 = this.f47795e;
        if (i11 == i10) {
            return this;
        }
        com.google.common.base.j0.d(i10 > i11);
        int i12 = this.f47792b - i10;
        C0428b[] c0428bArr = new C0428b[i12];
        System.arraycopy(this.f47796f, i10 - this.f47795e, c0428bArr, 0, i12);
        return new b(this.f47791a, c0428bArr, this.f47793c, this.f47794d, i10);
    }

    @androidx.annotation.j
    public b O(long j10) {
        int i10 = this.f47795e;
        while (i10 < this.f47792b) {
            long j11 = h(i10).f47809a;
            if (j10 <= j11 || j11 == Long.MIN_VALUE) {
                break;
            }
            i10++;
        }
        return N(i10);
    }

    @androidx.annotation.j
    public b P(@androidx.annotation.g0(from = 0) int i10) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = c0428bArr2[i11].B();
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b Q(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i12] = c0428bArr2[i12].z(2, i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b R(@androidx.annotation.g0(from = 0) int i10) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = c0428bArr2[i11].C();
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b a() {
        int length = this.f47796f.length;
        C0428b[] c0428bArr = new C0428b[length];
        for (int i10 = 0; i10 < length; i10++) {
            c0428bArr[i10] = this.f47796f[i10].b();
        }
        return new b(this.f47791a, c0428bArr, this.f47793c, this.f47794d, this.f47795e);
    }

    public boolean c() {
        int i10 = this.f47792b - 1;
        return i10 >= 0 && m(i10);
    }

    public boolean d(boolean z10) {
        int i10 = this.f47792b - 1;
        return i10 >= 0 && n(i10, z10);
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (Objects.equals(this.f47791a, bVar.f47791a) && this.f47792b == bVar.f47792b && this.f47793c == bVar.f47793c && this.f47794d == bVar.f47794d && this.f47795e == bVar.f47795e && Arrays.equals(this.f47796f, bVar.f47796f)) {
                return true;
            }
        }
        return false;
    }

    public C0428b h(@androidx.annotation.g0(from = 0) int i10) {
        int i11 = this.f47795e;
        return i10 < i11 ? f47786m : this.f47796f[i10 - i11];
    }

    public int hashCode() {
        int i10 = this.f47792b * 31;
        Object obj = this.f47791a;
        return Arrays.hashCode(this.f47796f) + ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f47793c)) * 31) + ((int) this.f47794d)) * 31) + this.f47795e) * 31);
    }

    public int i(long j10, long j11) {
        if (j10 != Long.MIN_VALUE && (j11 == z.f49203b || j10 < j11)) {
            int i10 = this.f47795e;
            while (i10 < this.f47792b && ((h(i10).f47809a != Long.MIN_VALUE && h(i10).f47809a <= j10) || !h(i10).r())) {
                i10++;
            }
            if (i10 < this.f47792b && (j11 == z.f49203b || h(i10).f47809a <= j11)) {
                return i10;
            }
        }
        return -1;
    }

    public int j(long j10, long j11) {
        int i10 = this.f47792b - 1;
        int i11 = i10 - (m(i10) ? 1 : 0);
        while (i11 >= 0) {
            long j12 = j10;
            long j13 = j11;
            if (!o(j12, j13, i11)) {
                break;
            }
            i11--;
            j10 = j12;
            j11 = j13;
        }
        if (i11 < 0 || !h(i11).o()) {
            return -1;
        }
        return i11;
    }

    public int k(int i10, String str) {
        return h(i10).i(str);
    }

    public boolean l(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        C0428b c0428bH;
        int i12;
        return i10 < this.f47792b && (i12 = (c0428bH = h(i10)).f47810b) != -1 && i11 < i12 && c0428bH.f47814f[i11] == 4;
    }

    public boolean m(int i10) {
        return i10 == this.f47792b - 1 && h(i10).p();
    }

    public boolean n(int i10, boolean z10) {
        return i10 == this.f47792b - 1 && h(i10).q(z10);
    }

    @Deprecated
    public Bundle p() {
        return q(9);
    }

    public Bundle q(int i10) {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (C0428b c0428b : this.f47796f) {
            arrayList.add(c0428b.t(i10));
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(f47787n, arrayList);
        }
        long j10 = this.f47793c;
        b bVar = f47785l;
        if (j10 != bVar.f47793c) {
            bundle.putLong(f47788o, j10);
        }
        long j11 = this.f47794d;
        if (j11 != bVar.f47794d) {
            bundle.putLong(f47789p, j11);
        }
        int i11 = this.f47795e;
        if (i11 != bVar.f47795e) {
            bundle.putInt(f47790q, i11);
        }
        return bundle;
    }

    @androidx.annotation.j
    public b r(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 1) int i11) {
        com.google.common.base.j0.d(i11 > 0);
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        if (c0428bArr[i12].f47810b == i11) {
            return this;
        }
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i12] = this.f47796f[i12].u(i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b s(@androidx.annotation.g0(from = 0) int i10, long... jArr) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = c0428bArr2[i11].v(jArr);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b t(long[][] jArr) {
        int i10 = 0;
        com.google.common.base.j0.d(jArr.length == this.f47792b);
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        while (true) {
            int i11 = this.f47792b;
            int i12 = this.f47795e;
            if (i10 >= i11 - i12) {
                return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, i12);
            }
            c0428bArr2[i10] = c0428bArr2[i10].v(jArr[i12 + i10]);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=");
        sb2.append(this.f47791a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f47793c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f47796f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f47796f[i10].f47809a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f47796f[i10].f47814f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f47796f[i10].f47814f[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f47796f[i10].f47815g[i11]);
                sb2.append(')');
                if (i11 < this.f47796f[i10].f47814f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f47796f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    @androidx.annotation.j
    public b u(@androidx.annotation.g0(from = 0) int i10, long j10) {
        int i11 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i11] = this.f47796f[i11].I(j10);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b v(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, String str) {
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i12] = c0428bArr2[i12].w(str, i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b w(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i12] = c0428bArr2[i12].z(4, i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b x(long j10) {
        return this.f47793c == j10 ? this : new b(this.f47791a, this.f47796f, j10, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b y(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, d dVar) {
        int i12 = i10 - this.f47795e;
        C0428b[] c0428bArr = this.f47796f;
        C0428b[] c0428bArr2 = (C0428b[]) androidx.media3.common.util.r1.T1(c0428bArr, c0428bArr.length);
        c0428bArr2[i12] = c0428bArr2[i12].y(dVar, i11);
        return new b(this.f47791a, c0428bArr2, this.f47793c, this.f47794d, this.f47795e);
    }

    @androidx.annotation.j
    public b z(Object obj) {
        return new b(obj, this.f47796f, this.f47793c, this.f47794d, this.f47795e);
    }

    private b(@androidx.annotation.q0 Object obj, C0428b[] c0428bArr, long j10, long j11, int i10) {
        this.f47791a = obj;
        this.f47793c = j10;
        this.f47794d = j11;
        this.f47792b = c0428bArr.length + i10;
        this.f47796f = c0428bArr;
        this.f47795e = i10;
    }
}