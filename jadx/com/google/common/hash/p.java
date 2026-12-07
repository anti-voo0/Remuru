package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: HashCode.java */
/* JADX INFO: loaded from: classes4.dex */
@k
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f84126a = "0123456789abcdef".toCharArray();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HashCode.java */
    static final class a extends p implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f84127c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[] f84128b;

        a(byte[] bytes) {
            bytes.getClass();
            this.f84128b = bytes;
        }

        @Override // com.google.common.hash.p
        public byte[] a() {
            return (byte[]) this.f84128b.clone();
        }

        @Override // com.google.common.hash.p
        public int b() {
            byte[] bArr = this.f84128b;
            com.google.common.base.j0.n0(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.f84128b;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // com.google.common.hash.p
        public long c() {
            byte[] bArr = this.f84128b;
            com.google.common.base.j0.n0(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length);
            return m();
        }

        @Override // com.google.common.hash.p
        public int d() {
            return this.f84128b.length * 8;
        }

        @Override // com.google.common.hash.p
        boolean f(p that) {
            if (this.f84128b.length != that.l().length) {
                return false;
            }
            boolean z10 = true;
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f84128b;
                if (i10 >= bArr.length) {
                    return z10;
                }
                z10 &= bArr[i10] == that.l()[i10];
                i10++;
            }
        }

        @Override // com.google.common.hash.p
        byte[] l() {
            return this.f84128b;
        }

        @Override // com.google.common.hash.p
        public long m() {
            long j10 = this.f84128b[0] & 255;
            for (int i10 = 1; i10 < Math.min(this.f84128b.length, 8); i10++) {
                j10 |= (((long) this.f84128b[i10]) & 255) << (i10 * 8);
            }
            return j10;
        }

        @Override // com.google.common.hash.p
        void o(byte[] dest, int offset, int maxLength) {
            System.arraycopy(this.f84128b, 0, dest, offset, maxLength);
        }
    }

    /* JADX INFO: compiled from: HashCode.java */
    private static final class b extends p implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f84129c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84130b;

        b(int hash) {
            this.f84130b = hash;
        }

        @Override // com.google.common.hash.p
        public byte[] a() {
            int i10 = this.f84130b;
            return new byte[]{(byte) i10, (byte) (i10 >> 8), (byte) (i10 >> 16), (byte) (i10 >> 24)};
        }

        @Override // com.google.common.hash.p
        public int b() {
            return this.f84130b;
        }

        @Override // com.google.common.hash.p
        public long c() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.p
        public int d() {
            return 32;
        }

        @Override // com.google.common.hash.p
        boolean f(p that) {
            return this.f84130b == that.b();
        }

        @Override // com.google.common.hash.p
        public long m() {
            return ((long) this.f84130b) & 4294967295L;
        }

        @Override // com.google.common.hash.p
        void o(byte[] dest, int offset, int maxLength) {
            for (int i10 = 0; i10 < maxLength; i10++) {
                dest[offset + i10] = (byte) (this.f84130b >> (i10 * 8));
            }
        }
    }

    /* JADX INFO: compiled from: HashCode.java */
    private static final class c extends p implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f84131c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f84132b;

        c(long hash) {
            this.f84132b = hash;
        }

        @Override // com.google.common.hash.p
        public byte[] a() {
            return new byte[]{(byte) this.f84132b, (byte) (r0 >> 8), (byte) (r0 >> 16), (byte) (r0 >> 24), (byte) (r0 >> 32), (byte) (r0 >> 40), (byte) (r0 >> 48), (byte) (r0 >> 56)};
        }

        @Override // com.google.common.hash.p
        public int b() {
            return (int) this.f84132b;
        }

        @Override // com.google.common.hash.p
        public long c() {
            return this.f84132b;
        }

        @Override // com.google.common.hash.p
        public int d() {
            return 64;
        }

        @Override // com.google.common.hash.p
        boolean f(p that) {
            return this.f84132b == that.c();
        }

        @Override // com.google.common.hash.p
        public long m() {
            return this.f84132b;
        }

        @Override // com.google.common.hash.p
        void o(byte[] dest, int offset, int maxLength) {
            for (int i10 = 0; i10 < maxLength; i10++) {
                dest[offset + i10] = (byte) (this.f84132b >> (i10 * 8));
            }
        }
    }

    p() {
    }

    private static int e(char ch) {
        if (ch >= '0' && ch <= '9') {
            return ch - '0';
        }
        if (ch < 'a' || ch > 'f') {
            throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("Illegal hexadecimal character: ", ch));
        }
        return ch - 'W';
    }

    public static p g(byte[] bytes) {
        com.google.common.base.j0.e(bytes.length >= 1, "A HashCode must contain at least 1 byte.");
        return new a((byte[]) bytes.clone());
    }

    static p h(byte[] bytes) {
        return new a(bytes);
    }

    public static p i(int hash) {
        return new b(hash);
    }

    public static p j(long hash) {
        return new c(hash);
    }

    public static p k(String string) {
        com.google.common.base.j0.u(string.length() >= 2, "input string (%s) must have at least 2 characters", string);
        com.google.common.base.j0.u(string.length() % 2 == 0, "input string (%s) must have an even number of characters", string);
        byte[] bArr = new byte[string.length() / 2];
        for (int i10 = 0; i10 < string.length(); i10 += 2) {
            bArr[i10 / 2] = (byte) ((e(string.charAt(i10)) << 4) + e(string.charAt(i10 + 1)));
        }
        return new a(bArr);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract long c();

    public abstract int d();

    public final boolean equals(@tb.a Object object) {
        if (!(object instanceof p)) {
            return false;
        }
        p pVar = (p) object;
        return d() == pVar.d() && f(pVar);
    }

    abstract boolean f(p that);

    public final int hashCode() {
        if (d() >= 32) {
            return b();
        }
        byte[] bArrL = l();
        int i10 = bArrL[0] & 255;
        for (int i11 = 1; i11 < bArrL.length; i11++) {
            i10 |= (bArrL[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    byte[] l() {
        return a();
    }

    public abstract long m();

    @y5.a
    public int n(byte[] dest, int offset, int maxLength) {
        int iV = com.google.common.primitives.l.v(maxLength, d() / 8);
        com.google.common.base.j0.f0(offset, offset + iV, dest.length);
        o(dest, offset, iV);
        return iV;
    }

    abstract void o(byte[] dest, int offset, int maxLength);

    public final String toString() {
        byte[] bArrL = l();
        StringBuilder sb2 = new StringBuilder(bArrL.length * 2);
        for (byte b10 : bArrL) {
            char[] cArr = f84126a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}