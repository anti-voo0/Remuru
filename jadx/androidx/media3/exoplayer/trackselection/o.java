package androidx.media3.exoplayer.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.r4;
import androidx.media3.common.t4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.y0;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.h5;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.k5;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.trackselection.a;
import androidx.media3.exoplayer.trackselection.o;
import androidx.media3.exoplayer.trackselection.v;
import androidx.media3.exoplayer.trackselection.y;
import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.collect.k6;
import com.google.common.collect.n3;
import com.google.common.collect.y6;
import com.google.common.collect.z8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: DefaultTrackSelector.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class o extends y implements i5.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final int f53950n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static final int f53951o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected static final int f53952p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f53953q = 0.98f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f53955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final Context f53956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v.b f53957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private e f53958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    @androidx.annotation.b0("lock")
    private Thread f53959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private androidx.media3.exoplayer.util.n f53960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.media3.common.h f53961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f53962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f53948l = "DefaultTrackSelector";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f53949m = "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final z8<Integer> f53954r = z8.v(new androidx.media3.exoplayer.trackselection.d());

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class b extends i<b> implements Comparable<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f53963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f53964f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        private final String f53965g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final e f53966h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f53967i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f53968j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f53969k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f53970l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f53971m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f53972n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f53973o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f53974p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f53975q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f53976r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f53977s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f53978t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f53979u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f53980v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f53981w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f53982x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f53983y;

        /* JADX WARN: Multi-variable type inference failed */
        public b(int i10, q4 q4Var, int i11, e eVar, int i12, boolean z10, k0<m0> k0Var, int i13) {
            int i14;
            int iN;
            int iN2;
            super(i10, q4Var, i11);
            this.f53966h = eVar;
            int i15 = eVar.H0 ? 24 : 16;
            this.f53972n = eVar.D0 && (i13 & i15) != 0;
            this.f53965g = o.c0(this.f54020d.f48316d);
            this.f53967i = i5.D(i12, false);
            int i16 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i16 >= eVar.f48640q.size()) {
                    iN = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    iN = o.N(this.f54020d, (String) eVar.f48640q.get(i16), false);
                    if (iN > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f53969k = i16;
            this.f53968j = iN;
            this.f53970l = o.R(this.f54020d.f48318f, eVar.f48642s);
            this.f53971m = o.M(this.f54020d, eVar.f48641r);
            m0 m0Var = this.f54020d;
            int i17 = m0Var.f48318f;
            this.f53973o = i17 == 0 || (i17 & 1) != 0;
            this.f53976r = (m0Var.f48317e & 1) != 0;
            this.f53983y = o.W(m0Var);
            m0 m0Var2 = this.f54020d;
            int i18 = m0Var2.H;
            this.f53977s = i18;
            this.f53978t = m0Var2.I;
            int i19 = m0Var2.f48322j;
            this.f53979u = i19;
            this.f53964f = (i19 == -1 || i19 <= eVar.f48644u) && (i18 == -1 || i18 <= eVar.f48643t) && k0Var.apply(m0Var2);
            String[] strArrS0 = r1.S0();
            int i20 = 0;
            while (true) {
                if (i20 >= strArrS0.length) {
                    iN2 = 0;
                    i20 = Integer.MAX_VALUE;
                    break;
                } else {
                    iN2 = o.N(this.f54020d, strArrS0[i20], false);
                    if (iN2 > 0) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            this.f53974p = i20;
            this.f53975q = iN2;
            int i21 = 0;
            while (true) {
                if (i21 < eVar.f48645v.size()) {
                    String str = this.f54020d.f48328p;
                    if (str != null && str.equals(eVar.f48645v.get(i21))) {
                        i14 = i21;
                        break;
                    }
                    i21++;
                } else {
                    break;
                }
            }
            this.f53980v = i14;
            this.f53981w = (i12 & i5.R0) == 128;
            this.f53982x = (i12 & 64) == 64;
            this.f53963e = f(i12, z10, i15);
        }

        public static int c(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static k6<b> e(int i10, q4 q4Var, e eVar, int[] iArr, boolean z10, k0<m0> k0Var, int i11) {
            k6.a aVarS = k6.s();
            for (int i12 = 0; i12 < q4Var.f48570a; i12++) {
                aVarS.j(new b(i10, q4Var, i12, eVar, iArr[i12], z10, k0Var, i11));
            }
            return aVarS.e();
        }

        private int f(int i10, boolean z10, int i11) {
            if (!i5.D(i10, this.f53966h.J0)) {
                return 0;
            }
            if (!this.f53964f && !this.f53966h.C0) {
                return 0;
            }
            e eVar = this.f53966h;
            if (eVar.f48646w.f48657a == 2 && !o.d0(eVar, i10, this.f54020d)) {
                return 0;
            }
            if (!i5.D(i10, false) || !this.f53964f || this.f54020d.f48322j == -1) {
                return 1;
            }
            e eVar2 = this.f53966h;
            if (eVar2.G || eVar2.F) {
                return 1;
            }
            return ((!eVar2.L0 && z10) || eVar2.f48646w.f48657a == 2 || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        public int a() {
            return this.f53963e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            z8 z8VarL0 = (this.f53964f && this.f53967i) ? o.f53954r : o.f53954r.l0();
            n3 n3VarJ = n3.n().k(this.f53967i, bVar.f53967i).j(Integer.valueOf(this.f53969k), Integer.valueOf(bVar.f53969k), z8.c0().l0()).f(this.f53968j, bVar.f53968j).f(this.f53970l, bVar.f53970l).j(Integer.valueOf(this.f53971m), Integer.valueOf(bVar.f53971m), z8.c0().l0()).k(this.f53976r, bVar.f53976r).k(this.f53973o, bVar.f53973o).j(Integer.valueOf(this.f53974p), Integer.valueOf(bVar.f53974p), z8.c0().l0()).f(this.f53975q, bVar.f53975q).k(this.f53964f, bVar.f53964f).j(Integer.valueOf(this.f53980v), Integer.valueOf(bVar.f53980v), z8.c0().l0());
            if (this.f53966h.F) {
                n3VarJ = n3VarJ.j(Integer.valueOf(this.f53979u), Integer.valueOf(bVar.f53979u), o.f53954r.l0());
            }
            n3 n3VarJ2 = n3VarJ.k(this.f53981w, bVar.f53981w).k(this.f53982x, bVar.f53982x).k(this.f53983y, bVar.f53983y).j(Integer.valueOf(this.f53977s), Integer.valueOf(bVar.f53977s), z8VarL0).j(Integer.valueOf(this.f53978t), Integer.valueOf(bVar.f53978t), z8VarL0);
            if (Objects.equals(this.f53965g, bVar.f53965g)) {
                n3VarJ2 = n3VarJ2.j(Integer.valueOf(this.f53979u), Integer.valueOf(bVar.f53979u), z8VarL0);
            }
            return n3VarJ2.m();
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean b(b bVar) {
            int i10;
            String str;
            int i11;
            if (!this.f53966h.F0 && ((i11 = this.f54020d.H) == -1 || i11 != bVar.f54020d.H)) {
                return false;
            }
            if (!this.f53972n && ((str = this.f54020d.f48328p) == null || !TextUtils.equals(str, bVar.f54020d.f48328p))) {
                return false;
            }
            e eVar = this.f53966h;
            if (!eVar.E0 && ((i10 = this.f54020d.I) == -1 || i10 != bVar.f54020d.I)) {
                return false;
            }
            if (eVar.G0) {
                return true;
            }
            return this.f53981w == bVar.f53981w && this.f53982x == bVar.f53982x;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class c extends i<c> implements Comparable<c> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f53984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f53985f;

        public c(int i10, q4 q4Var, int i11, e eVar, int i12) {
            super(i10, q4Var, i11);
            this.f53984e = i5.D(i12, eVar.J0) ? 1 : 0;
            this.f53985f = this.f54020d.g();
        }

        public static int c(List<c> list, List<c> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static k6<c> e(int i10, q4 q4Var, e eVar, int[] iArr) {
            k6.a aVarS = k6.s();
            for (int i11 = 0; i11 < q4Var.f48570a; i11++) {
                aVarS.j(new c(i10, q4Var, i11, eVar, iArr[i11]));
            }
            return aVarS.e();
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        public int a() {
            return this.f53984e;
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        public /* bridge */ /* synthetic */ boolean b(i iVar) {
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f53985f, cVar.f53985f);
        }

        public boolean f(c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f53986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f53987b;

        public d(m0 m0Var, int i10) {
            this.f53986a = (m0Var.f48317e & 1) != 0;
            this.f53987b = i5.D(i10, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return n3.n().k(this.f53987b, dVar.f53987b).k(this.f53986a, dVar.f53986a).m();
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    public static final class e extends t4 {
        public static final e P0;

        @Deprecated
        public static final e Q0;
        private static final String R0;
        private static final String S0;
        private static final String T0;
        private static final String U0;
        private static final String V0;
        private static final String W0;
        private static final String X0;
        private static final String Y0;
        private static final String Z0;

        /* JADX INFO: renamed from: a1, reason: collision with root package name */
        private static final String f53988a1;

        /* JADX INFO: renamed from: b1, reason: collision with root package name */
        private static final String f53989b1;

        /* JADX INFO: renamed from: c1, reason: collision with root package name */
        private static final String f53990c1;

        /* JADX INFO: renamed from: d1, reason: collision with root package name */
        private static final String f53991d1;

        /* JADX INFO: renamed from: e1, reason: collision with root package name */
        private static final String f53992e1;

        /* JADX INFO: renamed from: f1, reason: collision with root package name */
        private static final String f53993f1;

        /* JADX INFO: renamed from: g1, reason: collision with root package name */
        private static final String f53994g1;

        /* JADX INFO: renamed from: h1, reason: collision with root package name */
        private static final String f53995h1;

        /* JADX INFO: renamed from: i1, reason: collision with root package name */
        private static final String f53996i1;

        /* JADX INFO: renamed from: j1, reason: collision with root package name */
        private static final String f53997j1;
        public final boolean A0;
        public final boolean B0;
        public final boolean C0;
        public final boolean D0;
        public final boolean E0;
        public final boolean F0;
        public final boolean G0;
        public final boolean H0;
        public final boolean I0;
        public final boolean J0;
        public final boolean K0;
        public final boolean L0;
        public final boolean M0;
        private final SparseArray<Map<f2, g>> N0;
        private final SparseBooleanArray O0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final boolean f53998y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public final boolean f53999z0;

        static {
            e eVarK = new a().K();
            P0 = eVarK;
            Q0 = eVarK;
            R0 = Integer.toString(1000, 36);
            S0 = Integer.toString(1001, 36);
            T0 = Integer.toString(1002, 36);
            U0 = Integer.toString(1003, 36);
            V0 = Integer.toString(1004, 36);
            W0 = Integer.toString(1005, 36);
            X0 = Integer.toString(1006, 36);
            Y0 = Integer.toString(1007, 36);
            Z0 = Integer.toString(1008, 36);
            f53988a1 = Integer.toString(1009, 36);
            f53989b1 = Integer.toString(1010, 36);
            f53990c1 = Integer.toString(1011, 36);
            f53991d1 = Integer.toString(1012, 36);
            f53992e1 = Integer.toString(1013, 36);
            f53993f1 = Integer.toString(1014, 36);
            f53994g1 = Integer.toString(1015, 36);
            f53995h1 = Integer.toString(1016, 36);
            f53996i1 = Integer.toString(1017, 36);
            f53997j1 = Integer.toString(1018, 36);
        }

        private static boolean S(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean T(SparseArray<Map<f2, g>> sparseArray, SparseArray<Map<f2, g>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !U(sparseArray.valueAt(i10), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean U(Map<f2, g> map, Map<f2, g> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<f2, g> entry : map.entrySet()) {
                f2 key = entry.getKey();
                if (!map2.containsKey(key) || !Objects.equals(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        public static e W(Bundle bundle) {
            return new a(bundle).K();
        }

        @Deprecated
        public static e X(Context context) {
            return P0;
        }

        private static int[] Y(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                iArr[i10] = sparseBooleanArray.keyAt(i10);
            }
            return iArr;
        }

        private static void c0(Bundle bundle, SparseArray<Map<f2, g>> sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                for (Map.Entry<f2, g> entry : sparseArray.valueAt(i10).entrySet()) {
                    g value = entry.getValue();
                    if (value != null) {
                        sparseArray2.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(f53989b1, com.google.common.primitives.l.E(arrayList));
                bundle.putParcelableArrayList(f53990c1, androidx.media3.common.util.i.i(arrayList2, new p()));
                bundle.putSparseParcelableArray(f53991d1, androidx.media3.common.util.i.k(sparseArray2, new q()));
            }
        }

        @Override // androidx.media3.common.t4
        public Bundle P() {
            Bundle bundleP = super.P();
            bundleP.putBoolean(R0, this.f53998y0);
            bundleP.putBoolean(S0, this.f53999z0);
            bundleP.putBoolean(T0, this.A0);
            bundleP.putBoolean(f53993f1, this.B0);
            bundleP.putBoolean(U0, this.C0);
            bundleP.putBoolean(V0, this.D0);
            bundleP.putBoolean(W0, this.E0);
            bundleP.putBoolean(X0, this.F0);
            bundleP.putBoolean(f53994g1, this.G0);
            bundleP.putBoolean(f53997j1, this.H0);
            bundleP.putBoolean(f53995h1, this.I0);
            bundleP.putBoolean(Y0, this.J0);
            bundleP.putBoolean(Z0, this.K0);
            bundleP.putBoolean(f53988a1, this.L0);
            bundleP.putBoolean(f53996i1, this.M0);
            c0(bundleP, this.N0);
            bundleP.putIntArray(f53992e1, Y(this.O0));
            return bundleP;
        }

        @Override // androidx.media3.common.t4
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public a M() {
            return new a();
        }

        public boolean Z(int i10) {
            return this.O0.get(i10);
        }

        @q0
        @Deprecated
        public g a0(int i10, f2 f2Var) {
            Map<f2, g> map = this.N0.get(i10);
            if (map != null) {
                return map.get(f2Var);
            }
            return null;
        }

        @Deprecated
        public boolean b0(int i10, f2 f2Var) {
            Map<f2, g> map = this.N0.get(i10);
            return map != null && map.containsKey(f2Var);
        }

        @Override // androidx.media3.common.t4
        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (super.equals(eVar) && this.f53998y0 == eVar.f53998y0 && this.f53999z0 == eVar.f53999z0 && this.A0 == eVar.A0 && this.B0 == eVar.B0 && this.C0 == eVar.C0 && this.D0 == eVar.D0 && this.E0 == eVar.E0 && this.F0 == eVar.F0 && this.G0 == eVar.G0 && this.H0 == eVar.H0 && this.I0 == eVar.I0 && this.J0 == eVar.J0 && this.K0 == eVar.K0 && this.L0 == eVar.L0 && this.M0 == eVar.M0 && S(this.O0, eVar.O0) && T(this.N0, eVar.N0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.common.t4
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f53998y0 ? 1 : 0)) * 31) + (this.f53999z0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31) + (this.B0 ? 1 : 0)) * 31) + (this.C0 ? 1 : 0)) * 31) + (this.D0 ? 1 : 0)) * 31) + (this.E0 ? 1 : 0)) * 31) + (this.F0 ? 1 : 0)) * 31) + (this.G0 ? 1 : 0)) * 31) + (this.H0 ? 1 : 0)) * 31) + (this.I0 ? 1 : 0)) * 31) + (this.J0 ? 1 : 0)) * 31) + (this.K0 ? 1 : 0)) * 31) + (this.L0 ? 1 : 0)) * 31) + (this.M0 ? 1 : 0);
        }

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        public static final class a extends t4.c {
            private boolean J;
            private boolean K;
            private boolean L;
            private boolean M;
            private boolean N;
            private boolean O;
            private boolean P;
            private boolean Q;
            private boolean R;
            private boolean S;
            private boolean T;
            private boolean U;
            private boolean V;
            private boolean W;
            private boolean X;
            private final SparseArray<Map<f2, g>> Y;
            private final SparseBooleanArray Z;

            private static SparseArray<Map<f2, g>> j1(SparseArray<Map<f2, g>> sparseArray) {
                SparseArray<Map<f2, g>> sparseArray2 = new SparseArray<>();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    sparseArray2.put(sparseArray.keyAt(i10), new HashMap(sparseArray.valueAt(i10)));
                }
                return sparseArray2;
            }

            private void k1() {
                this.J = true;
                this.K = false;
                this.L = true;
                this.M = false;
                this.N = true;
                this.O = false;
                this.P = false;
                this.Q = false;
                this.R = false;
                this.S = true;
                this.T = true;
                this.U = true;
                this.V = false;
                this.W = true;
                this.X = false;
            }

            private SparseBooleanArray l1(@q0 int[] iArr) {
                if (iArr == null) {
                    return new SparseBooleanArray();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
                for (int i10 : iArr) {
                    sparseBooleanArray.append(i10, true);
                }
                return sparseBooleanArray;
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void o2(Bundle bundle) {
                int[] intArray = bundle.getIntArray(e.f53989b1);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(e.f53990c1);
                k6 k6VarI = parcelableArrayList == null ? k6.I() : androidx.media3.common.util.i.d(new r(), parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(e.f53991d1);
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : androidx.media3.common.util.i.e(new s(), sparseParcelableArray);
                if (intArray == null || intArray.length != k6VarI.size()) {
                    return;
                }
                for (int i10 = 0; i10 < intArray.length; i10++) {
                    n2(intArray[i10], (f2) k6VarI.get(i10), (g) sparseArray.get(i10));
                }
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c A0(int i10) {
                super.A0(i10);
                return this;
            }

            @y5.a
            public a A1(Set<Integer> set) {
                super.V(set);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c B0(boolean z10) {
                super.B0(z10);
                return this;
            }

            @y5.a
            public a B1(boolean z10) {
                this.N = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c C0(boolean z10) {
                super.C0(z10);
                return this;
            }

            @y5.a
            public a C1(boolean z10) {
                this.U = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c D0(boolean z10) {
                super.D0(z10);
                return this;
            }

            @y5.a
            public a D1(boolean z10) {
                this.J = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c E0(int i10, boolean z10) {
                super.E0(i10, z10);
                return this;
            }

            @y5.a
            public a E1(boolean z10) {
                super.W(z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c F0(int i10, int i11, boolean z10) {
                super.F0(i10, i11, z10);
                return this;
            }

            @y5.a
            public a F1(boolean z10) {
                super.X(z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @Deprecated
            @y5.a
            public t4.c G0(Context context, boolean z10) {
                super.H0(z10);
                return this;
            }

            @y5.a
            public a G1(int i10) {
                super.Y(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c H0(boolean z10) {
                super.H0(z10);
                return this;
            }

            @y5.a
            public a H1(int i10) {
                super.Z(i10);
                return this;
            }

            @y5.a
            public a I1(int i10) {
                super.a0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c J(r4 r4Var) {
                super.J(r4Var);
                return this;
            }

            @y5.a
            public a J1(int i10) {
                super.b0(i10);
                return this;
            }

            @y5.a
            public a K1(int i10) {
                super.c0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c L(q4 q4Var) {
                super.L(q4Var);
                return this;
            }

            @y5.a
            public a L1(int i10, int i11) {
                super.d0(i10, i11);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c M() {
                super.M();
                return this;
            }

            @y5.a
            public a M1() {
                super.e0();
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c N(int i10) {
                super.N(i10);
                return this;
            }

            @y5.a
            public a N1(int i10) {
                super.f0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c O() {
                super.O();
                return this;
            }

            @y5.a
            public a O1(int i10) {
                super.g0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c P() {
                super.P();
                return this;
            }

            @y5.a
            public a P1(int i10, int i11) {
                super.h0(i10, i11);
                return this;
            }

            @y5.a
            public a Q1(r4 r4Var) {
                super.i0(r4Var);
                return this;
            }

            @y5.a
            public a R1(String... strArr) {
                super.j0(strArr);
                return this;
            }

            @y5.a
            public a S1(@q0 String str) {
                super.k0(str);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            protected t4.c T(t4 t4Var) {
                super.T(t4Var);
                return this;
            }

            @y5.a
            public a T1(String... strArr) {
                super.l0(strArr);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c U(t4.b bVar) {
                super.U(bVar);
                return this;
            }

            @y5.a
            public a U1(@q0 String str) {
                super.m0(str);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c V(Set set) {
                super.V(set);
                return this;
            }

            @y5.a
            public a V1(String... strArr) {
                super.n0(strArr);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c W(boolean z10) {
                super.W(z10);
                return this;
            }

            @y5.a
            public a W1(int i10) {
                super.o0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c X(boolean z10) {
                super.X(z10);
                return this;
            }

            @y5.a
            public a X1(String... strArr) {
                super.p0(strArr);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c Y(int i10) {
                super.Y(i10);
                return this;
            }

            @y5.a
            public a Y1(@q0 String str) {
                super.q0(str);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c Z(int i10) {
                super.Z(i10);
                return this;
            }

            @y5.a
            public a Z0(r4 r4Var) {
                super.J(r4Var);
                return this;
            }

            @y5.a
            public a Z1() {
                super.r0();
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c a0(int i10) {
                super.a0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
            public e K() {
                return new e(this);
            }

            @Deprecated
            @y5.a
            public a a2(Context context) {
                super.r0();
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c b0(int i10) {
                super.b0(i10);
                return this;
            }

            @y5.a
            public a b1(q4 q4Var) {
                super.L(q4Var);
                return this;
            }

            @y5.a
            public a b2(String... strArr) {
                super.t0(strArr);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c c0(int i10) {
                super.c0(i10);
                return this;
            }

            @y5.a
            public a c1() {
                super.M();
                return this;
            }

            @y5.a
            public a c2(int i10) {
                super.u0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c d0(int i10, int i11) {
                super.d0(i10, i11);
                return this;
            }

            @y5.a
            public a d1(int i10) {
                super.N(i10);
                return this;
            }

            @y5.a
            public a d2(String... strArr) {
                super.v0(strArr);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c e0() {
                super.e0();
                return this;
            }

            @Deprecated
            @y5.a
            public a e1(int i10, f2 f2Var) {
                Map<f2, g> map = this.Y.get(i10);
                if (map != null && map.containsKey(f2Var)) {
                    map.remove(f2Var);
                    if (map.isEmpty()) {
                        this.Y.remove(i10);
                    }
                }
                return this;
            }

            @y5.a
            public a e2(@q0 String str) {
                super.w0(str);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c f0(int i10) {
                super.f0(i10);
                return this;
            }

            @Deprecated
            @y5.a
            public a f1() {
                if (this.Y.size() == 0) {
                    return this;
                }
                this.Y.clear();
                return this;
            }

            @y5.a
            public a f2(String... strArr) {
                super.x0(strArr);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c g0(int i10) {
                super.g0(i10);
                return this;
            }

            @Deprecated
            @y5.a
            public a g1(int i10) {
                Map<f2, g> map = this.Y.get(i10);
                if (map != null && !map.isEmpty()) {
                    this.Y.remove(i10);
                }
                return this;
            }

            @y5.a
            public a g2(@q0 String str) {
                super.y0(str);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c h0(int i10, int i11) {
                super.h0(i10, i11);
                return this;
            }

            @y5.a
            public a h1() {
                super.O();
                return this;
            }

            @y5.a
            public a h2(String... strArr) {
                super.z0(strArr);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c i0(r4 r4Var) {
                super.i0(r4Var);
                return this;
            }

            @y5.a
            public a i1() {
                super.P();
                return this;
            }

            @y5.a
            public a i2(int i10) {
                super.A0(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c j0(String[] strArr) {
                super.j0(strArr);
                return this;
            }

            @y5.a
            public a j2(boolean z10) {
                super.B0(z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c k0(@q0 String str) {
                super.k0(str);
                return this;
            }

            @y5.a
            public a k2(int i10, boolean z10) {
                if (this.Z.get(i10) == z10) {
                    return this;
                }
                if (z10) {
                    this.Z.put(i10, true);
                    return this;
                }
                this.Z.delete(i10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c l0(String[] strArr) {
                super.l0(strArr);
                return this;
            }

            @y5.a
            public a l2(boolean z10) {
                super.C0(z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c m0(@q0 String str) {
                super.m0(str);
                return this;
            }

            @y5.a
            protected a m1(t4 t4Var) {
                super.T(t4Var);
                return this;
            }

            @y5.a
            public a m2(boolean z10) {
                super.D0(z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c n0(String[] strArr) {
                super.n0(strArr);
                return this;
            }

            @y5.a
            public a n1(boolean z10) {
                this.Q = z10;
                return this;
            }

            @Deprecated
            @y5.a
            public a n2(int i10, f2 f2Var, @q0 g gVar) {
                Map<f2, g> map = this.Y.get(i10);
                if (map == null) {
                    map = new HashMap<>();
                    this.Y.put(i10, map);
                }
                if (map.containsKey(f2Var) && Objects.equals(map.get(f2Var), gVar)) {
                    return this;
                }
                map.put(f2Var, gVar);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c o0(int i10) {
                super.o0(i10);
                return this;
            }

            @y5.a
            public a o1(boolean z10) {
                this.R = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c p0(String[] strArr) {
                super.p0(strArr);
                return this;
            }

            @y5.a
            public a p1(boolean z10) {
                this.O = z10;
                return this;
            }

            @y5.a
            public a p2(int i10, boolean z10) {
                super.E0(i10, z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c q0(@q0 String str) {
                super.q0(str);
                return this;
            }

            @y5.a
            public a q1(boolean z10) {
                this.P = z10;
                return this;
            }

            @y5.a
            public a q2(boolean z10) {
                this.V = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c r0() {
                super.r0();
                return this;
            }

            @y5.a
            public a r1(boolean z10) {
                this.S = z10;
                return this;
            }

            @y5.a
            public a r2(int i10, int i11, boolean z10) {
                super.F0(i10, i11, z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @Deprecated
            @y5.a
            public t4.c s0(Context context) {
                super.r0();
                return this;
            }

            @y5.a
            public a s1(boolean z10) {
                this.X = z10;
                return this;
            }

            @Deprecated
            @y5.a
            public a s2(Context context, boolean z10) {
                super.H0(z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c t0(String[] strArr) {
                super.t0(strArr);
                return this;
            }

            @y5.a
            public a t1(boolean z10) {
                this.W = z10;
                return this;
            }

            @y5.a
            public a t2(boolean z10) {
                super.H0(z10);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c u0(int i10) {
                super.u0(i10);
                return this;
            }

            @y5.a
            public a u1(boolean z10) {
                this.M = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c v0(String[] strArr) {
                super.v0(strArr);
                return this;
            }

            @y5.a
            public a v1(boolean z10) {
                this.K = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c w0(@q0 String str) {
                super.w0(str);
                return this;
            }

            @y5.a
            public a w1(boolean z10) {
                this.L = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c x0(String[] strArr) {
                super.x0(strArr);
                return this;
            }

            @y5.a
            public a x1(t4.b bVar) {
                super.U(bVar);
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c y0(@q0 String str) {
                super.y0(str);
                return this;
            }

            @y5.a
            public a y1(boolean z10) {
                this.T = z10;
                return this;
            }

            @Override // androidx.media3.common.t4.c
            @y5.a
            public t4.c z0(String[] strArr) {
                super.z0(strArr);
                return this;
            }

            @Deprecated
            @y5.a
            public a z1(int i10) {
                super.Y(i10);
                return this;
            }

            public a() {
                this.Y = new SparseArray<>();
                this.Z = new SparseBooleanArray();
                k1();
            }

            @y5.l(replacement = "this()")
            @Deprecated
            public a(Context context) {
                this();
            }

            private a(e eVar) {
                super(eVar);
                this.J = eVar.f53998y0;
                this.K = eVar.f53999z0;
                this.L = eVar.A0;
                this.M = eVar.B0;
                this.N = eVar.C0;
                this.O = eVar.D0;
                this.P = eVar.E0;
                this.Q = eVar.F0;
                this.R = eVar.G0;
                this.S = eVar.H0;
                this.T = eVar.I0;
                this.U = eVar.J0;
                this.V = eVar.K0;
                this.W = eVar.L0;
                this.X = eVar.M0;
                this.Y = j1(eVar.N0);
                this.Z = eVar.O0.clone();
            }

            private a(Bundle bundle) {
                super(bundle);
                k1();
                e eVar = e.P0;
                this.J = bundle.getBoolean(e.R0, eVar.f53998y0);
                this.K = bundle.getBoolean(e.S0, eVar.f53999z0);
                this.L = bundle.getBoolean(e.T0, eVar.A0);
                this.M = bundle.getBoolean(e.f53993f1, eVar.B0);
                this.N = bundle.getBoolean(e.U0, eVar.C0);
                this.O = bundle.getBoolean(e.V0, eVar.D0);
                this.P = bundle.getBoolean(e.W0, eVar.E0);
                this.Q = bundle.getBoolean(e.X0, eVar.F0);
                this.R = bundle.getBoolean(e.f53994g1, eVar.G0);
                this.S = bundle.getBoolean(e.f53997j1, eVar.H0);
                this.T = bundle.getBoolean(e.f53995h1, eVar.I0);
                this.U = bundle.getBoolean(e.Y0, eVar.J0);
                this.V = bundle.getBoolean(e.Z0, eVar.K0);
                this.W = bundle.getBoolean(e.f53988a1, eVar.L0);
                this.X = bundle.getBoolean(e.f53996i1, eVar.M0);
                this.Y = new SparseArray<>();
                o2(bundle);
                this.Z = l1(bundle.getIntArray(e.f53992e1));
            }
        }

        private e(a aVar) {
            super(aVar);
            this.f53998y0 = aVar.J;
            this.f53999z0 = aVar.K;
            this.A0 = aVar.L;
            this.B0 = aVar.M;
            this.C0 = aVar.N;
            this.D0 = aVar.O;
            this.E0 = aVar.P;
            this.F0 = aVar.Q;
            this.G0 = aVar.R;
            this.H0 = aVar.S;
            this.I0 = aVar.T;
            this.J0 = aVar.U;
            this.K0 = aVar.V;
            this.L0 = aVar.W;
            this.M0 = aVar.X;
            this.N0 = aVar.Y;
            this.O0 = aVar.Z;
        }
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    public static final class g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f54000e = r1.k1(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f54001f = Integer.toString(1, 36);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f54002g = Integer.toString(2, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f54004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f54005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f54006d;

        public g(int i10, int... iArr) {
            this(i10, iArr, 0);
        }

        @h1
        public static g b(Bundle bundle) {
            int i10 = bundle.getInt(f54000e, -1);
            int[] intArray = bundle.getIntArray(f54001f);
            int i11 = bundle.getInt(f54002g, -1);
            j0.d(i10 >= 0 && i11 >= 0);
            intArray.getClass();
            return new g(i10, intArray, i11);
        }

        public boolean a(int i10) {
            for (int i11 : this.f54004b) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        @h1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putInt(f54000e, this.f54003a);
            bundle.putIntArray(f54001f, this.f54004b);
            bundle.putInt(f54002g, this.f54006d);
            return bundle;
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && g.class == obj.getClass()) {
                g gVar = (g) obj;
                if (this.f54003a == gVar.f54003a && Arrays.equals(this.f54004b, gVar.f54004b) && this.f54006d == gVar.f54006d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((Arrays.hashCode(this.f54004b) + (this.f54003a * 31)) * 31) + this.f54006d;
        }

        @h1
        public g(int i10, int[] iArr, int i11) {
            this.f54003a = i10;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f54004b = iArrCopyOf;
            this.f54005c = iArr.length;
            this.f54006d = i11;
            Arrays.sort(iArrCopyOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class h extends i<h> implements Comparable<h> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f54007e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f54008f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f54009g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f54010h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f54011i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f54012j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f54013k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f54014l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f54015m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f54016n;

        /* JADX WARN: Multi-variable type inference failed */
        public h(int i10, q4 q4Var, int i11, e eVar, int i12, @q0 String str, @q0 String str2) {
            int iN;
            super(i10, q4Var, i11);
            int i13 = 0;
            this.f54008f = i5.D(i12, false);
            int i14 = this.f54020d.f48317e & (~eVar.C);
            this.f54009g = (i14 & 1) != 0;
            this.f54010h = (i14 & 2) != 0;
            k6 k6VarJ = str2 != null ? k6.J(str2) : eVar.f48648y.isEmpty() ? k6.J("") : eVar.f48648y;
            int i15 = 0;
            while (true) {
                if (i15 >= k6VarJ.size()) {
                    iN = 0;
                    i15 = Integer.MAX_VALUE;
                    break;
                } else {
                    iN = o.N(this.f54020d, (String) k6VarJ.get(i15), eVar.D);
                    if (iN > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f54011i = i15;
            this.f54012j = iN;
            int iR = o.R(this.f54020d.f48318f, str2 != null ? 1088 : eVar.A);
            this.f54013k = iR;
            m0 m0Var = this.f54020d;
            this.f54016n = (1088 & m0Var.f48318f) != 0;
            int iM = o.M(m0Var, eVar.f48649z);
            this.f54014l = iM;
            int iN2 = o.N(this.f54020d, str, o.c0(str) == null);
            this.f54015m = iN2;
            boolean z10 = iN > 0 || (eVar.f48648y.isEmpty() && iR > 0) || ((eVar.f48648y.isEmpty() && iM != Integer.MAX_VALUE) || this.f54009g || ((this.f54010h && iN2 > 0) || eVar.f48647x));
            if (i5.D(i12, eVar.J0) && z10) {
                i13 = 1;
            }
            this.f54007e = i13;
        }

        public static int c(List<h> list, List<h> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static k6<h> e(int i10, q4 q4Var, e eVar, int[] iArr, @q0 String str, @q0 String str2) {
            k6.a aVarS = k6.s();
            for (int i11 = 0; i11 < q4Var.f48570a; i11++) {
                aVarS.j(new h(i10, q4Var, i11, eVar, iArr[i11], str, str2));
            }
            return aVarS.e();
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        public int a() {
            return this.f54007e;
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        public /* bridge */ /* synthetic */ boolean b(i iVar) {
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            n3 n3VarF = n3.n().k(this.f54008f, hVar.f54008f).j(Integer.valueOf(this.f54011i), Integer.valueOf(hVar.f54011i), z8.c0().l0()).f(this.f54012j, hVar.f54012j).f(this.f54013k, hVar.f54013k).j(Integer.valueOf(this.f54014l), Integer.valueOf(hVar.f54014l), z8.c0().l0()).k(this.f54009g, hVar.f54009g).j(Boolean.valueOf(this.f54010h), Boolean.valueOf(hVar.f54010h), this.f54012j == 0 ? z8.c0() : z8.c0().l0()).f(this.f54015m, hVar.f54015m);
            if (this.f54013k == 0) {
                n3VarF = n3VarF.l(this.f54016n, hVar.f54016n);
            }
            return n3VarF.m();
        }

        public boolean f(h hVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static abstract class i<T extends i<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q4 f54018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f54019c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final m0 f54020d;

        /* JADX INFO: compiled from: DefaultTrackSelector.java */
        public interface a<T extends i<T>> {
            List<T> a(int i10, q4 q4Var, int[] iArr);
        }

        public i(int i10, q4 q4Var, int i11) {
            this.f54017a = i10;
            this.f54018b = q4Var;
            this.f54019c = i11;
            this.f54020d = q4Var.c(i11);
        }

        public abstract int a();

        public abstract boolean b(T t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    static final class j extends i<j> {
        private static final float A = 10.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f54021e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final e f54022f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f54023g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f54024h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f54025i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f54026j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f54027k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f54028l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f54029m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final int f54030n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f54031o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f54032p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f54033q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f54034r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final boolean f54035s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f54036t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f54037u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f54038v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f54039w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f54040x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f54041y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @q0
        private final String f54042z;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public j(int i10, q4 q4Var, int i11, e eVar, int i12, @q0 String str, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            int i14;
            int iN;
            String strJ;
            m0 m0Var;
            int i15;
            int i16;
            int i17;
            m0 m0Var2;
            int i18;
            int i19;
            int i20;
            super(i10, q4Var, i11);
            this.f54022f = eVar;
            int i21 = eVar.A0 ? 24 : 16;
            this.f54035s = eVar.f53999z0 && (i13 & i21) != 0;
            if (!z10 || (((i18 = (m0Var2 = this.f54020d).f48335w) != -1 && i18 > eVar.f48624a) || ((i19 = m0Var2.f48336x) != -1 && i19 > eVar.f48625b))) {
                z11 = false;
            } else {
                float f10 = m0Var2.A;
                if ((f10 == -1.0f || f10 <= eVar.f48626c) && ((i20 = m0Var2.f48322j) == -1 || i20 <= eVar.f48627d)) {
                    z11 = true;
                }
            }
            this.f54021e = z11;
            if (!z10 || (((i15 = (m0Var = this.f54020d).f48335w) != -1 && i15 < eVar.f48628e) || ((i16 = m0Var.f48336x) != -1 && i16 < eVar.f48629f))) {
                z12 = false;
            } else {
                float f11 = m0Var.A;
                if ((f11 == -1.0f || f11 >= eVar.f48630g) && ((i17 = m0Var.f48322j) == -1 || i17 >= eVar.f48631h)) {
                    z12 = true;
                }
            }
            this.f54023g = z12;
            this.f54024h = i5.D(i12, false);
            m0 m0Var3 = this.f54020d;
            float f12 = m0Var3.A;
            this.f54025i = f12 != -1.0f && f12 >= 10.0f;
            this.f54026j = m0Var3.f48322j;
            this.f54027k = m0Var3.g();
            int i22 = 0;
            while (true) {
                i14 = Integer.MAX_VALUE;
                if (i22 >= eVar.f48638o.size()) {
                    i22 = Integer.MAX_VALUE;
                    iN = 0;
                    break;
                } else {
                    iN = o.N(this.f54020d, (String) eVar.f48638o.get(i22), false);
                    if (iN > 0) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            this.f54029m = i22;
            this.f54030n = iN;
            this.f54031o = o.R(this.f54020d.f48318f, eVar.f48639p);
            int i23 = this.f54020d.f48318f;
            this.f54033q = i23 == 0 || (i23 & 1) != 0;
            this.f54034r = o.N(this.f54020d, str, o.c0(str) == null);
            m0 m0Var4 = this.f54020d;
            String str2 = m0Var4.f48328p;
            int i24 = i12 & i5.R0;
            if (i24 == 256 && (strJ = MediaCodecUtil.j(m0Var4)) != null) {
                str2 = strJ;
            }
            int i25 = 0;
            while (true) {
                if (i25 < eVar.f48636m.size()) {
                    if (str2 != null && str2.equals(eVar.f48636m.get(i25))) {
                        i14 = i25;
                        break;
                    }
                    i25++;
                } else {
                    break;
                }
            }
            this.f54028l = i14;
            this.f54032p = o.M(this.f54020d, eVar.f48637n);
            this.f54037u = i24 == 128 || i24 == 256;
            boolean z13 = i24 == 128;
            this.f54038v = z13;
            this.f54039w = (i12 & 64) == 64;
            this.f54042z = str2;
            this.f54040x = o.T(str2);
            this.f54041y = z13 && androidx.media3.common.a0.m(this.f54020d.F);
            this.f54036t = i(i12, i21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int e(j jVar, j jVar2) {
            return n3.n().k(jVar.f54024h, jVar2.f54024h).j(Integer.valueOf(jVar.f54029m), Integer.valueOf(jVar2.f54029m), z8.c0().l0()).f(jVar.f54030n, jVar2.f54030n).f(jVar.f54031o, jVar2.f54031o).j(Integer.valueOf(jVar.f54032p), Integer.valueOf(jVar2.f54032p), z8.c0().l0()).k(jVar.f54033q, jVar2.f54033q).f(jVar.f54034r, jVar2.f54034r).k(jVar.f54025i, jVar2.f54025i).k(jVar.f54021e, jVar2.f54021e).k(jVar.f54023g, jVar2.f54023g).j(Integer.valueOf(jVar.f54028l), Integer.valueOf(jVar2.f54028l), z8.c0().l0()).k(jVar.f54037u, jVar2.f54037u).k(jVar.f54039w, jVar2.f54039w).m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int f(j jVar, j jVar2) {
            z8 z8VarL0 = (jVar.f54021e && jVar.f54024h) ? o.f53954r : o.f53954r.l0();
            n3 n3VarN = n3.n();
            if (jVar.f54022f.F) {
                n3VarN = n3VarN.j(Integer.valueOf(jVar.f54026j), Integer.valueOf(jVar2.f54026j), o.f53954r.l0());
            }
            n3 n3VarJ = n3VarN.k(jVar.f54041y, jVar2.f54041y).j(Integer.valueOf(jVar.f54027k), Integer.valueOf(jVar2.f54027k), z8VarL0);
            if (jVar.f54037u && jVar.f54039w) {
                n3VarJ = n3VarJ.f(jVar.f54040x, jVar2.f54040x);
            }
            return n3VarJ.k(jVar.f54038v, jVar2.f54038v).j(Integer.valueOf(jVar.f54026j), Integer.valueOf(jVar2.f54026j), z8VarL0).m();
        }

        public static int g(List<j> list, List<j> list2) {
            return n3.n().j((j) Collections.max(list, new t()), (j) Collections.max(list2, new t()), new t()).f(list.size(), list2.size()).j((j) Collections.max(list, new u()), (j) Collections.max(list2, new u()), new u()).m();
        }

        public static k6<j> h(int i10, q4 q4Var, e eVar, int[] iArr, @q0 String str, int i11, @q0 Point point) {
            int iO = o.O(q4Var, point != null ? point.x : eVar.f48632i, point != null ? point.y : eVar.f48633j, eVar.f48635l);
            k6.a aVarS = k6.s();
            for (int i12 = 0; i12 < q4Var.f48570a; i12++) {
                int iG = q4Var.c(i12).g();
                aVarS.j(new j(i10, q4Var, i12, eVar, iArr[i12], str, i11, iO == Integer.MAX_VALUE || (iG != -1 && iG <= iO)));
            }
            return aVarS.e();
        }

        private int i(int i10, int i11) {
            if ((this.f54020d.f48318f & 16384) != 0 || !i5.D(i10, this.f54022f.J0)) {
                return 0;
            }
            if (!this.f54021e && !this.f54022f.f53998y0) {
                return 0;
            }
            if (!i5.D(i10, false) || !this.f54023g || !this.f54021e || this.f54020d.f48322j == -1) {
                return 1;
            }
            e eVar = this.f54022f;
            return (eVar.G || eVar.F || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        public int a() {
            return this.f54036t;
        }

        @Override // androidx.media3.exoplayer.trackselection.o.i
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean b(j jVar) {
            if (!this.f54035s && !Objects.equals(this.f54042z, jVar.f54042z)) {
                return false;
            }
            if (this.f54022f.B0) {
                return true;
            }
            return this.f54037u == jVar.f54037u && this.f54039w == jVar.f54039w;
        }
    }

    private o(t4 t4Var, v.b bVar, @q0 Context context) {
        this.f53955d = new Object();
        this.f53956e = context != null ? context.getApplicationContext() : null;
        this.f53957f = bVar;
        if (t4Var instanceof e) {
            this.f53958g = (e) t4Var;
        } else {
            e.a aVarM = e.P0.M();
            aVarM.m1(t4Var);
            this.f53958g = aVarM.K();
        }
        this.f53961j = androidx.media3.common.h.f48100i;
        if (this.f53958g.I0 && context == null) {
            androidx.media3.common.util.c0.n("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    private static void G(y.a aVar, e eVar, v.a[] aVarArr) {
        int iD = aVar.d();
        for (int i10 = 0; i10 < iD; i10++) {
            f2 f2VarH = aVar.h(i10);
            if (eVar.b0(i10, f2VarH)) {
                g gVarA0 = eVar.a0(i10, f2VarH);
                aVarArr[i10] = (gVarA0 == null || gVarA0.f54004b.length == 0) ? null : new v.a(f2VarH.c(gVarA0.f54003a), gVarA0.f54004b, gVarA0.f54006d);
            }
        }
    }

    private static void H(y.a aVar, e eVar, v.a[] aVarArr) {
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            int iG = aVar.g(i10);
            if (eVar.Z(i10) || eVar.I.contains(Integer.valueOf(iG))) {
                aVarArr[i10] = null;
            }
        }
    }

    private static void I(y.a aVar, t4 t4Var, v.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < iD; i10++) {
            K(aVar.h(i10), t4Var, map);
        }
        K(aVar.k(), t4Var, map);
        for (int i11 = 0; i11 < iD; i11++) {
            r4 r4Var = (r4) map.get(Integer.valueOf(aVar.g(i11)));
            if (r4Var != null) {
                aVarArr[i11] = (r4Var.f48583b.isEmpty() || aVar.h(i11).e(r4Var.f48582a) == -1) ? null : new v.a(r4Var.f48582a, com.google.common.primitives.l.E(r4Var.f48583b), 0);
            }
        }
    }

    private static void K(f2 f2Var, t4 t4Var, Map<Integer, r4> map) {
        r4 r4Var;
        for (int i10 = 0; i10 < f2Var.f53199a; i10++) {
            r4 r4Var2 = (r4) t4Var.H.get(f2Var.c(i10));
            if (r4Var2 != null && ((r4Var = map.get(Integer.valueOf(r4Var2.f48582a.f48572c))) == null || (r4Var.f48583b.isEmpty() && !r4Var2.f48583b.isEmpty()))) {
                map.put(Integer.valueOf(r4Var2.f48582a.f48572c), r4Var2);
            }
        }
    }

    @q0
    private static Pair<v.a, Integer> L(v.a[] aVarArr, int i10) {
        for (int i11 = 0; i11 < aVarArr.length; i11++) {
            v.a aVar = aVarArr[i11];
            if (aVar != null && aVar.f54044a.f48572c == i10) {
                return Pair.create(aVar, Integer.valueOf(i11));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int M(m0 m0Var, k6<String> k6Var) {
        for (int i10 = 0; i10 < k6Var.size(); i10++) {
            for (int i11 = 0; i11 < m0Var.f48315c.size(); i11++) {
                if (((y0) m0Var.f48315c.get(i11)).f49191b.equals(k6Var.get(i10))) {
                    return i10;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    protected static int N(m0 m0Var, @q0 String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(m0Var.f48316d)) {
            return 4;
        }
        String strC0 = c0(str);
        String strC02 = c0(m0Var.f48316d);
        if (strC02 == null || strC0 == null) {
            return (z10 && strC02 == null) ? 1 : 0;
        }
        if (strC02.startsWith(strC0) || strC0.startsWith(strC02)) {
            return 3;
        }
        return r1.A2(strC02, "-")[0].equals(strC0.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int O(q4 q4Var, int i10, int i11, boolean z10) {
        int i12;
        int i13 = Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < q4Var.f48570a; i14++) {
                m0 m0VarC = q4Var.c(i14);
                int i15 = m0VarC.f48335w;
                if (i15 > 0 && (i12 = m0VarC.f48336x) > 0) {
                    Point pointD = d0.d(z10, i10, i11, i15, i12);
                    int i16 = m0VarC.f48335w;
                    int i17 = m0VarC.f48336x;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointD.x * f53953q)) && i17 >= ((int) (pointD.y * f53953q)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    @q0
    private static String Q(@q0 Context context) {
        CaptioningManager captioningManager;
        Locale locale;
        if (context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            return null;
        }
        return r1.D0(locale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int R(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    private static y6<String> S(v.a[] aVarArr, e eVar) {
        y6.a aVarS = y6.s();
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            v.a aVar = aVarArr[i10];
            if (aVar != null && !eVar.Z(i10) && !eVar.I.contains(Integer.valueOf(aVar.f54044a.f48572c))) {
                aVarS.a(aVar.f54044a.f48571b);
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f54045b;
                    if (i11 < iArr.length) {
                        String str = aVar.f54044a.c(iArr[i11]).f48326n;
                        if (str != null) {
                            aVarS.a(str);
                        }
                        i11++;
                    }
                }
            }
        }
        return aVarS.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int T(@q0 String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean U(m0 m0Var, e eVar) {
        int i10;
        androidx.media3.exoplayer.util.n nVar;
        androidx.media3.exoplayer.util.n nVar2;
        if (!eVar.I0) {
            return true;
        }
        Boolean bool = this.f53962k;
        if ((bool != null && bool.booleanValue()) || (i10 = m0Var.H) == -1 || i10 <= 2) {
            return true;
        }
        if (!V(m0Var) || (Build.VERSION.SDK_INT >= 32 && (nVar2 = this.f53960i) != null && nVar2.e())) {
            return Build.VERSION.SDK_INT >= 32 && (nVar = this.f53960i) != null && nVar.e() && this.f53960i.c() && this.f53960i.d() && this.f53960i.a(this.f53961j, m0Var);
        }
        return true;
    }

    private static boolean V(m0 m0Var) {
        String str = m0Var.f48328p;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean W(m0 m0Var) {
        String str = m0Var.f48328p;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
        }
        return false;
    }

    @Deprecated
    protected static boolean X(int i10, boolean z10) {
        return i5.D(i10, z10);
    }

    private static void Y(e eVar, y.a aVar, int[][][] iArr, k5[] k5VarArr, v[] vVarArr) {
        int i10 = -1;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < aVar.d(); i12++) {
            int iG = aVar.g(i12);
            v vVar = vVarArr[i12];
            if (iG != 1 && vVar != null) {
                return;
            }
            if (iG == 1 && vVar != null && vVar.length() == 1) {
                if (d0(eVar, iArr[i12][aVar.h(i12).e(vVar.i())][vVar.d(0)], vVar.n())) {
                    i11++;
                    i10 = i12;
                }
            }
        }
        if (i11 == 1) {
            int i13 = eVar.f48646w.f48658b ? 1 : 2;
            k5 k5Var = k5VarArr[i10];
            if (k5Var != null && k5Var.f52113b) {
                z10 = true;
            }
            k5VarArr[i10] = new k5(i13, z10);
        }
    }

    private static void Z(y.a aVar, int[][][] iArr, k5[] k5VarArr, v[] vVarArr) {
        boolean z10;
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < aVar.d(); i12++) {
            int iG = aVar.g(i12);
            v vVar = vVarArr[i12];
            if ((iG == 1 || iG == 2) && vVar != null && e0(iArr[i12], aVar.h(i12), vVar)) {
                if (iG == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
        }
        z10 = true;
        if (z10 && ((i11 == -1 || i10 == -1) ? false : true)) {
            k5 k5Var = new k5(0, true);
            k5VarArr[i11] = k5Var;
            k5VarArr[i10] = k5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        boolean z10;
        androidx.media3.exoplayer.util.n nVar;
        synchronized (this.f53955d) {
            try {
                z10 = this.f53958g.I0 && Build.VERSION.SDK_INT >= 32 && (nVar = this.f53960i) != null && nVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            f();
        }
    }

    private void b0(h5 h5Var) {
        boolean z10;
        synchronized (this.f53955d) {
            z10 = this.f53958g.M0;
        }
        if (z10) {
            g(h5Var);
        }
    }

    @q0
    protected static String c0(@q0 String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d0(e eVar, int i10, m0 m0Var) {
        if ((i10 & i5.V0) == 0) {
            return false;
        }
        t4.b bVar = eVar.f48646w;
        if (bVar.f48659c && (i10 & 2048) == 0) {
            return false;
        }
        if (bVar.f48658b) {
            boolean z10 = (m0Var.K == 0 && m0Var.L == 0) ? false : true;
            boolean z11 = (i10 & 1024) != 0;
            if (z10 && !z11) {
                return false;
            }
        }
        return true;
    }

    private static boolean e0(int[][] iArr, f2 f2Var, v vVar) {
        if (vVar == null) {
            return false;
        }
        int iE = f2Var.e(vVar.i());
        for (int i10 = 0; i10 < vVar.length(); i10++) {
            if ((iArr[iE][vVar.d(i10)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    @q0
    private <T extends i<T>> Pair<v.a, Integer> l0(int i10, y.a aVar, int[][][] iArr, i.a<T> aVar2, Comparator<List<T>> comparator) {
        int i11;
        RandomAccess randomAccessJ;
        y.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iD = aVar3.d();
        int i12 = 0;
        while (i12 < iD) {
            if (i10 == aVar3.g(i12)) {
                f2 f2VarH = aVar3.h(i12);
                for (int i13 = 0; i13 < f2VarH.f53199a; i13++) {
                    q4 q4VarC = f2VarH.c(i13);
                    List<T> listA = aVar2.a(i12, q4VarC, iArr[i12][i13]);
                    boolean[] zArr = new boolean[q4VarC.f48570a];
                    int i14 = 0;
                    while (i14 < q4VarC.f48570a) {
                        T t10 = listA.get(i14);
                        int iA = t10.a();
                        if (zArr[i14] || iA == 0) {
                            i11 = iD;
                        } else {
                            if (iA == 1) {
                                randomAccessJ = k6.J(t10);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t10);
                                int i15 = i14 + 1;
                                while (i15 < q4VarC.f48570a) {
                                    T t11 = listA.get(i15);
                                    int i16 = iD;
                                    if (t11.a() == 2 && t10.b(t11)) {
                                        arrayList2.add(t11);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    iD = i16;
                                }
                                randomAccessJ = arrayList2;
                            }
                            i11 = iD;
                            arrayList.add(randomAccessJ);
                        }
                        i14++;
                        iD = i11;
                    }
                }
            }
            i12++;
            aVar3 = aVar;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((i) list.get(i17)).f54019c;
        }
        i iVar = (i) list.get(0);
        return Pair.create(new v.a(iVar.f54018b, iArr2, 0), Integer.valueOf(iVar.f54017a));
    }

    private void p0(e eVar) {
        boolean zEquals;
        eVar.getClass();
        synchronized (this.f53955d) {
            zEquals = this.f53958g.equals(eVar);
            this.f53958g = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.I0 && this.f53956e == null) {
            androidx.media3.common.util.c0.n("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        f();
    }

    public static /* synthetic */ List s(final o oVar, final e eVar, boolean z10, int[] iArr, int i10, q4 q4Var, int[] iArr2) {
        oVar.getClass();
        return b.e(i10, q4Var, eVar, iArr2, z10, new k0() { // from class: androidx.media3.exoplayer.trackselection.i
            @Override // com.google.common.base.k0
            public final boolean apply(Object obj) {
                return this.f53935a.U((m0) obj, eVar);
            }
        }, iArr[i10]);
    }

    public static /* synthetic */ int x(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public e.a J() {
        return c().M();
    }

    @Override // androidx.media3.exoplayer.trackselection.e0
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public e c() {
        e eVar;
        synchronized (this.f53955d) {
            eVar = this.f53958g;
        }
        return eVar;
    }

    @Override // androidx.media3.exoplayer.i5.f
    public void a(h5 h5Var) {
        b0(h5Var);
    }

    @Override // androidx.media3.exoplayer.trackselection.e0
    @q0
    public i5.f d() {
        return this;
    }

    protected void f0(v.a[] aVarArr, y.a aVar, int[][][] iArr, int[] iArr2, e eVar) throws ExoPlaybackException {
        String str;
        String str2;
        Pair<v.a, Integer> pairK0;
        int iD = aVar.d();
        Pair<v.a, Integer> pairL = L(aVarArr, 1);
        if (pairL == null && (pairL = g0(aVar, iArr, iArr2, eVar)) != null) {
            aVarArr[((Integer) pairL.second).intValue()] = (v.a) pairL.first;
        }
        if (pairL == null) {
            str = null;
        } else {
            v.a aVar2 = (v.a) pairL.first;
            str = aVar2.f54044a.c(aVar2.f54045b[0]).f48316d;
        }
        Pair<v.a, Integer> pairL2 = L(aVarArr, 2);
        Pair<v.a, Integer> pairL3 = L(aVarArr, 4);
        if (pairL2 == null && pairL3 == null) {
            str2 = str;
            Pair<v.a, Integer> pairM0 = m0(aVar, iArr, iArr2, eVar, str2);
            Pair<v.a, Integer> pairH0 = (eVar.E || pairM0 == null) ? h0(aVar, iArr, eVar) : null;
            if (pairH0 != null) {
                aVarArr[((Integer) pairH0.second).intValue()] = (v.a) pairH0.first;
            } else if (pairM0 != null) {
                aVarArr[((Integer) pairM0.second).intValue()] = (v.a) pairM0.first;
            }
        } else {
            str2 = str;
        }
        if (L(aVarArr, 3) == null && (pairK0 = k0(aVar, iArr, eVar, str2)) != null) {
            aVarArr[((Integer) pairK0.second).intValue()] = (v.a) pairK0.first;
        }
        i0(aVarArr, aVar, iArr, eVar);
        for (int i10 = 0; i10 < iD; i10++) {
            int iG = aVar.g(i10);
            if (iG != 2 && iG != 1 && iG != 3 && iG != 4 && iG != 5 && aVarArr[i10] == null) {
                aVarArr[i10] = j0(iG, aVar.h(i10), iArr[i10], eVar);
            }
        }
    }

    @q0
    protected Pair<v.a, Integer> g0(y.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) throws ExoPlaybackException {
        final boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < aVar.d()) {
                if (2 == aVar.g(i10) && aVar.h(i10).f53199a > 0) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        return l0(1, aVar, iArr, new i.a() { // from class: androidx.media3.exoplayer.trackselection.l
            @Override // androidx.media3.exoplayer.trackselection.o.i.a
            public final List a(int i11, q4 q4Var, int[] iArr3) {
                return o.s(this.f53941a, eVar, z10, iArr2, i11, q4Var, iArr3);
            }
        }, new m());
    }

    @q0
    protected Pair<v.a, Integer> h0(y.a aVar, int[][][] iArr, final e eVar) throws ExoPlaybackException {
        if (eVar.f48646w.f48657a == 2) {
            return null;
        }
        return l0(4, aVar, iArr, new i.a() { // from class: androidx.media3.exoplayer.trackselection.g
            @Override // androidx.media3.exoplayer.trackselection.o.i.a
            public final List a(int i10, q4 q4Var, int[] iArr2) {
                return o.c.e(i10, q4Var, eVar, iArr2);
            }
        }, new androidx.media3.exoplayer.trackselection.h());
    }

    protected void i0(v.a[] aVarArr, y.a aVar, int[][][] iArr, e eVar) throws ExoPlaybackException {
        if (eVar.f48646w.f48657a == 2) {
            return;
        }
        y6<String> y6VarS = S(aVarArr, eVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            if (aVar.g(i10) == 5) {
                f2 f2VarH = aVar.h(i10);
                for (int i11 = 0; i11 < f2VarH.f53199a; i11++) {
                    q4 q4VarC = f2VarH.c(i11);
                    arrayList.add(q4VarC);
                    int[] iArr2 = (int[]) iArr[i10][i11].clone();
                    for (int i12 = 0; i12 < iArr2.length; i12++) {
                        String str = q4VarC.c(i12).f48326n;
                        if (str != null && !y6VarS.contains(str)) {
                            iArr2[i12] = i5.l(0, 0, 0, 0);
                        }
                    }
                    arrayList2.add(iArr2);
                }
            }
        }
        q4[] q4VarArr = new q4[arrayList.size()];
        r1.V1(arrayList, q4VarArr);
        f2 f2Var = new f2(q4VarArr);
        int[][] iArr3 = new int[arrayList2.size()][];
        r1.V1(arrayList2, iArr3);
        for (int i13 = 0; i13 < aVar.d(); i13++) {
            if (aVar.g(i13) == 5) {
                v.a aVarJ0 = j0(5, f2Var, iArr3, eVar);
                aVarArr[i13] = aVarJ0;
                if (aVarJ0 == null) {
                    return;
                } else {
                    Arrays.fill(iArr3[f2Var.e(aVarJ0.f54044a)], i5.l(0, 0, 0, 0));
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.e0
    public void j() {
        androidx.media3.exoplayer.util.n nVar;
        synchronized (this.f53955d) {
            try {
                Thread thread = this.f53959h;
                if (thread != null) {
                    j0.h0(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (nVar = this.f53960i) != null) {
            nVar.g();
            this.f53960i = null;
        }
        super.j();
    }

    @q0
    protected v.a j0(int i10, f2 f2Var, int[][] iArr, e eVar) throws ExoPlaybackException {
        if (eVar.f48646w.f48657a == 2) {
            return null;
        }
        int i11 = 0;
        q4 q4Var = null;
        d dVar = null;
        for (int i12 = 0; i12 < f2Var.f53199a; i12++) {
            q4 q4VarC = f2Var.c(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < q4VarC.f48570a; i13++) {
                if (i5.D(iArr2[i13], eVar.J0)) {
                    d dVar2 = new d(q4VarC.c(i13), iArr2[i13]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        q4Var = q4VarC;
                        i11 = i13;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (q4Var == null) {
            return null;
        }
        return new v.a(q4Var, new int[]{i11}, 0);
    }

    @q0
    protected Pair<v.a, Integer> k0(y.a aVar, int[][][] iArr, final e eVar, @q0 final String str) throws ExoPlaybackException {
        if (eVar.f48646w.f48657a == 2) {
            return null;
        }
        final String strQ = eVar.B ? Q(this.f53956e) : null;
        return l0(3, aVar, iArr, new i.a() { // from class: androidx.media3.exoplayer.trackselection.n
            @Override // androidx.media3.exoplayer.trackselection.o.i.a
            public final List a(int i10, q4 q4Var, int[] iArr2) {
                return o.h.e(i10, q4Var, eVar, iArr2, str, strQ);
            }
        }, new androidx.media3.exoplayer.trackselection.e());
    }

    @Override // androidx.media3.exoplayer.trackselection.e0
    public void l(androidx.media3.common.h hVar) {
        if (this.f53961j.equals(hVar)) {
            return;
        }
        this.f53961j = hVar;
        a0();
    }

    @Override // androidx.media3.exoplayer.trackselection.e0
    public void m(t4 t4Var) {
        if (t4Var instanceof e) {
            p0((e) t4Var);
        }
        e.a aVar = new e.a();
        aVar.m1(t4Var);
        p0(aVar.K());
    }

    @q0
    protected Pair<v.a, Integer> m0(y.a aVar, int[][][] iArr, final int[] iArr2, final e eVar, @q0 final String str) throws ExoPlaybackException {
        Context context;
        final Point pointQ0 = null;
        if (eVar.f48646w.f48657a == 2) {
            return null;
        }
        if (eVar.f48634k && (context = this.f53956e) != null) {
            pointQ0 = r1.q0(context);
        }
        return l0(2, aVar, iArr, new i.a() { // from class: androidx.media3.exoplayer.trackselection.j
            @Override // androidx.media3.exoplayer.trackselection.o.i.a
            public final List a(int i10, q4 q4Var, int[] iArr3) {
                return o.j.h(i10, q4Var, eVar, iArr3, str, iArr2[i10], pointQ0);
            }
        }, new k());
    }

    public void n0(e.a aVar) {
        p0(aVar.K());
    }

    @Deprecated
    public void o0(f fVar) {
        p0(fVar.J0());
    }

    @Override // androidx.media3.exoplayer.trackselection.y
    protected final Pair<k5[], v[]> r(y.a aVar, int[][][] iArr, int[] iArr2, s0.b bVar, o4 o4Var) throws Throwable {
        e eVar;
        Context context;
        synchronized (this.f53955d) {
            try {
                this.f53959h = Thread.currentThread();
                eVar = this.f53958g;
            } catch (Throwable th) {
                th = th;
                while (true) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        if (this.f53962k == null && (context = this.f53956e) != null) {
            this.f53962k = Boolean.valueOf(r1.y1(context));
        }
        if (eVar.I0 && Build.VERSION.SDK_INT >= 32 && this.f53960i == null) {
            this.f53960i = new androidx.media3.exoplayer.util.n(this.f53956e, new Runnable() { // from class: androidx.media3.exoplayer.trackselection.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53928a.a0();
                }
            }, this.f53962k);
        }
        int iD = aVar.d();
        v.a[] aVarArr = new v.a[iD];
        I(aVar, eVar, aVarArr);
        G(aVar, eVar, aVarArr);
        H(aVar, eVar, aVarArr);
        f0(aVarArr, aVar, iArr, iArr2, eVar);
        I(aVar, eVar, aVarArr);
        G(aVar, eVar, aVarArr);
        H(aVar, eVar, aVarArr);
        v[] vVarArrA = this.f53957f.a(aVarArr, b(), bVar, o4Var);
        k5[] k5VarArr = new k5[iD];
        for (int i10 = 0; i10 < iD; i10++) {
            k5VarArr[i10] = (eVar.Z(i10) || eVar.I.contains(Integer.valueOf(aVar.g(i10))) || (aVar.g(i10) != -2 && vVarArrA[i10] == null)) ? null : k5.f52111c;
        }
        if (eVar.K0) {
            Z(aVar, iArr, k5VarArr, vVarArrA);
        }
        if (eVar.f48646w.f48657a != 0) {
            Y(eVar, aVar, iArr, k5VarArr, vVarArrA);
        }
        return Pair.create(k5VarArr, vVarArrA);
    }

    /* JADX INFO: compiled from: DefaultTrackSelector.java */
    @Deprecated
    public static final class f extends t4.c {
        private final e.a J = new e.a();

        public f() {
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c A0(int i10) {
            this.J.i2(i10);
            return this;
        }

        @y5.a
        public f A1(String... strArr) {
            this.J.X1(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c B0(boolean z10) {
            this.J.j2(z10);
            return this;
        }

        @y5.a
        public f B1(@q0 String str) {
            this.J.Y1(str);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c C0(boolean z10) {
            this.J.l2(z10);
            return this;
        }

        @y5.a
        public f C1() {
            this.J.Z1();
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c D0(boolean z10) {
            this.J.m2(z10);
            return this;
        }

        @y5.a
        public f D1(Context context) {
            this.J.r0();
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c E0(int i10, boolean z10) {
            this.J.p2(i10, z10);
            return this;
        }

        @y5.a
        public f E1(String... strArr) {
            this.J.b2(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c F0(int i10, int i11, boolean z10) {
            this.J.r2(i10, i11, z10);
            return this;
        }

        @y5.a
        public f F1(int i10) {
            this.J.c2(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c G0(Context context, boolean z10) {
            this.J.H0(z10);
            return this;
        }

        @y5.a
        public f G1(String... strArr) {
            this.J.d2(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c H0(boolean z10) {
            this.J.t2(z10);
            return this;
        }

        @y5.a
        public f H1(@q0 String str) {
            this.J.e2(str);
            return this;
        }

        @y5.a
        public f I0(r4 r4Var) {
            this.J.Z0(r4Var);
            return this;
        }

        @y5.a
        public f I1(String... strArr) {
            this.J.f2(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c J(r4 r4Var) {
            this.J.Z0(r4Var);
            return this;
        }

        public e J0() {
            return this.J.K();
        }

        @y5.a
        public f J1(@q0 String str) {
            this.J.g2(str);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        public t4 K() {
            return this.J.K();
        }

        @y5.a
        public f K0(q4 q4Var) {
            this.J.b1(q4Var);
            return this;
        }

        @y5.a
        public f K1(String... strArr) {
            this.J.h2(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c L(q4 q4Var) {
            this.J.b1(q4Var);
            return this;
        }

        @y5.a
        public f L0() {
            this.J.c1();
            return this;
        }

        @y5.a
        public f L1(int i10) {
            this.J.i2(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c M() {
            this.J.c1();
            return this;
        }

        @y5.a
        public f M0(int i10) {
            this.J.d1(i10);
            return this;
        }

        @y5.a
        public f M1(boolean z10) {
            this.J.j2(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c N(int i10) {
            this.J.d1(i10);
            return this;
        }

        @Deprecated
        @y5.a
        public f N0(int i10, f2 f2Var) {
            this.J.e1(i10, f2Var);
            return this;
        }

        @y5.a
        public f N1(int i10, boolean z10) {
            this.J.k2(i10, z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c O() {
            this.J.h1();
            return this;
        }

        @Deprecated
        @y5.a
        public f O0() {
            this.J.f1();
            return this;
        }

        @y5.a
        public f O1(boolean z10) {
            this.J.l2(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c P() {
            this.J.i1();
            return this;
        }

        @Deprecated
        @y5.a
        public f P0(int i10) {
            this.J.g1(i10);
            return this;
        }

        @y5.a
        public f P1(boolean z10) {
            this.J.m2(z10);
            return this;
        }

        @y5.a
        public f Q0() {
            this.J.h1();
            return this;
        }

        @Deprecated
        @y5.a
        public f Q1(int i10, f2 f2Var, @q0 g gVar) {
            this.J.n2(i10, f2Var, gVar);
            return this;
        }

        @y5.a
        public f R0() {
            this.J.i1();
            return this;
        }

        @y5.a
        public f R1(int i10, boolean z10) {
            this.J.p2(i10, z10);
            return this;
        }

        @y5.a
        protected f S0(t4 t4Var) {
            this.J.m1(t4Var);
            return this;
        }

        @y5.a
        public f S1(boolean z10) {
            this.J.q2(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        protected t4.c T(t4 t4Var) {
            this.J.m1(t4Var);
            return this;
        }

        @y5.a
        public f T0(boolean z10) {
            this.J.n1(z10);
            return this;
        }

        @y5.a
        public f T1(int i10, int i11, boolean z10) {
            this.J.r2(i10, i11, z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c U(t4.b bVar) {
            this.J.x1(bVar);
            return this;
        }

        @y5.a
        public f U0(boolean z10) {
            this.J.o1(z10);
            return this;
        }

        @y5.a
        public f U1(Context context, boolean z10) {
            this.J.H0(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c V(Set set) {
            this.J.A1(set);
            return this;
        }

        @y5.a
        public f V0(boolean z10) {
            this.J.p1(z10);
            return this;
        }

        @y5.a
        public f V1(boolean z10) {
            this.J.t2(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c W(boolean z10) {
            this.J.E1(z10);
            return this;
        }

        @y5.a
        public f W0(boolean z10) {
            this.J.q1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c X(boolean z10) {
            this.J.F1(z10);
            return this;
        }

        @y5.a
        public f X0(boolean z10) {
            this.J.t1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c Y(int i10) {
            this.J.G1(i10);
            return this;
        }

        @y5.a
        public f Y0(boolean z10) {
            this.J.u1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c Z(int i10) {
            this.J.H1(i10);
            return this;
        }

        @y5.a
        public f Z0(boolean z10) {
            this.J.v1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c a0(int i10) {
            this.J.I1(i10);
            return this;
        }

        @y5.a
        public f a1(boolean z10) {
            this.J.w1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c b0(int i10) {
            this.J.J1(i10);
            return this;
        }

        @y5.a
        public f b1(t4.b bVar) {
            this.J.x1(bVar);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c c0(int i10) {
            this.J.K1(i10);
            return this;
        }

        @Deprecated
        @y5.a
        public f c1(int i10) {
            this.J.z1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c d0(int i10, int i11) {
            this.J.L1(i10, i11);
            return this;
        }

        @y5.a
        public f d1(Set<Integer> set) {
            this.J.A1(set);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c e0() {
            this.J.M1();
            return this;
        }

        @y5.a
        public f e1(boolean z10) {
            this.J.B1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c f0(int i10) {
            this.J.N1(i10);
            return this;
        }

        @y5.a
        public f f1(boolean z10) {
            this.J.C1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c g0(int i10) {
            this.J.O1(i10);
            return this;
        }

        @y5.a
        public f g1(boolean z10) {
            this.J.D1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c h0(int i10, int i11) {
            this.J.P1(i10, i11);
            return this;
        }

        @y5.a
        public f h1(boolean z10) {
            this.J.E1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c i0(r4 r4Var) {
            this.J.Q1(r4Var);
            return this;
        }

        @y5.a
        public f i1(boolean z10) {
            this.J.F1(z10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c j0(String[] strArr) {
            this.J.R1(strArr);
            return this;
        }

        @y5.a
        public f j1(int i10) {
            this.J.G1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c k0(@q0 String str) {
            this.J.S1(str);
            return this;
        }

        @y5.a
        public f k1(int i10) {
            this.J.H1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c l0(String[] strArr) {
            this.J.T1(strArr);
            return this;
        }

        @y5.a
        public f l1(int i10) {
            this.J.I1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c m0(@q0 String str) {
            this.J.U1(str);
            return this;
        }

        @y5.a
        public f m1(int i10) {
            this.J.J1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c n0(String[] strArr) {
            this.J.V1(strArr);
            return this;
        }

        @y5.a
        public f n1(int i10) {
            this.J.K1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c o0(int i10) {
            this.J.W1(i10);
            return this;
        }

        @y5.a
        public f o1(int i10, int i11) {
            this.J.L1(i10, i11);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c p0(String[] strArr) {
            this.J.X1(strArr);
            return this;
        }

        @y5.a
        public f p1() {
            this.J.M1();
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c q0(@q0 String str) {
            this.J.Y1(str);
            return this;
        }

        @y5.a
        public f q1(int i10) {
            this.J.N1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c r0() {
            this.J.Z1();
            return this;
        }

        @y5.a
        public f r1(int i10) {
            this.J.O1(i10);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c s0(Context context) {
            this.J.r0();
            return this;
        }

        @y5.a
        public f s1(int i10, int i11) {
            this.J.P1(i10, i11);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c t0(String[] strArr) {
            this.J.b2(strArr);
            return this;
        }

        @y5.a
        public f t1(r4 r4Var) {
            this.J.Q1(r4Var);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c u0(int i10) {
            this.J.c2(i10);
            return this;
        }

        @y5.a
        public f u1(String... strArr) {
            this.J.R1(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c v0(String[] strArr) {
            this.J.d2(strArr);
            return this;
        }

        @y5.a
        public f v1(@q0 String str) {
            this.J.S1(str);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c w0(@q0 String str) {
            this.J.e2(str);
            return this;
        }

        @y5.a
        public f w1(String... strArr) {
            this.J.T1(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c x0(String[] strArr) {
            this.J.f2(strArr);
            return this;
        }

        @y5.a
        public f x1(@q0 String str) {
            this.J.U1(str);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c y0(@q0 String str) {
            this.J.g2(str);
            return this;
        }

        @y5.a
        public f y1(String... strArr) {
            this.J.V1(strArr);
            return this;
        }

        @Override // androidx.media3.common.t4.c
        @y5.a
        public t4.c z0(String[] strArr) {
            this.J.h2(strArr);
            return this;
        }

        @y5.a
        public f z1(int i10) {
            this.J.W1(i10);
            return this;
        }

        public f(Context context) {
        }
    }

    public o(Context context) {
        this(context, new a.b());
    }

    public o(Context context, v.b bVar) {
        this(e.P0, bVar, context);
    }

    public o(Context context, t4 t4Var) {
        this(t4Var, new a.b(), context);
    }

    @Deprecated
    public o(t4 t4Var, v.b bVar) {
        this(t4Var, bVar, (Context) null);
    }

    public o(Context context, t4 t4Var, v.b bVar) {
        this(t4Var, bVar, context);
    }
}