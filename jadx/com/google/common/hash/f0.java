package com.google.common.hash;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Murmur3_128HashFunction.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@y5.j
final class f0 extends c implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final q f84018b = new f0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final q f84019c = new f0(s.f84133a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f84020d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84021a;

    /* JADX INFO: compiled from: Murmur3_128HashFunction.java */
    private static final class a extends f {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f84022g = 16;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f84023h = -8663945395140668459L;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f84024i = 5545529020109919103L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f84025d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f84026e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f84027f;

        a(int seed) {
            super(16, 16);
            long j10 = seed;
            this.f84025d = j10;
            this.f84026e = j10;
            this.f84027f = 0;
        }

        private void v(long k12, long k22) {
            long jX = x(k12) ^ this.f84025d;
            this.f84025d = jX;
            long jRotateLeft = Long.rotateLeft(jX, 27);
            long j10 = this.f84026e;
            this.f84025d = ((jRotateLeft + j10) * 5) + 1390208809;
            long jY = y(k22) ^ j10;
            this.f84026e = jY;
            this.f84026e = ((Long.rotateLeft(jY, 31) + this.f84025d) * 5) + 944331445;
        }

        private static long w(long k10) {
            long j10 = (k10 ^ (k10 >>> 33)) * (-49064778989728563L);
            long j11 = (j10 ^ (j10 >>> 33)) * (-4265267296055464877L);
            return j11 ^ (j11 >>> 33);
        }

        private static long x(long k12) {
            return Long.rotateLeft(k12 * f84023h, 31) * f84024i;
        }

        private static long y(long k22) {
            return Long.rotateLeft(k22 * f84024i, 33) * f84023h;
        }

        @Override // com.google.common.hash.f
        protected p p() {
            long j10 = this.f84025d;
            int i10 = this.f84027f;
            long j11 = j10 ^ ((long) i10);
            long j12 = this.f84026e ^ ((long) i10);
            long j13 = j11 + j12;
            this.f84025d = j13;
            this.f84026e = j12 + j13;
            this.f84025d = w(j13);
            long jW = w(this.f84026e);
            long j14 = this.f84025d + jW;
            this.f84025d = j14;
            this.f84026e = jW + j14;
            return p.h(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f84025d).putLong(this.f84026e).array());
        }

        @Override // com.google.common.hash.f
        protected void s(ByteBuffer bb2) {
            v(bb2.getLong(), bb2.getLong());
            this.f84027f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.f
        protected void t(ByteBuffer bb2) {
            long j10;
            long j11;
            long j12;
            long j13;
            long j14;
            long j15;
            long j16;
            this.f84027f = bb2.remaining() + this.f84027f;
            long j17 = 0;
            switch (bb2.remaining()) {
                case 1:
                    j10 = 0;
                    j16 = j10 ^ ((long) (bb2.get(0) & 255));
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 2:
                    j11 = 0;
                    j10 = j11 ^ (((long) (bb2.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (bb2.get(0) & 255));
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 3:
                    j12 = 0;
                    j11 = (((long) (bb2.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (bb2.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (bb2.get(0) & 255));
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 4:
                    j13 = 0;
                    j12 = j13 ^ (((long) (bb2.get(3) & 255)) << 24);
                    j11 = (((long) (bb2.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (bb2.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (bb2.get(0) & 255));
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 5:
                    j14 = 0;
                    j13 = j14 ^ (((long) (bb2.get(4) & 255)) << 32);
                    j12 = j13 ^ (((long) (bb2.get(3) & 255)) << 24);
                    j11 = (((long) (bb2.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (bb2.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (bb2.get(0) & 255));
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 6:
                    j15 = 0;
                    j14 = (((long) (bb2.get(5) & 255)) << 40) ^ j15;
                    j13 = j14 ^ (((long) (bb2.get(4) & 255)) << 32);
                    j12 = j13 ^ (((long) (bb2.get(3) & 255)) << 24);
                    j11 = (((long) (bb2.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (bb2.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (bb2.get(0) & 255));
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 7:
                    j15 = ((long) (bb2.get(6) & 255)) << 48;
                    j14 = (((long) (bb2.get(5) & 255)) << 40) ^ j15;
                    j13 = j14 ^ (((long) (bb2.get(4) & 255)) << 32);
                    j12 = j13 ^ (((long) (bb2.get(3) & 255)) << 24);
                    j11 = (((long) (bb2.get(2) & 255)) << 16) ^ j12;
                    j10 = j11 ^ (((long) (bb2.get(1) & 255)) << 8);
                    j16 = j10 ^ ((long) (bb2.get(0) & 255));
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 8:
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 9:
                    j17 ^= (long) (bb2.get(8) & 255);
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 10:
                    j17 ^= ((long) (bb2.get(9) & 255)) << 8;
                    j17 ^= (long) (bb2.get(8) & 255);
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 11:
                    j17 ^= ((long) (bb2.get(10) & 255)) << 16;
                    j17 ^= ((long) (bb2.get(9) & 255)) << 8;
                    j17 ^= (long) (bb2.get(8) & 255);
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 12:
                    j17 ^= ((long) (bb2.get(11) & 255)) << 24;
                    j17 ^= ((long) (bb2.get(10) & 255)) << 16;
                    j17 ^= ((long) (bb2.get(9) & 255)) << 8;
                    j17 ^= (long) (bb2.get(8) & 255);
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 13:
                    j17 ^= ((long) (bb2.get(12) & 255)) << 32;
                    j17 ^= ((long) (bb2.get(11) & 255)) << 24;
                    j17 ^= ((long) (bb2.get(10) & 255)) << 16;
                    j17 ^= ((long) (bb2.get(9) & 255)) << 8;
                    j17 ^= (long) (bb2.get(8) & 255);
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 14:
                    j17 ^= ((long) (bb2.get(13) & 255)) << 40;
                    j17 ^= ((long) (bb2.get(12) & 255)) << 32;
                    j17 ^= ((long) (bb2.get(11) & 255)) << 24;
                    j17 ^= ((long) (bb2.get(10) & 255)) << 16;
                    j17 ^= ((long) (bb2.get(9) & 255)) << 8;
                    j17 ^= (long) (bb2.get(8) & 255);
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                case 15:
                    j17 = ((long) (bb2.get(14) & 255)) << 48;
                    j17 ^= ((long) (bb2.get(13) & 255)) << 40;
                    j17 ^= ((long) (bb2.get(12) & 255)) << 32;
                    j17 ^= ((long) (bb2.get(11) & 255)) << 24;
                    j17 ^= ((long) (bb2.get(10) & 255)) << 16;
                    j17 ^= ((long) (bb2.get(9) & 255)) << 8;
                    j17 ^= (long) (bb2.get(8) & 255);
                    j16 = bb2.getLong();
                    this.f84025d = x(j16) ^ this.f84025d;
                    this.f84026e ^= y(j17);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    f0(int seed) {
        this.f84021a = seed;
    }

    public boolean equals(@tb.a Object object) {
        return (object instanceof f0) && this.f84021a == ((f0) object).f84021a;
    }

    @Override // com.google.common.hash.q
    public int h() {
        return 128;
    }

    public int hashCode() {
        return f0.class.hashCode() ^ this.f84021a;
    }

    @Override // com.google.common.hash.q
    public r i() {
        return new a(this.f84021a);
    }

    public String toString() {
        return android.support.v4.media.b.a(new StringBuilder("Hashing.murmur3_128("), this.f84021a, ")");
    }
}