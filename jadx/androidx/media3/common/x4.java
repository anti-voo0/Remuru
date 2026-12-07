package androidx.media3.common;

import android.os.Bundle;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Tracks.java */
/* JADX INFO: loaded from: classes3.dex */
public final class x4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x4 f49176b = new x4(k6.I());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f49177c = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k6<a> f49178a;

    /* JADX INFO: compiled from: Tracks.java */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f49179f = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f49180g = Integer.toString(1, 36);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f49181h = Integer.toString(3, 36);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f49182i = Integer.toString(4, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q4 f49184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f49185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f49186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f49187e;

        @androidx.media3.common.util.h1
        public a(q4 q4Var, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = q4Var.f48570a;
            this.f49183a = i10;
            boolean z11 = false;
            com.google.common.base.j0.d(i10 == iArr.length && i10 == zArr.length);
            this.f49184b = q4Var;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f49185c = z11;
            this.f49186d = (int[]) iArr.clone();
            this.f49187e = (boolean[]) zArr.clone();
        }

        @androidx.media3.common.util.h1
        public static a c(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f49179f);
            bundle2.getClass();
            q4 q4VarB = q4.b(bundle2);
            return new a(q4VarB, bundle.getBoolean(f49182i, false), (int[]) com.google.common.base.b0.a(bundle.getIntArray(f49180g), new int[q4VarB.f48570a]), (boolean[]) com.google.common.base.b0.a(bundle.getBooleanArray(f49181h), new boolean[q4VarB.f48570a]));
        }

        @androidx.media3.common.util.h1
        public a a(String str) {
            return new a(this.f49184b.a(str), this.f49185c, this.f49186d, this.f49187e);
        }

        @androidx.media3.common.util.h1
        public a b(q4 q4Var) {
            return new a(q4Var, this.f49185c, this.f49186d, this.f49187e);
        }

        public q4 d() {
            return this.f49184b;
        }

        public m0 e(int i10) {
            return this.f49184b.c(i10);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f49185c == aVar.f49185c && this.f49184b.equals(aVar.f49184b) && Arrays.equals(this.f49186d, aVar.f49186d) && Arrays.equals(this.f49187e, aVar.f49187e)) {
                    return true;
                }
            }
            return false;
        }

        @androidx.media3.common.util.h1
        public int f(int i10) {
            return this.f49186d[i10];
        }

        public int g() {
            return this.f49184b.f48572c;
        }

        public boolean h() {
            return this.f49185c;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f49187e) + ((Arrays.hashCode(this.f49186d) + (((this.f49184b.hashCode() * 31) + (this.f49185c ? 1 : 0)) * 31)) * 31);
        }

        public boolean i() {
            return com.google.common.primitives.a.g(this.f49187e, true);
        }

        public boolean j() {
            return k(false);
        }

        public boolean k(boolean z10) {
            for (int i10 = 0; i10 < this.f49186d.length; i10++) {
                if (n(i10, z10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean l(int i10) {
            return this.f49187e[i10];
        }

        public boolean m(int i10) {
            return n(i10, false);
        }

        public boolean n(int i10, boolean z10) {
            int i11 = this.f49186d[i10];
            if (i11 != 4) {
                return z10 && i11 == 3;
            }
            return true;
        }

        public Bundle o() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f49179f, this.f49184b.h());
            bundle.putIntArray(f49180g, this.f49186d);
            bundle.putBooleanArray(f49181h, this.f49187e);
            bundle.putBoolean(f49182i, this.f49185c);
            return bundle;
        }
    }

    @androidx.media3.common.util.h1
    public x4(List<a> list) {
        this.f49178a = k6.z(list);
    }

    @androidx.media3.common.util.h1
    public static x4 b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f49177c);
        return new x4(parcelableArrayList == null ? k6.I() : androidx.media3.common.util.i.d(new w4(), parcelableArrayList));
    }

    public boolean a(int i10) {
        for (int i11 = 0; i11 < this.f49178a.size(); i11++) {
            if (this.f49178a.get(i11).g() == i10) {
                return true;
            }
        }
        return false;
    }

    public k6<a> c() {
        return this.f49178a;
    }

    public boolean d() {
        return this.f49178a.isEmpty();
    }

    public boolean e(int i10) {
        for (int i11 = 0; i11 < this.f49178a.size(); i11++) {
            a aVar = this.f49178a.get(i11);
            if (aVar.i() && aVar.g() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x4.class != obj.getClass()) {
            return false;
        }
        return this.f49178a.equals(((x4) obj).f49178a);
    }

    public boolean f(int i10) {
        return g(i10, false);
    }

    public boolean g(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f49178a.size(); i11++) {
            if (this.f49178a.get(i11).g() == i10 && this.f49178a.get(i11).k(z10)) {
                return true;
            }
        }
        return false;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public boolean h(int i10) {
        return i(i10, false);
    }

    public int hashCode() {
        return this.f49178a.hashCode();
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public boolean i(int i10, boolean z10) {
        return !a(i10) || g(i10, z10);
    }

    @androidx.media3.common.util.h1
    public Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f49177c, androidx.media3.common.util.i.i(this.f49178a, new v4()));
        return bundle;
    }
}