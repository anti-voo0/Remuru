package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.media3.common.b;
import androidx.media3.common.o4;
import androidx.media3.common.z0;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: Timeline.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o4 f48490a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f48491b = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f48492c = Integer.toString(1, 36);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f48493d = Integer.toString(2, 36);

    /* JADX INFO: compiled from: Timeline.java */
    class a extends o4 {
        a() {
        }

        @Override // androidx.media3.common.o4
        public int i(Object obj) {
            return -1;
        }

        @Override // androidx.media3.common.o4
        public b n(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return 0;
        }

        @Override // androidx.media3.common.o4
        public Object v(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.o4
        public d x(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f48494h = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f48495i = Integer.toString(1, 36);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f48496j = Integer.toString(2, 36);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f48497k = Integer.toString(3, 36);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f48498l = Integer.toString(4, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        public Object f48499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public Object f48500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public long f48502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public long f48503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f48504f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public androidx.media3.common.b f48505g = androidx.media3.common.b.f47785l;

        @androidx.media3.common.util.h1
        @Deprecated
        public static b a(Bundle bundle) {
            return b(bundle, 9);
        }

        @androidx.media3.common.util.h1
        public static b b(Bundle bundle, int i10) {
            int i11 = bundle.getInt(f48494h, 0);
            long j10 = bundle.getLong(f48495i, z.f49203b);
            long j11 = bundle.getLong(f48496j, 0L);
            boolean z10 = bundle.getBoolean(f48497k, false);
            Bundle bundle2 = bundle.getBundle(f48498l);
            androidx.media3.common.b bVarG = bundle2 != null ? androidx.media3.common.b.g(bundle2, i10) : androidx.media3.common.b.f47785l;
            b bVar = new b();
            bVar.x(null, null, i11, j10, j11, bVarG, z10);
            return bVar;
        }

        public int c(int i10) {
            return this.f48505g.h(i10).f47810b;
        }

        public long d(int i10, int i11) {
            b.C0428b c0428bH = this.f48505g.h(i10);
            return c0428bH.f47810b != -1 ? c0428bH.f47815g[i11] : z.f49203b;
        }

        public int e() {
            return this.f48505g.f47792b;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.f48499a, bVar.f48499a) && Objects.equals(this.f48500b, bVar.f48500b) && this.f48501c == bVar.f48501c && this.f48502d == bVar.f48502d && this.f48503e == bVar.f48503e && this.f48504f == bVar.f48504f && Objects.equals(this.f48505g, bVar.f48505g)) {
                    return true;
                }
            }
            return false;
        }

        public int f(long j10) {
            return this.f48505g.i(j10, this.f48502d);
        }

        public int g(long j10) {
            return this.f48505g.j(j10, this.f48502d);
        }

        public long h(int i10) {
            return this.f48505g.h(i10).f47809a;
        }

        public int hashCode() {
            Object obj = this.f48499a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f48500b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f48501c) * 31;
            long j10 = this.f48502d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f48503e;
            return this.f48505g.hashCode() + ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f48504f ? 1 : 0)) * 31);
        }

        public long i() {
            return this.f48505g.f47793c;
        }

        @androidx.media3.common.util.h1
        public int j(int i10, int i11) {
            b.C0428b c0428bH = this.f48505g.h(i10);
            if (c0428bH.f47810b != -1) {
                return c0428bH.f47814f[i11];
            }
            return 0;
        }

        @androidx.annotation.q0
        public Object k() {
            return this.f48505g.f47791a;
        }

        @androidx.media3.common.util.h1
        public long l(int i10) {
            return this.f48505g.h(i10).f47818j;
        }

        public long m() {
            return androidx.media3.common.util.r1.Q2(this.f48502d);
        }

        public long n() {
            return this.f48502d;
        }

        public int o(int i10) {
            return this.f48505g.h(i10).l(-1);
        }

        public int p(int i10, int i11) {
            return this.f48505g.h(i10).l(i11);
        }

        public long q() {
            return androidx.media3.common.util.r1.Q2(this.f48503e);
        }

        public long r() {
            return this.f48503e;
        }

        public int s() {
            return this.f48505g.f47795e;
        }

        public boolean t(int i10) {
            return !this.f48505g.h(i10).o();
        }

        @androidx.media3.common.util.h1
        public boolean u(int i10) {
            androidx.media3.common.b bVar = this.f48505g;
            return i10 == bVar.f47792b - 1 && bVar.m(i10);
        }

        @androidx.media3.common.util.h1
        public boolean v(int i10) {
            return this.f48505g.h(i10).f47819k;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b w(@androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2, int i10, long j10, long j11) {
            x(obj, obj2, i10, j10, j11, androidx.media3.common.b.f47785l, false);
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b x(@androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2, int i10, long j10, long j11, androidx.media3.common.b bVar, boolean z10) {
            this.f48499a = obj;
            this.f48500b = obj2;
            this.f48501c = i10;
            this.f48502d = j10;
            this.f48503e = j11;
            this.f48505g = bVar;
            this.f48504f = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public Bundle y() {
            return z(9);
        }

        @androidx.media3.common.util.h1
        public Bundle z(int i10) {
            Bundle bundle = new Bundle();
            int i11 = this.f48501c;
            if (i11 != 0) {
                bundle.putInt(f48494h, i11);
            }
            long j10 = this.f48502d;
            if (j10 != z.f49203b) {
                bundle.putLong(f48495i, j10);
            }
            long j11 = this.f48503e;
            if (j11 != 0) {
                bundle.putLong(f48496j, j11);
            }
            boolean z10 = this.f48504f;
            if (z10) {
                bundle.putBoolean(f48497k, z10);
            }
            if (!this.f48505g.equals(androidx.media3.common.b.f47785l)) {
                bundle.putBundle(f48498l, this.f48505g.q(i10));
            }
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    @androidx.media3.common.util.h1
    public static final class c extends o4 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final k6<d> f48506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final k6<b> f48507f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f48508g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f48509h;

        public c(k6<d> k6Var, k6<b> k6Var2, int[] iArr) {
            com.google.common.base.j0.d(k6Var.size() == iArr.length);
            this.f48506e = k6Var;
            this.f48507f = k6Var2;
            this.f48508g = iArr;
            this.f48509h = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f48509h[iArr[i10]] = i10;
            }
        }

        @Override // androidx.media3.common.o4
        public int h(boolean z10) {
            if (z()) {
                return -1;
            }
            if (z10) {
                return this.f48508g[0];
            }
            return 0;
        }

        @Override // androidx.media3.common.o4
        public int i(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.o4
        public int j(boolean z10) {
            if (z()) {
                return -1;
            }
            return z10 ? this.f48508g[this.f48506e.size() - 1] : this.f48506e.size() - 1;
        }

        @Override // androidx.media3.common.o4
        public int l(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != j(z10)) {
                return z10 ? this.f48508g[this.f48509h[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return h(z10);
            }
            return -1;
        }

        @Override // androidx.media3.common.o4
        public b n(int i10, b bVar, boolean z10) {
            b bVar2 = this.f48507f.get(i10);
            bVar.x(bVar2.f48499a, bVar2.f48500b, bVar2.f48501c, bVar2.f48502d, bVar2.f48503e, bVar2.f48505g, bVar2.f48504f);
            return bVar;
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return this.f48507f.size();
        }

        @Override // androidx.media3.common.o4
        public int u(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != h(z10)) {
                return z10 ? this.f48508g[this.f48509h[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return j(z10);
            }
            return -1;
        }

        @Override // androidx.media3.common.o4
        public Object v(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.o4
        public d x(int i10, d dVar, long j10) {
            d dVar2 = this.f48506e.get(i10);
            dVar.k(dVar2.f48520a, dVar2.f48522c, dVar2.f48523d, dVar2.f48524e, dVar2.f48525f, dVar2.f48526g, dVar2.f48527h, dVar2.f48528i, dVar2.f48529j, dVar2.f48531l, dVar2.f48532m, dVar2.f48533n, dVar2.f48534o, dVar2.f48535p);
            dVar.f48530k = dVar2.f48530k;
            return dVar;
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return this.f48506e.size();
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class d {
        private static final String A;
        private static final String B;
        private static final String C;
        private static final String D;
        private static final String E;
        private static final String F;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f48510q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f48511r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final z0 f48512s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f48513t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f48514u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f48515v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f48516w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f48517x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f48518y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f48519z;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.media3.common.util.h1
        @Deprecated
        public Object f48521b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public Object f48523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f48524e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f48525f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f48526g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f48527h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f48528i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.q0
        public z0.g f48529j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f48530k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public long f48531l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public long f48532m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f48533n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f48534o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public long f48535p;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48520a = f48510q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public z0 f48522c = f48512s;

        static {
            z0.c cVar = new z0.c();
            cVar.E("androidx.media3.common.Timeline");
            cVar.M(Uri.EMPTY);
            f48512s = cVar.a();
            f48513t = Integer.toString(1, 36);
            f48514u = Integer.toString(2, 36);
            f48515v = Integer.toString(3, 36);
            f48516w = Integer.toString(4, 36);
            f48517x = Integer.toString(5, 36);
            f48518y = Integer.toString(6, 36);
            f48519z = Integer.toString(7, 36);
            A = Integer.toString(8, 36);
            B = Integer.toString(9, 36);
            C = Integer.toString(10, 36);
            D = Integer.toString(11, 36);
            E = Integer.toString(12, 36);
            F = Integer.toString(13, 36);
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public static d a(Bundle bundle) {
            return b(bundle, 9);
        }

        @androidx.media3.common.util.h1
        public static d b(Bundle bundle, int i10) {
            Bundle bundle2 = bundle.getBundle(f48513t);
            z0 z0VarC = bundle2 != null ? z0.c(bundle2, i10) : z0.f49329j;
            long j10 = bundle.getLong(f48514u, z.f49203b);
            long j11 = bundle.getLong(f48515v, z.f49203b);
            long j12 = bundle.getLong(f48516w, z.f49203b);
            boolean z10 = bundle.getBoolean(f48517x, false);
            boolean z11 = bundle.getBoolean(f48518y, false);
            Bundle bundle3 = bundle.getBundle(f48519z);
            z0.g gVarB = bundle3 != null ? z0.g.b(bundle3) : null;
            boolean z12 = bundle.getBoolean(A, false);
            long j13 = bundle.getLong(B, 0L);
            long j14 = bundle.getLong(C, z.f49203b);
            int i11 = bundle.getInt(D, 0);
            int i12 = bundle.getInt(E, 0);
            long j15 = bundle.getLong(F, 0L);
            d dVar = new d();
            dVar.k(f48511r, z0VarC, null, j10, j11, j12, z10, z11, gVarB, j13, j14, i11, i12, j15);
            dVar.f48530k = z12;
            return dVar;
        }

        public long c() {
            return androidx.media3.common.util.r1.G0(this.f48526g);
        }

        public long d() {
            return androidx.media3.common.util.r1.Q2(this.f48531l);
        }

        public long e() {
            return this.f48531l;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class.equals(obj.getClass())) {
                d dVar = (d) obj;
                if (Objects.equals(this.f48520a, dVar.f48520a) && Objects.equals(this.f48522c, dVar.f48522c) && Objects.equals(this.f48523d, dVar.f48523d) && Objects.equals(this.f48529j, dVar.f48529j) && this.f48524e == dVar.f48524e && this.f48525f == dVar.f48525f && this.f48526g == dVar.f48526g && this.f48527h == dVar.f48527h && this.f48528i == dVar.f48528i && this.f48530k == dVar.f48530k && this.f48531l == dVar.f48531l && this.f48532m == dVar.f48532m && this.f48533n == dVar.f48533n && this.f48534o == dVar.f48534o && this.f48535p == dVar.f48535p) {
                    return true;
                }
            }
            return false;
        }

        public long f() {
            return androidx.media3.common.util.r1.Q2(this.f48532m);
        }

        public long g() {
            return this.f48532m;
        }

        public long h() {
            return androidx.media3.common.util.r1.Q2(this.f48535p);
        }

        public int hashCode() {
            int iHashCode = (this.f48522c.hashCode() + ((this.f48520a.hashCode() + 217) * 31)) * 31;
            Object obj = this.f48523d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            z0.g gVar = this.f48529j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f48524e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f48525f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f48526g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f48527h ? 1 : 0)) * 31) + (this.f48528i ? 1 : 0)) * 31) + (this.f48530k ? 1 : 0)) * 31;
            long j13 = this.f48531l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f48532m;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f48533n) * 31) + this.f48534o) * 31;
            long j15 = this.f48535p;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        public long i() {
            return this.f48535p;
        }

        public boolean j() {
            return this.f48529j != null;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public d k(Object obj, @androidx.annotation.q0 z0 z0Var, @androidx.annotation.q0 Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, @androidx.annotation.q0 z0.g gVar, long j13, long j14, int i10, int i11, long j15) {
            z0.h hVar;
            this.f48520a = obj;
            this.f48522c = z0Var != null ? z0Var : f48512s;
            this.f48521b = (z0Var == null || (hVar = z0Var.f49337b) == null) ? null : hVar.f49446i;
            this.f48523d = obj2;
            this.f48524e = j10;
            this.f48525f = j11;
            this.f48526g = j12;
            this.f48527h = z10;
            this.f48528i = z11;
            this.f48529j = gVar;
            this.f48531l = j13;
            this.f48532m = j14;
            this.f48533n = i10;
            this.f48534o = i11;
            this.f48535p = j15;
            this.f48530k = false;
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public Bundle l() {
            return m(9);
        }

        @androidx.media3.common.util.h1
        public Bundle m(int i10) {
            Bundle bundle = new Bundle();
            if (!z0.f49329j.equals(this.f48522c)) {
                bundle.putBundle(f48513t, this.f48522c.g(i10));
            }
            long j10 = this.f48524e;
            if (j10 != z.f49203b) {
                bundle.putLong(f48514u, j10);
            }
            long j11 = this.f48525f;
            if (j11 != z.f49203b) {
                bundle.putLong(f48515v, j11);
            }
            long j12 = this.f48526g;
            if (j12 != z.f49203b) {
                bundle.putLong(f48516w, j12);
            }
            boolean z10 = this.f48527h;
            if (z10) {
                bundle.putBoolean(f48517x, z10);
            }
            boolean z11 = this.f48528i;
            if (z11) {
                bundle.putBoolean(f48518y, z11);
            }
            z0.g gVar = this.f48529j;
            if (gVar != null) {
                bundle.putBundle(f48519z, gVar.c());
            }
            boolean z12 = this.f48530k;
            if (z12) {
                bundle.putBoolean(A, z12);
            }
            long j13 = this.f48531l;
            if (j13 != 0) {
                bundle.putLong(B, j13);
            }
            long j14 = this.f48532m;
            if (j14 != z.f49203b) {
                bundle.putLong(C, j14);
            }
            int i11 = this.f48533n;
            if (i11 != 0) {
                bundle.putInt(D, i11);
            }
            int i12 = this.f48534o;
            if (i12 != 0) {
                bundle.putInt(E, i12);
            }
            long j15 = this.f48535p;
            if (j15 != 0) {
                bundle.putLong(F, j15);
            }
            return bundle;
        }
    }

    @androidx.media3.common.util.h1
    protected o4() {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public static o4 d(Bundle bundle) {
        return e(bundle, 9);
    }

    @androidx.media3.common.util.h1
    public static o4 e(Bundle bundle, final int i10) {
        k6 k6VarF = f(new com.google.common.base.t() { // from class: androidx.media3.common.m4
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return o4.d.b((Bundle) obj, i10);
            }
        }, bundle.getBinder(f48491b));
        k6 k6VarF2 = f(new com.google.common.base.t() { // from class: androidx.media3.common.n4
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return o4.b.b((Bundle) obj, i10);
            }
        }, bundle.getBinder(f48492c));
        int[] intArray = bundle.getIntArray(f48493d);
        if (intArray == null) {
            intArray = g(k6VarF.size());
        }
        return new c(k6VarF, k6VarF2, intArray);
    }

    private static <T> k6<T> f(com.google.common.base.t<Bundle, T> tVar, @androidx.annotation.q0 IBinder iBinder) {
        return iBinder == null ? k6.I() : androidx.media3.common.util.i.d(tVar, o.a(iBinder));
    }

    private static int[] g(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    public final boolean A(int i10, b bVar, d dVar, int i11, boolean z10) {
        return k(i10, bVar, dVar, i11, z10) == -1;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public final Bundle B() {
        return C(9);
    }

    @androidx.media3.common.util.h1
    public final Bundle C(int i10) {
        ArrayList arrayList = new ArrayList();
        int iY = y();
        d dVar = new d();
        for (int i11 = 0; i11 < iY; i11++) {
            arrayList.add(x(i11, dVar, 0L).m(i10));
        }
        ArrayList arrayList2 = new ArrayList();
        int iP = p();
        b bVar = new b();
        for (int i12 = 0; i12 < iP; i12++) {
            arrayList2.add(n(i12, bVar, false).z(i10));
        }
        int[] iArr = new int[iY];
        if (iY > 0) {
            iArr[0] = h(true);
        }
        for (int i13 = 1; i13 < iY; i13++) {
            iArr[i13] = l(iArr[i13 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        bundle.putBinder(f48491b, new o(arrayList));
        bundle.putBinder(f48492c, new o(arrayList2));
        bundle.putIntArray(f48493d, iArr);
        return bundle;
    }

    @androidx.media3.common.util.h1
    public final o4 c(int i10) {
        if (y() == 1) {
            return this;
        }
        d dVarX = x(i10, new d(), 0L);
        k6.a aVar = new k6.a();
        int i11 = dVarX.f48533n;
        while (true) {
            int i12 = dVarX.f48534o;
            if (i11 > i12) {
                dVarX.f48534o = i12 - dVarX.f48533n;
                dVarX.f48533n = 0;
                return new c(k6.J(dVarX), aVar.e(), new int[]{0});
            }
            b bVarN = n(i11, new b(), true);
            bVarN.f48501c = 0;
            aVar.j(bVarN);
            i11++;
        }
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        int iJ;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        if (o4Var.y() != y() || o4Var.p() != p()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i10 = 0; i10 < y(); i10++) {
            if (!x(i10, dVar, 0L).equals(o4Var.x(i10, dVar2, 0L))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < p(); i11++) {
            if (!n(i11, bVar, true).equals(o4Var.n(i11, bVar2, true))) {
                return false;
            }
        }
        int iH = h(true);
        if (iH != o4Var.h(true) || (iJ = j(true)) != o4Var.j(true)) {
            return false;
        }
        while (iH != iJ) {
            int iL = l(iH, 0, true);
            if (iL != o4Var.l(iH, 0, true)) {
                return false;
            }
            iH = iL;
        }
        return true;
    }

    public int h(boolean z10) {
        return z() ? -1 : 0;
    }

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iY = y() + 217;
        for (int i10 = 0; i10 < y(); i10++) {
            iY = (iY * 31) + x(i10, dVar, 0L).hashCode();
        }
        int iP = p() + (iY * 31);
        for (int i11 = 0; i11 < p(); i11++) {
            iP = (iP * 31) + n(i11, bVar, true).hashCode();
        }
        int iH = h(true);
        while (iH != -1) {
            iP = (iP * 31) + iH;
            iH = l(iH, 0, true);
        }
        return iP;
    }

    public abstract int i(Object obj);

    public int j(boolean z10) {
        if (z()) {
            return -1;
        }
        return y() - 1;
    }

    public final int k(int i10, b bVar, d dVar, int i11, boolean z10) {
        int i12 = n(i10, bVar, false).f48501c;
        if (x(i12, dVar, 0L).f48534o != i10) {
            return i10 + 1;
        }
        int iL = l(i12, i11, z10);
        if (iL == -1) {
            return -1;
        }
        return x(iL, dVar, 0L).f48533n;
    }

    public int l(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == j(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == j(z10) ? h(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public final b m(int i10, b bVar) {
        return n(i10, bVar, false);
    }

    public abstract b n(int i10, b bVar, boolean z10);

    public b o(Object obj, b bVar) {
        return n(i(obj), bVar, true);
    }

    public abstract int p();

    @y5.l(replacement = "this.getPeriodPositionUs(window, period, windowIndex, windowPositionUs)")
    @androidx.media3.common.util.h1
    @Deprecated
    public final Pair<Object, Long> q(d dVar, b bVar, int i10, long j10) {
        return s(dVar, bVar, i10, j10);
    }

    @Deprecated
    @androidx.annotation.q0
    @y5.l(replacement = "this.getPeriodPositionUs(window, period, windowIndex, windowPositionUs, defaultPositionProjectionUs)")
    @androidx.media3.common.util.h1
    public final Pair<Object, Long> r(d dVar, b bVar, int i10, long j10, long j11) {
        return t(dVar, bVar, i10, j10, j11);
    }

    public final Pair<Object, Long> s(d dVar, b bVar, int i10, long j10) {
        Pair<Object, Long> pairT = t(dVar, bVar, i10, j10, 0L);
        pairT.getClass();
        return pairT;
    }

    @androidx.annotation.q0
    public final Pair<Object, Long> t(d dVar, b bVar, int i10, long j10, long j11) {
        com.google.common.base.j0.C(i10, y());
        x(i10, dVar, j11);
        if (j10 == z.f49203b) {
            j10 = dVar.f48531l;
            if (j10 == z.f49203b) {
                return null;
            }
        }
        int i11 = dVar.f48533n;
        n(i11, bVar, false);
        while (i11 < dVar.f48534o && bVar.f48503e != j10) {
            int i12 = i11 + 1;
            if (n(i12, bVar, false).f48503e > j10) {
                break;
            }
            i11 = i12;
        }
        n(i11, bVar, true);
        long jMin = j10 - bVar.f48503e;
        long j12 = bVar.f48502d;
        if (j12 != z.f49203b) {
            jMin = Math.min(jMin, j12 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = bVar.f48500b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int u(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == h(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == h(z10) ? j(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object v(int i10);

    public final d w(int i10, d dVar) {
        return x(i10, dVar, 0L);
    }

    public abstract d x(int i10, d dVar, long j10);

    public abstract int y();

    public final boolean z() {
        return y() == 0;
    }
}