package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: MediaItem.java */
/* JADX INFO: loaded from: classes3.dex */
public final class z0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f49328i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z0 f49329j = new c().a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f49330k = Integer.toString(0, 36);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f49331l = Integer.toString(1, 36);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f49332m = Integer.toString(2, 36);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f49333n = Integer.toString(3, 36);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f49334o = Integer.toString(4, 36);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f49335p = Integer.toString(5, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    public final h f49337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    @Deprecated
    public final h f49338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f49339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f1 f49340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f49341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public final e f49342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f49343h;

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f49344c = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f49345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final Object f49346b;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f49347a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.q0
            private Object f49348b;

            public a(Uri uri) {
                this.f49347a = uri;
            }

            public b c() {
                return new b(this);
            }

            @y5.a
            public a d(Uri uri) {
                this.f49347a = uri;
                return this;
            }

            @y5.a
            public a e(@androidx.annotation.q0 Object obj) {
                this.f49348b = obj;
                return this;
            }
        }

        @androidx.media3.common.util.h1
        public static b b(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(f49344c);
            uri.getClass();
            return new a(uri).c();
        }

        public a a() {
            a aVar = new a(this.f49345a);
            aVar.e(this.f49346b);
            return aVar;
        }

        @androidx.media3.common.util.h1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f49344c, this.f49345a);
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f49345a.equals(bVar.f49345a) && Objects.equals(this.f49346b, bVar.f49346b);
        }

        public int hashCode() {
            int iHashCode = this.f49345a.hashCode() * 31;
            Object obj = this.f49346b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        private b(a aVar) {
            this.f49345a = aVar.f49347a;
            this.f49346b = aVar.f49348b;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private String f49349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Uri f49350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private String f49351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f49352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f49353e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<StreamKey> f49354f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private String f49355g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private k6<k> f49356h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        private b f49357i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f49358j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f49359k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @androidx.annotation.q0
        private f1 f49360l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private g.a f49361m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private i f49362n;

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c A(float f10) {
            this.f49361m.h(f10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c B(long j10) {
            this.f49361m.i(j10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c C(float f10) {
            this.f49361m.j(f10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c D(long j10) {
            this.f49361m.k(j10);
            return this;
        }

        @y5.a
        public c E(String str) {
            str.getClass();
            this.f49349a = str;
            return this;
        }

        @y5.a
        public c F(f1 f1Var) {
            this.f49360l = f1Var;
            return this;
        }

        @y5.a
        public c G(@androidx.annotation.q0 String str) {
            this.f49351c = str;
            return this;
        }

        @y5.a
        public c H(i iVar) {
            this.f49362n = iVar;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public c I(@androidx.annotation.q0 List<StreamKey> list) {
            this.f49354f = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        @y5.a
        public c J(List<k> list) {
            this.f49356h = k6.z(list);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c K(@androidx.annotation.q0 List<j> list) {
            this.f49356h = list != null ? k6.z(list) : k6.I();
            return this;
        }

        @y5.a
        public c L(@androidx.annotation.q0 Object obj) {
            this.f49358j = obj;
            return this;
        }

        @y5.a
        public c M(@androidx.annotation.q0 Uri uri) {
            this.f49350b = uri;
            return this;
        }

        @y5.a
        public c N(@androidx.annotation.q0 String str) {
            this.f49350b = str == null ? null : Uri.parse(str);
            return this;
        }

        public z0 a() {
            h hVar;
            com.google.common.base.j0.g0(this.f49353e.f49407b == null || this.f49353e.f49406a != null);
            Uri uri = this.f49350b;
            if (uri != null) {
                hVar = new h(uri, this.f49351c, this.f49353e.f49406a != null ? this.f49353e.j() : null, this.f49357i, this.f49354f, this.f49355g, this.f49356h, this.f49358j, this.f49359k);
            } else {
                hVar = null;
            }
            String str = this.f49349a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarH = this.f49352d.h();
            g gVarF = this.f49361m.f();
            f1 f1Var = this.f49360l;
            if (f1Var == null) {
                f1Var = f1.Z0;
            }
            return new z0(str2, eVarH, hVar, gVarF, f1Var, this.f49362n);
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c b(@androidx.annotation.q0 Uri uri) {
            c(uri, null);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c c(@androidx.annotation.q0 Uri uri, @androidx.annotation.q0 Object obj) {
            b bVarC;
            if (uri != null) {
                b.a aVar = new b.a(uri);
                aVar.e(obj);
                bVarC = aVar.c();
            } else {
                bVarC = null;
            }
            this.f49357i = bVarC;
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c d(@androidx.annotation.q0 String str) {
            c(str != null ? Uri.parse(str) : null, null);
            return this;
        }

        @y5.a
        public c e(@androidx.annotation.q0 b bVar) {
            this.f49357i = bVar;
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c f(long j10) {
            this.f49352d.j(j10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c g(boolean z10) {
            this.f49352d.l(z10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c h(boolean z10) {
            this.f49352d.m(z10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c i(@androidx.annotation.g0(from = 0) long j10) {
            this.f49352d.n(j10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c j(boolean z10) {
            this.f49352d.p(z10);
            return this;
        }

        @y5.a
        public c k(d dVar) {
            this.f49352d = dVar.a();
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public c l(@androidx.annotation.q0 String str) {
            this.f49355g = str;
            return this;
        }

        @y5.a
        public c m(@androidx.annotation.q0 f fVar) {
            this.f49353e = fVar != null ? fVar.b() : new f.a();
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c n(boolean z10) {
            this.f49353e.l(z10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c o(@androidx.annotation.q0 byte[] bArr) {
            this.f49353e.o(bArr);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c p(@androidx.annotation.q0 Map<String, String> map) {
            f.a aVar = this.f49353e;
            if (map == null) {
                map = m6.r();
            }
            aVar.p(map);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c q(@androidx.annotation.q0 Uri uri) {
            this.f49353e.q(uri);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c r(@androidx.annotation.q0 String str) {
            this.f49353e.r(str);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c s(boolean z10) {
            this.f49353e.s(z10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c t(boolean z10) {
            this.f49353e.u(z10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c u(boolean z10) {
            this.f49353e.m(z10);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c v(@androidx.annotation.q0 List<Integer> list) {
            f.a aVar = this.f49353e;
            if (list == null) {
                list = k6.I();
            }
            aVar.n(list);
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c w(@androidx.annotation.q0 UUID uuid) {
            f.a.a(this.f49353e, uuid);
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public c x(long j10) {
            com.google.common.base.j0.d(j10 > 0 || j10 == z.f49203b);
            this.f49359k = j10;
            return this;
        }

        @y5.a
        public c y(g gVar) {
            this.f49361m = gVar.a();
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public c z(long j10) {
            this.f49361m.g(j10);
            return this;
        }

        public c() {
            this.f49352d = new d.a();
            this.f49353e = new f.a();
            this.f49354f = Collections.EMPTY_LIST;
            this.f49356h = k6.I();
            this.f49361m = new g.a();
            this.f49362n = i.f49448d;
            this.f49359k = z.f49203b;
        }

        private c(z0 z0Var) {
            f.a aVar;
            this();
            this.f49352d = z0Var.f49341f.a();
            this.f49349a = z0Var.f49336a;
            this.f49360l = z0Var.f49340e;
            this.f49361m = z0Var.f49339d.a();
            this.f49362n = z0Var.f49343h;
            h hVar = z0Var.f49337b;
            if (hVar != null) {
                this.f49355g = hVar.f49443f;
                this.f49351c = hVar.f49439b;
                this.f49350b = hVar.f49438a;
                this.f49354f = hVar.f49442e;
                this.f49356h = hVar.f49444g;
                this.f49358j = hVar.f49446i;
                f fVar = hVar.f49440c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.f49353e = aVar;
                this.f49357i = hVar.f49441d;
                this.f49359k = hVar.f49447j;
            }
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static class d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final d f49363i = new a().g();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f49364j = Integer.toString(0, 36);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f49365k = Integer.toString(1, 36);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f49366l = Integer.toString(2, 36);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f49367m = Integer.toString(3, 36);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f49368n = Integer.toString(4, 36);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f49369o = Integer.toString(5, 36);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f49370p = Integer.toString(6, 36);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f49371q = Integer.toString(7, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        public final long f49372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        @androidx.media3.common.util.h1
        public final long f49373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f49374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public final long f49375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49376e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f49377f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49378g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public final boolean f49379h;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f49380a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f49381b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f49382c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f49383d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f49384e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f49385f;

            public d g() {
                return new d(this);
            }

            @androidx.media3.common.util.h1
            @Deprecated
            public e h() {
                return new e(this, null);
            }

            @androidx.media3.common.util.h1
            @y5.a
            public a i(boolean z10) {
                this.f49385f = z10;
                return this;
            }

            @y5.a
            public a j(long j10) {
                k(androidx.media3.common.util.r1.N1(j10));
                return this;
            }

            @androidx.media3.common.util.h1
            @y5.a
            public a k(long j10) {
                com.google.common.base.j0.d(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f49381b = j10;
                return this;
            }

            @y5.a
            public a l(boolean z10) {
                this.f49383d = z10;
                return this;
            }

            @y5.a
            public a m(boolean z10) {
                this.f49382c = z10;
                return this;
            }

            @y5.a
            public a n(@androidx.annotation.g0(from = 0) long j10) {
                o(androidx.media3.common.util.r1.N1(j10));
                return this;
            }

            @androidx.media3.common.util.h1
            @y5.a
            public a o(@androidx.annotation.g0(from = 0) long j10) {
                com.google.common.base.j0.d(j10 >= 0);
                this.f49380a = j10;
                return this;
            }

            @y5.a
            public a p(boolean z10) {
                this.f49384e = z10;
                return this;
            }

            public a() {
                this.f49381b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f49380a = dVar.f49373b;
                this.f49381b = dVar.f49375d;
                this.f49382c = dVar.f49376e;
                this.f49383d = dVar.f49377f;
                this.f49384e = dVar.f49378g;
                this.f49385f = dVar.f49379h;
            }
        }

        @androidx.media3.common.util.h1
        public static e b(Bundle bundle) {
            a aVar = new a();
            String str = f49364j;
            d dVar = f49363i;
            aVar.n(bundle.getLong(str, dVar.f49372a));
            aVar.j(bundle.getLong(f49365k, dVar.f49374c));
            aVar.m(bundle.getBoolean(f49366l, dVar.f49376e));
            aVar.l(bundle.getBoolean(f49367m, dVar.f49377f));
            aVar.p(bundle.getBoolean(f49368n, dVar.f49378g));
            aVar.i(bundle.getBoolean(f49371q, dVar.f49379h));
            long j10 = bundle.getLong(f49369o, dVar.f49373b);
            if (j10 != dVar.f49373b) {
                aVar.o(j10);
            }
            long j11 = bundle.getLong(f49370p, dVar.f49375d);
            if (j11 != dVar.f49375d) {
                aVar.k(j11);
            }
            return aVar.h();
        }

        public a a() {
            return new a();
        }

        @androidx.media3.common.util.h1
        public Bundle c() {
            Bundle bundle = new Bundle();
            long j10 = this.f49372a;
            d dVar = f49363i;
            if (j10 != dVar.f49372a) {
                bundle.putLong(f49364j, j10);
            }
            long j11 = this.f49374c;
            if (j11 != dVar.f49374c) {
                bundle.putLong(f49365k, j11);
            }
            long j12 = this.f49373b;
            if (j12 != dVar.f49373b) {
                bundle.putLong(f49369o, j12);
            }
            long j13 = this.f49375d;
            if (j13 != dVar.f49375d) {
                bundle.putLong(f49370p, j13);
            }
            boolean z10 = this.f49376e;
            if (z10 != dVar.f49376e) {
                bundle.putBoolean(f49366l, z10);
            }
            boolean z11 = this.f49377f;
            if (z11 != dVar.f49377f) {
                bundle.putBoolean(f49367m, z11);
            }
            boolean z12 = this.f49378g;
            if (z12 != dVar.f49378g) {
                bundle.putBoolean(f49368n, z12);
            }
            boolean z13 = this.f49379h;
            if (z13 != dVar.f49379h) {
                bundle.putBoolean(f49371q, z13);
            }
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f49373b == dVar.f49373b && this.f49375d == dVar.f49375d && this.f49376e == dVar.f49376e && this.f49377f == dVar.f49377f && this.f49378g == dVar.f49378g && this.f49379h == dVar.f49379h;
        }

        public int hashCode() {
            long j10 = this.f49373b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f49375d;
            return ((((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f49376e ? 1 : 0)) * 31) + (this.f49377f ? 1 : 0)) * 31) + (this.f49378g ? 1 : 0)) * 31) + (this.f49379h ? 1 : 0);
        }

        private d(a aVar) {
            this.f49372a = androidx.media3.common.util.r1.Q2(aVar.f49380a);
            this.f49374c = androidx.media3.common.util.r1.Q2(aVar.f49381b);
            this.f49373b = aVar.f49380a;
            this.f49375d = aVar.f49381b;
            this.f49376e = aVar.f49382c;
            this.f49377f = aVar.f49383d;
            this.f49378g = aVar.f49384e;
            this.f49379h = aVar.f49385f;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f49386r = new d.a().h();

        private e(d.a aVar) {
            super(aVar);
        }

        e(d.a aVar, a aVar2) {
            super(aVar);
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f49387l = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f49388m = Integer.toString(1, 36);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f49389n = Integer.toString(2, 36);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f49390o = Integer.toString(3, 36);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f49391p = Integer.toString(4, 36);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f49392q = Integer.toString(5, 36);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f49393r = Integer.toString(6, 36);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f49394s = Integer.toString(7, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f49395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.media3.common.util.h1
        @Deprecated
        public final UUID f49396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final Uri f49397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.media3.common.util.h1
        @Deprecated
        public final m6<String, String> f49398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final m6<String, String> f49399e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f49400f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49401g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f49402h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.media3.common.util.h1
        @Deprecated
        public final k6<Integer> f49403i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final k6<Integer> f49404j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.q0
        private final byte[] f49405k;

        @androidx.media3.common.util.h1
        public static f c(Bundle bundle) {
            String string = bundle.getString(f49387l);
            string.getClass();
            UUID uuidFromString = UUID.fromString(string);
            Uri uri = (Uri) bundle.getParcelable(f49388m);
            String str = f49389n;
            Bundle bundle2 = Bundle.EMPTY;
            Bundle bundle3 = bundle.getBundle(str);
            if (bundle3 != null) {
                bundle2 = bundle3;
            }
            m6<String, String> m6VarB = androidx.media3.common.util.i.b(bundle2);
            boolean z10 = bundle.getBoolean(f49390o, false);
            boolean z11 = bundle.getBoolean(f49391p, false);
            boolean z12 = bundle.getBoolean(f49392q, false);
            String str2 = f49393r;
            ArrayList<Integer> arrayList = new ArrayList<>();
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str2);
            if (integerArrayList != null) {
                arrayList = integerArrayList;
            }
            k6 k6VarZ = k6.z(arrayList);
            byte[] byteArray = bundle.getByteArray(f49394s);
            a aVar = new a(uuidFromString);
            aVar.q(uri);
            aVar.p(m6VarB);
            aVar.s(z10);
            aVar.l(z12);
            aVar.u(z11);
            aVar.n(k6VarZ);
            aVar.o(byteArray);
            return aVar.j();
        }

        public a b() {
            return new a();
        }

        @androidx.annotation.q0
        public byte[] d() {
            byte[] bArr = this.f49405k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        @androidx.media3.common.util.h1
        public Bundle e() {
            Bundle bundle = new Bundle();
            bundle.putString(f49387l, this.f49395a.toString());
            Uri uri = this.f49397c;
            if (uri != null) {
                bundle.putParcelable(f49388m, uri);
            }
            if (!this.f49399e.isEmpty()) {
                bundle.putBundle(f49389n, androidx.media3.common.util.i.h(this.f49399e));
            }
            boolean z10 = this.f49400f;
            if (z10) {
                bundle.putBoolean(f49390o, z10);
            }
            boolean z11 = this.f49401g;
            if (z11) {
                bundle.putBoolean(f49391p, z11);
            }
            boolean z12 = this.f49402h;
            if (z12) {
                bundle.putBoolean(f49392q, z12);
            }
            if (!this.f49404j.isEmpty()) {
                bundle.putIntegerArrayList(f49393r, new ArrayList<>(this.f49404j));
            }
            byte[] bArr = this.f49405k;
            if (bArr != null) {
                bundle.putByteArray(f49394s, bArr);
            }
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f49395a.equals(fVar.f49395a) && Objects.equals(this.f49397c, fVar.f49397c) && Objects.equals(this.f49399e, fVar.f49399e) && this.f49400f == fVar.f49400f && this.f49402h == fVar.f49402h && this.f49401g == fVar.f49401g && this.f49404j.equals(fVar.f49404j) && Arrays.equals(this.f49405k, fVar.f49405k);
        }

        public int hashCode() {
            int iHashCode = this.f49395a.hashCode() * 31;
            Uri uri = this.f49397c;
            return Arrays.hashCode(this.f49405k) + ((this.f49404j.hashCode() + ((((((((this.f49399e.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f49400f ? 1 : 0)) * 31) + (this.f49402h ? 1 : 0)) * 31) + (this.f49401g ? 1 : 0)) * 31)) * 31);
        }

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @androidx.annotation.q0
            private UUID f49406a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.q0
            private Uri f49407b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private m6<String, String> f49408c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f49409d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f49410e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f49411f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private k6<Integer> f49412g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            @androidx.annotation.q0
            private byte[] f49413h;

            static a a(a aVar, UUID uuid) {
                aVar.f49406a = uuid;
                return aVar;
            }

            @Deprecated
            @y5.a
            private a t(@androidx.annotation.q0 UUID uuid) {
                this.f49406a = uuid;
                return this;
            }

            public f j() {
                return new f(this);
            }

            @Deprecated
            @y5.a
            @y5.l(replacement = "this.setForceSessionsForAudioAndVideoTracks(forceSessionsForAudioAndVideoTracks)")
            @androidx.media3.common.util.h1
            public a k(boolean z10) {
                m(z10);
                return this;
            }

            @y5.a
            public a l(boolean z10) {
                this.f49411f = z10;
                return this;
            }

            @y5.a
            public a m(boolean z10) {
                n(z10 ? k6.M(2, 1) : k6.I());
                return this;
            }

            @y5.a
            public a n(List<Integer> list) {
                this.f49412g = k6.z(list);
                return this;
            }

            @y5.a
            public a o(@androidx.annotation.q0 byte[] bArr) {
                this.f49413h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                return this;
            }

            @y5.a
            public a p(Map<String, String> map) {
                this.f49408c = m6.h(map);
                return this;
            }

            @y5.a
            public a q(@androidx.annotation.q0 Uri uri) {
                this.f49407b = uri;
                return this;
            }

            @y5.a
            public a r(@androidx.annotation.q0 String str) {
                this.f49407b = str == null ? null : Uri.parse(str);
                return this;
            }

            @y5.a
            public a s(boolean z10) {
                this.f49409d = z10;
                return this;
            }

            @y5.a
            public a u(boolean z10) {
                this.f49410e = z10;
                return this;
            }

            @y5.a
            public a v(UUID uuid) {
                this.f49406a = uuid;
                return this;
            }

            public a(UUID uuid) {
                this();
                this.f49406a = uuid;
            }

            @Deprecated
            private a() {
                this.f49408c = m6.r();
                this.f49410e = true;
                this.f49412g = k6.I();
            }

            private a(f fVar) {
                this.f49406a = fVar.f49395a;
                this.f49407b = fVar.f49397c;
                this.f49408c = fVar.f49399e;
                this.f49409d = fVar.f49400f;
                this.f49410e = fVar.f49401g;
                this.f49411f = fVar.f49402h;
                this.f49412g = fVar.f49404j;
                this.f49413h = fVar.f49405k;
            }
        }

        private f(a aVar) {
            com.google.common.base.j0.g0((aVar.f49411f && aVar.f49407b == null) ? false : true);
            UUID uuid = aVar.f49406a;
            uuid.getClass();
            this.f49395a = uuid;
            this.f49396b = uuid;
            this.f49397c = aVar.f49407b;
            this.f49398d = aVar.f49408c;
            this.f49399e = aVar.f49408c;
            this.f49400f = aVar.f49409d;
            this.f49402h = aVar.f49411f;
            this.f49401g = aVar.f49410e;
            this.f49403i = aVar.f49412g;
            this.f49404j = aVar.f49412g;
            this.f49405k = aVar.f49413h != null ? Arrays.copyOf(aVar.f49413h, aVar.f49413h.length) : null;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f49414f = new a().f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f49415g = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f49416h = Integer.toString(1, 36);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f49417i = Integer.toString(2, 36);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f49418j = Integer.toString(3, 36);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f49419k = Integer.toString(4, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f49420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f49421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f49422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f49423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f49424e;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f49425a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f49426b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f49427c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f49428d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f49429e;

            public g f() {
                return new g(this);
            }

            @y5.a
            public a g(long j10) {
                this.f49427c = j10;
                return this;
            }

            @y5.a
            public a h(float f10) {
                this.f49429e = f10;
                return this;
            }

            @y5.a
            public a i(long j10) {
                this.f49426b = j10;
                return this;
            }

            @y5.a
            public a j(float f10) {
                this.f49428d = f10;
                return this;
            }

            @y5.a
            public a k(long j10) {
                this.f49425a = j10;
                return this;
            }

            public a() {
                this.f49425a = z.f49203b;
                this.f49426b = z.f49203b;
                this.f49427c = z.f49203b;
                this.f49428d = -3.4028235E38f;
                this.f49429e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f49425a = gVar.f49420a;
                this.f49426b = gVar.f49421b;
                this.f49427c = gVar.f49422c;
                this.f49428d = gVar.f49423d;
                this.f49429e = gVar.f49424e;
            }
        }

        @androidx.media3.common.util.h1
        public static g b(Bundle bundle) {
            a aVar = new a();
            String str = f49415g;
            g gVar = f49414f;
            aVar.k(bundle.getLong(str, gVar.f49420a));
            aVar.i(bundle.getLong(f49416h, gVar.f49421b));
            aVar.g(bundle.getLong(f49417i, gVar.f49422c));
            aVar.j(bundle.getFloat(f49418j, gVar.f49423d));
            aVar.h(bundle.getFloat(f49419k, gVar.f49424e));
            return aVar.f();
        }

        public a a() {
            return new a();
        }

        @androidx.media3.common.util.h1
        public Bundle c() {
            Bundle bundle = new Bundle();
            long j10 = this.f49420a;
            g gVar = f49414f;
            if (j10 != gVar.f49420a) {
                bundle.putLong(f49415g, j10);
            }
            long j11 = this.f49421b;
            if (j11 != gVar.f49421b) {
                bundle.putLong(f49416h, j11);
            }
            long j12 = this.f49422c;
            if (j12 != gVar.f49422c) {
                bundle.putLong(f49417i, j12);
            }
            float f10 = this.f49423d;
            if (f10 != gVar.f49423d) {
                bundle.putFloat(f49418j, f10);
            }
            float f11 = this.f49424e;
            if (f11 != gVar.f49424e) {
                bundle.putFloat(f49419k, f11);
            }
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f49420a == gVar.f49420a && this.f49421b == gVar.f49421b && this.f49422c == gVar.f49422c && this.f49423d == gVar.f49423d && this.f49424e == gVar.f49424e;
        }

        public int hashCode() {
            long j10 = this.f49420a;
            long j11 = this.f49421b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f49422c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f49423d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f49424e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        private g(a aVar) {
            this(aVar.f49425a, aVar.f49426b, aVar.f49427c, aVar.f49428d, aVar.f49429e);
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f49420a = j10;
            this.f49421b = j11;
            this.f49422c = j12;
            this.f49423d = f10;
            this.f49424e = f11;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class h {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f49430k = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f49431l = Integer.toString(1, 36);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f49432m = Integer.toString(2, 36);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f49433n = Integer.toString(3, 36);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f49434o = Integer.toString(4, 36);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f49435p = Integer.toString(5, 36);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f49436q = Integer.toString(6, 36);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f49437r = Integer.toString(7, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f49438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f49439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final f f49440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public final b f49441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public final List<StreamKey> f49442e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.media3.common.util.h1
        public final String f49443f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final k6<k> f49444g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.media3.common.util.h1
        @Deprecated
        public final List<j> f49445h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        public final Object f49446i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public final long f49447j;

        @androidx.media3.common.util.h1
        public static h a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f49432m);
            f fVarC = bundle2 == null ? null : f.c(bundle2);
            Bundle bundle3 = bundle.getBundle(f49433n);
            b bVarB = bundle3 != null ? b.b(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f49434o);
            k6 k6VarI = parcelableArrayList == null ? k6.I() : androidx.media3.common.util.i.d(new c1(), parcelableArrayList);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f49436q);
            k6 k6VarI2 = parcelableArrayList2 == null ? k6.I() : androidx.media3.common.util.i.d(new d1(), parcelableArrayList2);
            long j10 = bundle.getLong(f49437r, z.f49203b);
            Uri uri = (Uri) bundle.getParcelable(f49430k);
            uri.getClass();
            return new h(uri, bundle.getString(f49431l), fVarC, bVarB, k6VarI, bundle.getString(f49435p), k6VarI2, null, j10);
        }

        @androidx.media3.common.util.h1
        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f49430k, this.f49438a);
            String str = this.f49439b;
            if (str != null) {
                bundle.putString(f49431l, str);
            }
            f fVar = this.f49440c;
            if (fVar != null) {
                bundle.putBundle(f49432m, fVar.e());
            }
            b bVar = this.f49441d;
            if (bVar != null) {
                bundle.putBundle(f49433n, bVar.c());
            }
            if (!this.f49442e.isEmpty()) {
                bundle.putParcelableArrayList(f49434o, androidx.media3.common.util.i.i(this.f49442e, new a1()));
            }
            String str2 = this.f49443f;
            if (str2 != null) {
                bundle.putString(f49435p, str2);
            }
            if (!this.f49444g.isEmpty()) {
                bundle.putParcelableArrayList(f49436q, androidx.media3.common.util.i.i(this.f49444g, new b1()));
            }
            long j10 = this.f49447j;
            if (j10 != z.f49203b) {
                bundle.putLong(f49437r, j10);
            }
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f49438a.equals(hVar.f49438a) && Objects.equals(this.f49439b, hVar.f49439b) && Objects.equals(this.f49440c, hVar.f49440c) && Objects.equals(this.f49441d, hVar.f49441d) && this.f49442e.equals(hVar.f49442e) && Objects.equals(this.f49443f, hVar.f49443f) && this.f49444g.equals(hVar.f49444g) && Objects.equals(this.f49446i, hVar.f49446i) && this.f49447j == hVar.f49447j;
        }

        public int hashCode() {
            int iHashCode = this.f49438a.hashCode() * 31;
            String str = this.f49439b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f49440c;
            int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            b bVar = this.f49441d;
            int iHashCode4 = (this.f49442e.hashCode() + ((iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31;
            String str2 = this.f49443f;
            int iHashCode5 = (this.f49444g.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            Object obj = this.f49446i;
            return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f49447j);
        }

        private h(Uri uri, @androidx.annotation.q0 String str, @androidx.annotation.q0 f fVar, @androidx.annotation.q0 b bVar, List<StreamKey> list, @androidx.annotation.q0 String str2, k6<k> k6Var, @androidx.annotation.q0 Object obj, long j10) {
            this.f49438a = uri;
            this.f49439b = h1.x(str);
            this.f49440c = fVar;
            this.f49441d = bVar;
            this.f49442e = list;
            this.f49443f = str2;
            this.f49444g = k6Var;
            k6.a aVarS = k6.s();
            for (int i10 = 0; i10 < k6Var.size(); i10++) {
                aVarS.j(k6Var.get(i10).a().j());
            }
            this.f49445h = aVarS.e();
            this.f49446i = obj;
            this.f49447j = j10;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static final class i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f49448d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f49449e = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f49450f = Integer.toString(1, 36);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f49451g = Integer.toString(2, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        public final Uri f49452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f49453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final Bundle f49454c;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @androidx.annotation.q0
            private Uri f49455a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.q0
            private String f49456b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @androidx.annotation.q0
            private Bundle f49457c;

            public i d() {
                return new i(this);
            }

            @y5.a
            public a e(@androidx.annotation.q0 Bundle bundle) {
                this.f49457c = bundle;
                return this;
            }

            @y5.a
            public a f(@androidx.annotation.q0 Uri uri) {
                this.f49455a = uri;
                return this;
            }

            @y5.a
            public a g(@androidx.annotation.q0 String str) {
                this.f49456b = str;
                return this;
            }

            public a() {
            }

            private a(i iVar) {
                this.f49455a = iVar.f49452a;
                this.f49456b = iVar.f49453b;
                this.f49457c = iVar.f49454c;
            }
        }

        @androidx.media3.common.util.h1
        public static i b(Bundle bundle) {
            a aVar = new a();
            aVar.f((Uri) bundle.getParcelable(f49449e));
            aVar.g(bundle.getString(f49450f));
            aVar.e(androidx.media3.common.util.r1.D(bundle.getBundle(f49451g)));
            return aVar.d();
        }

        public a a() {
            return new a();
        }

        @androidx.media3.common.util.h1
        public Bundle c() {
            Bundle bundle = new Bundle();
            Uri uri = this.f49452a;
            if (uri != null) {
                bundle.putParcelable(f49449e, uri);
            }
            String str = this.f49453b;
            if (str != null) {
                bundle.putString(f49450f, str);
            }
            Bundle bundle2 = this.f49454c;
            if (bundle2 != null) {
                bundle.putBundle(f49451g, bundle2);
            }
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.f49452a, iVar.f49452a) && Objects.equals(this.f49453b, iVar.f49453b)) {
                if ((this.f49454c == null) == (iVar.f49454c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f49452a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f49453b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f49454c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f49452a = aVar.f49455a;
            this.f49453b = aVar.f49456b;
            this.f49454c = aVar.f49457c;
        }
    }

    /* JADX INFO: compiled from: MediaItem.java */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final class j extends k {
        @androidx.media3.common.util.h1
        @Deprecated
        public j(Uri uri, String str, @androidx.annotation.q0 String str2) {
            this(uri, str, str2, 0);
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public j(Uri uri, String str, @androidx.annotation.q0 String str2, int i10) {
            this(uri, str, str2, i10, 0, null);
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public j(Uri uri, String str, @androidx.annotation.q0 String str2, int i10, int i11, @androidx.annotation.q0 String str3) {
            super(uri, str, str2, i10, i11, str3, null);
        }

        private j(k.a aVar) {
            super(aVar);
        }

        j(k.a aVar, a aVar2) {
            super(aVar);
        }
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public static z0 b(Bundle bundle) {
        return c(bundle, 9);
    }

    @androidx.media3.common.util.h1
    public static z0 c(Bundle bundle, int i10) {
        String string = bundle.getString(f49330k, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f49331l);
        g gVarB = bundle2 == null ? g.f49414f : g.b(bundle2);
        Bundle bundle3 = bundle.getBundle(f49332m);
        f1 f1VarD = bundle3 == null ? f1.Z0 : f1.d(bundle3, i10);
        Bundle bundle4 = bundle.getBundle(f49333n);
        e eVarB = bundle4 == null ? e.f49386r : d.b(bundle4);
        Bundle bundle5 = bundle.getBundle(f49334o);
        i iVarB = bundle5 == null ? i.f49448d : i.b(bundle5);
        Bundle bundle6 = bundle.getBundle(f49335p);
        return new z0(string, eVarB, bundle6 == null ? null : h.a(bundle6), gVarB, f1VarD, iVarB);
    }

    public static z0 d(Uri uri) {
        c cVar = new c();
        cVar.M(uri);
        return cVar.a();
    }

    public static z0 e(String str) {
        c cVar = new c();
        cVar.N(str);
        return cVar.a();
    }

    @androidx.media3.common.util.h1
    private Bundle h(boolean z10, int i10) {
        h hVar;
        Bundle bundle = new Bundle();
        if (!this.f49336a.equals("")) {
            bundle.putString(f49330k, this.f49336a);
        }
        if (!this.f49339d.equals(g.f49414f)) {
            bundle.putBundle(f49331l, this.f49339d.c());
        }
        if (!this.f49340e.equals(f1.Z0)) {
            bundle.putBundle(f49332m, this.f49340e.h(i10));
        }
        if (!this.f49341f.equals(d.f49363i)) {
            bundle.putBundle(f49333n, this.f49341f.c());
        }
        if (!this.f49343h.equals(i.f49448d)) {
            bundle.putBundle(f49334o, this.f49343h.c());
        }
        if (z10 && (hVar = this.f49337b) != null) {
            bundle.putBundle(f49335p, hVar.b());
        }
        return bundle;
    }

    public c a() {
        return new c();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Objects.equals(this.f49336a, z0Var.f49336a) && this.f49341f.equals(z0Var.f49341f) && Objects.equals(this.f49337b, z0Var.f49337b) && Objects.equals(this.f49339d, z0Var.f49339d) && Objects.equals(this.f49340e, z0Var.f49340e) && Objects.equals(this.f49343h, z0Var.f49343h);
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public Bundle f() {
        return h(false, 9);
    }

    @androidx.media3.common.util.h1
    public Bundle g(int i10) {
        return h(false, i10);
    }

    public int hashCode() {
        int iHashCode = this.f49336a.hashCode() * 31;
        h hVar = this.f49337b;
        return this.f49343h.hashCode() + ((this.f49340e.hashCode() + ((this.f49341f.hashCode() + ((this.f49339d.hashCode() + ((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public Bundle i() {
        return h(true, 9);
    }

    @androidx.media3.common.util.h1
    public Bundle j(int i10) {
        return h(true, i10);
    }

    /* JADX INFO: compiled from: MediaItem.java */
    public static class k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f49458h = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f49459i = Integer.toString(1, 36);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f49460j = Integer.toString(2, 36);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f49461k = Integer.toString(3, 36);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f49462l = Integer.toString(4, 36);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f49463m = Integer.toString(5, 36);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f49464n = Integer.toString(6, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f49465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f49466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f49467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f49469e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f49470f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f49471g;

        /* JADX INFO: compiled from: MediaItem.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f49472a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.q0
            private String f49473b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @androidx.annotation.q0
            private String f49474c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f49475d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f49476e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @androidx.annotation.q0
            private String f49477f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @androidx.annotation.q0
            private String f49478g;

            /* JADX INFO: Access modifiers changed from: private */
            public j j() {
                return new j(this, null);
            }

            public k i() {
                return new k(this);
            }

            @y5.a
            public a k(@androidx.annotation.q0 String str) {
                this.f49478g = str;
                return this;
            }

            @y5.a
            public a l(@androidx.annotation.q0 String str) {
                this.f49477f = str;
                return this;
            }

            @y5.a
            public a m(@androidx.annotation.q0 String str) {
                this.f49474c = str;
                return this;
            }

            @y5.a
            public a n(@androidx.annotation.q0 String str) {
                this.f49473b = h1.x(str);
                return this;
            }

            @y5.a
            public a o(int i10) {
                this.f49476e = i10;
                return this;
            }

            @y5.a
            public a p(int i10) {
                this.f49475d = i10;
                return this;
            }

            @y5.a
            public a q(Uri uri) {
                this.f49472a = uri;
                return this;
            }

            public a(Uri uri) {
                this.f49472a = uri;
            }

            private a(k kVar) {
                this.f49472a = kVar.f49465a;
                this.f49473b = kVar.f49466b;
                this.f49474c = kVar.f49467c;
                this.f49475d = kVar.f49468d;
                this.f49476e = kVar.f49469e;
                this.f49477f = kVar.f49470f;
                this.f49478g = kVar.f49471g;
            }
        }

        @androidx.media3.common.util.h1
        public static k b(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(f49458h);
            uri.getClass();
            String string = bundle.getString(f49459i);
            String string2 = bundle.getString(f49460j);
            int i10 = bundle.getInt(f49461k, 0);
            int i11 = bundle.getInt(f49462l, 0);
            String string3 = bundle.getString(f49463m);
            String string4 = bundle.getString(f49464n);
            a aVar = new a(uri);
            aVar.n(string);
            aVar.m(string2);
            aVar.p(i10);
            aVar.o(i11);
            aVar.l(string3);
            aVar.k(string4);
            return aVar.i();
        }

        public a a() {
            return new a();
        }

        @androidx.media3.common.util.h1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f49458h, this.f49465a);
            String str = this.f49466b;
            if (str != null) {
                bundle.putString(f49459i, str);
            }
            String str2 = this.f49467c;
            if (str2 != null) {
                bundle.putString(f49460j, str2);
            }
            int i10 = this.f49468d;
            if (i10 != 0) {
                bundle.putInt(f49461k, i10);
            }
            int i11 = this.f49469e;
            if (i11 != 0) {
                bundle.putInt(f49462l, i11);
            }
            String str3 = this.f49470f;
            if (str3 != null) {
                bundle.putString(f49463m, str3);
            }
            String str4 = this.f49471g;
            if (str4 != null) {
                bundle.putString(f49464n, str4);
            }
            return bundle;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f49465a.equals(kVar.f49465a) && Objects.equals(this.f49466b, kVar.f49466b) && Objects.equals(this.f49467c, kVar.f49467c) && this.f49468d == kVar.f49468d && this.f49469e == kVar.f49469e && Objects.equals(this.f49470f, kVar.f49470f) && Objects.equals(this.f49471g, kVar.f49471g);
        }

        public int hashCode() {
            int iHashCode = this.f49465a.hashCode() * 31;
            String str = this.f49466b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f49467c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f49468d) * 31) + this.f49469e) * 31;
            String str3 = this.f49470f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f49471g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(Uri uri, String str, @androidx.annotation.q0 String str2, int i10, int i11, @androidx.annotation.q0 String str3, @androidx.annotation.q0 String str4) {
            this.f49465a = uri;
            this.f49466b = h1.x(str);
            this.f49467c = str2;
            this.f49468d = i10;
            this.f49469e = i11;
            this.f49470f = str3;
            this.f49471g = str4;
        }

        private k(a aVar) {
            this.f49465a = aVar.f49472a;
            this.f49466b = aVar.f49473b;
            this.f49467c = aVar.f49474c;
            this.f49468d = aVar.f49475d;
            this.f49469e = aVar.f49476e;
            this.f49470f = aVar.f49477f;
            this.f49471g = aVar.f49478g;
        }
    }

    private z0(String str, e eVar, @androidx.annotation.q0 h hVar, g gVar, f1 f1Var, i iVar) {
        this.f49336a = str;
        this.f49337b = hVar;
        this.f49338c = hVar;
        this.f49339d = gVar;
        this.f49340e = f1Var;
        this.f49341f = eVar;
        this.f49342g = eVar;
        this.f49343h = iVar;
    }
}