package com.annimon.stream;

import com.annimon.stream.function.k0;
import com.annimon.stream.function.s0;
import java.util.Random;

/* JADX INFO: compiled from: RandomCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Random f73219a;

    /* JADX INFO: compiled from: RandomCompat.java */
    class a implements k0 {
        a() {
        }

        @Override // com.annimon.stream.function.k0
        public int a() {
            return o.this.f73219a.nextInt();
        }
    }

    /* JADX INFO: compiled from: RandomCompat.java */
    class b implements s0 {
        b() {
        }

        @Override // com.annimon.stream.function.s0
        public long a() {
            return o.this.f73219a.nextLong();
        }
    }

    /* JADX INFO: compiled from: RandomCompat.java */
    class c implements com.annimon.stream.function.m {
        c() {
        }

        @Override // com.annimon.stream.function.m
        public double a() {
            return o.this.f73219a.nextDouble();
        }
    }

    /* JADX INFO: compiled from: RandomCompat.java */
    class d implements k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f73223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f73224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f73225c;

        d(int i10, int i11) {
            this.f73224b = i10;
            this.f73225c = i11;
            this.f73223a = i10 - i11;
        }

        @Override // com.annimon.stream.function.k0
        public int a() {
            if (this.f73223a >= 0) {
                return o.this.f73219a.nextInt(this.f73223a) + this.f73225c;
            }
            while (true) {
                int iNextInt = o.this.f73219a.nextInt();
                if (this.f73225c < iNextInt && iNextInt < this.f73224b) {
                    return iNextInt;
                }
            }
        }
    }

    /* JADX INFO: compiled from: RandomCompat.java */
    class e implements s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f73227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f73228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f73229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f73230d;

        e(long j10, long j11) {
            this.f73229c = j10;
            this.f73230d = j11;
            long j12 = j10 - j11;
            this.f73227a = j12;
            this.f73228b = j12 - 1;
        }

        @Override // com.annimon.stream.function.s0
        public long a() {
            long j10;
            long j11;
            long jNextLong = o.this.f73219a.nextLong();
            long j12 = this.f73227a;
            long j13 = this.f73228b;
            if ((j12 & j13) == 0) {
                j10 = jNextLong & j13;
                j11 = this.f73230d;
            } else if (j12 > 0) {
                while (true) {
                    long j14 = jNextLong >>> 1;
                    long j15 = this.f73228b + j14;
                    j10 = j14 % this.f73227a;
                    if (j15 - j10 >= 0) {
                        break;
                    }
                    jNextLong = o.this.f73219a.nextLong();
                }
                j11 = this.f73230d;
            } else {
                while (true) {
                    if (this.f73230d < jNextLong && jNextLong < this.f73229c) {
                        return jNextLong;
                    }
                    jNextLong = o.this.f73219a.nextLong();
                }
            }
            return j10 + j11;
        }
    }

    /* JADX INFO: compiled from: RandomCompat.java */
    class f implements com.annimon.stream.function.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f73232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f73233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ double f73234c;

        f(double d10, double d11) {
            this.f73233b = d10;
            this.f73234c = d11;
            this.f73232a = d10 - d11;
        }

        @Override // com.annimon.stream.function.m
        public double a() {
            double dNextDouble = (o.this.f73219a.nextDouble() * this.f73232a) + this.f73234c;
            double d10 = this.f73233b;
            return dNextDouble >= d10 ? Double.longBitsToDouble(Double.doubleToLongBits(d10) - 1) : dNextDouble;
        }
    }

    public o() {
        this.f73219a = new Random();
    }

    public com.annimon.stream.d b() {
        return com.annimon.stream.d.H(new c());
    }

    public com.annimon.stream.d c(double d10, double d11) {
        if (d10 < d11) {
            return com.annimon.stream.d.H(new f(d11, d10));
        }
        throw new IllegalArgumentException();
    }

    public com.annimon.stream.d d(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? com.annimon.stream.d.o() : b().P(j10);
        }
        throw new IllegalArgumentException();
    }

    public com.annimon.stream.d e(long j10, double d10, double d11) {
        if (j10 >= 0) {
            return j10 == 0 ? com.annimon.stream.d.o() : c(d10, d11).P(j10);
        }
        throw new IllegalArgumentException();
    }

    public Random f() {
        return this.f73219a;
    }

    public g g() {
        return g.D(new a());
    }

    public g h(int i10, int i11) {
        if (i10 < i11) {
            return g.D(new d(i11, i10));
        }
        throw new IllegalArgumentException();
    }

    public g i(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? g.k() : g().N(j10);
        }
        throw new IllegalArgumentException();
    }

    public g j(long j10, int i10, int i11) {
        if (j10 >= 0) {
            return j10 == 0 ? g.k() : h(i10, i11).N(j10);
        }
        throw new IllegalArgumentException();
    }

    public h k() {
        return h.D(new b());
    }

    public h l(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? h.k() : k().N(j10);
        }
        throw new IllegalArgumentException();
    }

    public h m(long j10, long j11) {
        if (j10 < j11) {
            return h.D(new e(j11, j10));
        }
        throw new IllegalArgumentException();
    }

    public h n(long j10, long j11, long j12) {
        if (j10 >= 0) {
            return j10 == 0 ? h.k() : m(j11, j12).N(j10);
        }
        throw new IllegalArgumentException();
    }

    public o(long j10) {
        this.f73219a = new Random(j10);
    }

    public o(Random random) {
        this.f73219a = random;
    }
}