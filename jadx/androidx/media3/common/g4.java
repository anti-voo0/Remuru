package androidx.media3.common;

import android.graphics.Rect;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.f1;
import androidx.media3.common.g1;
import androidx.media3.common.g4;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.util.b0;
import androidx.media3.common.x4;
import androidx.media3.common.z0;
import com.google.common.collect.k6;
import com.google.common.collect.y9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SimpleBasePlayer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class g4 extends n {

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private static final long f47992n1 = 1000;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private final androidx.media3.common.util.b0<m1.g> f47993g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private final Looper f47994h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private final androidx.media3.common.util.x f47995i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private final Set<com.google.common.util.concurrent.t1<?>> f47996j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final o4.b f47997k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private h f47998l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private boolean f47999m1;

    /* JADX INFO: compiled from: SimpleBasePlayer.java */
    public static final class b implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f48000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f48001c = z.f49203b;

        public b(g gVar) {
            this.f48000b = gVar;
        }

        public void e(long j10) {
            this.f48001c = j10;
        }

        @Override // androidx.media3.common.g4.g
        public long get() {
            long j10 = this.f48001c;
            return j10 != z.f49203b ? j10 : this.f48000b.get();
        }
    }

    /* JADX INFO: compiled from: SimpleBasePlayer.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f48002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x4 f48003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z0 f48004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public final f1 f48005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        public final Object f48006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        public final z0.g f48007f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f48008g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f48009h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f48010i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f48011j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f48012k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final long f48013l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final long f48014m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final long f48015n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f48016o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final k6<d> f48017p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final long[] f48018q;

        /* JADX INFO: compiled from: SimpleBasePlayer.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Object f48019a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private x4 f48020b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private z0 f48021c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @androidx.annotation.q0
            private f1 f48022d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @androidx.annotation.q0
            private Object f48023e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @androidx.annotation.q0
            private z0.g f48024f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private long f48025g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private long f48026h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private long f48027i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f48028j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f48029k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private long f48030l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private long f48031m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private long f48032n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private boolean f48033o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private k6<d> f48034p;

            @y5.a
            public a A(@androidx.annotation.q0 f1 f1Var) {
                this.f48022d = f1Var;
                return this;
            }

            @y5.a
            public a B(List<d> list) {
                int size = list.size();
                int i10 = 0;
                while (i10 < size - 1) {
                    com.google.common.base.j0.e(list.get(i10).f48036b != z.f49203b, "Periods other than last need a duration");
                    int i11 = i10 + 1;
                    for (int i12 = i11; i12 < size; i12++) {
                        com.google.common.base.j0.e(!list.get(i10).f48035a.equals(list.get(i12).f48035a), "Duplicate PeriodData UIDs in period list");
                    }
                    i10 = i11;
                }
                this.f48034p = k6.z(list);
                return this;
            }

            @y5.a
            public a C(long j10) {
                com.google.common.base.j0.d(j10 >= 0);
                this.f48032n = j10;
                return this;
            }

            @y5.a
            public a D(long j10) {
                this.f48025g = j10;
                return this;
            }

            @y5.a
            public a E(x4 x4Var) {
                this.f48020b = x4Var;
                return this;
            }

            @y5.a
            public a F(Object obj) {
                this.f48019a = obj;
                return this;
            }

            @y5.a
            public a G(long j10) {
                this.f48026h = j10;
                return this;
            }

            public c q() {
                return new c(this);
            }

            @y5.a
            public a r(long j10) {
                com.google.common.base.j0.d(j10 >= 0);
                this.f48030l = j10;
                return this;
            }

            @y5.a
            public a s(long j10) {
                com.google.common.base.j0.d(j10 == z.f49203b || j10 >= 0);
                this.f48031m = j10;
                return this;
            }

            @y5.a
            public a t(long j10) {
                this.f48027i = j10;
                return this;
            }

            @y5.a
            public a u(boolean z10) {
                this.f48029k = z10;
                return this;
            }

            @y5.a
            public a v(boolean z10) {
                this.f48033o = z10;
                return this;
            }

            @y5.a
            public a w(boolean z10) {
                this.f48028j = z10;
                return this;
            }

            @y5.a
            public a x(@androidx.annotation.q0 z0.g gVar) {
                this.f48024f = gVar;
                return this;
            }

            @y5.a
            public a y(@androidx.annotation.q0 Object obj) {
                this.f48023e = obj;
                return this;
            }

            @y5.a
            public a z(z0 z0Var) {
                this.f48021c = z0Var;
                return this;
            }

            public a(Object obj) {
                this.f48019a = obj;
                this.f48020b = x4.f49176b;
                this.f48021c = z0.f49329j;
                this.f48022d = null;
                this.f48023e = null;
                this.f48024f = null;
                this.f48025g = z.f49203b;
                this.f48026h = z.f49203b;
                this.f48027i = z.f49203b;
                this.f48028j = false;
                this.f48029k = false;
                this.f48030l = 0L;
                this.f48031m = z.f49203b;
                this.f48032n = 0L;
                this.f48033o = false;
                this.f48034p = k6.I();
            }

            private a(c cVar) {
                this.f48019a = cVar.f48002a;
                this.f48020b = cVar.f48003b;
                this.f48021c = cVar.f48004c;
                this.f48022d = cVar.f48005d;
                this.f48023e = cVar.f48006e;
                this.f48024f = cVar.f48007f;
                this.f48025g = cVar.f48008g;
                this.f48026h = cVar.f48009h;
                this.f48027i = cVar.f48010i;
                this.f48028j = cVar.f48011j;
                this.f48029k = cVar.f48012k;
                this.f48030l = cVar.f48013l;
                this.f48031m = cVar.f48014m;
                this.f48032n = cVar.f48015n;
                this.f48033o = cVar.f48016o;
                this.f48034p = cVar.f48017p;
            }
        }

        static /* synthetic */ o4.d c(c cVar, int i10, o4.d dVar) {
            cVar.i(i10, dVar);
            return dVar;
        }

        static /* synthetic */ o4.b d(c cVar, int i10, int i11, o4.b bVar) {
            cVar.g(i10, i11, bVar);
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(h hVar, int i10, o4.b bVar, o4.d dVar) {
            boolean z10 = g4.n4(hVar) == i10;
            hVar.A.w(i10, dVar);
            k6.a aVarS = k6.s();
            for (int i11 = dVar.f48533n; i11 <= dVar.f48534o; i11++) {
                hVar.A.n(i11, bVar, true);
                Object obj = bVar.f48500b;
                obj.getClass();
                d.a aVar = new d.a(obj);
                aVar.f(bVar.f48505g);
                aVar.g(bVar.f48502d);
                aVar.h(bVar.f48504f);
                aVarS.j(aVar.e());
            }
            a aVar2 = new a(dVar.f48520a);
            aVar2.r(dVar.f48531l);
            aVar2.s(dVar.f48532m);
            aVar2.t(dVar.f48526g);
            aVar2.u(dVar.f48528i);
            aVar2.v(dVar.f48530k);
            aVar2.w(dVar.f48527h);
            aVar2.x(dVar.f48529j);
            aVar2.y(dVar.f48523d);
            aVar2.z(dVar.f48522c);
            aVar2.A(z10 ? hVar.C : null);
            aVar2.B(aVarS.e());
            aVar2.C(dVar.f48535p);
            aVar2.D(dVar.f48524e);
            aVar2.E(z10 ? hVar.B : x4.f49176b);
            aVar2.G(dVar.f48525f);
            return aVar2.q();
        }

        private o4.b g(int i10, int i11, o4.b bVar) {
            if (this.f48017p.isEmpty()) {
                Object obj = this.f48002a;
                long j10 = this.f48015n;
                bVar.x(obj, obj, i10, j10 + this.f48014m, -j10, androidx.media3.common.b.f47785l, this.f48016o);
                return bVar;
            }
            d dVar = this.f48017p.get(i11);
            Object obj2 = dVar.f48035a;
            bVar.x(obj2, Pair.create(this.f48002a, obj2), i10, dVar.f48036b, this.f48018q[i11], dVar.f48037c, dVar.f48038d);
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object h(int i10) {
            if (this.f48017p.isEmpty()) {
                return this.f48002a;
            }
            return Pair.create(this.f48002a, this.f48017p.get(i10).f48035a);
        }

        private o4.d i(int i10, o4.d dVar) {
            int size;
            boolean z10;
            if (this.f48017p.isEmpty()) {
                size = 1;
                z10 = true;
            } else {
                size = this.f48017p.size();
                z10 = true;
            }
            dVar.k(this.f48002a, this.f48004c, this.f48006e, this.f48008g, this.f48009h, this.f48010i, this.f48011j, this.f48012k, this.f48007f, this.f48013l, this.f48014m, i10, (i10 + size) - 1, this.f48015n);
            dVar.f48530k = this.f48016o;
            return dVar;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f48002a.equals(cVar.f48002a) && this.f48003b.equals(cVar.f48003b) && this.f48004c.equals(cVar.f48004c) && Objects.equals(this.f48005d, cVar.f48005d) && Objects.equals(this.f48006e, cVar.f48006e) && Objects.equals(this.f48007f, cVar.f48007f) && this.f48008g == cVar.f48008g && this.f48009h == cVar.f48009h && this.f48010i == cVar.f48010i && this.f48011j == cVar.f48011j && this.f48012k == cVar.f48012k && this.f48013l == cVar.f48013l && this.f48014m == cVar.f48014m && this.f48015n == cVar.f48015n && this.f48016o == cVar.f48016o && this.f48017p.equals(cVar.f48017p);
        }

        public a f() {
            return new a();
        }

        public int hashCode() {
            int iHashCode = (this.f48004c.hashCode() + ((this.f48003b.hashCode() + ((this.f48002a.hashCode() + 217) * 31)) * 31)) * 31;
            f1 f1Var = this.f48005d;
            int iHashCode2 = (iHashCode + (f1Var == null ? 0 : f1Var.hashCode())) * 31;
            Object obj = this.f48006e;
            int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
            z0.g gVar = this.f48007f;
            int iHashCode4 = gVar != null ? gVar.hashCode() : 0;
            long j10 = this.f48008g;
            int i10 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f48009h;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f48010i;
            int i12 = (((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f48011j ? 1 : 0)) * 31) + (this.f48012k ? 1 : 0)) * 31;
            long j13 = this.f48013l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f48014m;
            int i14 = (i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
            long j15 = this.f48015n;
            return this.f48017p.hashCode() + ((((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + (this.f48016o ? 1 : 0)) * 31);
        }

        private c(a aVar) {
            int i10 = 0;
            if (aVar.f48024f == null) {
                com.google.common.base.j0.e(aVar.f48025g == z.f49203b, "presentationStartTimeMs can only be set if liveConfiguration != null");
                com.google.common.base.j0.e(aVar.f48026h == z.f49203b, "windowStartTimeMs can only be set if liveConfiguration != null");
                com.google.common.base.j0.e(aVar.f48027i == z.f49203b, "elapsedRealtimeEpochOffsetMs can only be set if liveConfiguration != null");
            } else if (aVar.f48025g != z.f49203b && aVar.f48026h != z.f49203b) {
                com.google.common.base.j0.e(aVar.f48026h >= aVar.f48025g, "windowStartTimeMs can't be less than presentationStartTimeMs");
            }
            int size = aVar.f48034p.size();
            if (aVar.f48031m != z.f49203b) {
                com.google.common.base.j0.e(aVar.f48030l <= aVar.f48031m, "defaultPositionUs can't be greater than durationUs");
            }
            this.f48002a = aVar.f48019a;
            this.f48003b = aVar.f48020b;
            this.f48004c = aVar.f48021c;
            this.f48005d = aVar.f48022d;
            this.f48006e = aVar.f48023e;
            this.f48007f = aVar.f48024f;
            this.f48008g = aVar.f48025g;
            this.f48009h = aVar.f48026h;
            this.f48010i = aVar.f48027i;
            this.f48011j = aVar.f48028j;
            this.f48012k = aVar.f48029k;
            this.f48013l = aVar.f48030l;
            this.f48014m = aVar.f48031m;
            long j10 = aVar.f48032n;
            this.f48015n = j10;
            this.f48016o = aVar.f48033o;
            k6<d> k6Var = aVar.f48034p;
            this.f48017p = k6Var;
            long[] jArr = new long[k6Var.size()];
            this.f48018q = jArr;
            if (k6Var.isEmpty()) {
                return;
            }
            jArr[0] = -j10;
            while (i10 < size - 1) {
                long[] jArr2 = this.f48018q;
                int i11 = i10 + 1;
                jArr2[i11] = jArr2[i10] + this.f48017p.get(i10).f48036b;
                i10 = i11;
            }
        }
    }

    /* JADX INFO: compiled from: SimpleBasePlayer.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f48035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f48036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.common.b f48037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f48038d;

        /* JADX INFO: compiled from: SimpleBasePlayer.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Object f48039a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f48040b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private androidx.media3.common.b f48041c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f48042d;

            public d e() {
                return new d(this);
            }

            @y5.a
            public a f(androidx.media3.common.b bVar) {
                this.f48041c = bVar;
                return this;
            }

            @y5.a
            public a g(long j10) {
                com.google.common.base.j0.d(j10 == z.f49203b || j10 >= 0);
                this.f48040b = j10;
                return this;
            }

            @y5.a
            public a h(boolean z10) {
                this.f48042d = z10;
                return this;
            }

            @y5.a
            public a i(Object obj) {
                this.f48039a = obj;
                return this;
            }

            public a(Object obj) {
                this.f48039a = obj;
                this.f48040b = 0L;
                this.f48041c = androidx.media3.common.b.f47785l;
                this.f48042d = false;
            }

            private a(d dVar) {
                this.f48039a = dVar.f48035a;
                this.f48040b = dVar.f48036b;
                this.f48041c = dVar.f48037c;
                this.f48042d = dVar.f48038d;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f48035a.equals(dVar.f48035a) && this.f48036b == dVar.f48036b && this.f48037c.equals(dVar.f48037c) && this.f48038d == dVar.f48038d;
        }

        public int hashCode() {
            int iHashCode = (this.f48035a.hashCode() + 217) * 31;
            long j10 = this.f48036b;
            return ((this.f48037c.hashCode() + ((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31) + (this.f48038d ? 1 : 0);
        }

        private d(a aVar) {
            this.f48035a = aVar.f48039a;
            this.f48036b = aVar.f48040b;
            this.f48037c = aVar.f48041c;
            this.f48038d = aVar.f48042d;
        }
    }

    /* JADX INFO: compiled from: SimpleBasePlayer.java */
    private static final class e {
        private e() {
        }

        e(a aVar) {
        }
    }

    /* JADX INFO: compiled from: SimpleBasePlayer.java */
    private static final class f extends o4 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final k6<c> f48043e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f48044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f48045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final HashMap<Object, Integer> f48046h;

        public f(List<c> list) {
            int size = list.size();
            this.f48043e = k6.z(list);
            this.f48044f = new int[size];
            int iE = 0;
            for (int i10 = 0; i10 < size; i10++) {
                c cVar = list.get(i10);
                this.f48044f[i10] = iE;
                iE += E(cVar);
            }
            this.f48045g = new int[iE];
            this.f48046h = new HashMap<>();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                c cVar2 = list.get(i12);
                for (int i13 = 0; i13 < E(cVar2); i13++) {
                    this.f48046h.put(cVar2.h(i13), Integer.valueOf(i11));
                    this.f48045g[i11] = i12;
                    i11++;
                }
            }
        }

        private static int E(c cVar) {
            if (cVar.f48017p.isEmpty()) {
                return 1;
            }
            return cVar.f48017p.size();
        }

        @Override // androidx.media3.common.o4
        public int h(boolean z10) {
            return super.h(z10);
        }

        @Override // androidx.media3.common.o4
        public int i(Object obj) {
            Integer num = this.f48046h.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.common.o4
        public int j(boolean z10) {
            return super.j(z10);
        }

        @Override // androidx.media3.common.o4
        public int l(int i10, int i11, boolean z10) {
            return super.l(i10, i11, z10);
        }

        @Override // androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            int i11 = this.f48045g[i10];
            c.d(this.f48043e.get(i11), i11, i10 - this.f48044f[i11], bVar);
            return bVar;
        }

        @Override // androidx.media3.common.o4
        public o4.b o(Object obj, o4.b bVar) {
            Integer num = this.f48046h.get(obj);
            num.getClass();
            n(num.intValue(), bVar, true);
            return bVar;
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return this.f48045g.length;
        }

        @Override // androidx.media3.common.o4
        public int u(int i10, int i11, boolean z10) {
            return super.u(i10, i11, z10);
        }

        @Override // androidx.media3.common.o4
        public Object v(int i10) {
            int i11 = this.f48045g[i10];
            return this.f48043e.get(i11).h(i10 - this.f48044f[i11]);
        }

        @Override // androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            c.c(this.f48043e.get(i10), this.f48044f[i10], dVar);
            return dVar;
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return this.f48043e.size();
        }
    }

    /* JADX INFO: compiled from: SimpleBasePlayer.java */
    public interface g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f48047a = new i4(0);

        static /* synthetic */ long a(long j10) {
            return j10;
        }

        static g b(final long j10, final float f10) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            return new g() { // from class: androidx.media3.common.h4
                @Override // androidx.media3.common.g4.g
                public final long get() {
                    return g4.g.c(j10, jElapsedRealtime, f10);
                }
            };
        }

        static /* synthetic */ long c(long j10, long j11, float f10) {
            return j10 + ((long) ((SystemClock.elapsedRealtime() - j11) * f10));
        }

        static g d(long j10) {
            return new i4(j10);
        }

        long get();
    }

    /* JADX INFO: compiled from: SimpleBasePlayer.java */
    public static final class h {
        public final o4 A;
        public final x4 B;
        public final f1 C;
        public final f1 D;
        public final int E;
        public final int F;
        public final int G;
        public final g H;
        public final g I;
        public final g J;
        public final g K;
        public final g L;
        public final boolean M;
        public final int N;
        public final long O;
        private final boolean P;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m1.c f48048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f48049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f48050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f48051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f48052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        public final PlaybackException f48053f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f48054g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f48055h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f48056i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f48057j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f48058k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final long f48059l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final l1 f48060m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final t4 f48061n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final androidx.media3.common.h f48062o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f48063p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @androidx.annotation.x(from = 0.0d, to = 1.0d)
        public final float f48064q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @androidx.annotation.x(from = 0.0d, to = 1.0d)
        public final float f48065r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final b5 f48066s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final androidx.media3.common.text.e f48067t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final e0 f48068u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        public final int f48069v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final boolean f48070w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final androidx.media3.common.util.v0 f48071x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final boolean f48072y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final g1 f48073z;

        /* JADX INFO: compiled from: SimpleBasePlayer.java */
        public static final class a {

            @androidx.annotation.q0
            private k6<c> A;
            private o4 B;

            @androidx.annotation.q0
            private x4 C;

            @androidx.annotation.q0
            private f1 D;
            private f1 E;
            private int F;
            private int G;
            private int H;

            @androidx.annotation.q0
            private Long I;
            private g J;

            @androidx.annotation.q0
            private Long K;
            private g L;
            private g M;
            private g N;
            private g O;
            private boolean P;
            private int Q;
            private long R;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private m1.c f48074a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f48075b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f48076c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f48077d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f48078e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @androidx.annotation.q0
            private PlaybackException f48079f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f48080g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f48081h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f48082i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private long f48083j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private long f48084k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private long f48085l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private l1 f48086m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private t4 f48087n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private androidx.media3.common.h f48088o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f48089p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private float f48090q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private float f48091r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private b5 f48092s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private androidx.media3.common.text.e f48093t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private e0 f48094u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private int f48095v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private boolean f48096w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private androidx.media3.common.util.v0 f48097x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private boolean f48098y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private g1 f48099z;

            @y5.a
            public a A0(g1 g1Var) {
                this.f48099z = g1Var;
                return this;
            }

            @y5.a
            public a B0(g gVar) {
                this.O = gVar;
                return this;
            }

            @y5.a
            public a C0(t4 t4Var) {
                this.f48087n = t4Var;
                return this;
            }

            @y5.a
            public a D0(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
                com.google.common.base.j0.d(f10 >= 0.0f && f10 <= 1.0f);
                this.f48091r = f10;
                return this;
            }

            @y5.a
            public a E0(b5 b5Var) {
                this.f48092s = b5Var;
                return this;
            }

            @y5.a
            public a F0(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
                com.google.common.base.j0.d(f10 >= 0.0f && f10 <= 1.0f);
                this.f48091r = f10 != 0.0f ? f10 : this.f48090q;
                this.f48090q = f10;
                return this;
            }

            public h S() {
                return new h(this);
            }

            @y5.a
            public a T() {
                this.P = false;
                return this;
            }

            @y5.a
            public a U(g gVar) {
                this.N = gVar;
                return this;
            }

            @y5.a
            public a V(long j10) {
                this.K = Long.valueOf(j10);
                return this;
            }

            @y5.a
            public a W(g gVar) {
                this.K = null;
                this.L = gVar;
                return this;
            }

            @y5.a
            public a X(androidx.media3.common.h hVar) {
                this.f48088o = hVar;
                return this;
            }

            @y5.a
            public a Y(int i10) {
                this.f48089p = i10;
                return this;
            }

            @y5.a
            public a Z(m1.c cVar) {
                this.f48074a = cVar;
                return this;
            }

            @y5.a
            public a a0(g gVar) {
                this.M = gVar;
                return this;
            }

            @y5.a
            public a b0(long j10) {
                this.I = Long.valueOf(j10);
                return this;
            }

            @y5.a
            public a c0(g gVar) {
                this.I = null;
                this.J = gVar;
                return this;
            }

            @y5.a
            public a d0(int i10, int i11) {
                com.google.common.base.j0.d((i10 == -1) == (i11 == -1));
                this.G = i10;
                this.H = i11;
                return this;
            }

            @y5.a
            public a e0(androidx.media3.common.text.e eVar) {
                this.f48093t = eVar;
                return this;
            }

            @y5.a
            public a f0(int i10) {
                this.F = i10;
                return this;
            }

            @y5.a
            public a g0(e0 e0Var) {
                this.f48094u = e0Var;
                return this;
            }

            @y5.a
            public a h0(@androidx.annotation.g0(from = 0) int i10) {
                com.google.common.base.j0.d(i10 >= 0);
                this.f48095v = i10;
                return this;
            }

            @y5.a
            public a i0(boolean z10) {
                this.f48096w = z10;
                return this;
            }

            @y5.a
            public a j0(boolean z10) {
                this.f48082i = z10;
                return this;
            }

            @y5.a
            public a k0(long j10) {
                this.f48085l = j10;
                return this;
            }

            @y5.a
            public a l0(boolean z10) {
                this.f48098y = z10;
                return this;
            }

            @y5.a
            public a m0(boolean z10, int i10) {
                this.f48075b = z10;
                this.f48076c = i10;
                return this;
            }

            @y5.a
            public a n0(l1 l1Var) {
                this.f48086m = l1Var;
                return this;
            }

            @y5.a
            public a o0(int i10) {
                this.f48077d = i10;
                return this;
            }

            @y5.a
            public a p0(int i10) {
                this.f48078e = i10;
                return this;
            }

            @y5.a
            public a q0(@androidx.annotation.q0 PlaybackException playbackException) {
                this.f48079f = playbackException;
                return this;
            }

            @y5.a
            public a r0(o4 o4Var, x4 x4Var, @androidx.annotation.q0 f1 f1Var) {
                this.A = null;
                this.B = o4Var;
                this.C = x4Var;
                this.D = f1Var;
                return this;
            }

            @y5.a
            public a s0(List<c> list) {
                HashSet hashSet = new HashSet();
                for (int i10 = 0; i10 < list.size(); i10++) {
                    com.google.common.base.j0.e(hashSet.add(list.get(i10).f48002a), "Duplicate MediaItemData UID in playlist");
                }
                this.A = k6.z(list);
                this.B = new f(this.A);
                this.C = null;
                this.D = null;
                return this;
            }

            @y5.a
            public a t0(f1 f1Var) {
                this.E = f1Var;
                return this;
            }

            @y5.a
            public a u0(int i10, long j10) {
                this.P = true;
                this.Q = i10;
                this.R = j10;
                return this;
            }

            @y5.a
            public a v0(int i10) {
                this.f48080g = i10;
                return this;
            }

            @y5.a
            public a w0(long j10) {
                this.f48083j = j10;
                return this;
            }

            @y5.a
            public a x0(long j10) {
                this.f48084k = j10;
                return this;
            }

            @y5.a
            public a y0(boolean z10) {
                this.f48081h = z10;
                return this;
            }

            @y5.a
            public a z0(androidx.media3.common.util.v0 v0Var) {
                this.f48097x = v0Var;
                return this;
            }

            public a() {
                this.f48074a = m1.c.f48417b;
                this.f48075b = false;
                this.f48076c = 1;
                this.f48077d = 1;
                this.f48078e = 0;
                this.f48079f = null;
                this.f48080g = 0;
                this.f48081h = false;
                this.f48082i = false;
                this.f48083j = 5000L;
                this.f48084k = 15000L;
                this.f48085l = z.f49266n2;
                this.f48086m = l1.f48271d;
                this.f48087n = t4.J;
                this.f48088o = androidx.media3.common.h.f48100i;
                this.f48089p = 0;
                this.f48090q = 1.0f;
                this.f48091r = 1.0f;
                this.f48092s = b5.f47838h;
                this.f48093t = androidx.media3.common.text.e.f48734d;
                this.f48094u = e0.f47856g;
                this.f48095v = 0;
                this.f48096w = false;
                this.f48097x = androidx.media3.common.util.v0.f49064c;
                this.f48098y = false;
                long j10 = z.f49203b;
                this.f48099z = new g1(z.f49203b, new g1.a[0]);
                this.A = k6.I();
                this.B = o4.f48490a;
                this.C = null;
                this.D = null;
                this.E = f1.Z0;
                this.F = -1;
                this.G = -1;
                this.H = -1;
                this.I = null;
                this.J = new i4(j10);
                this.K = null;
                g gVar = g.f48047a;
                this.L = gVar;
                this.M = new i4(j10);
                this.N = gVar;
                this.O = gVar;
                this.P = false;
                this.Q = 5;
                this.R = 0L;
            }

            private a(h hVar) {
                this.f48074a = hVar.f48048a;
                this.f48075b = hVar.f48049b;
                this.f48076c = hVar.f48050c;
                this.f48077d = hVar.f48051d;
                this.f48078e = hVar.f48052e;
                this.f48079f = hVar.f48053f;
                this.f48080g = hVar.f48054g;
                this.f48081h = hVar.f48055h;
                this.f48082i = hVar.f48056i;
                this.f48083j = hVar.f48057j;
                this.f48084k = hVar.f48058k;
                this.f48085l = hVar.f48059l;
                this.f48086m = hVar.f48060m;
                this.f48087n = hVar.f48061n;
                this.f48088o = hVar.f48062o;
                this.f48089p = hVar.f48063p;
                this.f48090q = hVar.f48064q;
                this.f48091r = hVar.f48065r;
                this.f48092s = hVar.f48066s;
                this.f48093t = hVar.f48067t;
                this.f48094u = hVar.f48068u;
                this.f48095v = hVar.f48069v;
                this.f48096w = hVar.f48070w;
                this.f48097x = hVar.f48071x;
                this.f48098y = hVar.f48072y;
                this.f48099z = hVar.f48073z;
                o4 o4Var = hVar.A;
                this.B = o4Var;
                if (o4Var instanceof f) {
                    this.A = ((f) o4Var).f48043e;
                } else {
                    this.C = hVar.B;
                    this.D = hVar.P ? null : hVar.C;
                }
                this.E = hVar.D;
                this.F = hVar.E;
                this.G = hVar.F;
                this.H = hVar.G;
                this.I = null;
                this.J = hVar.H;
                this.K = null;
                this.L = hVar.I;
                this.M = hVar.J;
                this.N = hVar.K;
                this.O = hVar.L;
                this.P = hVar.M;
                this.Q = hVar.N;
                this.R = hVar.O;
            }
        }

        public a b() {
            return new a();
        }

        public k6<c> c() {
            o4 o4Var = this.A;
            if (o4Var instanceof f) {
                return ((f) o4Var).f48043e;
            }
            o4.d dVar = new o4.d();
            o4.b bVar = new o4.b();
            k6.a aVarT = k6.t(this.A.y());
            for (int i10 = 0; i10 < this.A.y(); i10++) {
                aVarT.j(c.e(this, i10, bVar, dVar));
            }
            return aVarT.e();
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f48049b == hVar.f48049b && this.f48050c == hVar.f48050c && this.f48048a.equals(hVar.f48048a) && this.f48051d == hVar.f48051d && this.f48052e == hVar.f48052e && Objects.equals(this.f48053f, hVar.f48053f) && this.f48054g == hVar.f48054g && this.f48055h == hVar.f48055h && this.f48056i == hVar.f48056i && this.f48057j == hVar.f48057j && this.f48058k == hVar.f48058k && this.f48059l == hVar.f48059l && this.f48060m.equals(hVar.f48060m) && this.f48061n.equals(hVar.f48061n) && this.f48062o.equals(hVar.f48062o) && this.f48064q == hVar.f48064q && this.f48065r == hVar.f48065r && this.f48066s.equals(hVar.f48066s) && this.f48067t.equals(hVar.f48067t) && this.f48068u.equals(hVar.f48068u) && this.f48069v == hVar.f48069v && this.f48070w == hVar.f48070w && this.f48071x.equals(hVar.f48071x) && this.f48072y == hVar.f48072y && this.f48073z.equals(hVar.f48073z) && this.A.equals(hVar.A) && this.B.equals(hVar.B) && this.C.equals(hVar.C) && this.D.equals(hVar.D) && this.E == hVar.E && this.F == hVar.F && this.G == hVar.G && this.H.equals(hVar.H) && this.I.equals(hVar.I) && this.J.equals(hVar.J) && this.K.equals(hVar.K) && this.L.equals(hVar.L) && this.M == hVar.M && this.N == hVar.N && this.O == hVar.O;
        }

        public int hashCode() {
            int iHashCode = (((((((((this.f48048a.hashCode() + 217) * 31) + (this.f48049b ? 1 : 0)) * 31) + this.f48050c) * 31) + this.f48051d) * 31) + this.f48052e) * 31;
            PlaybackException playbackException = this.f48053f;
            int iHashCode2 = (((((((iHashCode + (playbackException == null ? 0 : playbackException.hashCode())) * 31) + this.f48054g) * 31) + (this.f48055h ? 1 : 0)) * 31) + (this.f48056i ? 1 : 0)) * 31;
            long j10 = this.f48057j;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f48058k;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f48059l;
            int iHashCode3 = (((((this.L.hashCode() + ((this.K.hashCode() + ((this.J.hashCode() + ((this.I.hashCode() + ((this.H.hashCode() + ((((((((this.D.hashCode() + ((this.C.hashCode() + ((this.B.hashCode() + ((this.A.hashCode() + ((this.f48073z.hashCode() + ((((this.f48071x.hashCode() + ((((((this.f48068u.hashCode() + ((this.f48067t.hashCode() + ((this.f48066s.hashCode() + ((Float.floatToRawIntBits(this.f48065r) + ((Float.floatToRawIntBits(this.f48064q) + ((this.f48062o.hashCode() + ((this.f48061n.hashCode() + ((this.f48060m.hashCode() + ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + this.f48069v) * 31) + (this.f48070w ? 1 : 0)) * 31)) * 31) + (this.f48072y ? 1 : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + this.E) * 31) + this.F) * 31) + this.G) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + (this.M ? 1 : 0)) * 31) + this.N) * 31;
            long j13 = this.O;
            return iHashCode3 + ((int) ((j13 >>> 32) ^ j13));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x018a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private h(a aVar) {
            int i10;
            boolean z10;
            x4 x4Var = aVar.C;
            f1 f1VarK4 = aVar.D;
            if (!aVar.B.z()) {
                int i11 = aVar.F;
                if (i11 == -1) {
                    i10 = 0;
                } else {
                    com.google.common.base.j0.e(aVar.F < aVar.B.y(), "currentMediaItemIndex must be less than playlist.size()");
                    i10 = i11;
                }
                if (aVar.G != -1) {
                    o4.b bVar = new o4.b();
                    aVar.B.n(g4.s4(aVar.B, i10, aVar.I != null ? aVar.I.longValue() : aVar.J.get(), new o4.d(), bVar), bVar, false);
                    com.google.common.base.j0.e(aVar.G < bVar.f48505g.f47792b, "PeriodData has less ad groups than adGroupIndex");
                    int iC = bVar.c(aVar.G);
                    if (iC != -1) {
                        com.google.common.base.j0.e(aVar.H < iC, "Ad group has less ads than adIndexInGroupIndex");
                    }
                }
                if (aVar.A != null) {
                    c cVar = (c) aVar.A.get(i10);
                    x4 x4Var2 = cVar.f48003b;
                    f1VarK4 = cVar.f48005d;
                    x4Var = x4Var2;
                }
                if (f1VarK4 == null) {
                    z0 z0Var = aVar.B.x(i10, new o4.d(), 0L).f48522c;
                    x4Var.getClass();
                    f1VarK4 = g4.k4(z0Var, x4Var);
                    z10 = true;
                }
                if (aVar.f48079f != null) {
                    com.google.common.base.j0.e(aVar.f48077d == 1, "Player error only allowed in STATE_IDLE");
                }
                if (aVar.f48077d != 1 || aVar.f48077d == 4) {
                    com.google.common.base.j0.e(!aVar.f48082i, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
                }
                g gVarB = aVar.I != null ? (aVar.G == -1 && aVar.f48075b && aVar.f48077d == 3 && aVar.f48078e == 0 && aVar.I.longValue() != z.f49203b) ? g.b(aVar.I.longValue(), aVar.f48086m.f48274a) : new i4(aVar.I.longValue()) : aVar.J;
                g gVarB2 = aVar.K != null ? (aVar.G != -1 && aVar.f48075b && aVar.f48077d == 3 && aVar.f48078e == 0) ? g.b(aVar.K.longValue(), 1.0f) : new i4(aVar.K.longValue()) : aVar.L;
                this.f48048a = aVar.f48074a;
                this.f48049b = aVar.f48075b;
                this.f48050c = aVar.f48076c;
                this.f48051d = aVar.f48077d;
                this.f48052e = aVar.f48078e;
                this.f48053f = aVar.f48079f;
                this.f48054g = aVar.f48080g;
                this.f48055h = aVar.f48081h;
                this.f48056i = aVar.f48082i;
                this.f48057j = aVar.f48083j;
                this.f48058k = aVar.f48084k;
                this.f48059l = aVar.f48085l;
                this.f48060m = aVar.f48086m;
                this.f48061n = aVar.f48087n;
                this.f48062o = aVar.f48088o;
                this.f48063p = aVar.f48089p;
                this.f48064q = aVar.f48090q;
                this.f48065r = aVar.f48091r;
                this.f48066s = aVar.f48092s;
                this.f48067t = aVar.f48093t;
                this.f48068u = aVar.f48094u;
                this.f48069v = aVar.f48095v;
                this.f48070w = aVar.f48096w;
                this.f48071x = aVar.f48097x;
                this.f48072y = aVar.f48098y;
                this.f48073z = aVar.f48099z;
                this.A = aVar.B;
                x4Var.getClass();
                this.B = x4Var;
                this.C = f1VarK4;
                this.D = aVar.E;
                this.E = aVar.F;
                this.F = aVar.G;
                this.G = aVar.H;
                this.H = gVarB;
                this.I = gVarB2;
                this.J = aVar.M;
                this.K = aVar.N;
                this.L = aVar.O;
                this.M = aVar.P;
                this.N = aVar.Q;
                this.O = aVar.R;
                this.P = z10;
            }
            com.google.common.base.j0.e(aVar.f48077d == 1 || aVar.f48077d == 4, "Empty playlist only allowed in STATE_IDLE or STATE_ENDED");
            com.google.common.base.j0.e(aVar.G == -1 && aVar.H == -1, "Ads not allowed if playlist is empty");
            x4Var = x4Var == null ? x4.f49176b : x4Var;
            if (f1VarK4 == null) {
                f1VarK4 = f1.Z0;
            }
            z10 = false;
            if (aVar.f48079f != null) {
            }
            if (aVar.f48077d != 1) {
                com.google.common.base.j0.e(!aVar.f48082i, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
            }
            if (aVar.I != null) {
            }
            if (aVar.K != null) {
            }
            this.f48048a = aVar.f48074a;
            this.f48049b = aVar.f48075b;
            this.f48050c = aVar.f48076c;
            this.f48051d = aVar.f48077d;
            this.f48052e = aVar.f48078e;
            this.f48053f = aVar.f48079f;
            this.f48054g = aVar.f48080g;
            this.f48055h = aVar.f48081h;
            this.f48056i = aVar.f48082i;
            this.f48057j = aVar.f48083j;
            this.f48058k = aVar.f48084k;
            this.f48059l = aVar.f48085l;
            this.f48060m = aVar.f48086m;
            this.f48061n = aVar.f48087n;
            this.f48062o = aVar.f48088o;
            this.f48063p = aVar.f48089p;
            this.f48064q = aVar.f48090q;
            this.f48065r = aVar.f48091r;
            this.f48066s = aVar.f48092s;
            this.f48067t = aVar.f48093t;
            this.f48068u = aVar.f48094u;
            this.f48069v = aVar.f48095v;
            this.f48070w = aVar.f48096w;
            this.f48071x = aVar.f48097x;
            this.f48072y = aVar.f48098y;
            this.f48073z = aVar.f48099z;
            this.A = aVar.B;
            x4Var.getClass();
            this.B = x4Var;
            this.C = f1VarK4;
            this.D = aVar.E;
            this.E = aVar.F;
            this.F = aVar.G;
            this.G = aVar.H;
            this.H = gVarB;
            this.I = gVarB2;
            this.J = aVar.M;
            this.K = aVar.N;
            this.L = aVar.O;
            this.M = aVar.P;
            this.N = aVar.Q;
            this.O = aVar.R;
            this.P = z10;
        }
    }

    protected g4(Looper looper) {
        this(looper, androidx.media3.common.util.k.f48919a);
    }

    private static h A4(h hVar, List<c> list, o4.b bVar, o4.d dVar) {
        h.a aVarB = hVar.b();
        f fVar = new f(list);
        o4 o4Var = hVar.A;
        long j10 = hVar.H.get();
        int i10 = hVar.E;
        if (i10 == -1) {
            i10 = 0;
        }
        int iQ4 = q4(o4Var, fVar, i10, bVar, dVar);
        long j11 = iQ4 == -1 ? z.f49203b : j10;
        for (int i11 = i10 + 1; iQ4 == -1 && i11 < o4Var.y(); i11++) {
            iQ4 = q4(o4Var, fVar, i11, bVar, dVar);
        }
        if (hVar.f48051d != 1 && iQ4 == -1) {
            aVarB.o0(4);
            aVarB.j0(false);
        }
        return i4(aVarB, hVar, j10, fVar, iQ4, j11, true, dVar);
    }

    public static /* synthetic */ h B3(h hVar, t4 t4Var) {
        h.a aVarB = hVar.b();
        aVarB.C0(t4Var);
        return aVarB.S();
    }

    private static h B4(h hVar, @androidx.annotation.q0 List<c> list, int i10, long j10, o4.d dVar) {
        h.a aVarB = hVar.b();
        o4 fVar = list == null ? hVar.A : new f(list);
        if (hVar.f48051d != 1) {
            if (fVar.z() || (i10 != -1 && i10 >= fVar.y())) {
                aVarB.o0(4);
                aVarB.j0(false);
            } else {
                aVarB.o0(2);
            }
        }
        return i4(aVarB, hVar, hVar.H.get(), fVar, i10, j10, false, dVar);
    }

    private static androidx.media3.common.util.v0 C4(SurfaceHolder surfaceHolder) {
        if (!surfaceHolder.getSurface().isValid()) {
            return androidx.media3.common.util.v0.f49065d;
        }
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        return new androidx.media3.common.util.v0(surfaceFrame.width(), surfaceFrame.height());
    }

    private static int D4(o4 o4Var, o4 o4Var2, o4.d dVar) {
        if (o4Var.y() != o4Var2.y()) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= o4Var.y()) {
                return 1;
            }
            Object obj = o4Var.x(i10, dVar, 0L).f48520a;
            Object obj2 = o4Var2.x(i10, dVar, 0L).f48520a;
            boolean z10 = (obj instanceof e) && !(obj2 instanceof e);
            if (!obj.equals(obj2) && !z10) {
                return 0;
            }
            i10++;
        }
    }

    public static /* synthetic */ h E3(h hVar, int i10) {
        h.a aVarB = hVar.b();
        aVarB.h0(i10);
        return aVarB.S();
    }

    public static h H3(g4 g4Var, h hVar) {
        g4Var.getClass();
        h.a aVarB = hVar.b();
        aVarB.o0(1);
        aVarB.B0(g.f48047a);
        aVarB.a0(new i4(y4(hVar.H.get(), hVar, g4Var.f48445f1)));
        aVarB.U(hVar.I);
        aVarB.j0(false);
        return aVarB.S();
    }

    public static /* synthetic */ h I3(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.h0(Math.max(0, hVar.f48069v - 1));
        return aVarB.S();
    }

    public static /* synthetic */ h O3(h hVar, float f10) {
        h.a aVarB = hVar.b();
        aVarB.F0(f10);
        return aVarB.S();
    }

    public static /* synthetic */ h P2(g4 g4Var, List list, h hVar, int i10, long j10) {
        g4Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(g4Var.u4((z0) list.get(i11)));
        }
        return B4(hVar, arrayList, i10, j10, g4Var.f48445f1);
    }

    public static /* synthetic */ h P3(h hVar, boolean z10) {
        h.a aVarB = hVar.b();
        aVarB.y0(z10);
        return aVarB.S();
    }

    public static /* synthetic */ h Q2(h hVar, SurfaceView surfaceView) {
        h.a aVarB = hVar.b();
        aVarB.z0(C4(surfaceView.getHolder()));
        return aVarB.S();
    }

    public static /* synthetic */ h Q3(h hVar, boolean z10) {
        h.a aVarB = hVar.b();
        aVarB.m0(z10, 1);
        return aVarB.S();
    }

    public static /* synthetic */ h S2(g4 g4Var, h hVar, int i10, int i11) {
        List<c> listH4 = h4(hVar, g4Var.f47997k1, g4Var.f48445f1);
        androidx.media3.common.util.r1.h2(listH4, i10, i11);
        return A4(hVar, listH4, g4Var.f47997k1, g4Var.f48445f1);
    }

    public static /* synthetic */ void S3(h hVar, m1.g gVar) {
        gVar.s(hVar.f48067t.f48737a);
        gVar.x(hVar.f48067t);
    }

    public static /* synthetic */ h T2(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.F0(0.0f);
        return aVarB.S();
    }

    public static /* synthetic */ h V2(g4 g4Var, boolean z10, h hVar, int i10, long j10) {
        if (!z10) {
            return B4(hVar, null, i10, j10, g4Var.f48445f1);
        }
        g4Var.getClass();
        return hVar;
    }

    public static /* synthetic */ void V3(g4 g4Var, com.google.common.util.concurrent.t1 t1Var) {
        androidx.media3.common.util.r1.o(g4Var.f47998l1);
        g4Var.f47996j1.remove(t1Var);
        if (!g4Var.f47996j1.isEmpty() || g4Var.f47999m1) {
            return;
        }
        g4Var.h5(g4Var.z4(), false, false);
    }

    public static /* synthetic */ h W2(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.h0(Math.max(0, hVar.f48069v - 1));
        return aVarB.S();
    }

    public static /* synthetic */ h X2(h hVar, androidx.media3.common.util.v0 v0Var) {
        h.a aVarB = hVar.b();
        aVarB.z0(v0Var);
        return aVarB.S();
    }

    public static /* synthetic */ void X3(h hVar, m1.g gVar) {
        PlaybackException playbackException = hVar.f48053f;
        androidx.media3.common.util.r1.o(playbackException);
        gVar.J(playbackException);
    }

    public static /* synthetic */ void Y3(h hVar, m1.g gVar) {
        gVar.D(hVar.f48056i);
        gVar.p0(hVar.f48056i);
    }

    public static /* synthetic */ h Z2(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.z0(androidx.media3.common.util.v0.f49065d);
        return aVarB.S();
    }

    public static /* synthetic */ h Z3(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.h0(hVar.f48069v + 1);
        return aVarB.S();
    }

    public static /* synthetic */ h a4(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.z0(androidx.media3.common.util.v0.f49064c);
        return aVarB.S();
    }

    public static /* synthetic */ h b4(h hVar, boolean z10) {
        h.a aVarB = hVar.b();
        aVarB.i0(z10);
        return aVarB.S();
    }

    public static /* synthetic */ h c4(h hVar, boolean z10) {
        h.a aVarB = hVar.b();
        aVarB.i0(z10);
        return aVarB.S();
    }

    public static /* synthetic */ com.google.common.util.concurrent.t1 d3(com.google.common.util.concurrent.t1 t1Var, Object obj) {
        return t1Var;
    }

    public static /* synthetic */ h d4(h hVar) {
        return hVar;
    }

    private static boolean d5(h hVar) {
        return hVar.f48049b && hVar.f48051d == 3 && hVar.f48052e == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e5(Runnable runnable) {
        if (this.f47995i1.k() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f47995i1.l(runnable);
        }
    }

    public static /* synthetic */ h f3(h hVar, f1 f1Var) {
        h.a aVarB = hVar.b();
        aVarB.t0(f1Var);
        return aVarB.S();
    }

    @xc.m({"state"})
    private void f5(final List<z0> list, final int i10, final long j10) {
        com.google.common.base.j0.d(i10 == -1 || i10 >= 0);
        final h hVar = this.f47998l1;
        if (g5(20) || (list.size() == 1 && g5(31))) {
            j5(R4(list, i10, j10), new com.google.common.base.s0() { // from class: androidx.media3.common.v2
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.P2(this.f49149a, list, hVar, i10, j10);
                }
            }, false, false);
        }
    }

    public static /* synthetic */ h g3(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.F0(hVar.f48065r);
        return aVarB.S();
    }

    @xc.m({"state"})
    private boolean g5(int i10) {
        return !this.f47999m1 && this.f47998l1.f48048a.c(i10);
    }

    private static List<c> h4(h hVar, o4.b bVar, o4.d dVar) {
        if (hVar.A instanceof f) {
            return new ArrayList(((f) hVar.A).f48043e);
        }
        ArrayList arrayList = new ArrayList(hVar.A.y());
        for (int i10 = 0; i10 < hVar.A.y(); i10++) {
            arrayList.add(c.e(hVar, i10, bVar, dVar));
        }
        return arrayList;
    }

    @xc.m({"state"})
    private void h5(final h hVar, boolean z10, boolean z11) {
        final z0 z0Var;
        h hVar2 = this.f47998l1;
        this.f47998l1 = hVar;
        if (hVar.M || hVar.f48072y) {
            h.a aVarB = hVar.b();
            aVarB.T();
            aVarB.l0(false);
            this.f47998l1 = aVarB.S();
        }
        boolean z12 = hVar2.f48049b != hVar.f48049b;
        boolean z13 = hVar2.f48051d != hVar.f48051d;
        final int iW4 = w4(hVar2, hVar, z10, this.f48445f1, this.f47997k1);
        boolean zEquals = hVar2.A.equals(hVar.A);
        final int iR4 = r4(hVar2, hVar, iW4, z11, this.f48445f1);
        if (!zEquals) {
            final int iD4 = D4(hVar2.A, hVar.A, this.f48445f1);
            this.f47993g1.l(0, new b0.a() { // from class: androidx.media3.common.i3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    m1.g gVar = (m1.g) obj;
                    gVar.P(hVar.A, iD4);
                }
            });
        }
        if (iW4 != -1) {
            final m1.k kVarX4 = x4(hVar2, false, this.f48445f1, this.f47997k1);
            final m1.k kVarX42 = x4(hVar, hVar.M, this.f48445f1, this.f47997k1);
            this.f47993g1.l(11, new b0.a() { // from class: androidx.media3.common.w1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    g4.r3(iW4, kVarX4, kVarX42, (m1.g) obj);
                }
            });
        }
        if (iR4 != -1) {
            if (hVar.A.z()) {
                z0Var = null;
            } else {
                o4 o4Var = hVar.A;
                int i10 = hVar.E;
                z0Var = o4Var.x(i10 != -1 ? i10 : 0, this.f48445f1, 0L).f48522c;
            }
            this.f47993g1.l(1, new b0.a() { // from class: androidx.media3.common.i2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).g0(z0Var, iR4);
                }
            });
        }
        if (!Objects.equals(hVar2.f48053f, hVar.f48053f)) {
            this.f47993g1.l(10, new b0.a() { // from class: androidx.media3.common.l2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).y0(hVar.f48053f);
                }
            });
            if (hVar.f48053f != null) {
                this.f47993g1.l(10, new b0.a() { // from class: androidx.media3.common.n2
                    @Override // androidx.media3.common.util.b0.a
                    public final void invoke(Object obj) {
                        g4.X3(hVar, (m1.g) obj);
                    }
                });
            }
        }
        if (!hVar2.f48061n.equals(hVar.f48061n)) {
            this.f47993g1.l(19, new b0.a() { // from class: androidx.media3.common.o2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).e0(hVar.f48061n);
                }
            });
        }
        if (!hVar2.B.equals(hVar.B)) {
            this.f47993g1.l(2, new b0.a() { // from class: androidx.media3.common.p2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).R(hVar.B);
                }
            });
        }
        if (!hVar2.C.equals(hVar.C)) {
            this.f47993g1.l(14, new b0.a() { // from class: androidx.media3.common.q2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).I(hVar.C);
                }
            });
        }
        if (hVar2.f48056i != hVar.f48056i) {
            this.f47993g1.l(3, new b0.a() { // from class: androidx.media3.common.r2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    g4.Y3(hVar, (m1.g) obj);
                }
            });
        }
        if (z12 || z13) {
            this.f47993g1.l(-1, new b0.a() { // from class: androidx.media3.common.s2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    g4.h hVar3 = hVar;
                    ((m1.g) obj).w0(hVar3.f48049b, hVar3.f48051d);
                }
            });
        }
        if (z13) {
            this.f47993g1.l(4, new b0.a() { // from class: androidx.media3.common.t3
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).b0(hVar.f48051d);
                }
            });
        }
        if (z12 || hVar2.f48050c != hVar.f48050c) {
            this.f47993g1.l(5, new b0.a() { // from class: androidx.media3.common.c4
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    g4.h hVar3 = hVar;
                    ((m1.g) obj).U(hVar3.f48049b, hVar3.f48050c);
                }
            });
        }
        if (hVar2.f48052e != hVar.f48052e) {
            this.f47993g1.l(6, new b0.a() { // from class: androidx.media3.common.d4
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).a0(hVar.f48052e);
                }
            });
        }
        if (d5(hVar2) != d5(hVar)) {
            this.f47993g1.l(7, new b0.a() { // from class: androidx.media3.common.e4
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).Y(g4.d5(hVar));
                }
            });
        }
        if (!hVar2.f48060m.equals(hVar.f48060m)) {
            this.f47993g1.l(12, new b0.a() { // from class: androidx.media3.common.f4
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).r(hVar.f48060m);
                }
            });
        }
        if (hVar2.f48054g != hVar.f48054g) {
            this.f47993g1.l(8, new b0.a() { // from class: androidx.media3.common.r1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).onRepeatModeChanged(hVar.f48054g);
                }
            });
        }
        if (hVar2.f48055h != hVar.f48055h) {
            this.f47993g1.l(9, new b0.a() { // from class: androidx.media3.common.s1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).F(hVar.f48055h);
                }
            });
        }
        if (hVar2.f48057j != hVar.f48057j) {
            this.f47993g1.l(16, new b0.a() { // from class: androidx.media3.common.t1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).d0(hVar.f48057j);
                }
            });
        }
        if (hVar2.f48058k != hVar.f48058k) {
            this.f47993g1.l(17, new b0.a() { // from class: androidx.media3.common.u1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).Q(hVar.f48058k);
                }
            });
        }
        if (hVar2.f48059l != hVar.f48059l) {
            this.f47993g1.l(18, new b0.a() { // from class: androidx.media3.common.v1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).z0(hVar.f48059l);
                }
            });
        }
        if (!hVar2.f48062o.equals(hVar.f48062o)) {
            this.f47993g1.l(20, new b0.a() { // from class: androidx.media3.common.x1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).r0(hVar.f48062o);
                }
            });
        }
        if (hVar2.f48063p != hVar.f48063p) {
            this.f47993g1.l(21, new b0.a() { // from class: androidx.media3.common.y1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).b(hVar.f48063p);
                }
            });
        }
        if (!hVar2.f48066s.equals(hVar.f48066s)) {
            this.f47993g1.l(25, new b0.a() { // from class: androidx.media3.common.z1
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).a(hVar.f48066s);
                }
            });
        }
        if (!hVar2.f48068u.equals(hVar.f48068u)) {
            this.f47993g1.l(29, new b0.a() { // from class: androidx.media3.common.a2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).S(hVar.f48068u);
                }
            });
        }
        if (!hVar2.D.equals(hVar.D)) {
            this.f47993g1.l(15, new b0.a() { // from class: androidx.media3.common.c2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).x0(hVar.D);
                }
            });
        }
        if (hVar.f48072y) {
            this.f47993g1.l(26, new d2());
        }
        if (!hVar2.f48071x.equals(hVar.f48071x)) {
            this.f47993g1.l(24, new b0.a() { // from class: androidx.media3.common.e2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    g4.h hVar3 = hVar;
                    ((m1.g) obj).l0(hVar3.f48071x.c(), hVar3.f48071x.b());
                }
            });
        }
        if (hVar2.f48064q != hVar.f48064q) {
            this.f47993g1.l(22, new b0.a() { // from class: androidx.media3.common.f2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).q0(hVar.f48064q);
                }
            });
        }
        if (hVar2.f48069v != hVar.f48069v || hVar2.f48070w != hVar.f48070w) {
            this.f47993g1.l(30, new b0.a() { // from class: androidx.media3.common.g2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    g4.h hVar3 = hVar;
                    ((m1.g) obj).G(hVar3.f48069v, hVar3.f48070w);
                }
            });
        }
        if (!hVar2.f48067t.equals(hVar.f48067t)) {
            this.f47993g1.l(27, new b0.a() { // from class: androidx.media3.common.h2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    g4.S3(hVar, (m1.g) obj);
                }
            });
        }
        if (!hVar2.f48073z.equals(hVar.f48073z) && hVar.f48073z.f47988b != z.f49203b) {
            this.f47993g1.l(28, new b0.a() { // from class: androidx.media3.common.j2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).z(hVar.f48073z);
                }
            });
        }
        if (!hVar2.f48048a.equals(hVar.f48048a)) {
            this.f47993g1.l(13, new b0.a() { // from class: androidx.media3.common.k2
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((m1.g) obj).L(hVar.f48048a);
                }
            });
        }
        this.f47993g1.i();
    }

    public static /* synthetic */ h i3(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.q0(null);
        aVarB.o0(hVar.A.z() ? 4 : 2);
        return aVarB.S();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static h i4(h.a aVar, h hVar, long j10, o4 o4Var, int i10, long j11, boolean z10, o4.d dVar) {
        long jQ2;
        boolean z11;
        int i11 = i10;
        long jY4 = y4(j10, hVar, dVar);
        if (o4Var.z() || (i11 != -1 && i11 < o4Var.y())) {
            jQ2 = j11;
        } else {
            jQ2 = -9223372036854775807L;
            i11 = 0;
        }
        if (!o4Var.z() && jQ2 == z.f49203b) {
            jQ2 = androidx.media3.common.util.r1.Q2(o4Var.x(i11, dVar, 0L).f48531l);
        }
        boolean z12 = hVar.A.z() || o4Var.z();
        if (!z12) {
            o4 o4Var2 = hVar.A;
            int i12 = hVar.E;
            if (i12 == -1) {
                i12 = 0;
            }
            z11 = !o4Var2.x(i12, dVar, 0L).f48520a.equals(o4Var.x(i11, dVar, 0L).f48520a);
        }
        if (o4Var.z()) {
            aVar.r0(o4Var, x4.f49176b, null);
        } else if (o4Var instanceof f) {
            c cVar = (c) ((f) o4Var).f48043e.get(i11);
            aVar.r0(o4Var, cVar.f48003b, cVar.f48005d);
        } else {
            boolean z13 = (z12 || z11) ? false : true;
            aVar.r0(o4Var, z13 ? hVar.B : x4.f49176b, z13 ? hVar.C : null);
        }
        if (z12 || z11 || jQ2 < jY4) {
            aVar.f0(i11);
            aVar.d0(-1, -1);
            aVar.b0(jQ2);
            aVar.a0(new i4(jQ2));
            aVar.B0(g.f48047a);
        } else if (jQ2 == jY4) {
            aVar.f0(i11);
            if (hVar.F == -1 || !z10) {
                aVar.d0(-1, -1);
                aVar.B0(new i4(y4(hVar.J.get(), hVar, dVar) - jY4));
            } else {
                aVar.B0(new i4(hVar.K.get() - hVar.I.get()));
            }
        } else {
            long jMax = Math.max(y4(hVar.J.get(), hVar, dVar), jQ2);
            long jMax2 = Math.max(0L, hVar.L.get() - (jQ2 - jY4));
            aVar.f0(i11);
            aVar.d0(-1, -1);
            aVar.b0(jQ2);
            aVar.a0(new i4(jMax));
            aVar.B0(new i4(jMax2));
        }
        return aVar.S();
    }

    @xc.m({"state"})
    private void i5(com.google.common.util.concurrent.t1<?> t1Var, com.google.common.base.s0<h> s0Var) {
        j5(t1Var, s0Var, false, false);
    }

    public static /* synthetic */ h j3(g4 g4Var, h hVar, List list, int i10, int i11) {
        List<c> listH4 = h4(hVar, g4Var.f47997k1, g4Var.f48445f1);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((ArrayList) listH4).add(i12 + i10, g4Var.u4((z0) list.get(i12)));
        }
        h hVarA4 = !hVar.A.z() ? A4(hVar, listH4, g4Var.f47997k1, g4Var.f48445f1) : B4(hVar, listH4, hVar.E, hVar.H.get(), g4Var.f48445f1);
        if (i11 >= i10) {
            return hVarA4;
        }
        androidx.media3.common.util.r1.h2(listH4, i11, i10);
        return A4(hVarA4, listH4, g4Var.f47997k1, g4Var.f48445f1);
    }

    private void j4(@androidx.annotation.q0 Object obj) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(27)) {
            j5(F4(obj), new com.google.common.base.s0() { // from class: androidx.media3.common.o3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.Z2(hVar);
                }
            }, false, false);
        }
    }

    @xc.m({"state"})
    private void j5(final com.google.common.util.concurrent.t1<?> t1Var, com.google.common.base.s0<h> s0Var, boolean z10, boolean z11) {
        if (t1Var.isDone() && this.f47996j1.isEmpty()) {
            h5(z4(), z10, z11);
            return;
        }
        this.f47996j1.add(t1Var);
        h5(v4(s0Var.get()), z10, z11);
        t1Var.addListener(new Runnable() { // from class: androidx.media3.common.y2
            @Override // java.lang.Runnable
            public final void run() {
                g4.V3(this.f49193a, t1Var);
            }
        }, new Executor() { // from class: androidx.media3.common.z2
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f49480a.e5(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f1 k4(z0 z0Var, x4 x4Var) {
        f1.b bVar = new f1.b();
        int size = x4Var.c().size();
        for (int i10 = 0; i10 < size; i10++) {
            x4.a aVar = x4Var.c().get(i10);
            for (int i11 = 0; i11 < aVar.f49183a; i11++) {
                if (aVar.l(i11)) {
                    m0 m0VarE = aVar.e(i11);
                    if (m0VarE.f48324l != null) {
                        for (int i12 = 0; i12 < m0VarE.f48324l.j(); i12++) {
                            m0VarE.f48324l.e(i12).c(bVar);
                        }
                    }
                }
            }
        }
        bVar.N(z0Var.f49340e);
        return bVar.L();
    }

    public static /* synthetic */ h l3(h hVar, androidx.media3.common.h hVar2) {
        h.a aVarB = hVar.b();
        aVarB.X(hVar2);
        return aVarB.S();
    }

    private static long l4(h hVar, o4.d dVar) {
        return y4(hVar.J.get(), hVar, dVar);
    }

    @xc.d({"state"})
    private void l5() {
        k5();
        if (this.f47998l1 == null) {
            this.f47998l1 = z4();
        }
    }

    public static /* synthetic */ void m3(g4 g4Var, m1.g gVar, i0 i0Var) {
        g4Var.getClass();
        gVar.M(g4Var, new m1.f(i0Var));
    }

    private static long m4(h hVar, o4.d dVar) {
        return y4(hVar.H.get(), hVar, dVar);
    }

    public static /* synthetic */ h n3(h hVar, l1 l1Var) {
        h.a aVarB = hVar.b();
        aVarB.n0(l1Var);
        return aVarB.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n4(h hVar) {
        int i10 = hVar.E;
        if (i10 != -1) {
            return i10;
        }
        return 0;
    }

    public static /* synthetic */ h o3(h hVar, int i10) {
        h.a aVarB = hVar.b();
        aVarB.v0(i10);
        return aVarB.S();
    }

    private static int o4(h hVar, o4.d dVar, o4.b bVar) {
        int iN4 = n4(hVar);
        return hVar.A.z() ? iN4 : s4(hVar.A, iN4, y4(hVar.H.get(), hVar, dVar), dVar, bVar);
    }

    private static long p4(h hVar, Object obj, o4.b bVar, o4.d dVar) {
        return hVar.F != -1 ? hVar.I.get() : y4(hVar.H.get(), hVar, dVar) - androidx.media3.common.util.r1.Q2(hVar.A.o(obj, bVar).f48503e);
    }

    public static /* synthetic */ h q3(h hVar) {
        h.a aVarB = hVar.b();
        aVarB.h0(hVar.f48069v + 1);
        return aVarB.S();
    }

    private static int q4(o4 o4Var, o4 o4Var2, int i10, o4.b bVar, o4.d dVar) {
        if (o4Var.z()) {
            if (i10 < o4Var2.y()) {
                return i10;
            }
            return -1;
        }
        Object obj = o4Var.n(o4Var.x(i10, dVar, 0L).f48533n, bVar, true).f48500b;
        obj.getClass();
        if (o4Var2.i(obj) == -1) {
            return -1;
        }
        return o4Var2.o(obj, bVar).f48501c;
    }

    public static /* synthetic */ void r3(int i10, m1.k kVar, m1.k kVar2, m1.g gVar) {
        gVar.o0(i10);
        gVar.X(kVar, kVar2, i10);
    }

    private static int r4(h hVar, h hVar2, int i10, boolean z10, o4.d dVar) {
        o4 o4Var = hVar.A;
        o4 o4Var2 = hVar2.A;
        if (o4Var2.z() && o4Var.z()) {
            return -1;
        }
        if (o4Var2.z() != o4Var.z()) {
            return 3;
        }
        o4 o4Var3 = hVar.A;
        int i11 = hVar.E;
        if (i11 == -1) {
            i11 = 0;
        }
        Object obj = o4Var3.x(i11, dVar, 0L).f48520a;
        o4 o4Var4 = hVar2.A;
        int i12 = hVar2.E;
        if (i12 == -1) {
            i12 = 0;
        }
        Object obj2 = o4Var4.x(i12, dVar, 0L).f48520a;
        if ((obj instanceof e) && !(obj2 instanceof e)) {
            return -1;
        }
        if (!obj.equals(obj2)) {
            if (i10 == 0) {
                return 1;
            }
            return i10 == 1 ? 2 : 3;
        }
        if (i10 != 0 || y4(hVar.H.get(), hVar, dVar) <= y4(hVar2.H.get(), hVar2, dVar)) {
            return (i10 == 1 && z10) ? 2 : -1;
        }
        return 0;
    }

    public static /* synthetic */ h s3(h hVar, SurfaceHolder surfaceHolder) {
        h.a aVarB = hVar.b();
        aVarB.z0(C4(surfaceHolder));
        return aVarB.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s4(o4 o4Var, int i10, long j10, o4.d dVar, o4.b bVar) {
        return o4Var.i(o4Var.s(dVar, bVar, i10, androidx.media3.common.util.r1.N1(j10)).first);
    }

    private static long t4(h hVar, Object obj, o4.b bVar) {
        hVar.A.o(obj, bVar);
        int i10 = hVar.F;
        return androidx.media3.common.util.r1.Q2(i10 == -1 ? bVar.f48502d : bVar.d(i10, hVar.G));
    }

    public static /* synthetic */ h w3(g4 g4Var, h hVar, List list, int i10) {
        List<c> listH4 = h4(hVar, g4Var.f47997k1, g4Var.f48445f1);
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((ArrayList) listH4).add(i11 + i10, g4Var.u4((z0) list.get(i11)));
        }
        return !hVar.A.z() ? A4(hVar, listH4, g4Var.f47997k1, g4Var.f48445f1) : B4(hVar, listH4, hVar.E, hVar.H.get(), g4Var.f48445f1);
    }

    private static int w4(h hVar, h hVar2, boolean z10, o4.d dVar, o4.b bVar) {
        if (hVar2.M) {
            return hVar2.N;
        }
        if (z10) {
            return 1;
        }
        if (hVar.A.z()) {
            return -1;
        }
        if (hVar2.A.z()) {
            return 4;
        }
        Object objV = hVar.A.v(o4(hVar, dVar, bVar));
        Object objV2 = hVar2.A.v(o4(hVar2, dVar, bVar));
        if ((objV instanceof e) && !(objV2 instanceof e)) {
            return -1;
        }
        if (objV2.equals(objV) && hVar.F == hVar2.F && hVar.G == hVar2.G) {
            long jP4 = p4(hVar, objV, bVar, dVar);
            if (Math.abs(jP4 - p4(hVar2, objV2, bVar, dVar)) < 1000) {
                return -1;
            }
            long jT4 = t4(hVar, objV, bVar);
            return (jT4 == z.f49203b || jP4 < jT4) ? 5 : 0;
        }
        if (hVar2.A.i(objV) == -1) {
            return 4;
        }
        long jP42 = p4(hVar, objV, bVar, dVar);
        long jT42 = t4(hVar, objV, bVar);
        return (jT42 == z.f49203b || jP42 < jT42) ? 3 : 0;
    }

    private static m1.k x4(h hVar, boolean z10, o4.d dVar, o4.b bVar) {
        Object obj;
        z0 z0Var;
        Object obj2;
        long jY4;
        long j10;
        int iN4 = n4(hVar);
        int iO4 = o4(hVar, dVar, bVar);
        if (hVar.A.z()) {
            obj = null;
            z0Var = null;
            obj2 = null;
        } else {
            Object obj3 = hVar.A.n(iO4, bVar, true).f48500b;
            Object obj4 = hVar.A.x(iN4, dVar, 0L).f48520a;
            obj2 = obj3;
            z0Var = dVar.f48522c;
            obj = obj4;
        }
        if (z10) {
            j10 = hVar.O;
            jY4 = hVar.F == -1 ? j10 : y4(hVar.H.get(), hVar, dVar);
        } else {
            jY4 = y4(hVar.H.get(), hVar, dVar);
            j10 = hVar.F != -1 ? hVar.I.get() : jY4;
        }
        return new m1.k(obj, iN4, z0Var, obj2, iO4, j10, jY4, hVar.F, hVar.G);
    }

    public static /* synthetic */ h y3(h hVar, int i10) {
        h.a aVarB = hVar.b();
        aVarB.h0(i10);
        return aVarB.S();
    }

    private static long y4(long j10, h hVar, o4.d dVar) {
        if (j10 != z.f49203b) {
            return j10;
        }
        if (hVar.A.z()) {
            return 0L;
        }
        o4 o4Var = hVar.A;
        int i10 = hVar.E;
        if (i10 == -1) {
            i10 = 0;
        }
        return androidx.media3.common.util.r1.Q2(o4Var.x(i10, dVar, 0L).f48531l);
    }

    public static /* synthetic */ h z3(g4 g4Var, h hVar, int i10, int i11, int i12) {
        List<c> listH4 = h4(hVar, g4Var.f47997k1, g4Var.f48445f1);
        androidx.media3.common.util.r1.M1(listH4, i10, i11, i12);
        return A4(hVar, listH4, g4Var.f47997k1, g4Var.f48445f1);
    }

    @Override // androidx.media3.common.m1
    public final e0 A0() {
        l5();
        return this.f47998l1.f48068u;
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final void B2(final int i10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(25)) {
            j5(Q4(i10, 1), new com.google.common.base.s0() { // from class: androidx.media3.common.m2
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.E3(hVar, i10);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final int C0() {
        l5();
        return this.f47998l1.G;
    }

    @Override // androidx.media3.common.m1
    public final void C1(int i10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(34)) {
            j5(G4(i10), new com.google.common.base.s0() { // from class: androidx.media3.common.y3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.W2(hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void E(List<z0> list, boolean z10) {
        l5();
        f5(list, z10 ? -1 : this.f47998l1.E, z10 ? z.f49203b : this.f47998l1.H.get());
    }

    @Override // androidx.media3.common.m1
    public final f1 E2() {
        l5();
        return this.f47998l1.C;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> E4(int i10, List<z0> list) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @Override // androidx.media3.common.m1
    public final void F0(List<z0> list, int i10, long j10) {
        l5();
        if (i10 == -1) {
            h hVar = this.f47998l1;
            int i11 = hVar.E;
            long j11 = hVar.H.get();
            i10 = i11;
            j10 = j11;
        }
        f5(list, i10, j10);
    }

    @Override // androidx.media3.common.m1
    public final androidx.media3.common.text.e F1() {
        l5();
        return this.f47998l1.f48067t;
    }

    @Override // androidx.media3.common.m1
    public final long F2() {
        l5();
        return this.f47998l1.f48057j;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> F4(@androidx.annotation.q0 Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> G4(int i10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
    }

    @Override // androidx.media3.common.m1
    public final long H0() {
        l5();
        return this.f47998l1.f48058k;
    }

    @Override // androidx.media3.common.m1
    public final void H1(m1.g gVar) {
        l5();
        this.f47993g1.o(gVar);
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> H4(int i10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
    }

    @Override // androidx.media3.common.m1
    public final void I(int i10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(34)) {
            j5(H4(i10), new com.google.common.base.s0() { // from class: androidx.media3.common.a3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.Z3(hVar);
                }
            }, false, false);
        }
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> I4(int i10, int i11, int i12) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @Override // androidx.media3.common.m1
    public final void J(@androidx.annotation.q0 final SurfaceView surfaceView) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(27)) {
            if (surfaceView == null) {
                j4(null);
            } else {
                j5(Y4(surfaceView), new com.google.common.base.s0() { // from class: androidx.media3.common.m3
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return g4.Q2(hVar, surfaceView);
                    }
                }, false, false);
            }
        }
    }

    @Override // androidx.media3.common.n
    protected final void J2(final int i10, final long j10, int i11, boolean z10) {
        l5();
        com.google.common.base.j0.d(i10 == -1 || i10 >= 0);
        final h hVar = this.f47998l1;
        if (g5(i11)) {
            final boolean z11 = i10 == -1 || w() || (!hVar.A.z() && i10 >= hVar.A.y());
            j5(N4(i10, j10, i11), new com.google.common.base.s0() { // from class: androidx.media3.common.s3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.V2(this.f48587a, z11, hVar, i10, j10);
                }
            }, !z11, z10);
        }
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> J4() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PREPARE");
    }

    @Override // androidx.media3.common.m1
    public final f1 K0() {
        l5();
        return this.f47998l1.D;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> K4() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_RELEASE");
    }

    @Override // androidx.media3.common.m1
    public final void L(final f1 f1Var) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(19)) {
            j5(U4(f1Var), new com.google.common.base.s0() { // from class: androidx.media3.common.g3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.f3(hVar, f1Var);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void L1(m1.g gVar) {
        androidx.media3.common.util.b0<m1.g> b0Var = this.f47993g1;
        gVar.getClass();
        b0Var.c(gVar);
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> L4(int i10, int i11) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @Override // androidx.media3.common.m1
    public final int M1() {
        l5();
        return this.f47998l1.f48052e;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> M4(int i10, int i11, List<z0> list) {
        com.google.common.util.concurrent.t1<?> t1VarE4 = E4(i11, list);
        if (i10 == i11) {
            return t1VarE4;
        }
        final com.google.common.util.concurrent.t1<?> t1VarL4 = L4(i10, i11);
        return androidx.media3.common.util.r1.O2(t1VarE4, new com.google.common.util.concurrent.x() { // from class: androidx.media3.common.v3
            @Override // com.google.common.util.concurrent.x
            public final com.google.common.util.concurrent.t1 apply(Object obj) {
                return t1VarL4;
            }
        });
    }

    @Override // androidx.media3.common.m1
    public final o4 N1() {
        l5();
        return this.f47998l1.A;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> N4(int i10, long j10, int i11) {
        throw new IllegalStateException("Missing implementation to handle one of the COMMAND_SEEK_*");
    }

    @Override // androidx.media3.common.m1
    public final void O(final int i10, int i11) {
        final int iMin;
        l5();
        com.google.common.base.j0.d(i10 >= 0 && i11 >= i10);
        final h hVar = this.f47998l1;
        int iY = hVar.A.y();
        if (!g5(20) || iY == 0 || i10 >= iY || i10 == (iMin = Math.min(i11, iY))) {
            return;
        }
        j5(L4(i10, iMin), new com.google.common.base.s0() { // from class: androidx.media3.common.u3
            @Override // com.google.common.base.s0
            public final Object get() {
                return g4.S2(this.f48775a, hVar, i10, iMin);
            }
        }, false, false);
    }

    @Override // androidx.media3.common.m1
    public final void O0(final t4 t4Var) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(29)) {
            j5(X4(t4Var), new com.google.common.base.s0() { // from class: androidx.media3.common.b4
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.B3(hVar, t4Var);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final Looper O1() {
        return this.f47994h1;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> O4(androidx.media3.common.h hVar, boolean z10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_AUDIO_ATTRIBUTES");
    }

    @Override // androidx.media3.common.m1
    public final void P(@androidx.annotation.q0 final SurfaceHolder surfaceHolder) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(27)) {
            if (surfaceHolder == null) {
                j4(null);
            } else {
                j5(Y4(surfaceHolder), new com.google.common.base.s0() { // from class: androidx.media3.common.k3
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return g4.s3(hVar, surfaceHolder);
                    }
                }, false, false);
            }
        }
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> P4(boolean z10, int i10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> Q4(@androidx.annotation.g0(from = 0) int i10, int i11) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_DEVICE_VOLUME or COMMAND_SET_DEVICE_VOLUME_WITH_FLAGS");
    }

    @Override // androidx.media3.common.m1
    public final void R() {
        l5();
        final h hVar = this.f47998l1;
        if (g5(24) && this.f47998l1.f48064q == 0.0f) {
            j5(a5(hVar.f48065r, 2), new com.google.common.base.s0() { // from class: androidx.media3.common.q1
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.g3(hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void R1(@androidx.annotation.q0 TextureView textureView) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(27)) {
            if (textureView == null) {
                j4(null);
            } else {
                final androidx.media3.common.util.v0 v0Var = textureView.isAvailable() ? new androidx.media3.common.util.v0(textureView.getWidth(), textureView.getHeight()) : androidx.media3.common.util.v0.f49065d;
                j5(Y4(textureView), new com.google.common.base.s0() { // from class: androidx.media3.common.x2
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return g4.X2(hVar, v0Var);
                    }
                }, false, false);
            }
        }
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> R4(List<z0> list, int i10, long j10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_MEDIA_ITEM(S)");
    }

    @Override // androidx.media3.common.m1
    public final boolean S0() {
        l5();
        return this.f47998l1.f48070w;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> S4(boolean z10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PLAY_PAUSE");
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> T4(l1 l1Var) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_SPEED_AND_PITCH");
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> U4(f1 f1Var) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_PLAYLIST_METADATA");
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> V4(int i10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_REPEAT_MODE");
    }

    @Override // androidx.media3.common.m1
    public final x4 W() {
        l5();
        return this.f47998l1.B;
    }

    @Override // androidx.media3.common.m1
    public final long W0() {
        l5();
        return Math.max(l4(this.f47998l1, this.f48445f1), m4(this.f47998l1, this.f48445f1));
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> W4(boolean z10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_SHUFFLE_MODE");
    }

    @Override // androidx.media3.common.m1
    public final m1.c X1() {
        l5();
        return this.f47998l1.f48048a;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> X4(t4 t4Var) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_TRACK_SELECTION_PARAMETERS");
    }

    @Override // androidx.media3.common.m1
    public final b5 Y1() {
        l5();
        return this.f47998l1.f48066s;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> Y4(Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    @y5.g
    @Deprecated
    protected com.google.common.util.concurrent.t1<?> Z4(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VOLUME");
    }

    @Override // androidx.media3.common.m1
    public final boolean a() {
        l5();
        return this.f47998l1.f48056i;
    }

    @Override // androidx.media3.common.m1
    public final int a0() {
        l5();
        return this.f47998l1.F;
    }

    @Override // androidx.media3.common.m1
    public final float a2() {
        l5();
        return this.f47998l1.f48064q;
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> a5(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, int i10) {
        return Z4(f10);
    }

    @Override // androidx.media3.common.m1
    public final long b() {
        l5();
        if (!w()) {
            return w0();
        }
        this.f47998l1.A.n(x0(), this.f47997k1, false);
        o4.b bVar = this.f47997k1;
        h hVar = this.f47998l1;
        return androidx.media3.common.util.r1.Q2(bVar.d(hVar.F, hVar.G));
    }

    @Override // androidx.media3.common.m1
    public final long b1() {
        l5();
        return w() ? this.f47998l1.I.get() : h2();
    }

    @Override // androidx.media3.common.m1
    public final void b2(final int i10, int i11) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(33)) {
            j5(Q4(i10, i11), new com.google.common.base.s0() { // from class: androidx.media3.common.d3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.y3(hVar, i10);
                }
            }, false, false);
        }
    }

    @y5.g
    protected com.google.common.util.concurrent.t1<?> b5() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_STOP");
    }

    @Override // androidx.media3.common.m1
    public final void c(final l1 l1Var) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(13)) {
            j5(T4(l1Var), new com.google.common.base.s0() { // from class: androidx.media3.common.z3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.n3(hVar, l1Var);
                }
            }, false, false);
        }
    }

    protected final void c5() {
        l5();
        if (!this.f47996j1.isEmpty() || this.f47999m1) {
            return;
        }
        h5(z4(), false, false);
    }

    @Override // androidx.media3.common.m1
    public final l1 d() {
        l5();
        return this.f47998l1.f48060m;
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final void d0(final boolean z10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(26)) {
            j5(P4(z10, 1), new com.google.common.base.s0() { // from class: androidx.media3.common.n3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.c4(hVar, z10);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public final PlaybackException e() {
        l5();
        return this.f47998l1.f48053f;
    }

    @Override // androidx.media3.common.m1
    public final void e1(final boolean z10, int i10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(34)) {
            j5(P4(z10, i10), new com.google.common.base.s0() { // from class: androidx.media3.common.a4
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.b4(hVar, z10);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final androidx.media3.common.h f() {
        l5();
        return this.f47998l1.f48062o;
    }

    @Override // androidx.media3.common.m1
    public final void g(final float f10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(24)) {
            j5(a5(f10, 0), new com.google.common.base.s0() { // from class: androidx.media3.common.j3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.O3(hVar, f10);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void g0() {
        l5();
        final h hVar = this.f47998l1;
        if (g5(24) && this.f47998l1.f48064q != 0.0f) {
            j5(a5(0.0f, 1), new com.google.common.base.s0() { // from class: androidx.media3.common.u2
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.T2(hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void g1(@androidx.annotation.q0 Surface surface) {
        j4(surface);
    }

    @Override // androidx.media3.common.m1
    public final void g2() {
        j4(null);
    }

    @Override // androidx.media3.common.m1
    public final int getPlaybackState() {
        l5();
        return this.f47998l1.f48051d;
    }

    @Override // androidx.media3.common.m1
    public final int getRepeatMode() {
        l5();
        return this.f47998l1.f48054g;
    }

    @Override // androidx.media3.common.m1
    public final long h2() {
        l5();
        return m4(this.f47998l1, this.f48445f1);
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final void i0() {
        l5();
        final h hVar = this.f47998l1;
        if (g5(26)) {
            j5(H4(1), new com.google.common.base.s0() { // from class: androidx.media3.common.q3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.q3(hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void j2(int i10, final List<z0> list) {
        l5();
        com.google.common.base.j0.d(i10 >= 0);
        final h hVar = this.f47998l1;
        int iY = hVar.A.y();
        if (!g5(20) || list.isEmpty()) {
            return;
        }
        final int iMin = Math.min(i10, iY);
        j5(E4(iMin, list), new com.google.common.base.s0() { // from class: androidx.media3.common.b3
            @Override // com.google.common.base.s0
            public final Object get() {
                return g4.w3(this.f47829a, hVar, list, iMin);
            }
        }, false, false);
    }

    @Override // androidx.media3.common.m1
    public final t4 k0() {
        l5();
        return this.f47998l1.f48061n;
    }

    protected final void k5() {
        if (Thread.currentThread() != this.f47994h1.getThread()) {
            throw new IllegalStateException(androidx.media3.common.util.r1.V("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\n", Thread.currentThread().getName(), this.f47994h1.getThread().getName()));
        }
    }

    @Override // androidx.media3.common.m1
    public final void l0(@androidx.annotation.q0 SurfaceHolder surfaceHolder) {
        j4(surfaceHolder);
    }

    @Override // androidx.media3.common.m1
    public final long m2() {
        l5();
        return w() ? Math.max(this.f47998l1.K.get(), this.f47998l1.I.get()) : W0();
    }

    @Override // androidx.media3.common.m1
    public final int n0() {
        l5();
        return this.f47998l1.f48069v;
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final void n1() {
        l5();
        final h hVar = this.f47998l1;
        if (g5(26)) {
            j5(G4(1), new com.google.common.base.s0() { // from class: androidx.media3.common.e3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.I3(hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void p(final int i10, int i11, final List<z0> list) {
        l5();
        com.google.common.base.j0.d(i10 >= 0 && i10 <= i11);
        final h hVar = this.f47998l1;
        int iY = hVar.A.y();
        if (!g5(20) || i10 > iY) {
            return;
        }
        final int iMin = Math.min(i11, iY);
        j5(M4(i10, iMin, list), new com.google.common.base.s0() { // from class: androidx.media3.common.t2
            @Override // com.google.common.base.s0
            public final Object get() {
                return g4.j3(this.f48594a, hVar, list, iMin, i10);
            }
        }, false, false);
    }

    @Override // androidx.media3.common.m1
    public final boolean p0() {
        l5();
        return this.f47998l1.f48049b;
    }

    @Override // androidx.media3.common.m1
    public final void prepare() {
        l5();
        final h hVar = this.f47998l1;
        if (g5(2)) {
            j5(J4(), new com.google.common.base.s0() { // from class: androidx.media3.common.x3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.i3(hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void q0(final boolean z10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(14)) {
            j5(W4(z10), new com.google.common.base.s0() { // from class: androidx.media3.common.c3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.P3(hVar, z10);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final androidx.media3.common.util.v0 q1() {
        l5();
        return this.f47998l1.f48071x;
    }

    @Override // androidx.media3.common.m1
    public final void release() {
        l5();
        final h hVar = this.f47998l1;
        if (g5(32)) {
            j5(K4(), new com.google.common.base.s0() { // from class: androidx.media3.common.l3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return hVar;
                }
            }, false, false);
            this.f47999m1 = true;
            this.f47993g1.n();
            h.a aVarB = this.f47998l1.b();
            aVarB.o0(1);
            aVarB.B0(g.f48047a);
            aVarB.a0(new i4(m4(hVar, this.f48445f1)));
            aVarB.U(hVar.I);
            aVarB.j0(false);
            this.f47998l1 = aVarB.S();
        }
    }

    @Override // androidx.media3.common.m1
    public final int s() {
        l5();
        return this.f47998l1.f48063p;
    }

    @Override // androidx.media3.common.m1
    public final int s2() {
        l5();
        return n4(this.f47998l1);
    }

    @Override // androidx.media3.common.m1
    public final void setRepeatMode(final int i10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(15)) {
            j5(V4(i10), new com.google.common.base.s0() { // from class: androidx.media3.common.h3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.o3(hVar, i10);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void stop() {
        l5();
        final h hVar = this.f47998l1;
        if (g5(3)) {
            j5(b5(), new com.google.common.base.s0() { // from class: androidx.media3.common.w3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.H3(this.f49165a, hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final long t0() {
        l5();
        return this.f47998l1.f48059l;
    }

    @y5.g
    protected c u4(z0 z0Var) {
        c.a aVar = new c.a(new e());
        aVar.z(z0Var);
        aVar.u(true);
        aVar.v(true);
        return aVar.q();
    }

    @Override // androidx.media3.common.m1
    public final void v(@androidx.annotation.q0 Surface surface) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(27)) {
            if (surface == null) {
                j4(null);
            } else {
                j5(Y4(surface), new com.google.common.base.s0() { // from class: androidx.media3.common.w2
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return g4.a4(hVar);
                    }
                }, false, false);
            }
        }
    }

    @Override // androidx.media3.common.m1
    public final void v2(@androidx.annotation.q0 SurfaceView surfaceView) {
        j4(surfaceView);
    }

    @y5.g
    protected h v4(h hVar) {
        return hVar;
    }

    @Override // androidx.media3.common.m1
    public final boolean w() {
        l5();
        return this.f47998l1.F != -1;
    }

    @Override // androidx.media3.common.m1
    public final long x() {
        l5();
        return this.f47998l1.L.get();
    }

    @Override // androidx.media3.common.m1
    public final int x0() {
        l5();
        return o4(this.f47998l1, this.f48445f1, this.f47997k1);
    }

    @Override // androidx.media3.common.m1
    public final void x2(final int i10, int i11, int i12) {
        l5();
        com.google.common.base.j0.d(i10 >= 0 && i11 >= i10 && i12 >= 0);
        final h hVar = this.f47998l1;
        int iY = hVar.A.y();
        if (g5(20) && iY != 0 && i10 < iY) {
            final int iMin = Math.min(i11, iY);
            final int iMin2 = Math.min(i12, iY - (iMin - i10));
            if (i10 != iMin && iMin2 != i10) {
                j5(I4(i10, iMin, iMin2), new com.google.common.base.s0() { // from class: androidx.media3.common.p3
                    @Override // com.google.common.base.s0
                    public final Object get() {
                        return g4.z3(this.f48558a, hVar, i10, iMin, iMin2);
                    }
                }, false, false);
            }
        }
    }

    @Override // androidx.media3.common.m1
    public final void y0(@androidx.annotation.q0 TextureView textureView) {
        j4(textureView);
    }

    @Override // androidx.media3.common.m1
    public final void z0(final androidx.media3.common.h hVar, boolean z10) {
        l5();
        final h hVar2 = this.f47998l1;
        if (g5(35)) {
            j5(O4(hVar, z10), new com.google.common.base.s0() { // from class: androidx.media3.common.r3
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.l3(hVar2, hVar);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final void z1(final boolean z10) {
        l5();
        final h hVar = this.f47998l1;
        if (g5(1)) {
            j5(S4(z10), new com.google.common.base.s0() { // from class: androidx.media3.common.b2
                @Override // com.google.common.base.s0
                public final Object get() {
                    return g4.Q3(hVar, z10);
                }
            }, false, false);
        }
    }

    @Override // androidx.media3.common.m1
    public final boolean z2() {
        l5();
        return this.f47998l1.f48055h;
    }

    @y5.g
    protected abstract h z4();

    protected g4(Looper looper, androidx.media3.common.util.k kVar) {
        this.f47994h1 = looper;
        this.f47995i1 = kVar.c(looper, null);
        this.f47996j1 = y9.z();
        this.f47997k1 = new o4.b();
        this.f47993g1 = new androidx.media3.common.util.b0<>(looper, kVar, new b0.b() { // from class: androidx.media3.common.f3
            @Override // androidx.media3.common.util.b0.b
            public final void a(Object obj, i0 i0Var) {
                g4.m3(this.f47985a, (m1.g) obj, i0Var);
            }
        });
    }
}