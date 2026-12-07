package com.google.common.hash;

import com.google.common.hash.g;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BloomFilterStrategies.java */
/* JADX INFO: loaded from: classes4.dex */
@k
abstract class h implements g.c {
    public static final h MURMUR128_MITZ_32 = new a("MURMUR128_MITZ_32", 0);
    public static final h MURMUR128_MITZ_64 = new h("MURMUR128_MITZ_64", 1) { // from class: com.google.common.hash.h.b
        private long b(byte[] bytes) {
            return com.google.common.primitives.n.k(bytes[7], bytes[6], bytes[5], bytes[4], bytes[3], bytes[2], bytes[1], bytes[0]);
        }

        private long c(byte[] bytes) {
            return com.google.common.primitives.n.k(bytes[15], bytes[14], bytes[13], bytes[12], bytes[11], bytes[10], bytes[9], bytes[8]);
        }

        @Override // com.google.common.hash.g.c
        public <T> boolean O2(@h0 T object, n<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            byte[] bArrL = s.x().d(object, funnel).l();
            long jB2 = b(bArrL);
            long jC = c(bArrL);
            boolean zH = false;
            for (int i10 = 0; i10 < numHashFunctions; i10++) {
                zH |= bits.h((Long.MAX_VALUE & jB2) % jB);
                jB2 += jC;
            }
            return zH;
        }

        @Override // com.google.common.hash.g.c
        public <T> boolean w0(@h0 T object, n<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            byte[] bArrL = s.x().d(object, funnel).l();
            long jB2 = b(bArrL);
            long jC = c(bArrL);
            for (int i10 = 0; i10 < numHashFunctions; i10++) {
                if (!bits.e((Long.MAX_VALUE & jB2) % jB)) {
                    return false;
                }
                jB2 += jC;
            }
            return true;
        }
    };
    private static final /* synthetic */ h[] $VALUES = a();

    /* JADX INFO: compiled from: BloomFilterStrategies.java */
    enum a extends h {
        a(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        @Override // com.google.common.hash.g.c
        public <T> boolean O2(@h0 T object, n<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            long jC = s.x().d(object, funnel).c();
            int i10 = (int) jC;
            int i11 = (int) (jC >>> 32);
            boolean zH = false;
            for (int i12 = 1; i12 <= numHashFunctions; i12++) {
                int i13 = (i12 * i11) + i10;
                if (i13 < 0) {
                    i13 = ~i13;
                }
                zH |= bits.h(((long) i13) % jB);
            }
            return zH;
        }

        @Override // com.google.common.hash.g.c
        public <T> boolean w0(@h0 T object, n<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            long jC = s.x().d(object, funnel).c();
            int i10 = (int) jC;
            int i11 = (int) (jC >>> 32);
            for (int i12 = 1; i12 <= numHashFunctions; i12++) {
                int i13 = (i12 * i11) + i10;
                if (i13 < 0) {
                    i13 = ~i13;
                }
                if (!bits.e(((long) i13) % jB)) {
                    return false;
                }
            }
            return true;
        }
    }

    private h(String $enum$name, int $enum$ordinal) {
    }

    private static /* synthetic */ h[] a() {
        return new h[]{MURMUR128_MITZ_32, MURMUR128_MITZ_64};
    }

    public static h valueOf(String name) {
        return (h) Enum.valueOf(h.class, name);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }

    h(String str, int i10, a aVar) {
    }

    /* JADX INFO: compiled from: BloomFilterStrategies.java */
    static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f84052c = 6;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicLongArray f84053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f84054b;

        c(long bits) {
            com.google.common.base.j0.e(bits > 0, "data length is zero!");
            this.f84053a = new AtomicLongArray(com.google.common.primitives.l.e(com.google.common.math.h.g(bits, 64L, RoundingMode.CEILING)));
            this.f84054b = b0.a();
        }

        public static long[] i(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = atomicLongArray.get(i10);
            }
            return jArr;
        }

        long a() {
            return this.f84054b.a();
        }

        long b() {
            return ((long) this.f84053a.length()) * 64;
        }

        c c() {
            return new c(i(this.f84053a));
        }

        int d() {
            return this.f84053a.length();
        }

        boolean e(long bitIndex) {
            return ((1 << ((int) bitIndex)) & this.f84053a.get((int) (bitIndex >>> 6))) != 0;
        }

        public boolean equals(@tb.a Object o10) {
            if (o10 instanceof c) {
                return Arrays.equals(i(this.f84053a), i(((c) o10).f84053a));
            }
            return false;
        }

        void f(c other) {
            com.google.common.base.j0.m(this.f84053a.length() == other.f84053a.length(), "BitArrays must be of equal length (%s != %s)", this.f84053a.length(), other.f84053a.length());
            for (int i10 = 0; i10 < this.f84053a.length(); i10++) {
                g(i10, other.f84053a.get(i10));
            }
        }

        void g(int i10, long longValue) {
            while (true) {
                long j10 = this.f84053a.get(i10);
                long j11 = j10 | longValue;
                if (j10 == j11) {
                    return;
                }
                int i11 = i10;
                if (this.f84053a.compareAndSet(i11, j10, j11)) {
                    this.f84054b.add(Long.bitCount(j11) - Long.bitCount(j10));
                    return;
                }
                i10 = i11;
            }
        }

        boolean h(long bitIndex) {
            long j10;
            long j11;
            if (e(bitIndex)) {
                return false;
            }
            int i10 = (int) (bitIndex >>> 6);
            long j12 = 1 << ((int) bitIndex);
            do {
                j10 = this.f84053a.get(i10);
                j11 = j10 | j12;
                if (j10 == j11) {
                    return false;
                }
            } while (!this.f84053a.compareAndSet(i10, j10, j11));
            this.f84054b.increment();
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(i(this.f84053a));
        }

        c(long[] data) {
            com.google.common.base.j0.e(data.length > 0, "data length is zero!");
            this.f84053a = new AtomicLongArray(data);
            this.f84054b = b0.a();
            long jBitCount = 0;
            for (long j10 : data) {
                jBitCount += (long) Long.bitCount(j10);
            }
            this.f84054b.add(jBitCount);
        }
    }
}