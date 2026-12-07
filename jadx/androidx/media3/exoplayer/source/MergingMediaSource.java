package androidx.media3.exoplayer.source;

import androidx.media3.common.o4;
import androidx.media3.common.z0;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.j8;
import com.google.common.collect.k8;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class MergingMediaSource extends f<Integer> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f52882x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final androidx.media3.common.z0 f52883y;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f52884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f52885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s0[] f52886m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<List<c>> f52887n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o4[] f52888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList<s0> f52889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h f52890q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map<Object, Long> f52891r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final j8<Object, d> f52892s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f52893t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long[][] f52894u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private IllegalMergeException f52895v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f52896w;

    public static final class IllegalMergeException extends IOException {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f52897b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f52898a;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public IllegalMergeException(int i10) {
            this.f52898a = i10;
        }
    }

    private static final class b extends a0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f52899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long[] f52900g;

        public b(o4 o4Var, Map<Object, Long> map) {
            super(o4Var);
            int iY = o4Var.y();
            this.f52900g = new long[o4Var.y()];
            o4.d dVar = new o4.d();
            for (int i10 = 0; i10 < iY; i10++) {
                this.f52900g[i10] = o4Var.x(i10, dVar, 0L).f48532m;
            }
            int iP = o4Var.p();
            this.f52899f = new long[iP];
            o4.b bVar = new o4.b();
            for (int i11 = 0; i11 < iP; i11++) {
                o4Var.n(i11, bVar, true);
                Long l10 = map.get(bVar.f48500b);
                l10.getClass();
                long jLongValue = l10.longValue();
                long[] jArr = this.f52899f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f48502d : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = bVar.f48502d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f52900g;
                    int i12 = bVar.f48501c;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            super.n(i10, bVar, z10);
            bVar.f48502d = this.f52899f[i10];
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public o4.d x(int i10, o4.d dVar, long j10) {
            long jMin;
            super.x(i10, dVar, j10);
            long j11 = this.f52900g[i10];
            dVar.f48532m = j11;
            if (j11 != -9223372036854775807L) {
                long j12 = dVar.f48531l;
                jMin = j12 == -9223372036854775807L ? dVar.f48531l : Math.min(j12, j11);
            }
            dVar.f48531l = jMin;
            return dVar;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0.b f52901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r0 f52902b;

        private c(s0.b bVar, r0 r0Var) {
            this.f52901a = bVar;
            this.f52902b = r0Var;
        }
    }

    static {
        z0.c cVar = new z0.c();
        cVar.E("MergingMediaSource");
        f52883y = cVar.a();
    }

    public MergingMediaSource(boolean z10, s0... s0VarArr) {
        this(z10, false, s0VarArr);
    }

    private void E0() {
        o4.b bVar = new o4.b();
        for (int i10 = 0; i10 < this.f52893t; i10++) {
            long j10 = -this.f52888o[0].n(i10, bVar, false).f48503e;
            int i11 = 1;
            while (true) {
                o4[] o4VarArr = this.f52888o;
                if (i11 < o4VarArr.length) {
                    this.f52894u[i10][i11] = j10 - (-o4VarArr[i11].n(i10, bVar, false).f48503e);
                    i11++;
                }
            }
        }
    }

    private void I0() {
        o4[] o4VarArr;
        o4.b bVar = new o4.b();
        for (int i10 = 0; i10 < this.f52893t; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                o4VarArr = this.f52888o;
                if (i11 >= o4VarArr.length) {
                    break;
                }
                long j11 = o4VarArr[i11].n(i10, bVar, false).f48502d;
                if (j11 != -9223372036854775807L) {
                    long j12 = j11 + this.f52894u[i10][i11];
                    if (j10 == Long.MIN_VALUE || j12 < j10) {
                        j10 = j12;
                    }
                }
                i11++;
            }
            Object objV = o4VarArr[0].v(i10);
            this.f52891r.put(objV, Long.valueOf(j10));
            Iterator<d> it = this.f52892s.get(objV).iterator();
            while (it.hasNext()) {
                it.next().B(0L, j10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        int length = this.f52886m.length;
        r0[] r0VarArr = new r0[length];
        int i10 = this.f52888o[0].i(bVar.f53722a);
        for (int i11 = 0; i11 < length; i11++) {
            s0.b bVarA = bVar.a(this.f52888o[i11].v(i10));
            r0VarArr[i11] = this.f52886m[i11].D(bVarA, bVar2, j10 - this.f52894u[i10][i11]);
            this.f52887n.get(i11).add(new c(bVarA, r0VarArr[i11]));
        }
        d1 d1Var = new d1(this.f52890q, this.f52894u[i10], r0VarArr);
        if (!this.f52885l) {
            return d1Var;
        }
        Long l10 = this.f52891r.get(bVar.f53722a);
        l10.getClass();
        d dVar = new d(d1Var, false, 0L, l10.longValue(), this.f52896w);
        this.f52892s.put(bVar.f53722a, dVar);
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    @androidx.annotation.q0
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public s0.b y0(Integer num, s0.b bVar) {
        List<c> list = this.f52887n.get(num.intValue());
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).f52901a.equals(bVar)) {
                return this.f52887n.get(0).get(i10).f52901a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public void B0(Integer num, s0 s0Var, o4 o4Var) {
        if (this.f52895v != null) {
            return;
        }
        if (this.f52893t == -1) {
            this.f52893t = o4Var.p();
        } else if (o4Var.p() != this.f52893t) {
            this.f52895v = new IllegalMergeException(0);
            return;
        }
        if (this.f52894u.length == 0) {
            this.f52894u = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f52893t, this.f52888o.length);
        }
        this.f52889p.remove(s0Var);
        this.f52888o[num.intValue()] = o4Var;
        if (this.f52889p.isEmpty()) {
            if (this.f52884k) {
                E0();
            }
            o4 bVar = this.f52888o[0];
            if (this.f52885l) {
                I0();
                bVar = new b(bVar, this.f52891r);
            }
            p0(bVar);
        }
    }

    @androidx.media3.common.util.u
    public void H0(boolean z10) {
        this.f52896w = z10;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void M(androidx.media3.common.z0 z0Var) {
        this.f52886m[0].M(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(androidx.media3.common.z0 z0Var) {
        s0[] s0VarArr = this.f52886m;
        return s0VarArr.length > 0 && s0VarArr[0].R(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public androidx.media3.common.z0 b() {
        s0[] s0VarArr = this.f52886m;
        return s0VarArr.length > 0 ? s0VarArr[0].b() : f52883y;
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        super.o0(m1Var);
        for (int i10 = 0; i10 < this.f52886m.length; i10++) {
            C0(Integer.valueOf(i10), this.f52886m[i10]);
        }
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void q0() {
        super.q0();
        Arrays.fill(this.f52888o, (Object) null);
        this.f52893t = -1;
        this.f52895v = null;
        this.f52889p.clear();
        Collections.addAll(this.f52889p, this.f52886m);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        if (this.f52885l) {
            d dVar = (d) r0Var;
            Iterator<Map.Entry<Object, d>> it = this.f52892s.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, d> next = it.next();
                if (next.getValue().equals(dVar)) {
                    this.f52892s.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            r0Var = dVar.f53131a;
        }
        d1 d1Var = (d1) r0Var;
        for (int i10 = 0; i10 < this.f52886m.length; i10++) {
            List<c> list = this.f52887n.get(i10);
            r0 r0VarN = d1Var.n(i10);
            int i11 = 0;
            while (true) {
                if (i11 >= list.size()) {
                    break;
                }
                if (list.get(i11).f52902b.equals(r0VarN)) {
                    list.remove(i11);
                    break;
                }
                i11++;
            }
            this.f52886m[i10].r(d1Var.n(i10));
        }
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.s0
    public void v() throws IOException {
        IllegalMergeException illegalMergeException = this.f52895v;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.v();
    }

    public MergingMediaSource(s0... s0VarArr) {
        this(false, false, s0VarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, s0... s0VarArr) {
        this(z10, z11, new m(), s0VarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, h hVar, s0... s0VarArr) {
        this.f52884k = z10;
        this.f52885l = z11;
        this.f52886m = s0VarArr;
        this.f52890q = hVar;
        this.f52889p = new ArrayList<>(Arrays.asList(s0VarArr));
        this.f52893t = -1;
        this.f52887n = new ArrayList(s0VarArr.length);
        for (int i10 = 0; i10 < s0VarArr.length; i10++) {
            this.f52887n.add(new ArrayList());
        }
        this.f52888o = new o4[s0VarArr.length];
        this.f52894u = new long[0][];
        this.f52891r = new HashMap();
        this.f52892s = k8.e(8).b(2).a();
    }
}