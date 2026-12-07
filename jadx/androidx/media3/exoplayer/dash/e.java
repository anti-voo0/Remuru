package androidx.media3.exoplayer.dash;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.q0;
import androidx.media3.common.StreamKey;
import androidx.media3.common.h1;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.datasource.m1;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.dash.c;
import androidx.media3.exoplayer.dash.m;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.drm.r;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.chunk.i;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.q1;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.r1;
import androidx.media3.exoplayer.source.u;
import androidx.media3.exoplayer.trackselection.b0;
import androidx.media3.exoplayer.trackselection.v;
import androidx.media3.exoplayer.w3;
import com.google.common.base.s0;
import com.google.common.collect.a8;
import com.google.common.collect.k6;
import com.google.common.collect.w7;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DashMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
final class e implements r0, r1.a<androidx.media3.exoplayer.source.chunk.i<c>>, i.b<c> {
    private static final Pattern E = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern F = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    private long B;
    private long C;
    private boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f51383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.a f51384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final m1 f51385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final androidx.media3.exoplayer.upstream.f f51386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f51387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f51388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f51389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f51390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.o f51391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f51392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f2 f51393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a[] f51394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.h f51395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final m f51396n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a1.a f51398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final q.a f51399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final j4 f51400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private final s0<androidx.media3.exoplayer.util.c> f51401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private r0.a f51402t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r1 f51405w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private androidx.media3.exoplayer.dash.manifest.c f51406x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f51407y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List<androidx.media3.exoplayer.dash.manifest.f> f51408z;
    private boolean A = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.media3.exoplayer.source.chunk.i<c>[] f51403u = new androidx.media3.exoplayer.source.chunk.i[0];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l[] f51404v = new l[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final IdentityHashMap<androidx.media3.exoplayer.source.chunk.i<c>, m.c> f51397o = new IdentityHashMap<>();

    /* JADX INFO: compiled from: DashMediaPeriod.java */
    private static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f51409i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f51410j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f51411k = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f51412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f51414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f51415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f51416e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f51417f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f51418g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final k6<m0> f51419h;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.dash.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DashMediaPeriod.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0438a {
        }

        private a(int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15, k6<m0> k6Var) {
            this.f51413b = i10;
            this.f51412a = iArr;
            this.f51414c = i11;
            this.f51416e = i12;
            this.f51417f = i13;
            this.f51418g = i14;
            this.f51415d = i15;
            this.f51419h = k6Var;
        }

        public static a a(int[] iArr, int i10, k6<m0> k6Var) {
            return new a(3, 1, iArr, i10, -1, -1, -1, k6Var);
        }

        public static a b(int[] iArr, int i10) {
            return new a(5, 1, iArr, i10, -1, -1, -1, k6.I());
        }

        public static a c(int i10) {
            return new a(5, 2, new int[0], -1, -1, -1, i10, k6.I());
        }

        public static a d(int i10, int[] iArr, int i11, int i12, int i13) {
            return new a(i10, 0, iArr, i11, i12, i13, -1, k6.I());
        }
    }

    public e(int i10, androidx.media3.exoplayer.dash.manifest.c cVar, b bVar, int i11, c.a aVar, @q0 m1 m1Var, @q0 androidx.media3.exoplayer.upstream.f fVar, r rVar, q.a aVar2, androidx.media3.exoplayer.upstream.m mVar, a1.a aVar3, long j10, androidx.media3.exoplayer.upstream.o oVar, androidx.media3.exoplayer.upstream.b bVar2, androidx.media3.exoplayer.source.h hVar, m.b bVar3, j4 j4Var, @q0 s0<androidx.media3.exoplayer.util.c> s0Var) {
        this.f51383a = i10;
        this.f51406x = cVar;
        this.f51389g = bVar;
        this.f51407y = i11;
        this.f51384b = aVar;
        this.f51385c = m1Var;
        this.f51386d = fVar;
        this.f51387e = rVar;
        this.f51399q = aVar2;
        this.f51388f = mVar;
        this.f51398p = aVar3;
        this.f51390h = j10;
        this.f51391i = oVar;
        this.f51392j = bVar2;
        this.f51395m = hVar;
        this.f51400r = j4Var;
        this.f51401s = s0Var;
        this.f51396n = new m(cVar, bVar3, bVar2);
        this.f51405w = hVar.a();
        androidx.media3.exoplayer.dash.manifest.g gVarD = cVar.d(i11);
        List<androidx.media3.exoplayer.dash.manifest.f> list = gVarD.f51532d;
        this.f51408z = list;
        Pair<f2, a[]> pairW = w(rVar, aVar, gVarD.f51531c, list);
        this.f51393k = (f2) pairW.first;
        this.f51394l = (a[]) pairW.second;
        this.C = Long.MIN_VALUE;
    }

