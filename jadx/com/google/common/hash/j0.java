package com.google.common.hash;

import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SipHashFunction.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@y5.j
final class j0 extends c implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final q f84071e = new j0(2, 4, 506097522914230528L, 1084818905618843912L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f84072f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f84075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f84076d;

    /* JADX INFO: compiled from: SipHashFunction.java */
    private static final class a extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f84077l = 8;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f84078d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f84079e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f84080f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f84081g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f84082h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f84083i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f84084j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f84085k;

        a(int c10, int d10, long k02, long k12) {
            super(8, 8);
            this.f84084j = 0L;
            this.f84085k = 0L;
            this.f84078d = c10;
            this.f84079e = d10;
            this.f84080f = 8317987319222330741L ^ k02;
            this.f84081g = 7237128888997146477L ^ k12;
            this.f84082h = 7816392313619706465L ^ k02;
            this.f84083i = 8387220255154660723L ^ k12;
        }

        private void v(long m10) {
            this.f84083i ^= m10;
            w(this.f84078d);
            this.f84080f = m10 ^ this.f84080f;
        }

        private void w(int iterations) {
            for (int i10 = 0; i10 < iterations; i10++) {
                long j10 = this.f84080f;
                long j11 = this.f84081g;
                this.f84080f = j10 + j11;
                this.f84082h += this.f84083i;
                this.f84081g = Long.rotateLeft(j11, 13);
                long jRotateLeft = Long.rotateLeft(this.f84083i, 16);
                long j12 = this.f84081g;
                long j13 = this.f84080f;
                this.f84081g = j12 ^ j13;
                this.f84083i = jRotateLeft ^ this.f84082h;
                long jRotateLeft2 = Long.rotateLeft(j13, 32);
                long j14 = this.f84082h;
                long j15 = this.f84081g;
                this.f84082h = j14 + j15;
                this.f84080f = jRotateLeft2 + this.f84083i;
                this.f84081g = Long.rotateLeft(j15, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f84083i, 21);
                long j16 = this.f84081g;
                long j17 = this.f84082h;
                this.f84081g = j16 ^ j17;
                this.f84083i = jRotateLeft3 ^ this.f84080f;
                this.f84082h = Long.rotateLeft(j17, 32);
            }
        }

        @Override // com.google.common.hash.f
        protected p p() {
            long j10 = this.f84085k ^ (this.f84084j << 56);
            this.f84085k = j10;
            v(j10);
            this.f84082h ^= 255;
            w(this.f84079e);
            return p.j(((this.f84080f ^ this.f84081g) ^ this.f84082h) ^ this.f84083i);
        }

        @Override // com.google.common.hash.f
        protected void s(ByteBuffer buffer) {
            this.f84084j += 8;
            v(buffer.getLong());
        }

        @Override // com.google.common.hash.f
        protected void t(ByteBuffer buffer) {
            this.f84084j += (long) buffer.remaining();
            int i10 = 0;
            while (buffer.hasRemaining()) {
                this.f84085k ^= (((long) buffer.get()) & 255) << i10;
                i10 += 8;
            }
        }
    }

    j0(int c10, int d10, long k02, long k12) {
        com.google.common.base.j0.k(c10 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", c10);
        com.google.common.base.j0.k(d10 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", d10);
        this.f84073a = c10;
        this.f84074b = d10;
        this.f84075c = k02;
        this.f84076d = k12;
    }

    public boolean equals(@tb.a Object object) {
        if (object instanceof j0) {
            j0 j0Var = (j0) object;
            if (this.f84073a == j0Var.f84073a && this.f84074b == j0Var.f84074b && this.f84075c == j0Var.f84075c && this.f84076d == j0Var.f84076d) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.hash.q
    public int h() {
        return 64;
    }

    public int hashCode() {
        return (int) ((((long) ((j0.class.hashCode() ^ this.f84073a) ^ this.f84074b)) ^ this.f84075c) ^ this.f84076d);
    }

    @Override // com.google.common.hash.q
    public r i() {
        return new a(this.f84073a, this.f84074b, this.f84075c, this.f84076d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Hashing.sipHash");
        sb2.append(this.f84073a);
        sb2.append("");
        sb2.append(this.f84074b);
        sb2.append("(");
        sb2.append(this.f84075c);
        sb2.append(", ");
        return android.support.v4.media.session.b.a(sb2, this.f84076d, ")");
    }
}