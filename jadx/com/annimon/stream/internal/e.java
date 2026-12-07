package com.annimon.stream.internal;

import com.annimon.stream.function.h0;
import com.annimon.stream.function.j;
import com.annimon.stream.function.p0;
import com.annimon.stream.iterator.g;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: SpinedBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f73161a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f73162b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f73163c = 30;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f73164d = 8;

    /* JADX INFO: compiled from: SpinedBuffer.java */
    static class a extends d<Double, double[], j> implements j {

        /* JADX INFO: renamed from: com.annimon.stream.internal.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SpinedBuffer.java */
        class C0779a extends g.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f73165a = 0;

            C0779a() {
            }

            @Override // com.annimon.stream.iterator.g.a
            public double b() {
                a aVar = a.this;
                long j10 = this.f73165a;
                this.f73165a = 1 + j10;
                return aVar.B(j10);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f73165a < a.this.n();
            }
        }

        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public double B(long j10) {
            int iJ = j(j10);
            return (this.f73173c == 0 && iJ == 0) ? ((double[]) this.f73175e)[(int) j10] : ((double[][]) this.f73176f)[iJ][(int) (j10 - this.f73174d[iJ])];
        }

        @Override // com.annimon.stream.internal.e.d, java.lang.Iterable
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public g.a iterator() {
            return new C0779a();
        }

        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public double[] t(int i10) {
            return new double[i10];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public double[][] w(int i10) {
            return new double[i10][];
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.annimon.stream.function.j
        public void c(double d10) {
            x();
            double[] dArr = (double[]) this.f73175e;
            int i10 = this.f73172b;
            this.f73172b = i10 + 1;
            dArr[i10] = d10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public int e(double[] dArr) {
            return dArr.length;
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: compiled from: SpinedBuffer.java */
    static class b extends d<Integer, int[], h0> implements h0 {

        /* JADX INFO: compiled from: SpinedBuffer.java */
        class a extends g.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f73167a = 0;

            a() {
            }

            @Override // com.annimon.stream.iterator.g.b
            public int b() {
                b bVar = b.this;
                long j10 = this.f73167a;
                this.f73167a = 1 + j10;
                return bVar.B(j10);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f73167a < b.this.n();
            }
        }

        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int B(long j10) {
            int iJ = j(j10);
            return (this.f73173c == 0 && iJ == 0) ? ((int[]) this.f73175e)[(int) j10] : ((int[][]) this.f73176f)[iJ][(int) (j10 - this.f73174d[iJ])];
        }

        @Override // com.annimon.stream.internal.e.d, java.lang.Iterable
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public g.b iterator() {
            return new a();
        }

        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public int[] t(int i10) {
            return new int[i10];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public int[][] w(int i10) {
            return new int[i10][];
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.annimon.stream.function.h0
        public void accept(int i10) {
            x();
            int[] iArr = (int[]) this.f73175e;
            int i11 = this.f73172b;
            this.f73172b = i11 + 1;
            iArr[i11] = i10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public int e(int[] iArr) {
            return iArr.length;
        }

        b(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: compiled from: SpinedBuffer.java */
    static class c extends d<Long, long[], p0> implements p0 {

        /* JADX INFO: compiled from: SpinedBuffer.java */
        class a extends g.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f73169a = 0;

            a() {
            }

            @Override // com.annimon.stream.iterator.g.c
            public long b() {
                c cVar = c.this;
                long j10 = this.f73169a;
                this.f73169a = 1 + j10;
                return cVar.B(j10);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f73169a < c.this.n();
            }
        }

        c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public long B(long j10) {
            int iJ = j(j10);
            return (this.f73173c == 0 && iJ == 0) ? ((long[]) this.f73175e)[(int) j10] : ((long[][]) this.f73176f)[iJ][(int) (j10 - this.f73174d[iJ])];
        }

        @Override // com.annimon.stream.internal.e.d, java.lang.Iterable
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public g.c iterator() {
            return new a();
        }

        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public long[] t(int i10) {
            return new long[i10];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public long[][] w(int i10) {
            return new long[i10][];
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.annimon.stream.function.p0
        public void b(long j10) {
            x();
            long[] jArr = (long[]) this.f73175e;
            int i10 = this.f73172b;
            this.f73172b = i10 + 1;
            jArr[i10] = j10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.annimon.stream.internal.e.d
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public int e(long[] jArr) {
            return jArr.length;
        }

        c(int i10) {
            super(i10);
        }
    }

    private e() {
    }

    /* JADX INFO: compiled from: SpinedBuffer.java */
    static abstract class d<E, T_ARR, T_CONS> implements Iterable<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f73171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f73172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f73173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long[] f73174d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        T_ARR f73175e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        T_ARR[] f73176f;

        d(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Illegal Capacity: ", i10));
            }
            int iMax = Math.max(4, 32 - Integer.numberOfLeadingZeros(i10 - 1));
            this.f73171a = iMax;
            this.f73175e = t(1 << iMax);
        }

        private void s() {
            if (this.f73176f == null) {
                T_ARR[] t_arrArrW = w(8);
                this.f73176f = t_arrArrW;
                this.f73174d = new long[8];
                t_arrArrW[0] = this.f73175e;
            }
        }

        public void clear() {
            T_ARR[] t_arrArr = this.f73176f;
            if (t_arrArr != null) {
                this.f73175e = t_arrArr[0];
                this.f73176f = null;
                this.f73174d = null;
            }
            this.f73172b = 0;
            this.f73173c = 0;
        }

        protected abstract int e(T_ARR t_arr);

        public T_ARR f() {
            long jN = n();
            com.annimon.stream.internal.a.a(jN);
            T_ARR t_arrT = t((int) jN);
            m(t_arrT, 0);
            return t_arrT;
        }

        long i() {
            int i10 = this.f73173c;
            return i10 == 0 ? e(this.f73175e) : this.f73174d[i10] + ((long) e(this.f73176f[i10]));
        }

        public boolean isEmpty() {
            return this.f73173c == 0 && this.f73172b == 0;
        }

        @Override // java.lang.Iterable
        public abstract Iterator<E> iterator();

        int j(long j10) {
            if (this.f73173c == 0) {
                if (j10 < this.f73172b) {
                    return 0;
                }
                throw new IndexOutOfBoundsException(Long.toString(j10));
            }
            if (j10 >= n()) {
                throw new IndexOutOfBoundsException(Long.toString(j10));
            }
            for (int i10 = 0; i10 <= this.f73173c; i10++) {
                if (j10 < this.f73174d[i10] + ((long) e(this.f73176f[i10]))) {
                    return i10;
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(j10));
        }

        int l(int i10) {
            return 1 << ((i10 == 0 || i10 == 1) ? this.f73171a : Math.min((this.f73171a + i10) - 1, 30));
        }

        void m(T_ARR t_arr, int i10) {
            long j10 = i10;
            long jN = n() + j10;
            if (jN > e(t_arr) || jN < j10) {
                throw new IndexOutOfBoundsException("does not fit");
            }
            if (this.f73173c == 0) {
                System.arraycopy(this.f73175e, 0, t_arr, i10, this.f73172b);
                return;
            }
            for (int i11 = 0; i11 < this.f73173c; i11++) {
                T_ARR t_arr2 = this.f73176f[i11];
                System.arraycopy(t_arr2, 0, t_arr, i10, e(t_arr2));
                i10 += e(this.f73176f[i11]);
            }
            int i12 = this.f73172b;
            if (i12 > 0) {
                System.arraycopy(this.f73175e, 0, t_arr, i10, i12);
            }
        }

        public long n() {
            int i10 = this.f73173c;
            return i10 == 0 ? this.f73172b : this.f73174d[i10] + ((long) this.f73172b);
        }

        final void o(long j10) {
            long jI = i();
            if (j10 <= jI) {
                return;
            }
            s();
            int i10 = this.f73173c;
            while (true) {
                i10++;
                if (j10 <= jI) {
                    return;
                }
                T_ARR[] t_arrArr = this.f73176f;
                if (i10 >= t_arrArr.length) {
                    int length = t_arrArr.length * 2;
                    this.f73176f = (T_ARR[]) Arrays.copyOf(t_arrArr, length);
                    this.f73174d = Arrays.copyOf(this.f73174d, length);
                }
                int iL = l(i10);
                this.f73176f[i10] = t(iL);
                long[] jArr = this.f73174d;
                int i11 = i10 - 1;
                jArr[i10] = jArr[i11] + ((long) e(this.f73176f[i11]));
                jI += (long) iL;
            }
        }

        void q() {
            o(i() + 1);
        }

        protected abstract T_ARR t(int i10);

        protected abstract T_ARR[] w(int i10);

        void x() {
            if (this.f73172b == e(this.f73175e)) {
                s();
                int i10 = this.f73173c + 1;
                T_ARR[] t_arrArr = this.f73176f;
                if (i10 >= t_arrArr.length || t_arrArr[i10] == null) {
                    q();
                }
                this.f73172b = 0;
                int i11 = this.f73173c + 1;
                this.f73173c = i11;
                this.f73175e = this.f73176f[i11];
            }
        }

        d() {
            this.f73171a = 4;
            this.f73175e = t(16);
        }
    }
}