    @q0
    private static androidx.media3.exoplayer.dash.manifest.e A(List<androidx.media3.exoplayer.dash.manifest.e> list, String str) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            androidx.media3.exoplayer.dash.manifest.e eVar = list.get(i10);
            if (str.equals(eVar.f51521a)) {
                return eVar;
            }
        }
        return null;
    }

    @q0
    private static androidx.media3.exoplayer.dash.manifest.e B(List<androidx.media3.exoplayer.dash.manifest.e> list) {
        return A(list, "http://dashif.org/guidelines/trickmode");
    }

    private static m0[] C(List<androidx.media3.exoplayer.dash.manifest.a> list, int[] iArr) {
        for (int i10 : iArr) {
            androidx.media3.exoplayer.dash.manifest.a aVar = list.get(i10);
            List<androidx.media3.exoplayer.dash.manifest.e> list2 = list.get(i10).f51482d;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                androidx.media3.exoplayer.dash.manifest.e eVar = list2.get(i11);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f51521a)) {
                    m0.b bVar = new m0.b();
                    bVar.A0("application/cea-608");
                    bVar.k0(aVar.f51479a + ":cea608");
                    return N(eVar, E, bVar.Q());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f51521a)) {
                    m0.b bVar2 = new m0.b();
                    bVar2.A0("application/cea-708");
                    bVar2.k0(aVar.f51479a + ":cea708");
                    return N(eVar, F, bVar2.Q());
                }
            }
        }
        return new m0[0];
    }

    private static long D(long j10, androidx.media3.exoplayer.dash.manifest.c cVar, int i10, int[] iArr) {
        h hVarL = cVar.d(i10).f51531c.get(iArr[0]).f51481c.get(0).l();
        if (hVarL == null) {
            return -9223372036854775807L;
        }
        return hVarL.a(hVarL.e(j10, cVar.g(i10)));
    }

    private static int[][] E(List<androidx.media3.exoplayer.dash.manifest.a> list) {
        androidx.media3.exoplayer.dash.manifest.e eVarA;
        Integer num;
        int size = list.size();
        HashMap mapA0 = a8.a0(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i10 = 0; i10 < size; i10++) {
            mapA0.put(Long.valueOf(list.get(i10).f51479a), Integer.valueOf(i10));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i10));
            arrayList.add(arrayList2);
            sparseArray.put(i10, arrayList2);
        }
        for (int i11 = 0; i11 < size; i11++) {
            androidx.media3.exoplayer.dash.manifest.a aVar = list.get(i11);
            androidx.media3.exoplayer.dash.manifest.e eVarA2 = A(aVar.f51483e, "http://dashif.org/guidelines/trickmode");
            if (eVarA2 == null) {
                eVarA2 = A(aVar.f51484f, "http://dashif.org/guidelines/trickmode");
            }
            int iIntValue = (eVarA2 == null || (num = (Integer) mapA0.get(Long.valueOf(Long.parseLong(eVarA2.f51522b)))) == null || !y(aVar, list.get(num.intValue()))) ? i11 : num.intValue();
            if (iIntValue == i11 && (eVarA = A(aVar.f51484f, "urn:mpeg:dash:adaptation-set-switching:2016")) != null) {
                for (String str : androidx.media3.common.util.r1.z2(eVarA.f51522b, ",")) {
                    Integer num2 = (Integer) mapA0.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null && y(aVar, list.get(num2.intValue()))) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i11) {
                List list2 = (List) sparseArray.get(i11);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i11, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            int[] iArrE = com.google.common.primitives.l.E((Collection) arrayList.get(i12));
            iArr[i12] = iArrE;
            Arrays.sort(iArrE);
        }
        return iArr;
    }

    private int F(int i10, int[] iArr) {
        int i11 = iArr[i10];
        if (i11 == -1) {
            return -1;
        }
        int i12 = this.f51394l[i11].f51416e;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 == i12 && this.f51394l[i14].f51414c == 0) {
                return i13;
            }
        }
        return -1;
    }

    private int[] G(v[] vVarArr) {
        int[] iArr = new int[vVarArr.length];
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            v vVar = vVarArr[i10];
            if (vVar != null) {
                iArr[i10] = this.f51393k.e(vVar.i());
            } else {
                iArr[i10] = -1;
            }
        }
        return iArr;
    }

    private static boolean H(List<androidx.media3.exoplayer.dash.manifest.a> list, int[] iArr) {
        for (int i10 : iArr) {
            List<androidx.media3.exoplayer.dash.manifest.j> list2 = list.get(i10).f51481c;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                if (!list2.get(i11).f51548f.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int I(int i10, List<androidx.media3.exoplayer.dash.manifest.a> list, int[][] iArr, boolean[] zArr, m0[][] m0VarArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (H(list, iArr[i12])) {
                zArr[i12] = true;
                i11++;
            }
            m0[] m0VarArrC = C(list, iArr[i12]);
            m0VarArr[i12] = m0VarArrC;
            if (m0VarArrC.length != 0) {
                i11++;
            }
        }
        return i11;
    }

    private boolean J() {
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            if (iVar.N()) {
                return true;
            }
        }
        return false;
    }

    private static void K(c.a aVar, m0[] m0VarArr) {
        for (int i10 = 0; i10 < m0VarArr.length; i10++) {
            m0VarArr[i10] = aVar.d(m0VarArr[i10]);
        }
    }

    private static androidx.media3.exoplayer.source.chunk.i<c>[] L(int i10) {
        return new androidx.media3.exoplayer.source.chunk.i[i10];
    }

    private static m0[] N(androidx.media3.exoplayer.dash.manifest.e eVar, Pattern pattern, m0 m0Var) {
        String str = eVar.f51522b;
        if (str == null) {
            return new m0[]{m0Var};
        }
        String[] strArrZ2 = androidx.media3.common.util.r1.z2(str, ";");
        m0[] m0VarArr = new m0[strArrZ2.length];
        for (int i10 = 0; i10 < strArrZ2.length; i10++) {
            Matcher matcher = pattern.matcher(strArrZ2[i10]);
            if (!matcher.matches()) {
                return new m0[]{m0Var};
            }
            int i11 = Integer.parseInt(matcher.group(1));
            m0.b bVarB = m0Var.b();
            bVarB.k0(m0Var.f48313a + ":" + i11);
            bVarB.R(i11);
            bVarB.o0(matcher.group(2));
            m0VarArr[i10] = bVarB.Q();
        }
        return m0VarArr;
    }

    private void P(v[] vVarArr, boolean[] zArr, q1[] q1VarArr) {
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            if (vVarArr[i10] == null || !zArr[i10]) {
                q1 q1Var = q1VarArr[i10];
                if (q1Var instanceof androidx.media3.exoplayer.source.chunk.i) {
                    ((androidx.media3.exoplayer.source.chunk.i) q1Var).W(this);
                } else if (q1Var instanceof i.a) {
                    ((i.a) q1Var).c();
                }
                q1VarArr[i10] = null;
            }
        }
    }

    private void Q(v[] vVarArr, q1[] q1VarArr, int[] iArr) {
        boolean z10;
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            q1 q1Var = q1VarArr[i10];
            if ((q1Var instanceof u) || (q1Var instanceof i.a)) {
                int iF = F(i10, iArr);
                if (iF == -1) {
                    z10 = q1VarArr[i10] instanceof u;
                } else {
                    q1 q1Var2 = q1VarArr[i10];
                    z10 = (q1Var2 instanceof i.a) && ((i.a) q1Var2).f53093a == q1VarArr[iF];
                }
                if (!z10) {
                    q1 q1Var3 = q1VarArr[i10];
                    if (q1Var3 instanceof i.a) {
                        ((i.a) q1Var3).c();
                    }
                    q1VarArr[i10] = null;
                }
            }
        }
    }

    private void R(v[] vVarArr, q1[] q1VarArr, boolean[] zArr, long j10, int[] iArr) {
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            v vVar = vVarArr[i10];
            if (vVar != null) {
                q1 q1Var = q1VarArr[i10];
                if (q1Var == null) {
                    zArr[i10] = true;
                    a aVar = this.f51394l[iArr[i10]];
                    int i11 = aVar.f51414c;
                    if (i11 == 0) {
                        q1VarArr[i10] = t(aVar, vVar, j10);
                    } else if (i11 == 2) {
                        q1VarArr[i10] = new l(this.f51408z.get(aVar.f51415d), vVar.i().c(0), this.f51406x.f51495d);
                    }
                } else if (q1Var instanceof androidx.media3.exoplayer.source.chunk.i) {
                    ((c) ((androidx.media3.exoplayer.source.chunk.i) q1Var).I()).f(vVar);
                }
            }
        }
        for (int i12 = 0; i12 < vVarArr.length; i12++) {
            if (q1VarArr[i12] == null && vVarArr[i12] != null) {
                a aVar2 = this.f51394l[iArr[i12]];
                if (aVar2.f51414c == 1) {
                    int iF = F(i12, iArr);
                    if (iF == -1) {
                        q1VarArr[i12] = new u();
                    } else {
                        q1VarArr[i12] = ((androidx.media3.exoplayer.source.chunk.i) q1VarArr[iF]).Z(j10, aVar2.f51413b);
                    }
                }
            }
        }
    }

    private void S(boolean z10) {
        this.D = z10;
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            iVar.b0(z10);
        }
    }

    private boolean T() {
        boolean zD = false;
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            zD |= iVar.D();
        }
        return zD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean o(androidx.media3.exoplayer.dash.manifest.c cVar, int i10, int[] iArr, b0 b0Var) {
        List<androidx.media3.exoplayer.dash.manifest.a> list = cVar.d(i10).f51531c;
        k6.a aVarS = k6.s();
        for (int i11 : iArr) {
            aVarS.l(list.get(i11).f51481c);
        }
        k6 k6VarE = aVarS.e();
        for (int i12 = 0; i12 < b0Var.length(); i12++) {
            m0 m0Var = ((androidx.media3.exoplayer.dash.manifest.j) k6VarE.get(b0Var.d(i12))).f51545c;
            if (!h1.a(m0Var.f48328p, m0Var.f48323k)) {
                return false;
            }
        }
        return true;
    }

    private static void q(List<androidx.media3.exoplayer.dash.manifest.f> list, q4[] q4VarArr, a[] aVarArr, int i10) {
        int i11 = 0;
        while (i11 < list.size()) {
            androidx.media3.exoplayer.dash.manifest.f fVar = list.get(i11);
            m0.b bVar = new m0.b();
            bVar.k0(fVar.a());
            bVar.A0("application/x-emsg");
            q4VarArr[i10] = new q4(fVar.a() + ":" + i11, bVar.Q());
            aVarArr[i10] = a.c(i11);
            i11++;
            i10++;
        }
    }

    private static int r(r rVar, c.a aVar, List<androidx.media3.exoplayer.dash.manifest.a> list, int[][] iArr, int i10, boolean[] zArr, m0[][] m0VarArr, q4[] q4VarArr, a[] aVarArr) {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10) {
            int[] iArr2 = iArr[i13];
            ArrayList arrayList = new ArrayList();
            for (int i15 : iArr2) {
                arrayList.addAll(list.get(i15).f51481c);
            }
            int size = arrayList.size();
            m0[] m0VarArr2 = new m0[size];
            for (int i16 = 0; i16 < size; i16++) {
                m0 m0Var = ((androidx.media3.exoplayer.dash.manifest.j) arrayList.get(i16)).f51545c;
                m0.b bVarB = m0Var.b();
                bVarB.Y(rVar.a(m0Var));
                m0VarArr2[i16] = bVarB.Q();
            }
            androidx.media3.exoplayer.dash.manifest.a aVar2 = list.get(iArr2[0]);
            long j10 = aVar2.f51479a;
            String string = j10 != -1 ? Long.toString(j10) : android.support.v4.media.a.a("unset:", i13);
            int i17 = i14 + 1;
            if (zArr[i13]) {
                i11 = i14 + 2;
            } else {
                i11 = i17;
                i17 = -1;
            }
            if (m0VarArr[i13].length != 0) {
                i12 = i11 + 1;
            } else {
                i12 = i11;
                i11 = -1;
            }
            K(aVar, m0VarArr2);
            q4VarArr[i14] = new q4(string, m0VarArr2);
            aVarArr[i14] = a.d(aVar2.f51480b, iArr2, i14, i17, i11);
            if (i17 != -1) {
                String strA = androidx.camera.core.k.a(string, ":emsg");
                m0.b bVar = new m0.b();
                bVar.k0(strA);
                bVar.A0("application/x-emsg");
                bVar.w0(string);
                q4VarArr[i17] = new q4(strA, bVar.Q());
                aVarArr[i17] = a.b(iArr2, i14);
            }
            if (i11 != -1) {
                String strA2 = androidx.camera.core.k.a(string, ":cc");
                aVarArr[i11] = a.a(iArr2, i14, k6.E(m0VarArr[i13]));
                K(aVar, m0VarArr[i13]);
                int i18 = 0;
                while (true) {
                    m0[] m0VarArr3 = m0VarArr[i13];
                    if (i18 >= m0VarArr3.length) {
                        break;
                    }
                    m0.b bVarB2 = m0VarArr3[i18].b();
                    bVarB2.w0(string);
                    m0VarArr3[i18] = bVarB2.Q();
                    i18++;
                }
                q4VarArr[i11] = new q4(strA2, m0VarArr[i13]);
            }
            i13++;
            i14 = i12;
        }
        return i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private androidx.media3.exoplayer.source.chunk.i<c> t(a aVar, v vVar, long j10) {
        int i10;
        q4 q4VarC;
        int i11;
        v vVar2;
        int i12 = aVar.f51417f;
        boolean z10 = true;
        boolean z11 = i12 != -1;
        if (z11) {
            q4VarC = this.f51393k.c(i12);
            i10 = 1;
        } else {
            i10 = 0;
            q4VarC = null;
        }
        int i13 = aVar.f51418g;
        k6<m0> k6VarI = i13 != -1 ? this.f51394l[i13].f51419h : k6.I();
        int size = k6VarI.size() + i10;
        m0[] m0VarArr = new m0[size];
        int[] iArr = new int[size];
        if (z11) {
            m0VarArr[0] = q4VarC.c(0);
            iArr[0] = 5;
            i11 = 1;
        } else {
            i11 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < k6VarI.size(); i14++) {
            m0 m0Var = k6VarI.get(i14);
            m0VarArr[i11] = m0Var;
            iArr[i11] = 3;
            arrayList.add(m0Var);
            i11++;
        }
        m.c cVarK = (this.f51406x.f51495d && z11) ? this.f51396n.k() : null;
        long jD = D(j10, this.f51406x, this.f51407y, aVar.f51412a);
        if (this.A) {
            vVar2 = vVar;
            if (o(this.f51406x, this.f51407y, aVar.f51412a, vVar2)) {
            }
            c cVarE = this.f51384b.e(this.f51391i, this.f51406x, this.f51389g, this.f51407y, aVar.f51412a, vVar2, aVar.f51413b, this.f51390h, z11, arrayList, cVarK, this.f51385c, this.f51400r, this.f51386d);
            int i15 = aVar.f51413b;
            androidx.media3.exoplayer.upstream.b bVar = this.f51392j;
            r rVar = this.f51387e;
            q.a aVar2 = this.f51399q;
            androidx.media3.exoplayer.upstream.m mVar = this.f51388f;
            a1.a aVar3 = this.f51398p;
            s0<androidx.media3.exoplayer.util.c> s0Var = this.f51401s;
            m.c cVar = cVarK;
            androidx.media3.exoplayer.source.chunk.i<c> iVar = new androidx.media3.exoplayer.source.chunk.i<>(i15, iArr, m0VarArr, cVarE, this, bVar, j10, rVar, aVar2, mVar, aVar3, z10, jD, s0Var != null ? s0Var.get() : null);
            iVar.a0(this.C);
            synchronized (this) {
                this.f51397o.put(iVar, cVar);
            }
            return iVar;
        }
        vVar2 = vVar;
        z10 = false;
        c cVarE2 = this.f51384b.e(this.f51391i, this.f51406x, this.f51389g, this.f51407y, aVar.f51412a, vVar2, aVar.f51413b, this.f51390h, z11, arrayList, cVarK, this.f51385c, this.f51400r, this.f51386d);
        int i152 = aVar.f51413b;
        androidx.media3.exoplayer.upstream.b bVar2 = this.f51392j;
        r rVar2 = this.f51387e;
        q.a aVar22 = this.f51399q;
        androidx.media3.exoplayer.upstream.m mVar2 = this.f51388f;
        a1.a aVar32 = this.f51398p;
        s0<androidx.media3.exoplayer.util.c> s0Var2 = this.f51401s;
        m.c cVar2 = cVarK;
        androidx.media3.exoplayer.source.chunk.i<c> iVar2 = new androidx.media3.exoplayer.source.chunk.i<>(i152, iArr, m0VarArr, cVarE2, this, bVar2, j10, rVar2, aVar22, mVar2, aVar32, z10, jD, s0Var2 != null ? s0Var2.get() : null);
        iVar2.a0(this.C);
        synchronized (this) {
        }
    }

    private static Pair<f2, a[]> w(r rVar, c.a aVar, List<androidx.media3.exoplayer.dash.manifest.a> list, List<androidx.media3.exoplayer.dash.manifest.f> list2) {
        int[][] iArrE = E(list);
        int length = iArrE.length;
        boolean[] zArr = new boolean[length];
        m0[][] m0VarArr = new m0[length][];
        int size = list2.size() + I(length, list, iArrE, zArr, m0VarArr) + length;
        q4[] q4VarArr = new q4[size];
        a[] aVarArr = new a[size];
        q(list2, q4VarArr, aVarArr, r(rVar, aVar, list, iArrE, length, zArr, m0VarArr, q4VarArr, aVarArr));
        return Pair.create(new f2(q4VarArr), aVarArr);
    }

    private static boolean y(androidx.media3.exoplayer.dash.manifest.a aVar, androidx.media3.exoplayer.dash.manifest.a aVar2) {
        if (aVar.f51480b != aVar2.f51480b) {
            return false;
        }
        if (aVar.f51481c.isEmpty() || aVar2.f51481c.isEmpty()) {
            return true;
        }
        m0 m0Var = aVar.f51481c.get(0).f51545c;
        m0 m0Var2 = aVar2.f51481c.get(0).f51545c;
        return Objects.equals(m0Var.f48316d, m0Var2.f48316d) && (m0Var.f48318f & (-16385)) == (m0Var2.f48318f & (-16385));
    }

    @q0
    private static androidx.media3.exoplayer.dash.manifest.e z(List<androidx.media3.exoplayer.dash.manifest.e> list) {
        return A(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    @Override // androidx.media3.exoplayer.source.r1.a
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void m(androidx.media3.exoplayer.source.chunk.i<c> iVar) {
        this.f51402t.m(this);
    }

    public void O() {
        this.f51396n.o();
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            iVar.W(this);
        }
        this.f51402t = null;
    }

    public void U(androidx.media3.exoplayer.dash.manifest.c cVar, int i10) {
        this.f51406x = cVar;
        this.f51407y = i10;
        this.f51396n.q(cVar);
        androidx.media3.exoplayer.source.chunk.i<c>[] iVarArr = this.f51403u;
        if (iVarArr != null) {
            for (androidx.media3.exoplayer.source.chunk.i<c> iVar : iVarArr) {
                ((c) iVar.I()).h(cVar, i10);
            }
            this.f51402t.m(this);
        }
        this.f51408z = cVar.d(i10).f51532d;
        for (l lVar : this.f51404v) {
            Iterator<androidx.media3.exoplayer.dash.manifest.f> it = this.f51408z.iterator();
            while (true) {
                if (it.hasNext()) {
                    androidx.media3.exoplayer.dash.manifest.f next = it.next();
                    if (next.a().equals(lVar.a())) {
                        lVar.d(next, cVar.f51495d && i10 == cVar.e() - 1);
                    }
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return this.f51405w.a();
    }

    @Override // androidx.media3.exoplayer.source.chunk.i.b
    public synchronized void b(androidx.media3.exoplayer.source.chunk.i<c> iVar) {
        m.c cVarRemove = this.f51397o.remove(iVar);
        if (cVarRemove != null) {
            cVarRemove.o();
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            if (iVar.f53067a == 2) {
                return iVar.c(j10, o5Var);
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        return this.f51405w.d();
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            if (!iVar.a()) {
                iVar.H(this.f51406x.g(this.f51407y));
            }
        }
        this.f51405w.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        return this.f51405w.f(w3Var);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        return this.f51405w.g();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public List<StreamKey> i(List<v> list) {
        List<androidx.media3.exoplayer.dash.manifest.a> list2 = this.f51406x.d(this.f51407y).f51531c;
        ArrayList arrayList = new ArrayList();
        for (v vVar : list) {
            a aVar = this.f51394l[this.f51393k.e(vVar.i())];
            if (aVar.f51414c == 0) {
                int[] iArr = aVar.f51412a;
                int length = vVar.length();
                int[] iArr2 = new int[length];
                for (int i10 = 0; i10 < vVar.length(); i10++) {
                    iArr2[i10] = vVar.d(i10);
                }
                Arrays.sort(iArr2);
                int size = list2.get(iArr[0]).f51481c.size();
                int i11 = 0;
                int i12 = 0;
                for (int i13 = 0; i13 < length; i13++) {
                    int i14 = iArr2[i13];
                    while (true) {
                        int i15 = i12 + size;
                        if (i14 >= i15) {
                            i11++;
                            size = list2.get(iArr[i11]).f51481c.size();
                            i12 = i15;
                        }
                    }
                    arrayList.add(new StreamKey(this.f51407y, iArr[i11], i14 - i12));
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            iVar.Y(j10);
        }
        for (l lVar : this.f51404v) {
            lVar.c(j10);
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        if (!this.D) {
            return -9223372036854775807L;
        }
        boolean zT = T();
        if (!J()) {
            S(false);
        }
        if (zT) {
            return this.B;
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long l(long j10) {
        this.C = j10;
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            iVar.a0(j10);
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        return this.f51393k;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        int[] iArrG = G(vVarArr);
        P(vVarArr, zArr, q1VarArr);
        Q(vVarArr, q1VarArr, iArrG);
        R(vVarArr, q1VarArr, zArr2, j10, iArrG);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (q1 q1Var : q1VarArr) {
            if (q1Var instanceof androidx.media3.exoplayer.source.chunk.i) {
                arrayList.add((androidx.media3.exoplayer.source.chunk.i) q1Var);
            } else if (q1Var instanceof l) {
                arrayList2.add((l) q1Var);
            }
        }
        androidx.media3.exoplayer.source.chunk.i<c>[] iVarArr = new androidx.media3.exoplayer.source.chunk.i[arrayList.size()];
        this.f51403u = iVarArr;
        arrayList.toArray(iVarArr);
        l[] lVarArr = new l[arrayList2.size()];
        this.f51404v = lVarArr;
        arrayList2.toArray(lVarArr);
        this.f51405w = this.f51395m.c(arrayList, w7.D(arrayList, new d()));
        if (this.A) {
            this.A = false;
            this.B = j10;
            if (J()) {
                S(true);
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() throws IOException {
        this.f51391i.b();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        this.f51402t = aVar;
        aVar.h(this);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
        for (androidx.media3.exoplayer.source.chunk.i<c> iVar : this.f51403u) {
            iVar.x(j10, z10);
        }
    }
}