package androidx.media3.exoplayer.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: ShuffleOrder.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface s1 {

    /* JADX INFO: compiled from: ShuffleOrder.java */
    public static class a implements s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Random f53727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f53728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f53729c;

        public a(int i10) {
            this(i10, new Random());
        }

        private static int[] j(int i10, Random random) {
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                int iNextInt = random.nextInt(i12);
                iArr[i11] = iArr[iNextInt];
                iArr[iNextInt] = i11;
                i11 = i12;
            }
            return iArr;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int a(int i10) {
            int i11 = this.f53729c[i10] - 1;
            if (i11 >= 0) {
                return this.f53728b[i11];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int b(int i10) {
            int i11 = this.f53729c[i10] + 1;
            int[] iArr = this.f53728b;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int c() {
            int[] iArr = this.f53728b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public s1 d() {
            return new a(0, new Random(this.f53727a.nextLong()));
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int e() {
            int[] iArr = this.f53728b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public s1 g(int i10, int i11) {
            int i12 = i11 - i10;
            int[] iArr = new int[this.f53728b.length - i12];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr2 = this.f53728b;
                if (i13 >= iArr2.length) {
                    return new a(iArr, new Random(this.f53727a.nextLong()));
                }
                int i15 = iArr2[i13];
                if (i15 < i10 || i15 >= i11) {
                    int i16 = i13 - i14;
                    if (i15 >= i10) {
                        i15 -= i12;
                    }
                    iArr[i16] = i15;
                } else {
                    i14++;
                }
                i13++;
            }
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int getLength() {
            return this.f53728b.length;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public s1 i(int i10, int i11) {
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int i12 = 0;
            int i13 = 0;
            while (i13 < i11) {
                iArr[i13] = this.f53727a.nextInt(this.f53728b.length + 1);
                int i14 = i13 + 1;
                int iNextInt = this.f53727a.nextInt(i14);
                iArr2[i13] = iArr2[iNextInt];
                iArr2[iNextInt] = i13 + i10;
                i13 = i14;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f53728b.length + i11];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f53728b;
                if (i12 >= iArr4.length + i11) {
                    return new a(iArr3, new Random(this.f53727a.nextLong()));
                }
                if (i15 >= i11 || i16 != iArr[i15]) {
                    int i17 = i16 + 1;
                    int i18 = iArr4[i16];
                    iArr3[i12] = i18;
                    if (i18 >= i10) {
                        iArr3[i12] = i18 + i11;
                    }
                    i16 = i17;
                } else {
                    iArr3[i12] = iArr2[i15];
                    i15++;
                }
                i12++;
            }
        }

        public a(int i10, long j10) {
            this(i10, new Random(j10));
        }

        public a(int[] iArr, long j10) {
            this(Arrays.copyOf(iArr, iArr.length), new Random(j10));
        }

        private a(int i10, Random random) {
            this(j(i10, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f53728b = iArr;
            this.f53727a = random;
            this.f53729c = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f53729c[iArr[i10]] = i10;
            }
        }
    }

    /* JADX INFO: compiled from: ShuffleOrder.java */
    public static final class b implements s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f53730a;

        public b(int i10) {
            this.f53730a = i10;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int a(int i10) {
            int i11 = i10 - 1;
            if (i11 >= 0) {
                return i11;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int b(int i10) {
            int i11 = i10 + 1;
            if (i11 < this.f53730a) {
                return i11;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int c() {
            int i10 = this.f53730a;
            if (i10 > 0) {
                return i10 - 1;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public s1 d() {
            return new b(0);
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int e() {
            return this.f53730a > 0 ? 0 : -1;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public s1 g(int i10, int i11) {
            return new b((this.f53730a - i11) + i10);
        }

        @Override // androidx.media3.exoplayer.source.s1
        public int getLength() {
            return this.f53730a;
        }

        @Override // androidx.media3.exoplayer.source.s1
        public s1 i(int i10, int i11) {
            return new b(this.f53730a + i11);
        }
    }

    int a(int i10);

    int b(int i10);

    int c();

    s1 d();

    int e();

    default s1 f(int i10, int i11, int i12) {
        return this;
    }

    s1 g(int i10, int i11);

    int getLength();

    default s1 h(int i10, int i11) {
        return d().i(0, i10);
    }

    s1 i(int i10, int i11);
}