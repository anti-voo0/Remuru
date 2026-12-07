package androidx.media3.container;

import androidx.annotation.q0;
import androidx.media3.common.a0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: NalUnitUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h {
    public static final int A = 40;
    public static final int B = 48;
    public static final int C = 12;
    public static final int D = 13;
    public static final int E = 23;
    public static final int G = 255;
    private static final int I = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f49605b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final int f49606c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f49607d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final int f49608e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f49609f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final int f49610g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f49611h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final int f49612i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f49613j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public static final int f49614k = 7;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f49615l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Deprecated
    public static final int f49616m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f49617n = 9;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Deprecated
    public static final int f49618o = 9;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f49619p = 14;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    public static final int f49620q = 14;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f49621r = 24;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f49622s = 9;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f49623t = 16;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f49624u = 21;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f49625v = 32;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f49626w = 33;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f49627x = 34;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f49628y = 35;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f49629z = 39;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f49604a = "NalUnitUtil";
    public static final byte[] F = {0, 0, 0, 1};
    public static final float[] H = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object J = new Object();
    private static int[] K = new int[10];

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49631b;

        public a(int i10, int i11) {
            this.f49630a = i10;
            this.f49631b = i11;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49634c;

        public b(int i10, int i11, int i12) {
            this.f49632a = i10;
            this.f49633b = i11;
            this.f49634c = i12;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49638d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f49639e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49640f;

        public c(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
            this.f49635a = i10;
            this.f49636b = z10;
            this.f49637c = i11;
            this.f49638d = i12;
            this.f49639e = iArr;
            this.f49640f = i13;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k6<c> f49641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f49642b;

        public d(List<c> list, int[] iArr) {
            this.f49641a = k6.z(list);
            this.f49642b = iArr;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f49647e;

        public e(int i10, int i11, int i12, int i13, int i14) {
            this.f49643a = i10;
            this.f49644b = i11;
            this.f49645c = i12;
            this.f49646d = i13;
            this.f49647e = i14;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k6<e> f49648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f49649b;

        public f(List<e> list, int[] iArr) {
            this.f49648a = k6.z(list);
            this.f49649b = iArr;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49653d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f49654e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49655f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f49656g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f49657h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f49658i;

        public g(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f49650a = i10;
            this.f49651b = i11;
            this.f49652c = i12;
            this.f49653d = i13;
            this.f49654e = i14;
            this.f49655f = i15;
            this.f49656g = i16;
            this.f49657h = i17;
            this.f49658i = i18;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.container.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class C0433h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f49659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        public final c f49661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f49663e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49664f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f49665g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f49666h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f49667i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f49668j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f49669k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final float f49670l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f49671m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f49672n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f49673o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f49674p;

        public C0433h(b bVar, int i10, @q0 c cVar, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, int i19, int i20, int i21, int i22) {
            this.f49659a = bVar;
            this.f49660b = i10;
            this.f49661c = cVar;
            this.f49662d = i11;
            this.f49663e = i12;
            this.f49664f = i13;
            this.f49665g = i14;
            this.f49666h = i15;
            this.f49667i = i16;
            this.f49670l = f10;
            this.f49671m = i19;
            this.f49672n = i20;
            this.f49673o = i21;
            this.f49674p = i22;
            this.f49668j = i17;
            this.f49669k = i18;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49677c;

        public i(int i10, int i11, int i12) {
            this.f49675a = i10;
            this.f49676b = i11;
            this.f49677c = i12;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k6<i> f49678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f49679b;

        public j(List<i> list, int[] iArr) {
            this.f49678a = k6.z(list);
            this.f49679b = iArr;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f49680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k6<a> f49681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f49682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final f f49683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        public final j f49684e;

        public k(b bVar, @q0 List<a> list, d dVar, @q0 f fVar, @q0 j jVar) {
            this.f49680a = bVar;
            this.f49681b = list != null ? k6.z(list) : k6.I();
            this.f49682c = dVar;
            this.f49683d = fVar;
            this.f49684e = jVar;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49687c;

        public l(int i10, int i11, boolean z10) {
            this.f49685a = i10;
            this.f49686b = i11;
            this.f49687c = z10;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f49692e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49693f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f49694g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f49695h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f49696i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f49697j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f49698k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f49699l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f49700m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f49701n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f49702o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f49703p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f49704q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f49705r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f49706s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f49707t;

        public m(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10, int i17, int i18, boolean z10, boolean z11, int i19, int i20, int i21, boolean z12, int i22, int i23, int i24, int i25) {
            this.f49688a = i10;
            this.f49689b = i11;
            this.f49690c = i12;
            this.f49691d = i13;
            this.f49692e = i14;
            this.f49693f = i15;
            this.f49694g = i16;
            this.f49695h = f10;
            this.f49696i = i17;
            this.f49697j = i18;
            this.f49698k = z10;
            this.f49699l = z11;
            this.f49700m = i19;
            this.f49701n = i20;
            this.f49702o = i21;
            this.f49703p = z12;
            this.f49704q = i22;
            this.f49705r = i23;
            this.f49706s = i24;
            this.f49707t = i25;
        }
    }

    private h() {
    }

    private static i A(androidx.media3.container.k kVar) {
        kVar.m(3);
        int i10 = kVar.e() ? 1 : 2;
        int iO = a0.o(kVar.f(8));
        int iP = a0.p(kVar.f(8));
        kVar.m(8);
        return new i(iO, i10, iP);
    }

    private static j B(androidx.media3.container.k kVar, int i10, int i11, int[] iArr) {
        if (!kVar.e() ? kVar.e() : true) {
            kVar.l();
        }
        boolean zE = kVar.e();
        boolean zE2 = kVar.e();
        if (zE || zE2) {
            for (int i12 = 0; i12 < i11; i12++) {
                for (int i13 = 0; i13 < iArr[i12]; i13++) {
                    boolean zE3 = zE ? kVar.e() : false;
                    boolean zE4 = zE2 ? kVar.e() : false;
                    if (zE3) {
                        kVar.m(32);
                    }
                    if (zE4) {
                        kVar.m(18);
                    }
                }
            }
        }
        boolean zE5 = kVar.e();
        int iF = zE5 ? kVar.f(4) + 1 : i10;
        k6.a aVarT = k6.t(iF);
        int[] iArr2 = new int[i10];
        for (int i14 = 0; i14 < iF; i14++) {
            aVarT.j(A(kVar));
        }
        if (zE5 && iF > 1) {
            for (int i15 = 0; i15 < i10; i15++) {
                iArr2[i15] = kVar.f(4);
            }
        }
        return new j(aVarT.e(), iArr2);
    }

    public static k C(byte[] bArr, int i10, int i11) {
        androidx.media3.container.k kVar = new androidx.media3.container.k(bArr, i10, i11);
        return D(kVar, t(kVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static k D(androidx.media3.container.k kVar, b bVar) {
        int[] iArr;
        int i10;
        int i11;
        int[] iArr2;
        j jVarB;
        int i12;
        int i13;
        int i14;
        int[] iArr3;
        k6 k6Var;
        int i15;
        boolean[][] zArr;
        int[] iArr4;
        int i16;
        int i17;
        kVar.m(4);
        boolean zE = kVar.e();
        boolean zE2 = kVar.e();
        int iF = kVar.f(6);
        int i18 = iF + 1;
        int iF2 = kVar.f(3);
        kVar.m(17);
        c cVarU = u(kVar, true, iF2, null);
        boolean z10 = false;
        for (int i19 = kVar.e() ? 0 : iF2; i19 <= iF2; i19++) {
            kVar.i();
            kVar.i();
            kVar.i();
        }
        int iF3 = kVar.f(6);
        int i20 = kVar.i() + 1;
        d dVar = new d(k6.J(cVarU), new int[1]);
        Object[] objArr = i18 >= 2 && i20 >= 2;
        Object[] objArr2 = zE && zE2;
        int i21 = iF3 + 1;
        Object[] objArr3 = i21 >= i18;
        if (objArr != true || objArr2 != true || objArr3 != true) {
            return new k(bVar, null, dVar, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, i20, i21);
        int i22 = 1;
        int[] iArr6 = new int[i20];
        int[] iArr7 = new int[i20];
        iArr5[0][0] = 0;
        iArr6[0] = 1;
        iArr7[0] = 0;
        for (int i23 = 1; i23 < i20; i23++) {
            int i24 = 0;
            for (int i25 = 0; i25 <= iF3; i25++) {
                if (kVar.e()) {
                    iArr5[i23][i24] = i25;
                    iArr7[i23] = i25;
                    i24++;
                }
                iArr6[i23] = i24;
            }
        }
        if (kVar.e()) {
            kVar.m(64);
            if (kVar.e()) {
                kVar.i();
            }
            int i26 = kVar.i();
            int i27 = 0;
            while (i27 < i26) {
                kVar.i();
                if (i27 == 0 || kVar.e()) {
                    z10 = true;
                }
                J(kVar, z10, iF2);
                i27++;
                z10 = false;
            }
        }
        if (!kVar.e()) {
            return new k(bVar, null, dVar, null, null);
        }
        kVar.b();
        c cVarU2 = u(kVar, false, iF2, cVarU);
        boolean zE3 = kVar.e();
        int i28 = 6;
        boolean[] zArr2 = new boolean[16];
        int i29 = 0;
        for (int i30 = 0; i30 < 16; i30++) {
            boolean zE4 = kVar.e();
            zArr2[i30] = zE4;
            if (zE4) {
                i29++;
            }
        }
        if (i29 == 0 || !zArr2[1]) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr8 = new int[i29];
        for (int i31 = 0; i31 < i29 - (zE3 ? 1 : 0); i31++) {
            iArr8[i31] = kVar.f(3);
        }
        int[] iArr9 = new int[i29 + 1];
        if (zE3) {
            int i32 = 1;
            while (i32 < i29) {
                int[] iArr10 = iArr9;
                for (int i33 = 0; i33 < i32; i33++) {
                    iArr10[i32] = iArr8[i33] + 1 + iArr10[i32];
                }
                i32++;
                iArr9 = iArr10;
            }
            iArr = iArr9;
            iArr[i29] = 6;
        } else {
            iArr = iArr9;
        }
        int[][] iArr11 = (int[][]) Array.newInstance((Class<?>) cls, i18, i29);
        int[] iArr12 = new int[i18];
        iArr12[0] = 0;
        boolean zE5 = kVar.e();
        int i34 = 1;
        while (i34 < i18) {
            if (zE5) {
                i17 = i34;
                iArr12[i17] = kVar.f(i28);
            } else {
                i17 = i34;
                iArr12[i17] = i17;
            }
            if (zE3) {
                for (int i35 = 0; i35 < i29; i35++) {
                    iArr11[i17][i35] = (iArr12[i17] & ((1 << iArr[r33]) - 1)) >> iArr[i35];
                }
            } else {
                int i36 = 0;
                while (i36 < i29) {
                    int i37 = i36;
                    iArr11[i17][i37] = kVar.f(iArr8[i36] + 1);
                    i36 = i37 + 1;
                }
            }
            i34 = i17 + 1;
            i28 = 6;
        }
        int[] iArr13 = new int[i21];
        int i38 = 1;
        int i39 = 0;
        while (i39 < i18) {
            iArr13[iArr12[i39]] = -1;
            int[] iArr14 = iArr13;
            int i40 = 0;
            int i41 = 0;
            while (i40 < 16) {
                if (zArr2[i40]) {
                    if (i40 == i22) {
                        iArr14[iArr12[i39]] = iArr11[i39][i41];
                    }
                    i41++;
                }
                i40++;
                i22 = 1;
            }
            if (i39 > 0) {
                int i42 = 0;
                while (true) {
                    if (i42 >= i39) {
                        i38++;
                        break;
                    }
                    int i43 = i42;
                    if (iArr14[iArr12[i39]] == iArr14[iArr12[i42]]) {
                        break;
                    }
                    i42 = i43 + 1;
                }
            }
            i39++;
            iArr13 = iArr14;
            i22 = 1;
        }
        int[] iArr15 = iArr13;
        int iF4 = kVar.f(4);
        if (i38 < 2 || iF4 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr16 = new int[i38];
        for (int i44 = 0; i44 < i38; i44++) {
            iArr16[i44] = kVar.f(iF4);
        }
        int[] iArr17 = new int[i21];
        int i45 = 0;
        while (i45 < i18) {
            int[] iArr18 = iArr17;
            iArr18[Math.min(iArr12[i45], iF3)] = i45;
            i45++;
            iArr17 = iArr18;
        }
        int[] iArr19 = iArr17;
        k6.a aVar = new k6.a();
        int i46 = 0;
        while (i46 <= iF3) {
            int i47 = i38;
            int[] iArr20 = iArr7;
            int iMin = Math.min(iArr15[i46], i47 - 1);
            aVar.j(new a(iArr19[i46], iMin >= 0 ? iArr16[iMin] : -1));
            i46++;
            i38 = i47;
            iArr7 = iArr20;
            iArr16 = iArr16;
        }
        int[] iArr21 = iArr7;
        k6 k6VarE = aVar.e();
        if (((a) k6VarE.get(0)).f49631b == -1) {
            return new k(bVar, null, dVar, null, null);
        }
        int i48 = 1;
        while (true) {
            if (i48 > iF3) {
                i10 = -1;
                i11 = -1;
                break;
            }
            i10 = -1;
            if (((a) k6VarE.get(i48)).f49631b != -1) {
                i11 = i48;
                break;
            }
            i48++;
        }
        if (i11 == i10) {
            return new k(bVar, null, dVar, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) cls2, i18, i18);
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i18, i18);
        int i49 = 1;
        while (i49 < i18) {
            boolean[][] zArr5 = zArr4;
            for (int i50 = 0; i50 < i49; i50++) {
                boolean[] zArr6 = zArr3[i49];
                boolean[] zArr7 = zArr5[i49];
                boolean zE6 = kVar.e();
                zArr7[i50] = zE6;
                zArr6[i50] = zE6;
            }
            i49++;
            zArr4 = zArr5;
        }
        boolean[][] zArr8 = zArr4;
        for (int i51 = 1; i51 < i18; i51++) {
            int i52 = 0;
            while (i52 < iF) {
                int[] iArr22 = iArr12;
                int i53 = 0;
                while (true) {
                    if (i53 < i51) {
                        boolean[] zArr9 = zArr8[i51];
                        if (zArr9[i53] && zArr8[i53][i52]) {
                            zArr9[i52] = true;
                            break;
                        }
                        i53++;
                    }
                }
                i52++;
                iArr12 = iArr22;
            }
        }
        int[] iArr23 = iArr12;
        int[] iArr24 = new int[i21];
        for (int i54 = 0; i54 < i18; i54++) {
            int i55 = 0;
            for (int i56 = 0; i56 < i54; i56++) {
                i55 += zArr3[i54][i56] ? 1 : 0;
            }
            iArr24[iArr23[i54]] = i55;
        }
        int i57 = 0;
        for (int i58 = 0; i58 < i18; i58++) {
            if (iArr24[iArr23[i58]] == 0) {
                i57++;
            }
        }
        if (i57 > 1) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr25 = new int[i18];
        int[] iArr26 = new int[i20];
        if (kVar.e()) {
            iArr2 = iArr24;
            int i59 = 0;
            while (i59 < i18) {
                int i60 = i59;
                iArr25[i60] = kVar.f(3);
                i59 = i60 + 1;
            }
        } else {
            iArr2 = iArr24;
            Arrays.fill(iArr25, 0, i18, iF2);
        }
        int i61 = 0;
        while (i61 < i20) {
            int i62 = i61;
            boolean[][] zArr10 = zArr3;
            int[] iArr27 = iArr25;
            int iMax = 0;
            for (int i63 = 0; i63 < iArr6[i62]; i63++) {
                iMax = Math.max(iMax, iArr27[((a) k6VarE.get(iArr5[i62][i63])).f49630a]);
            }
            iArr26[i62] = iMax + 1;
            i61 = i62 + 1;
            iArr25 = iArr27;
            zArr3 = zArr10;
        }
        boolean[][] zArr11 = zArr3;
        if (kVar.e()) {
            int i64 = 0;
            while (i64 < iF) {
                int i65 = i64 + 1;
                int i66 = i65;
                while (i66 < i18) {
                    if (zArr11[i66][i64]) {
                        i16 = i64;
                        kVar.m(3);
                    } else {
                        i16 = i64;
                    }
                    i66++;
                    i64 = i16;
                }
                i64 = i65;
            }
        }
        kVar.l();
        int i67 = kVar.i() + 1;
        k6.a aVar2 = new k6.a();
        aVar2.j(cVarU);
        if (i67 > 1) {
            aVar2.j(cVarU2);
            for (int i68 = 2; i68 < i67; i68++) {
                cVarU2 = u(kVar, kVar.e(), iF2, cVarU2);
                aVar2.j(cVarU2);
            }
        }
        k6 k6VarE2 = aVar2.e();
        int i69 = kVar.i() + i20;
        if (i69 > i20) {
            return new k(bVar, null, dVar, null, null);
        }
        int iF5 = kVar.f(2);
        boolean[][] zArr12 = (boolean[][]) Array.newInstance((Class<?>) cls2, i69, i21);
        int[] iArr28 = new int[i69];
        int i70 = 0;
        int[] iArr29 = new int[i69];
        int i71 = 0;
        while (i71 < i20) {
            iArr28[i71] = i70;
            iArr29[i71] = iArr21[i71];
            if (iF5 == 0) {
                i15 = i71;
                zArr = zArr12;
                k6Var = k6VarE2;
                iArr4 = iArr28;
                Arrays.fill(zArr12[i15], i70, iArr6[i15], true);
                iArr4[i15] = iArr6[i15];
            } else {
                k6Var = k6VarE2;
                i15 = i71;
                zArr = zArr12;
                iArr4 = iArr28;
                if (iF5 == 1) {
                    int i72 = iArr21[i15];
                    for (int i73 = 0; i73 < iArr6[i15]; i73++) {
                        zArr[i15][i73] = iArr5[i15][i73] == i72;
                    }
                    iArr4[i15] = 1;
                } else {
                    i70 = 0;
                    zArr[0][0] = true;
                    iArr4[0] = 1;
                    i71 = i15 + 1;
                    zArr12 = zArr;
                    iArr28 = iArr4;
                    k6VarE2 = k6Var;
                }
            }
            i70 = 0;
            i71 = i15 + 1;
            zArr12 = zArr;
            iArr28 = iArr4;
            k6VarE2 = k6Var;
        }
        k6 k6Var2 = k6VarE2;
        boolean[][] zArr13 = zArr12;
        int[] iArr30 = iArr28;
        int[] iArr31 = new int[i21];
        int i74 = 2;
        int[] iArr32 = new int[2];
        iArr32[1] = i21;
        iArr32[i70] = i69;
        boolean[][] zArr14 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr32);
        int i75 = 1;
        int i76 = 0;
        while (i75 < i69) {
            if (iF5 == i74) {
                for (int i77 = 0; i77 < iArr6[i75]; i77++) {
                    zArr13[i75][i77] = kVar.e();
                    int i78 = iArr30[i75];
                    boolean z11 = zArr13[i75][i77];
                    iArr30[i75] = i78 + (z11 ? 1 : 0);
                    if (z11) {
                        iArr29[i75] = iArr5[i75][i77];
                    }
                }
            }
            if (i76 == 0) {
                i12 = 0;
                if (iArr5[i75][0] == 0 && zArr13[i75][0]) {
                    for (int i79 = 1; i79 < iArr6[i75]; i79++) {
                        if (iArr5[i75][i79] == i11 && zArr13[i75][i11]) {
                            i76 = i75;
                        }
                    }
                }
            } else {
                i12 = 0;
            }
            int i80 = i12;
            while (i80 < iArr6[i75]) {
                if (i67 > 1) {
                    zArr14[i75][i80] = zArr13[i75][i80];
                    i14 = i11;
                    iArr3 = iArr31;
                    i13 = i67;
                    int iH = com.google.common.math.c.h(i67, RoundingMode.CEILING);
                    if (!zArr14[i75][i80]) {
                        int i81 = ((a) k6VarE.get(iArr5[i75][i80])).f49630a;
                        int i82 = i12;
                        while (true) {
                            if (i82 >= i80) {
                                break;
                            }
                            int i83 = i81;
                            if (zArr8[i83][((a) k6VarE.get(iArr5[i75][i82])).f49630a]) {
                                zArr14[i75][i80] = true;
                                break;
                            }
                            i82++;
                            i81 = i83;
                        }
                    }
                    if (zArr14[i75][i80]) {
                        if (i76 <= 0 || i75 != i76) {
                            kVar.m(iH);
                        } else {
                            iArr3[i80] = kVar.f(iH);
                        }
                    }
                } else {
                    i13 = i67;
                    i14 = i11;
                    iArr3 = iArr31;
                }
                i80++;
                i11 = i14;
                iArr31 = iArr3;
                i67 = i13;
            }
            int i84 = i67;
            int i85 = i11;
            int[] iArr33 = iArr31;
            if (iArr30[i75] == 1 && iArr2[iArr29[i75]] > 0) {
                kVar.l();
            }
            i75++;
            i11 = i85;
            iArr31 = iArr33;
            i67 = i84;
            i74 = 2;
        }
        int[] iArr34 = iArr31;
        if (i76 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        f fVarW = w(kVar, i18);
        kVar.m(2);
        for (int i86 = 1; i86 < i18; i86++) {
            if (iArr2[iArr23[i86]] == 0) {
                kVar.l();
            }
        }
        I(kVar, i69, iArr26, iArr6, zArr14);
        O(kVar, i18, zArr11);
        if (kVar.e()) {
            kVar.b();
            jVarB = B(kVar, i18, i20, iArr26);
        } else {
            jVarB = null;
        }
        return new k(bVar, k6VarE, new d(k6Var2, iArr34), fVarW, jVarB);
    }

    public static l E(byte[] bArr, int i10, int i11) {
        return F(bArr, i10 + 1, i11);
    }

    public static l F(byte[] bArr, int i10, int i11) {
        androidx.media3.container.k kVar = new androidx.media3.container.k(bArr, i10, i11);
        int i12 = kVar.i();
        int i13 = kVar.i();
        kVar.l();
        return new l(i12, i13, kVar.e());
    }

    public static m G(byte[] bArr, int i10, int i11) {
        return H(bArr, i10 + 1, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m H(byte[] bArr, int i10, int i11) {
        int i12;
        boolean zE;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z10;
        int i18;
        int i19;
        int i20;
        int i21;
        float f10;
        int i22;
        int i23;
        int i24;
        boolean z11;
        int i25;
        int i26;
        int i27;
        boolean zE2;
        boolean zE3;
        int i28;
        int i29;
        androidx.media3.container.k kVar = new androidx.media3.container.k(bArr, i10, i11);
        int iF = kVar.f(8);
        int iF2 = kVar.f(8);
        int iF3 = kVar.f(8);
        int i30 = kVar.i();
        if (iF == 100 || iF == 110 || iF == 122 || iF == 244 || iF == 44 || iF == 83 || iF == 86 || iF == 118 || iF == 128 || iF == 138) {
            i12 = kVar.i();
            zE = i12 == 3 ? kVar.e() : false;
            i13 = kVar.i();
            int i31 = kVar.i();
            kVar.l();
            if (kVar.e()) {
                int i32 = i12 != 3 ? 8 : 12;
                i14 = 16;
                int i33 = 0;
                while (i33 < i32) {
                    if (kVar.e()) {
                        N(kVar, i33 < 6 ? 16 : 64);
                    }
                    i33++;
                }
            } else {
                i14 = 16;
            }
            i15 = i31;
        } else {
            i12 = 1;
            i14 = 16;
            i15 = 0;
            zE = false;
            i13 = 0;
        }
        int i34 = kVar.i() + 4;
        int i35 = kVar.i();
        if (i35 == 0) {
            i18 = kVar.i() + 4;
            i16 = iF;
            i17 = i35;
            z10 = false;
        } else {
            if (i35 == 1) {
                boolean zE4 = kVar.e();
                kVar.h();
                kVar.h();
                i16 = iF;
                long jI = kVar.i();
                i17 = i35;
                for (int i36 = 0; i36 < jI; i36++) {
                    kVar.i();
                }
                z10 = zE4;
            } else {
                i16 = iF;
                i17 = i35;
                z10 = false;
            }
            i18 = 0;
        }
        int i37 = kVar.i();
        kVar.l();
        int i38 = kVar.i() + 1;
        int i39 = kVar.i() + 1;
        boolean zE5 = kVar.e();
        int i40 = (2 - (zE5 ? 1 : 0)) * i39;
        if (!zE5) {
            kVar.l();
        }
        kVar.l();
        int i41 = i38 * 16;
        int i42 = i40 * 16;
        if (kVar.e()) {
            int i43 = kVar.i();
            int i44 = kVar.i();
            int i45 = kVar.i();
            int i46 = kVar.i();
            if (i12 == 0) {
                i29 = 2 - (zE5 ? 1 : 0);
                i28 = 1;
            } else {
                i28 = i12 == 3 ? 1 : 2;
                i29 = (i12 == 1 ? 2 : 1) * (2 - (zE5 ? 1 : 0));
            }
            i41 -= (i43 + i44) * i28;
            i42 -= (i45 + i46) * i29;
        }
        int i47 = i41;
        int i48 = i16;
        int i49 = ((i48 == 44 || i48 == 86 || i48 == 100 || i48 == 110 || i48 == 122 || i48 == 244) && (iF2 & 16) != 0) ? 0 : i14;
        float f11 = 1.0f;
        if (kVar.e()) {
            if (kVar.e()) {
                int iF4 = kVar.f(8);
                if (iF4 == 255) {
                    int i50 = i14;
                    int iF5 = kVar.f(i50);
                    int iF6 = kVar.f(i50);
                    if (iF5 != 0 && iF6 != 0) {
                        f11 = iF5 / iF6;
                    }
                } else {
                    float[] fArr = H;
                    if (iF4 < fArr.length) {
                        f11 = fArr[iF4];
                    } else {
                        androidx.media3.common.audio.g.a("Unexpected aspect_ratio_idc value: ", iF4, "NalUnitUtil");
                    }
                }
            }
            if (kVar.e()) {
                kVar.l();
            }
            if (kVar.e()) {
                kVar.m(3);
                i26 = kVar.e() ? 1 : 2;
                if (kVar.e()) {
                    int iF7 = kVar.f(8);
                    int iF8 = kVar.f(8);
                    kVar.m(8);
                    int iO = a0.o(iF7);
                    int iP = a0.p(iF8);
                    i27 = iO;
                    i25 = iP;
                    if (kVar.e()) {
                        kVar.i();
                        kVar.i();
                    }
                    if (kVar.e()) {
                        kVar.m(65);
                    }
                    zE2 = kVar.e();
                    if (zE2) {
                        M(kVar);
                    }
                    zE3 = kVar.e();
                    if (zE3) {
                        M(kVar);
                    }
                    if (!zE2 || zE3) {
                        kVar.l();
                    }
                    kVar.l();
                    if (kVar.e()) {
                        kVar.l();
                        kVar.i();
                        kVar.i();
                        kVar.i();
                        kVar.i();
                        i49 = kVar.i();
                        kVar.i();
                    }
                    i24 = i25;
                    i23 = i26;
                    i19 = i49;
                    i20 = i13;
                    i21 = i18;
                    f10 = f11;
                    z11 = z10;
                    i22 = i27;
                } else {
                    i25 = -1;
                }
            } else {
                i25 = -1;
                i26 = -1;
            }
            i27 = -1;
            if (kVar.e()) {
            }
            if (kVar.e()) {
            }
            zE2 = kVar.e();
            if (zE2) {
            }
            zE3 = kVar.e();
            if (zE3) {
            }
            if (!zE2) {
                kVar.l();
                kVar.l();
                if (kVar.e()) {
                }
                i24 = i25;
                i23 = i26;
                i19 = i49;
                i20 = i13;
                i21 = i18;
                f10 = f11;
                z11 = z10;
                i22 = i27;
            }
        } else {
            i19 = i49;
            i20 = i13;
            i21 = i18;
            f10 = 1.0f;
            i22 = -1;
            i23 = -1;
            i24 = -1;
            z11 = z10;
        }
        return new m(i48, iF2, iF3, i30, i37, i47, i42, f10, i20, i15, zE, zE5, i34, i17, i21, z11, i22, i23, i24, i19);
    }

    private static void I(androidx.media3.container.k kVar, int i10, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i11 = 1; i11 < i10; i11++) {
            boolean zE = kVar.e();
            int i12 = 0;
            while (i12 < iArr[i11]) {
                if ((i12 <= 0 || !zE) ? i12 == 0 : kVar.e()) {
                    for (int i13 = 0; i13 < iArr2[i11]; i13++) {
                        if (zArr[i11][i13]) {
                            kVar.i();
                        }
                    }
                    kVar.i();
                    kVar.i();
                }
                i12++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    private static void J(androidx.media3.container.k kVar, boolean z10, int i10) {
        ?? r92;
        ?? r12;
        boolean zE;
        boolean zE2;
        if (z10) {
            boolean zE3 = kVar.e();
            boolean zE4 = kVar.e();
            if (zE3 || zE4) {
                zE = kVar.e();
                if (zE) {
                    kVar.m(19);
                }
                kVar.m(8);
                if (zE) {
                    kVar.m(4);
                }
                kVar.m(15);
                r12 = zE4;
                r92 = zE3;
            } else {
                zE = false;
                r12 = zE4;
                r92 = zE3;
            }
        } else {
            r92 = 0;
            r12 = 0;
            zE = false;
        }
        for (int i11 = 0; i11 <= i10; i11++) {
            boolean zE5 = kVar.e();
            if (!zE5) {
                zE5 = kVar.e();
            }
            if (zE5) {
                kVar.i();
                zE2 = false;
            } else {
                zE2 = kVar.e();
            }
            int i12 = !zE2 ? kVar.i() : 0;
            int i13 = r92 + r12;
            for (int i14 = 0; i14 < i13; i14++) {
                for (int i15 = 0; i15 <= i12; i15++) {
                    kVar.i();
                    kVar.i();
                    if (zE) {
                        kVar.i();
                        kVar.i();
                    }
                    kVar.l();
                }
            }
        }
    }

    private static void K(androidx.media3.container.k kVar) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (kVar.e()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        kVar.h();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        kVar.h();
                    }
                } else {
                    kVar.i();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    private static void L(androidx.media3.container.k kVar) {
        int i10 = kVar.i();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            if (i13 == 0 || !kVar.e()) {
                int i14 = kVar.i();
                int i15 = kVar.i();
                int[] iArr2 = new int[i14];
                int i16 = 0;
                while (i16 < i14) {
                    iArr2[i16] = (i16 > 0 ? iArr2[i16 - 1] : 0) - (kVar.i() + 1);
                    kVar.l();
                    i16++;
                }
                int[] iArr3 = new int[i15];
                int i17 = 0;
                while (i17 < i15) {
                    iArr3[i17] = kVar.i() + 1 + (i17 > 0 ? iArr3[i17 - 1] : 0);
                    kVar.l();
                    i17++;
                }
                i11 = i14;
                iArr = iArr2;
                i12 = i15;
                iArrCopyOf = iArr3;
            } else {
                int i18 = i11 + i12;
                int i19 = (1 - ((kVar.e() ? 1 : 0) * 2)) * (kVar.i() + 1);
                int i20 = i18 + 1;
                boolean[] zArr = new boolean[i20];
                for (int i21 = 0; i21 <= i18; i21++) {
                    if (kVar.e()) {
                        zArr[i21] = true;
                    } else {
                        zArr[i21] = kVar.e();
                    }
                }
                int[] iArr4 = new int[i20];
                int[] iArr5 = new int[i20];
                int i22 = 0;
                for (int i23 = i12 - 1; i23 >= 0; i23--) {
                    int i24 = iArrCopyOf[i23] + i19;
                    if (i24 < 0 && zArr[i11 + i23]) {
                        iArr4[i22] = i24;
                        i22++;
                    }
                }
                if (i19 < 0 && zArr[i18]) {
                    iArr4[i22] = i19;
                    i22++;
                }
                for (int i25 = 0; i25 < i11; i25++) {
                    int i26 = iArr[i25] + i19;
                    if (i26 < 0 && zArr[i25]) {
                        iArr4[i22] = i26;
                        i22++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i22);
                int i27 = 0;
                for (int i28 = i11 - 1; i28 >= 0; i28--) {
                    int i29 = iArr[i28] + i19;
                    if (i29 > 0 && zArr[i28]) {
                        iArr5[i27] = i29;
                        i27++;
                    }
                }
                if (i19 > 0 && zArr[i18]) {
                    iArr5[i27] = i19;
                    i27++;
                }
                for (int i30 = 0; i30 < i12; i30++) {
                    int i31 = iArrCopyOf[i30] + i19;
                    if (i31 > 0 && zArr[i11 + i30]) {
                        iArr5[i27] = i31;
                        i27++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i27);
                iArr = iArrCopyOf2;
                i11 = i22;
                i12 = i27;
            }
        }
    }

    private static void M(androidx.media3.container.k kVar) {
        int i10 = kVar.i() + 1;
        kVar.m(8);
        for (int i11 = 0; i11 < i10; i11++) {
            kVar.i();
            kVar.i();
            kVar.l();
        }
        kVar.m(20);
    }

    private static void N(androidx.media3.container.k kVar, int i10) {
        int iH = 8;
        int i11 = 8;
        for (int i12 = 0; i12 < i10; i12++) {
            if (iH != 0) {
                iH = ((kVar.h() + i11) + 256) % 256;
            }
            if (iH != 0) {
                i11 = iH;
            }
        }
    }

    private static void O(androidx.media3.container.k kVar, int i10, boolean[][] zArr) {
        int i11 = kVar.i() + 2;
        if (kVar.e()) {
            kVar.m(i11);
        } else {
            for (int i12 = 1; i12 < i10; i12++) {
                for (int i13 = 0; i13 < i12; i13++) {
                    if (zArr[i12][i13]) {
                        kVar.m(i11);
                    }
                }
            }
        }
        int i14 = kVar.i();
        for (int i15 = 1; i15 <= i14; i15++) {
            kVar.m(8);
        }
    }

    public static int P(byte[] bArr, int i10) {
        int i11;
        synchronized (J) {
            int iH = 0;
            int i12 = 0;
            while (iH < i10) {
                try {
                    iH = h(bArr, iH, i10);
                    if (iH < i10) {
                        int[] iArr = K;
                        if (iArr.length <= i12) {
                            K = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        K[i12] = iH;
                        iH += 3;
                        i12++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i11 = i10 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = K[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i11 - i13);
        }
        return i11;
    }

    private static int a(int i10, int i11, int i12, int i13) {
        return i10 - ((i12 + i13) * (i11 == 1 ? 2 : 1));
    }

    private static int b(int i10, int i11, int i12, int i13) {
        int i14 = 2;
        if (i11 != 1 && i11 != 2) {
            i14 = 1;
        }
        return i10 - ((i12 + i13) * i14);
    }

    public static void c(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    @q0
    private static String d(androidx.media3.container.k kVar) {
        kVar.m(4);
        int iF = kVar.f(3);
        kVar.l();
        c cVarU = u(kVar, true, iF, null);
        return androidx.media3.common.util.m.l(cVarU.f49635a, cVarU.f49636b, cVarU.f49637c, cVarU.f49638d, cVarU.f49639e, cVarU.f49640f);
    }

    public static void e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i12 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i13 = byteBuffer.get(i10) & 255;
            if (i11 == 3) {
                if (i13 == 1 && (byteBuffer.get(i12) & com.google.common.base.c.I) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i10 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i13 == 0) {
                i11++;
            }
            if (i13 != 0) {
                i11 = 0;
            }
            i10 = i12;
        }
    }

    public static int f(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        j0.g0(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            c(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            c(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            c(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    c(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    private static k6<Integer> g(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        k6.a aVarS = k6.s();
        int i10 = 0;
        while (i10 < bArr.length) {
            int iF = f(bArr, i10, bArr.length, zArr);
            if (iF != bArr.length) {
                aVarS.j(Integer.valueOf(iF));
            }
            i10 = iF + 3;
        }
        return aVarS.e();
    }

    private static int h(byte[] bArr, int i10, int i11) {
        while (i10 < i11 - 2) {
            if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    @q0
    public static String i(List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            byte[] bArr = list.get(i10);
            int length = bArr.length;
            if (length > 3) {
                k6<Integer> k6VarG = g(bArr);
                for (int i11 = 0; i11 < k6VarG.size(); i11++) {
                    if (k6VarG.get(i11).intValue() + 3 < length) {
                        androidx.media3.container.k kVar = new androidx.media3.container.k(bArr, k6VarG.get(i11).intValue() + 3, length);
                        b bVarT = t(kVar);
                        if (bVarT.f49632a == 33 && bVarT.f49633b == 0) {
                            return d(kVar);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int j(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 126) >> 1;
    }

    @q0
    private static String k(m0 m0Var) {
        String str;
        if (Objects.equals(m0Var.f48328p, "video/dolby-vision") && (str = m0Var.f48323k) != null) {
            if (str.startsWith("dva1") || m0Var.f48323k.startsWith("dvav")) {
                return "video/avc";
            }
            if (m0Var.f48323k.startsWith("dvh1") || m0Var.f48323k.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return m0Var.f48328p;
    }

    public static int l(byte[] bArr, int i10) {
        return bArr[i10 + 3] & com.google.common.base.c.I;
    }

    public static boolean m(byte[] bArr, int i10, int i11, m0 m0Var) {
        if (Objects.equals(m0Var.f48328p, "video/avc")) {
            return n(bArr[i10]);
        }
        if (Objects.equals(m0Var.f48328p, "video/hevc")) {
            return o(bArr, i10, i11, m0Var);
        }
        return true;
    }

    public static boolean n(byte b10) {
        if (((b10 & 96) >> 5) != 0) {
            return true;
        }
        int i10 = b10 & com.google.common.base.c.I;
        return (i10 == 1 || i10 == 9 || i10 == 14) ? false : true;
    }

    private static boolean o(byte[] bArr, int i10, int i11, m0 m0Var) {
        b bVarT = t(new androidx.media3.container.k(bArr, i10, i11 + i10));
        int i12 = bVarT.f49632a;
        if (i12 == 35) {
            return false;
        }
        return (i12 <= 14 && i12 % 2 == 0 && bVarT.f49634c == m0Var.G - 1) ? false : true;
    }

    @Deprecated
    public static boolean p(m0 m0Var, byte b10) {
        return q(m0Var, new byte[]{b10}, 0);
    }

    public static boolean q(m0 m0Var, byte[] bArr, int i10) {
        String strK = k(m0Var);
        if (strK == null) {
            return false;
        }
        switch (strK) {
            case "video/hevc":
                if (((bArr[i10] & 126) >> 1) == 39) {
                }
                break;
            case "video/avc":
                if ((bArr[i10] & com.google.common.base.c.I) == 6) {
                }
                break;
            case "video/vvc":
                if (((bArr[i10 + 1] & 248) >> 3) == 23) {
                }
                break;
        }
        return false;
    }

    @Deprecated
    public static boolean r(@q0 String str, byte b10) {
        return ("video/avc".equals(str) && (b10 & com.google.common.base.c.I) == 6) || ("video/hevc".equals(str) && ((b10 & 126) >> 1) == 39);
    }

    public static int s(m0 m0Var) {
        String strK = k(m0Var);
        if (Objects.equals(strK, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strK, "video/hevc") || Objects.equals(strK, "video/vvc")) ? 2 : 0;
    }

    private static b t(androidx.media3.container.k kVar) {
        kVar.l();
        return new b(kVar.f(6), kVar.f(6), kVar.f(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static c u(androidx.media3.container.k kVar, boolean z10, int i10, @q0 c cVar) {
        int[] iArr;
        int i11;
        boolean z11;
        int i12;
        int i13;
        boolean zE;
        int iF;
        int i14;
        int[] iArr2 = new int[6];
        if (z10) {
            int iF2 = kVar.f(2);
            zE = kVar.e();
            iF = kVar.f(5);
            i14 = 0;
            for (int i15 = 0; i15 < 32; i15++) {
                if (kVar.e()) {
                    i14 |= 1 << i15;
                }
            }
            for (int i16 = 0; i16 < 6; i16++) {
                iArr2[i16] = kVar.f(8);
            }
            i11 = iF2;
        } else {
            if (cVar == null) {
                iArr = iArr2;
                i11 = 0;
                z11 = false;
                i12 = 0;
                i13 = 0;
                int iF3 = kVar.f(8);
                int i17 = 0;
                for (int i18 = 0; i18 < i10; i18++) {
                    if (kVar.e()) {
                        i17 += 88;
                    }
                    if (kVar.e()) {
                        i17 += 8;
                    }
                }
                kVar.m(i17);
                if (i10 > 0) {
                    kVar.m((8 - i10) * 2);
                }
                return new c(i11, z11, i12, i13, iArr, iF3);
            }
            int i19 = cVar.f49635a;
            zE = cVar.f49636b;
            iF = cVar.f49637c;
            i14 = cVar.f49638d;
            iArr2 = cVar.f49639e;
            i11 = i19;
        }
        iArr = iArr2;
        z11 = zE;
        i12 = iF;
        i13 = i14;
        int iF32 = kVar.f(8);
        int i172 = 0;
        while (i18 < i10) {
        }
        kVar.m(i172);
        if (i10 > 0) {
        }
        return new c(i11, z11, i12, i13, iArr, iF32);
    }

    private static e v(androidx.media3.container.k kVar) {
        int i10;
        int i11;
        int iF;
        int iF2 = kVar.f(16);
        int iF3 = kVar.f(16);
        if (kVar.e()) {
            int iF4 = kVar.f(2);
            if (iF4 == 3) {
                kVar.l();
            }
            int iF5 = kVar.f(4);
            iF = kVar.f(4);
            i11 = iF5;
            i10 = iF4;
        } else {
            i10 = 0;
            i11 = 0;
            iF = 0;
        }
        if (kVar.e()) {
            int i12 = kVar.i();
            int i13 = kVar.i();
            int i14 = kVar.i();
            int i15 = kVar.i();
            iF2 = b(iF2, i10, i12, i13);
            iF3 = a(iF3, i10, i14, i15);
        }
        return new e(i10, i11, iF, iF2, iF3);
    }

    private static f w(androidx.media3.container.k kVar, int i10) {
        int i11 = kVar.i();
        int i12 = i11 + 1;
        k6.a aVarT = k6.t(i12);
        int[] iArr = new int[i10];
        for (int i13 = 0; i13 < i12; i13++) {
            aVarT.j(v(kVar));
        }
        int i14 = 1;
        if (i12 <= 1 || !kVar.e()) {
            while (i14 < i10) {
                iArr[i14] = Math.min(i14, i11);
                i14++;
            }
        } else {
            int iH = com.google.common.math.c.h(i12, RoundingMode.CEILING);
            while (i14 < i10) {
                iArr[i14] = kVar.f(iH);
                i14++;
            }
        }
        return new f(aVarT.e(), iArr);
    }

    @q0
    public static g x(byte[] bArr, int i10, int i11) {
        byte b10;
        int i12 = i10 + 2;
        int i13 = i11 - 1;
        while (true) {
            b10 = bArr[i13];
            if (b10 != 0 || i13 <= i12) {
                break;
            }
            i13--;
        }
        if (b10 != 0 && i13 > i12) {
            androidx.media3.container.k kVar = new androidx.media3.container.k(bArr, i12, i13 + 1);
            while (kVar.c(16)) {
                int iF = kVar.f(8);
                int i14 = 0;
                while (iF == 255) {
                    i14 += 255;
                    iF = kVar.f(8);
                }
                int i15 = i14 + iF;
                int iF2 = kVar.f(8);
                int i16 = 0;
                while (iF2 == 255) {
                    i16 += 255;
                    iF2 = kVar.f(8);
                }
                int i17 = i16 + iF2;
                if (i17 == 0 || !kVar.c(i17)) {
                    break;
                }
                if (i15 == 176) {
                    int i18 = kVar.i();
                    boolean zE = kVar.e();
                    int i19 = zE ? kVar.i() : 0;
                    int i20 = kVar.i();
                    int i21 = -1;
                    int i22 = -1;
                    int iF3 = -1;
                    int iF4 = -1;
                    int i23 = -1;
                    int iF5 = -1;
                    for (int i24 = 0; i24 <= i20; i24++) {
                        i21 = kVar.i();
                        i22 = kVar.i();
                        iF3 = kVar.f(6);
                        if (iF3 == 63) {
                            return null;
                        }
                        iF4 = kVar.f(iF3 == 0 ? Math.max(0, i18 - 30) : Math.max(0, (iF3 + i18) - 31));
                        if (zE) {
                            int iF6 = kVar.f(6);
                            if (iF6 == 63) {
                                return null;
                            }
                            i23 = iF6;
                            iF5 = kVar.f(iF6 == 0 ? Math.max(0, i19 - 30) : Math.max(0, (iF6 + i19) - 31));
                        }
                        if (kVar.e()) {
                            kVar.m(10);
                        }
                    }
                    return new g(i18, i19, i20 + 1, i21, i22, iF3, iF4, i23, iF5);
                }
                kVar.m(i17 * 8);
            }
        }
        return null;
    }

    public static C0433h y(byte[] bArr, int i10, int i11, @q0 k kVar) {
        return z(bArr, i10 + 2, i11, t(new androidx.media3.container.k(bArr, i10, i11)), kVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0433h z(byte[] bArr, int i10, int i11, b bVar, @q0 k kVar) {
        int i12;
        int iA;
        int iB;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iMax;
        int i19;
        int i20;
        int i21;
        float f10;
        int i22;
        int i23;
        int i24;
        int i25;
        j jVar;
        int i26;
        int iO;
        int iP;
        f fVar;
        androidx.media3.container.k kVar2 = new androidx.media3.container.k(bArr, i10, i11);
        kVar2.m(4);
        int iF = kVar2.f(3);
        boolean z10 = bVar.f49633b != 0 && iF == 7;
        int i27 = (kVar == null || kVar.f49681b.isEmpty()) ? 0 : kVar.f49681b.get(Math.min(bVar.f49633b, kVar.f49681b.size() - 1)).f49630a;
        c cVarU = null;
        if (!z10) {
            kVar2.l();
            cVarU = u(kVar2, true, iF, null);
        } else if (kVar != null) {
            d dVar = kVar.f49682c;
            int i28 = dVar.f49642b[i27];
            if (dVar.f49641a.size() > i28) {
                cVarU = kVar.f49682c.f49641a.get(i28);
            }
        }
        int i29 = kVar2.i();
        if (z10) {
            int iF2 = kVar2.e() ? kVar2.f(8) : -1;
            if (kVar == null || (fVar = kVar.f49683d) == null) {
                i15 = 0;
                i14 = 0;
                i17 = 0;
                i18 = 0;
                i13 = 0;
                i12 = 0;
                i16 = 0;
            } else {
                if (iF2 == -1) {
                    iF2 = fVar.f49649b[i27];
                }
                if (iF2 != -1 && fVar.f49648a.size() > iF2) {
                    e eVar = kVar.f49683d.f49648a.get(iF2);
                    i12 = eVar.f49643a;
                    i16 = eVar.f49646d;
                    i14 = eVar.f49647e;
                    i17 = eVar.f49644b;
                    i13 = eVar.f49645c;
                    i15 = i14;
                    i18 = i16;
                }
            }
        } else {
            i12 = kVar2.i();
            if (i12 == 3) {
                kVar2.l();
            }
            int i30 = kVar2.i();
            int i31 = kVar2.i();
            if (kVar2.e()) {
                int i32 = kVar2.i();
                int i33 = kVar2.i();
                int i34 = kVar2.i();
                int i35 = kVar2.i();
                iB = b(i30, i12, i32, i33);
                iA = a(i31, i12, i34, i35);
            } else {
                iA = i31;
                iB = i30;
            }
            int i36 = kVar2.i();
            i13 = kVar2.i();
            i14 = iA;
            i15 = i31;
            i16 = iB;
            i17 = i36;
            i18 = i30;
        }
        int i37 = kVar2.i();
        if (z10) {
            iMax = -1;
        } else {
            int i38 = kVar2.e() ? 0 : iF;
            iMax = -1;
            while (i38 <= iF) {
                kVar2.i();
                iMax = Math.max(kVar2.i(), iMax);
                kVar2.i();
                i38++;
                i15 = i15;
            }
        }
        int i39 = i15;
        kVar2.i();
        kVar2.i();
        kVar2.i();
        kVar2.i();
        kVar2.i();
        kVar2.i();
        if (kVar2.e()) {
            if (z10 ? kVar2.e() : false) {
                kVar2.m(6);
            } else if (kVar2.e()) {
                K(kVar2);
            }
        }
        int i40 = 2;
        kVar2.m(2);
        if (kVar2.e()) {
            kVar2.m(8);
            kVar2.i();
            kVar2.i();
            kVar2.l();
        }
        L(kVar2);
        if (kVar2.e()) {
            int i41 = kVar2.i();
            int i42 = 0;
            while (i42 < i41) {
                kVar2.m(i37 + 5);
                i42++;
                i40 = 2;
            }
        }
        kVar2.m(i40);
        if (!kVar2.e()) {
            i19 = iF;
            i20 = i12;
            i21 = i16;
            f10 = 1.0f;
            i22 = -1;
            i23 = -1;
            i24 = -1;
        } else if (kVar2.e()) {
            int iF3 = kVar2.f(8);
            if (iF3 == 255) {
                int iF4 = kVar2.f(16);
                int iF5 = kVar2.f(16);
                if (iF4 != 0 && iF5 != 0) {
                    f10 = iF4 / iF5;
                }
                if (kVar2.e()) {
                }
                if (!kVar2.e()) {
                }
            } else {
                float[] fArr = H;
                if (iF3 < fArr.length) {
                    f10 = fArr[iF3];
                    if (kVar2.e()) {
                    }
                    if (!kVar2.e()) {
                    }
                } else {
                    androidx.media3.common.audio.g.a("Unexpected aspect_ratio_idc value: ", iF3, "NalUnitUtil");
                    f10 = 1.0f;
                    if (kVar2.e()) {
                    }
                    if (!kVar2.e()) {
                    }
                }
            }
        } else {
            f10 = 1.0f;
            if (kVar2.e()) {
                kVar2.l();
            }
            if (!kVar2.e()) {
                kVar2.m(3);
                i25 = kVar2.e() ? 1 : 2;
                if (kVar2.e()) {
                    int iF6 = kVar2.f(8);
                    int iF7 = kVar2.f(8);
                    kVar2.m(8);
                    iO = a0.o(iF6);
                    iP = a0.p(iF7);
                } else {
                    iO = -1;
                    iP = -1;
                }
                if (kVar2.e()) {
                    kVar2.i();
                    kVar2.i();
                }
                kVar2.l();
                if (kVar2.e()) {
                    i14 *= 2;
                }
                i19 = iF;
                i24 = iP;
                i20 = i12;
                i21 = i16;
                i23 = i25;
                i22 = iO;
            } else if (kVar == null || (jVar = kVar.f49684e) == null || jVar.f49678a.size() <= (i26 = jVar.f49679b[i27])) {
                i25 = -1;
                iO = -1;
                iP = -1;
                if (kVar2.e()) {
                }
                kVar2.l();
                if (kVar2.e()) {
                }
                i19 = iF;
                i24 = iP;
                i20 = i12;
                i21 = i16;
                i23 = i25;
                i22 = iO;
            } else {
                i iVar = kVar.f49684e.f49678a.get(i26);
                iO = iVar.f49675a;
                int i43 = iVar.f49676b;
                iP = iVar.f49677c;
                i25 = i43;
                if (kVar2.e()) {
                }
                kVar2.l();
                if (kVar2.e()) {
                }
                i19 = iF;
                i24 = iP;
                i20 = i12;
                i21 = i16;
                i23 = i25;
                i22 = iO;
            }
        }
        return new C0433h(bVar, i19, cVarU, i20, i17, i13, i29, i21, i14, i18, i39, f10, iMax, i22, i23, i24);
    }
}