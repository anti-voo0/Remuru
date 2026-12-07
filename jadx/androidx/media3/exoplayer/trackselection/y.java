package androidx.media3.exoplayer.trackselection;

import android.util.Pair;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.k5;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.s0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MappingTrackSelector.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class y extends e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private a f54050c;

    /* JADX INFO: compiled from: MappingTrackSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f54051h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f54052i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f54053j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f54054k = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f54056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f54057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final f2[] f54058d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f54059e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f54060f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final f2 f54061g;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.trackselection.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MappingTrackSelector.java */
        @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0450a {
        }

        @m1
        a(String[] strArr, int[] iArr, f2[] f2VarArr, int[] iArr2, int[][][] iArr3, f2 f2Var) {
            this.f54056b = strArr;
            this.f54057c = iArr;
            this.f54058d = f2VarArr;
            this.f54060f = iArr3;
            this.f54059e = iArr2;
            this.f54061g = f2Var;
            this.f54055a = iArr.length;
        }

        public int a(int i10, int i11, boolean z10) {
            int i12 = this.f54058d[i10].c(i11).f48570a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = i(i10, i11, i14);
                if (i15 == 4 || (z10 && i15 == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return b(i10, i11, Arrays.copyOf(iArr, i13));
        }

        public int b(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f54058d[i10].c(i11).c(iArr[i12]).f48328p;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !Objects.equals(str, str2);
                }
                iMin = Math.min(iMin, this.f54060f[i10][i11][i12] & 24);
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f54059e[i10]) : iMin;
        }

        public int c(int i10, int i11, int i12) {
            return this.f54060f[i10][i11][i12];
        }

        public int d() {
            return this.f54055a;
        }

        public String e(int i10) {
            return this.f54056b[i10];
        }

        public int f(int i10) {
            int iMax = 0;
            for (int[] iArr : this.f54060f[i10]) {
                for (int i11 : iArr) {
                    int i12 = i11 & 7;
                    int i13 = 1;
                    if (i12 != 0 && i12 != 1 && i12 != 2) {
                        if (i12 != 3) {
                            if (i12 == 4) {
                                return 3;
                            }
                            throw new IllegalStateException();
                        }
                        i13 = 2;
                    }
                    iMax = Math.max(iMax, i13);
                }
            }
            return iMax;
        }

        public int g(int i10) {
            return this.f54057c[i10];
        }

        public f2 h(int i10) {
            return this.f54058d[i10];
        }

        public int i(int i10, int i11, int i12) {
            return c(i10, i11, i12) & 7;
        }

        public int j(int i10) {
            int iMax = 0;
            for (int i11 = 0; i11 < this.f54055a; i11++) {
                if (this.f54057c[i11] == i10) {
                    iMax = Math.max(iMax, f(i11));
                }
            }
            return iMax;
        }

        public f2 k() {
            return this.f54061g;
        }
    }

    private static int n(i5[] i5VarArr, q4 q4Var, int[] iArr, boolean z10) throws ExoPlaybackException {
        int length = i5VarArr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < i5VarArr.length; i11++) {
            i5 i5Var = i5VarArr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < q4Var.f48570a; i12++) {
                iMax = Math.max(iMax, i5Var.a(q4Var.c(i12)) & 7);
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    private static int[] p(i5 i5Var, q4 q4Var) throws ExoPlaybackException {
        int[] iArr = new int[q4Var.f48570a];
        for (int i10 = 0; i10 < q4Var.f48570a; i10++) {
            iArr[i10] = i5Var.a(q4Var.c(i10));
        }
        return iArr;
    }

    private static int[] q(i5[] i5VarArr) throws ExoPlaybackException {
        int length = i5VarArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = i5VarArr[i10].S();
        }
        return iArr;
    }

    @Override // androidx.media3.exoplayer.trackselection.e0
    public final void i(@q0 Object obj) {
        this.f54050c = (a) obj;
    }

    @Override // androidx.media3.exoplayer.trackselection.e0
    public final f0 k(i5[] i5VarArr, f2 f2Var, s0.b bVar, o4 o4Var) throws ExoPlaybackException {
        int[] iArr = new int[i5VarArr.length + 1];
        int length = i5VarArr.length + 1;
        q4[][] q4VarArr = new q4[length][];
        int[][][] iArr2 = new int[i5VarArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = f2Var.f53199a;
            q4VarArr[i10] = new q4[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrQ = q(i5VarArr);
        for (int i12 = 0; i12 < f2Var.f53199a; i12++) {
            q4 q4VarC = f2Var.c(i12);
            int iN = n(i5VarArr, q4VarC, iArr, q4VarC.f48572c == 5);
            int[] iArrP = iN == i5VarArr.length ? new int[q4VarC.f48570a] : p(i5VarArr[iN], q4VarC);
            int i13 = iArr[iN];
            q4VarArr[iN][i13] = q4VarC;
            iArr2[iN][i13] = iArrP;
            iArr[iN] = i13 + 1;
        }
        f2[] f2VarArr = new f2[i5VarArr.length];
        String[] strArr = new String[i5VarArr.length];
        int[] iArr3 = new int[i5VarArr.length];
        for (int i14 = 0; i14 < i5VarArr.length; i14++) {
            int i15 = iArr[i14];
            f2VarArr[i14] = new f2((q4[]) r1.T1(q4VarArr[i14], i15));
            iArr2[i14] = (int[][]) r1.T1(iArr2[i14], i15);
            strArr[i14] = i5VarArr[i14].getName();
            iArr3[i14] = i5VarArr[i14].h();
        }
        a aVar = new a(strArr, iArr3, f2VarArr, iArrQ, iArr2, new f2((q4[]) r1.T1(q4VarArr[i5VarArr.length], iArr[i5VarArr.length])));
        Pair<k5[], v[]> pairR = r(aVar, iArr2, iArrQ, bVar, o4Var);
        return new f0((k5[]) pairR.first, (v[]) pairR.second, d0.a(aVar, (b0[]) pairR.second), aVar);
    }

    @q0
    public final a o() {
        return this.f54050c;
    }

    protected abstract Pair<k5[], v[]> r(a aVar, int[][][] iArr, int[] iArr2, s0.b bVar, o4 o4Var) throws ExoPlaybackException;
}