package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f87208f = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f87209g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile int f87210h = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f87211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f87212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f87213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a0 f87214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f87215e;

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class b extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f87216i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f87217j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f87218k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f87219l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f87220m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f87221n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f87222o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f87223p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f87224q;

        private void n0() {
            int i10 = this.f87218k + this.f87219l;
            this.f87218k = i10;
            int i11 = i10 - this.f87221n;
            int i12 = this.f87224q;
            if (i11 <= i12) {
                this.f87219l = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f87219l = i13;
            this.f87218k = i10 - i13;
        }

        private void o0() throws IOException {
            if (this.f87218k - this.f87220m >= 10) {
                p0();
            } else {
                q0();
            }
        }

        private void p0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f87216i;
                int i11 = this.f87220m;
                this.f87220m = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private void q0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int A() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int B() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long C() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public float D() throws IOException {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T E(final int fieldNumber, final f3<T> parser, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void F(final int fieldNumber, final o2.a builder, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int G() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long H() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T I(final f3<T> parser, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void J(final o2.a builder, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte K() throws IOException {
            int i10 = this.f87220m;
            if (i10 == this.f87218k) {
                throw InvalidProtocolBufferException.n();
            }
            byte[] bArr = this.f87216i;
            this.f87220m = i10 + 1;
            return bArr[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] L(final int length) throws IOException {
            if (length > 0) {
                int i10 = this.f87218k;
                int i11 = this.f87220m;
                if (length <= i10 - i11) {
                    int i12 = length + i11;
                    this.f87220m = i12;
                    return Arrays.copyOfRange(this.f87216i, i11, i12);
                }
            }
            if (length > 0) {
                throw InvalidProtocolBufferException.n();
            }
            if (length == 0) {
                return r1.f87002e;
            }
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int M() throws IOException {
            int i10 = this.f87220m;
            if (this.f87218k - i10 < 4) {
                throw InvalidProtocolBufferException.n();
            }
            byte[] bArr = this.f87216i;
            this.f87220m = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long N() throws IOException {
            int i10 = this.f87220m;
            if (this.f87218k - i10 < 8) {
                throw InvalidProtocolBufferException.n();
            }
            byte[] bArr = this.f87216i;
            this.f87220m = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int O() throws IOException {
            int i10;
            int i11 = this.f87220m;
            int i12 = this.f87218k;
            if (i12 != i11) {
                byte[] bArr = this.f87216i;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f87220m = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ androidx.work.z0.f65976n;
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << com.google.common.base.c.f81825p) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << com.google.common.base.c.f81834y);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << com.google.common.base.c.F)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f87220m = i14;
                    return i10;
                }
            }
            return (int) S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long R() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f87220m;
            int i11 = this.f87218k;
            if (i11 != i10) {
                byte[] bArr = this.f87216i;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f87220m = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ androidx.work.z0.f65976n;
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << com.google.common.base.c.f81825p) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << com.google.common.base.c.f81834y);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f87220m = i13;
                    return j10;
                }
            }
            return S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        long S() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bK = K();
                j10 |= ((long) (bK & 127)) << i10;
                if ((bK & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int T() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long U() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int V() throws IOException {
            return z.c(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long W() throws IOException {
            return z.d(R());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String X() throws IOException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f87218k;
                int i11 = this.f87220m;
                if (iO <= i10 - i11) {
                    String str = new String(this.f87216i, i11, iO, r1.f86999b);
                    this.f87220m += iO;
                    return str;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String Y() throws IOException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f87218k;
                int i11 = this.f87220m;
                if (iO <= i10 - i11) {
                    String strH = t4.h(this.f87216i, i11, iO);
                    this.f87220m += iO;
                    return strH;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO <= 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int Z() throws IOException {
            if (j()) {
                this.f87222o = 0;
                return 0;
            }
            int iO = O();
            this.f87222o = iO;
            if ((iO >>> 3) != 0) {
                return iO;
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void a(final int value) throws InvalidProtocolBufferException {
            if (this.f87222o != value) {
                throw InvalidProtocolBufferException.c();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int a0() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long b0() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        @Deprecated
        public void c0(final int fieldNumber, final o2.a builder) throws IOException {
            F(fieldNumber, builder, u0.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void d0() {
            this.f87221n = this.f87220m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void f(boolean enabled) {
            this.f87223p = enabled;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int g() {
            int i10 = this.f87224q;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int h() {
            return this.f87222o;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean h0(final int tag) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                o0();
                return true;
            }
            if (i10 == 1) {
                l0(8);
                return true;
            }
            if (i10 == 2) {
                l0(O());
                return true;
            }
            if (i10 == 3) {
                j0();
                a(((tag >>> 3) << 3) | 4);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            l0(4);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int i() {
            return this.f87220m - this.f87221n;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean i0(final int tag, final CodedOutputStream output) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                long jR = R();
                output.h2(tag);
                output.i2(jR);
                return true;
            }
            if (i10 == 1) {
                long jN = N();
                output.h2(tag);
                output.D1(jN);
                return true;
            }
            if (i10 == 2) {
                u uVarY = y();
                output.h2(tag);
                output.z1(uVarY);
                return true;
            }
            if (i10 == 3) {
                output.h2(tag);
                k0(output);
                int i11 = ((tag >>> 3) << 3) | 4;
                a(i11);
                output.h2(i11);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            int iM = M();
            output.h2(tag);
            output.C1(iM);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean j() throws IOException {
            return this.f87220m == this.f87218k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void l0(final int length) throws IOException {
            if (length >= 0) {
                int i10 = this.f87218k;
                int i11 = this.f87220m;
                if (length <= i10 - i11) {
                    this.f87220m = i11 + length;
                    return;
                }
            }
            if (length >= 0) {
                throw InvalidProtocolBufferException.n();
            }
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void t(final int oldLimit) {
            this.f87224q = oldLimit;
            n0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int u(int byteLimit) throws InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i10 = byteLimit + i();
            if (i10 < 0) {
                throw InvalidProtocolBufferException.i();
            }
            int i11 = this.f87224q;
            if (i10 > i11) {
                throw InvalidProtocolBufferException.n();
            }
            this.f87224q = i10;
            n0();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean v() throws IOException {
            return R() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] w() throws IOException {
            return L(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public ByteBuffer x() throws IOException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f87218k;
                int i11 = this.f87220m;
                if (iO <= i10 - i11) {
                    ByteBuffer byteBufferWrap = (this.f87217j || !this.f87223p) ? ByteBuffer.wrap(Arrays.copyOfRange(this.f87216i, i11, i11 + iO)) : ByteBuffer.wrap(this.f87216i, i11, iO).slice();
                    this.f87220m += iO;
                    return byteBufferWrap;
                }
            }
            if (iO == 0) {
                return r1.f87003f;
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public u y() throws IOException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f87218k;
                int i11 = this.f87220m;
                if (iO <= i10 - i11) {
                    u uVarG0 = (this.f87217j && this.f87223p) ? u.G0(this.f87216i, i11, iO) : u.x(this.f87216i, i11, iO);
                    this.f87220m += iO;
                    return uVarG0;
                }
            }
            return iO == 0 ? u.f87125f : u.F0(L(iO));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public double z() throws IOException {
            return Double.longBitsToDouble(N());
        }

        private b(final byte[] buffer, final int offset, final int len, boolean immutable) {
            super();
            this.f87224q = Integer.MAX_VALUE;
            this.f87216i = buffer;
            this.f87218k = len + offset;
            this.f87220m = offset;
            this.f87221n = offset;
            this.f87217j = immutable;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class c extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Iterable<ByteBuffer> f87225i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Iterator<ByteBuffer> f87226j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ByteBuffer f87227k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final boolean f87228l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f87229m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f87230n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f87231o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f87232p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f87233q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f87234r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f87235s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f87236t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f87237u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private long f87238v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private long f87239w;

        private long n0() {
            return this.f87239w - this.f87236t;
        }

        private void o0() throws InvalidProtocolBufferException {
            if (!this.f87226j.hasNext()) {
                throw InvalidProtocolBufferException.n();
            }
            u0();
        }

        private void p0(byte[] bytes, int offset, final int length) throws IOException {
            if (length < 0 || length > r0()) {
                if (length > 0) {
                    throw InvalidProtocolBufferException.n();
                }
                if (length != 0) {
                    throw InvalidProtocolBufferException.h();
                }
                return;
            }
            int i10 = length;
            while (i10 > 0) {
                if (n0() == 0) {
                    o0();
                }
                int iMin = Math.min(i10, (int) n0());
                long j10 = iMin;
                s4.p(this.f87236t, bytes, (length - i10) + offset, j10);
                i10 -= iMin;
                this.f87236t += j10;
            }
        }

        private void q0() {
            int i10 = this.f87230n + this.f87231o;
            this.f87230n = i10;
            int i11 = i10 - this.f87235s;
            int i12 = this.f87232p;
            if (i11 <= i12) {
                this.f87231o = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f87231o = i13;
            this.f87230n = i10 - i13;
        }

        private int r0() {
            return (int) ((((long) (this.f87230n - this.f87234r)) - this.f87236t) + this.f87237u);
        }

        private void s0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private ByteBuffer t0(int begin, int end) throws IOException {
            int iPosition = this.f87227k.position();
            int iLimit = this.f87227k.limit();
            ByteBuffer byteBuffer = this.f87227k;
            try {
                try {
                    byteBuffer.position(begin);
                    byteBuffer.limit(end);
                    return this.f87227k.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.n();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        private void u0() {
            ByteBuffer next = this.f87226j.next();
            this.f87227k = next;
            this.f87234r += (int) (this.f87236t - this.f87237u);
            long jPosition = next.position();
            this.f87236t = jPosition;
            this.f87237u = jPosition;
            this.f87239w = this.f87227k.limit();
            long jK = s4.k(this.f87227k);
            this.f87238v = jK;
            this.f87236t += jK;
            this.f87237u += jK;
            this.f87239w += jK;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int A() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int B() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long C() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public float D() throws IOException {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T E(final int fieldNumber, final f3<T> parser, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void F(final int fieldNumber, final o2.a builder, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int G() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long H() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T I(final f3<T> parser, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void J(final o2.a builder, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte K() throws IOException {
            if (n0() == 0) {
                o0();
            }
            long j10 = this.f87236t;
            this.f87236t = 1 + j10;
            return s4.A(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] L(final int length) throws IOException {
            if (length >= 0) {
                long j10 = length;
                if (j10 <= n0()) {
                    byte[] bArr = new byte[length];
                    s4.p(this.f87236t, bArr, 0L, j10);
                    this.f87236t += j10;
                    return bArr;
                }
            }
            if (length >= 0 && length <= r0()) {
                byte[] bArr2 = new byte[length];
                p0(bArr2, 0, length);
                return bArr2;
            }
            if (length > 0) {
                throw InvalidProtocolBufferException.n();
            }
            if (length == 0) {
                return r1.f87002e;
            }
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int M() throws IOException {
            if (n0() < 4) {
                return (K() & 255) | ((K() & 255) << 8) | ((K() & 255) << 16) | ((K() & 255) << 24);
            }
            long j10 = this.f87236t;
            this.f87236t = 4 + j10;
            return ((s4.A(j10 + 3) & 255) << 24) | (s4.A(j10) & 255) | ((s4.A(1 + j10) & 255) << 8) | ((s4.A(2 + j10) & 255) << 16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long N() throws IOException {
            char c10;
            long jK;
            byte bK;
            if (n0() >= 8) {
                long j10 = this.f87236t;
                this.f87236t = 8 + j10;
                c10 = '8';
                jK = (((long) s4.A(j10)) & 255) | ((((long) s4.A(1 + j10)) & 255) << 8) | ((((long) s4.A(2 + j10)) & 255) << 16) | ((((long) s4.A(3 + j10)) & 255) << 24) | ((((long) s4.A(4 + j10)) & 255) << 32) | ((((long) s4.A(5 + j10)) & 255) << 40) | ((((long) s4.A(6 + j10)) & 255) << 48);
                bK = s4.A(j10 + 7);
            } else {
                c10 = '8';
                jK = (((long) K()) & 255) | ((((long) K()) & 255) << 8) | ((((long) K()) & 255) << 16) | ((((long) K()) & 255) << 24) | ((((long) K()) & 255) << 32) | ((((long) K()) & 255) << 40) | ((((long) K()) & 255) << 48);
                bK = K();
            }
            return jK | ((((long) bK) & 255) << c10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int O() throws IOException {
            int i10;
            long j10 = this.f87236t;
            if (this.f87239w != j10) {
                long j11 = j10 + 1;
                byte bA = s4.A(j10);
                if (bA >= 0) {
                    this.f87236t++;
                    return bA;
                }
                if (this.f87239w - this.f87236t >= 10) {
                    long j12 = 2 + j10;
                    int iA = (s4.A(j11) << 7) ^ bA;
                    if (iA < 0) {
                        i10 = iA ^ androidx.work.z0.f65976n;
                    } else {
                        long j13 = 3 + j10;
                        int iA2 = (s4.A(j12) << com.google.common.base.c.f81825p) ^ iA;
                        if (iA2 >= 0) {
                            i10 = iA2 ^ 16256;
                        } else {
                            long j14 = 4 + j10;
                            int iA3 = iA2 ^ (s4.A(j13) << com.google.common.base.c.f81834y);
                            if (iA3 < 0) {
                                i10 = (-2080896) ^ iA3;
                            } else {
                                j13 = 5 + j10;
                                byte bA2 = s4.A(j14);
                                int i11 = (iA3 ^ (bA2 << com.google.common.base.c.F)) ^ 266354560;
                                if (bA2 < 0) {
                                    j14 = 6 + j10;
                                    if (s4.A(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (s4.A(j14) < 0) {
                                            j14 = 8 + j10;
                                            if (s4.A(j13) < 0) {
                                                j13 = 9 + j10;
                                                if (s4.A(j14) < 0) {
                                                    long j15 = j10 + 10;
                                                    if (s4.A(j13) >= 0) {
                                                        i10 = i11;
                                                        j12 = j15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                                i10 = i11;
                            }
                            j12 = j14;
                        }
                        j12 = j13;
                    }
                    this.f87236t = j12;
                    return i10;
                }
            }
            return (int) S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long R() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13 = this.f87236t;
            if (this.f87239w != j13) {
                long j14 = j13 + 1;
                byte bA = s4.A(j13);
                if (bA >= 0) {
                    this.f87236t++;
                    return bA;
                }
                if (this.f87239w - this.f87236t >= 10) {
                    long j15 = 2 + j13;
                    int iA = (s4.A(j14) << 7) ^ bA;
                    if (iA < 0) {
                        j10 = iA ^ androidx.work.z0.f65976n;
                    } else {
                        long j16 = 3 + j13;
                        int iA2 = (s4.A(j15) << com.google.common.base.c.f81825p) ^ iA;
                        if (iA2 >= 0) {
                            j10 = iA2 ^ 16256;
                            j15 = j16;
                        } else {
                            long j17 = 4 + j13;
                            int iA3 = iA2 ^ (s4.A(j16) << com.google.common.base.c.f81834y);
                            if (iA3 < 0) {
                                j10 = (-2080896) ^ iA3;
                                j15 = j17;
                            } else {
                                long j18 = 5 + j13;
                                long jA = (((long) s4.A(j17)) << 28) ^ ((long) iA3);
                                if (jA >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j19 = 6 + j13;
                                    long jA2 = jA ^ (((long) s4.A(j18)) << 35);
                                    if (jA2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j18 = 7 + j13;
                                        jA = jA2 ^ (((long) s4.A(j19)) << 42);
                                        if (jA >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j13;
                                            jA2 = jA ^ (((long) s4.A(j18)) << 49);
                                            if (jA2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j18 = 9 + j13;
                                                long jA3 = (jA2 ^ (((long) s4.A(j19)) << 56)) ^ 71499008037633920L;
                                                if (jA3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (s4.A(j18) >= 0) {
                                                        j15 = j20;
                                                        j10 = jA3;
                                                    }
                                                } else {
                                                    j10 = jA3;
                                                    j15 = j18;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jA2;
                                    j15 = j19;
                                }
                                j10 = j12 ^ jA;
                                j15 = j18;
                            }
                        }
                    }
                    this.f87236t = j15;
                    return j10;
                }
            }
            return S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        long S() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bK = K();
                j10 |= ((long) (bK & 127)) << i10;
                if ((bK & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int T() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long U() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int V() throws IOException {
            return z.c(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long W() throws IOException {
            return z.d(R());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String X() throws IOException {
            int iO = O();
            if (iO > 0) {
                long j10 = iO;
                long j11 = this.f87239w;
                long j12 = this.f87236t;
                if (j10 <= j11 - j12) {
                    byte[] bArr = new byte[iO];
                    s4.p(j12, bArr, 0L, j10);
                    String str = new String(bArr, r1.f86999b);
                    this.f87236t += j10;
                    return str;
                }
            }
            if (iO > 0 && iO <= r0()) {
                byte[] bArr2 = new byte[iO];
                p0(bArr2, 0, iO);
                return new String(bArr2, r1.f86999b);
            }
            if (iO == 0) {
                return "";
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String Y() throws IOException {
            int iO = O();
            if (iO > 0) {
                long j10 = iO;
                long j11 = this.f87239w;
                long j12 = this.f87236t;
                if (j10 <= j11 - j12) {
                    String strG = t4.g(this.f87227k, (int) (j12 - this.f87237u), iO);
                    this.f87236t += j10;
                    return strG;
                }
            }
            if (iO >= 0 && iO <= r0()) {
                byte[] bArr = new byte[iO];
                p0(bArr, 0, iO);
                return t4.h(bArr, 0, iO);
            }
            if (iO == 0) {
                return "";
            }
            if (iO <= 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int Z() throws IOException {
            if (j()) {
                this.f87233q = 0;
                return 0;
            }
            int iO = O();
            this.f87233q = iO;
            if ((iO >>> 3) != 0) {
                return iO;
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void a(final int value) throws InvalidProtocolBufferException {
            if (this.f87233q != value) {
                throw InvalidProtocolBufferException.c();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int a0() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long b0() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        @Deprecated
        public void c0(final int fieldNumber, final o2.a builder) throws IOException {
            F(fieldNumber, builder, u0.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void d0() {
            this.f87235s = (int) ((((long) this.f87234r) + this.f87236t) - this.f87237u);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void f(boolean enabled) {
            this.f87229m = enabled;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int g() {
            int i10 = this.f87232p;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int h() {
            return this.f87233q;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean h0(final int tag) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                s0();
                return true;
            }
            if (i10 == 1) {
                l0(8);
                return true;
            }
            if (i10 == 2) {
                l0(O());
                return true;
            }
            if (i10 == 3) {
                j0();
                a(((tag >>> 3) << 3) | 4);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            l0(4);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int i() {
            return (int) ((((long) (this.f87234r - this.f87235s)) + this.f87236t) - this.f87237u);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean i0(final int tag, final CodedOutputStream output) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                long jR = R();
                output.h2(tag);
                output.i2(jR);
                return true;
            }
            if (i10 == 1) {
                long jN = N();
                output.h2(tag);
                output.D1(jN);
                return true;
            }
            if (i10 == 2) {
                u uVarY = y();
                output.h2(tag);
                output.z1(uVarY);
                return true;
            }
            if (i10 == 3) {
                output.h2(tag);
                k0(output);
                int i11 = ((tag >>> 3) << 3) | 4;
                a(i11);
                output.h2(i11);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            int iM = M();
            output.h2(tag);
            output.C1(iM);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean j() throws IOException {
            return (((long) this.f87234r) + this.f87236t) - this.f87237u == ((long) this.f87230n);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void l0(final int length) throws IOException {
            if (length < 0 || length > (((long) (this.f87230n - this.f87234r)) - this.f87236t) + this.f87237u) {
                if (length >= 0) {
                    throw InvalidProtocolBufferException.n();
                }
                throw InvalidProtocolBufferException.h();
            }
            while (length > 0) {
                if (n0() == 0) {
                    o0();
                }
                int iMin = Math.min(length, (int) n0());
                length -= iMin;
                this.f87236t += (long) iMin;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void t(final int oldLimit) {
            this.f87232p = oldLimit;
            q0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int u(int byteLimit) throws InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i10 = byteLimit + i();
            int i11 = this.f87232p;
            if (i10 > i11) {
                throw InvalidProtocolBufferException.n();
            }
            this.f87232p = i10;
            q0();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean v() throws IOException {
            return R() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] w() throws IOException {
            return L(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public ByteBuffer x() throws IOException {
            int iO = O();
            if (iO > 0) {
                long j10 = iO;
                if (j10 <= n0()) {
                    if (this.f87228l || !this.f87229m) {
                        byte[] bArr = new byte[iO];
                        s4.p(this.f87236t, bArr, 0L, j10);
                        this.f87236t += j10;
                        return ByteBuffer.wrap(bArr);
                    }
                    long j11 = this.f87236t + j10;
                    this.f87236t = j11;
                    long j12 = this.f87238v;
                    return t0((int) ((j11 - j12) - j10), (int) (j11 - j12));
                }
            }
            if (iO > 0 && iO <= r0()) {
                byte[] bArr2 = new byte[iO];
                p0(bArr2, 0, iO);
                return ByteBuffer.wrap(bArr2);
            }
            if (iO == 0) {
                return r1.f87003f;
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public u y() throws IOException {
            int iO = O();
            if (iO > 0) {
                long j10 = iO;
                long j11 = this.f87239w;
                long j12 = this.f87236t;
                if (j10 <= j11 - j12) {
                    if (this.f87228l && this.f87229m) {
                        int i10 = (int) (j12 - this.f87238v);
                        u uVarE0 = u.E0(t0(i10, iO + i10));
                        this.f87236t += j10;
                        return uVarE0;
                    }
                    byte[] bArr = new byte[iO];
                    s4.p(j12, bArr, 0L, j10);
                    this.f87236t += j10;
                    return u.F0(bArr);
                }
            }
            if (iO <= 0 || iO > r0()) {
                if (iO == 0) {
                    return u.f87125f;
                }
                if (iO < 0) {
                    throw InvalidProtocolBufferException.h();
                }
                throw InvalidProtocolBufferException.n();
            }
            if (!this.f87228l || !this.f87229m) {
                byte[] bArr2 = new byte[iO];
                p0(bArr2, 0, iO);
                return u.F0(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iO > 0) {
                if (n0() == 0) {
                    o0();
                }
                int iMin = Math.min(iO, (int) n0());
                int i11 = (int) (this.f87236t - this.f87238v);
                arrayList.add(u.E0(t0(i11, i11 + iMin)));
                iO -= iMin;
                this.f87236t += (long) iMin;
            }
            return u.n(arrayList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public double z() throws IOException {
            return Double.longBitsToDouble(N());
        }

        private c(Iterable<ByteBuffer> inputBufs, int size, boolean immutableFlag) {
            super();
            this.f87232p = Integer.MAX_VALUE;
            this.f87230n = size;
            this.f87225i = inputBufs;
            this.f87226j = inputBufs.iterator();
            this.f87228l = immutableFlag;
            this.f87234r = 0;
            this.f87235s = 0;
            if (size != 0) {
                u0();
                return;
            }
            this.f87227k = r1.f87003f;
            this.f87236t = 0L;
            this.f87237u = 0L;
            this.f87239w = 0L;
            this.f87238v = 0L;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class d extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final InputStream f87240i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final byte[] f87241j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f87242k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f87243l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f87244m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f87245n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f87246o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f87247p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private a f87248q;

        /* JADX INFO: compiled from: CodedInputStream.java */
        private interface a {
            void a();
        }

        /* JADX INFO: compiled from: CodedInputStream.java */
        private class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f87249a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private ByteArrayOutputStream f87250b;

            private b() {
                this.f87249a = d.this.f87244m;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.z.d.a
            public void a() {
                if (this.f87250b == null) {
                    this.f87250b = new ByteArrayOutputStream();
                }
                this.f87250b.write(d.this.f87241j, this.f87249a, d.this.f87244m - this.f87249a);
                this.f87249a = 0;
            }

            ByteBuffer b() {
                ByteArrayOutputStream byteArrayOutputStream = this.f87250b;
                if (byteArrayOutputStream == null) {
                    return ByteBuffer.wrap(d.this.f87241j, this.f87249a, d.this.f87244m - this.f87249a);
                }
                byteArrayOutputStream.write(d.this.f87241j, this.f87249a, d.this.f87244m);
                return ByteBuffer.wrap(this.f87250b.toByteArray());
            }
        }

        private void A0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f87241j;
                int i11 = this.f87244m;
                this.f87244m = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private void B0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private boolean C0(int n10) throws IOException {
            int i10 = this.f87244m;
            if (i10 + n10 <= this.f87242k) {
                throw new IllegalStateException(androidx.camera.camera2.internal.y4.a("refillBuffer() called when ", n10, " bytes were already available in buffer"));
            }
            int i11 = this.f87213c;
            int i12 = this.f87246o;
            if (n10 > (i11 - i12) - i10 || i12 + i10 + n10 > this.f87247p) {
                return false;
            }
            a aVar = this.f87248q;
            if (aVar != null) {
                aVar.a();
            }
            int i13 = this.f87244m;
            if (i13 > 0) {
                int i14 = this.f87242k;
                if (i14 > i13) {
                    byte[] bArr = this.f87241j;
                    System.arraycopy(bArr, i13, bArr, 0, i14 - i13);
                }
                this.f87246o += i13;
                this.f87242k -= i13;
                this.f87244m = 0;
            }
            InputStream inputStream = this.f87240i;
            byte[] bArr2 = this.f87241j;
            int i15 = this.f87242k;
            int iQ0 = q0(inputStream, bArr2, i15, Math.min(bArr2.length - i15, (this.f87213c - this.f87246o) - i15));
            if (iQ0 == 0 || iQ0 < -1 || iQ0 > this.f87241j.length) {
                throw new IllegalStateException(this.f87240i.getClass() + "#read(byte[]) returned invalid result: " + iQ0 + "\nThe InputStream implementation is buggy.");
            }
            if (iQ0 <= 0) {
                return false;
            }
            this.f87242k += iQ0;
            v0();
            if (this.f87242k >= n10) {
                return true;
            }
            return C0(n10);
        }

        private static int p0(InputStream input) throws IOException {
            try {
                return input.available();
            } catch (InvalidProtocolBufferException e10) {
                e10.k();
                throw e10;
            }
        }

        private static int q0(InputStream input, byte[] data, int offset, int length) throws IOException {
            try {
                return input.read(data, offset, length);
            } catch (InvalidProtocolBufferException e10) {
                e10.k();
                throw e10;
            }
        }

        private u r0(final int size) throws IOException {
            byte[] bArrT0 = t0(size);
            if (bArrT0 != null) {
                return u.w(bArrT0);
            }
            int i10 = this.f87244m;
            int i11 = this.f87242k;
            int length = i11 - i10;
            this.f87246o += i11;
            this.f87244m = 0;
            this.f87242k = 0;
            List<byte[]> listU0 = u0(size - length);
            byte[] bArr = new byte[size];
            System.arraycopy(this.f87241j, i10, bArr, 0, length);
            ArrayList arrayList = (ArrayList) listU0;
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                byte[] bArr2 = (byte[]) obj;
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return u.F0(bArr);
        }

        private byte[] s0(final int size, boolean ensureNoLeakedReferences) throws IOException {
            byte[] bArrT0 = t0(size);
            if (bArrT0 != null) {
                return ensureNoLeakedReferences ? (byte[]) bArrT0.clone() : bArrT0;
            }
            int i10 = this.f87244m;
            int i11 = this.f87242k;
            int length = i11 - i10;
            this.f87246o += i11;
            this.f87244m = 0;
            this.f87242k = 0;
            List<byte[]> listU0 = u0(size - length);
            byte[] bArr = new byte[size];
            System.arraycopy(this.f87241j, i10, bArr, 0, length);
            ArrayList arrayList = (ArrayList) listU0;
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                byte[] bArr2 = (byte[]) obj;
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] t0(final int size) throws IOException {
            if (size == 0) {
                return r1.f87002e;
            }
            if (size < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i10 = this.f87246o;
            int i11 = this.f87244m;
            int i12 = i10 + i11 + size;
            if (i12 - this.f87213c > 0) {
                throw InvalidProtocolBufferException.m();
            }
            int i13 = this.f87247p;
            if (i12 > i13) {
                l0((i13 - i10) - i11);
                throw InvalidProtocolBufferException.n();
            }
            int i14 = this.f87242k - i11;
            int i15 = size - i14;
            if (i15 >= 4096 && i15 > p0(this.f87240i)) {
                return null;
            }
            byte[] bArr = new byte[size];
            System.arraycopy(this.f87241j, this.f87244m, bArr, 0, i14);
            this.f87246o += this.f87242k;
            this.f87244m = 0;
            this.f87242k = 0;
            while (i14 < size) {
                int iQ0 = q0(this.f87240i, bArr, i14, size - i14);
                if (iQ0 == -1) {
                    throw InvalidProtocolBufferException.n();
                }
                this.f87246o += iQ0;
                i14 += iQ0;
            }
            return bArr;
        }

        private List<byte[]> u0(int sizeLeft) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (sizeLeft > 0) {
                int iMin = Math.min(sizeLeft, 4096);
                byte[] bArr = new byte[iMin];
                int i10 = 0;
                while (i10 < iMin) {
                    int i11 = this.f87240i.read(bArr, i10, iMin - i10);
                    if (i11 == -1) {
                        throw InvalidProtocolBufferException.n();
                    }
                    this.f87246o += i11;
                    i10 += i11;
                }
                sizeLeft -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void v0() {
            int i10 = this.f87242k + this.f87243l;
            this.f87242k = i10;
            int i11 = this.f87246o + i10;
            int i12 = this.f87247p;
            if (i11 <= i12) {
                this.f87243l = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f87243l = i13;
            this.f87242k = i10 - i13;
        }

        private void w0(int n10) throws IOException {
            if (C0(n10)) {
                return;
            }
            if (n10 <= (this.f87213c - this.f87246o) - this.f87244m) {
                throw InvalidProtocolBufferException.n();
            }
            throw InvalidProtocolBufferException.m();
        }

        private static long x0(InputStream input, long length) throws IOException {
            try {
                return input.skip(length);
            } catch (InvalidProtocolBufferException e10) {
                e10.k();
                throw e10;
            }
        }

        private void y0(final int size) throws IOException {
            if (size < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i10 = this.f87246o;
            int i11 = this.f87244m;
            int i12 = i10 + i11 + size;
            int i13 = this.f87247p;
            if (i12 > i13) {
                l0((i13 - i10) - i11);
                throw InvalidProtocolBufferException.n();
            }
            int i14 = 0;
            if (this.f87248q == null) {
                this.f87246o = i10 + i11;
                int i15 = this.f87242k - i11;
                this.f87242k = 0;
                this.f87244m = 0;
                i14 = i15;
                while (i14 < size) {
                    try {
                        long j10 = size - i14;
                        long jX0 = x0(this.f87240i, j10);
                        if (jX0 < 0 || jX0 > j10) {
                            throw new IllegalStateException(this.f87240i.getClass() + "#skip returned invalid result: " + jX0 + "\nThe InputStream implementation is buggy.");
                        }
                        if (jX0 == 0) {
                            break;
                        } else {
                            i14 += (int) jX0;
                        }
                    } finally {
                        this.f87246o += i14;
                        v0();
                    }
                }
            }
            if (i14 >= size) {
                return;
            }
            int i16 = this.f87242k;
            int i17 = i16 - this.f87244m;
            this.f87244m = i16;
            w0(1);
            while (true) {
                int i18 = size - i17;
                int i19 = this.f87242k;
                if (i18 <= i19) {
                    this.f87244m = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f87244m = i19;
                    w0(1);
                }
            }
        }

        private void z0() throws IOException {
            if (this.f87242k - this.f87244m >= 10) {
                A0();
            } else {
                B0();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int A() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int B() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long C() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public float D() throws IOException {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T E(final int fieldNumber, final f3<T> parser, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void F(final int fieldNumber, final o2.a builder, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int G() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long H() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T I(final f3<T> parser, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void J(final o2.a builder, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte K() throws IOException {
            if (this.f87244m == this.f87242k) {
                w0(1);
            }
            byte[] bArr = this.f87241j;
            int i10 = this.f87244m;
            this.f87244m = i10 + 1;
            return bArr[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] L(final int size) throws IOException {
            int i10 = this.f87244m;
            if (size > this.f87242k - i10 || size <= 0) {
                return s0(size, false);
            }
            int i11 = size + i10;
            this.f87244m = i11;
            return Arrays.copyOfRange(this.f87241j, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int M() throws IOException {
            int i10 = this.f87244m;
            if (this.f87242k - i10 < 4) {
                w0(4);
                i10 = this.f87244m;
            }
            byte[] bArr = this.f87241j;
            this.f87244m = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long N() throws IOException {
            int i10 = this.f87244m;
            if (this.f87242k - i10 < 8) {
                w0(8);
                i10 = this.f87244m;
            }
            byte[] bArr = this.f87241j;
            this.f87244m = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int O() throws IOException {
            int i10;
            int i11 = this.f87244m;
            int i12 = this.f87242k;
            if (i12 != i11) {
                byte[] bArr = this.f87241j;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f87244m = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ androidx.work.z0.f65976n;
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << com.google.common.base.c.f81825p) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << com.google.common.base.c.f81834y);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << com.google.common.base.c.F)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f87244m = i14;
                    return i10;
                }
            }
            return (int) S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long R() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f87244m;
            int i11 = this.f87242k;
            if (i11 != i10) {
                byte[] bArr = this.f87241j;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f87244m = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ androidx.work.z0.f65976n;
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << com.google.common.base.c.f81825p) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << com.google.common.base.c.f81834y);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f87244m = i13;
                    return j10;
                }
            }
            return S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        long S() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bK = K();
                j10 |= ((long) (bK & 127)) << i10;
                if ((bK & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int T() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long U() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int V() throws IOException {
            return z.c(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long W() throws IOException {
            return z.d(R());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String X() throws IOException {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f87242k;
                int i11 = this.f87244m;
                if (iO <= i10 - i11) {
                    String str = new String(this.f87241j, i11, iO, r1.f86999b);
                    this.f87244m += iO;
                    return str;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.h();
            }
            if (iO > this.f87242k) {
                return new String(s0(iO, false), r1.f86999b);
            }
            w0(iO);
            String str2 = new String(this.f87241j, this.f87244m, iO, r1.f86999b);
            this.f87244m += iO;
            return str2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String Y() throws IOException {
            byte[] bArrS0;
            int iO = O();
            int i10 = this.f87244m;
            int i11 = this.f87242k;
            if (iO <= i11 - i10 && iO > 0) {
                bArrS0 = this.f87241j;
                this.f87244m = i10 + iO;
            } else {
                if (iO == 0) {
                    return "";
                }
                if (iO < 0) {
                    throw InvalidProtocolBufferException.h();
                }
                i10 = 0;
                if (iO <= i11) {
                    w0(iO);
                    bArrS0 = this.f87241j;
                    this.f87244m = iO;
                } else {
                    bArrS0 = s0(iO, false);
                }
            }
            return t4.h(bArrS0, i10, iO);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int Z() throws IOException {
            if (j()) {
                this.f87245n = 0;
                return 0;
            }
            int iO = O();
            this.f87245n = iO;
            if ((iO >>> 3) != 0) {
                return iO;
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void a(final int value) throws InvalidProtocolBufferException {
            if (this.f87245n != value) {
                throw InvalidProtocolBufferException.c();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int a0() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long b0() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        @Deprecated
        public void c0(final int fieldNumber, final o2.a builder) throws IOException {
            F(fieldNumber, builder, u0.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void d0() {
            this.f87246o = -this.f87244m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void f(boolean enabled) {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int g() {
            int i10 = this.f87247p;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - (this.f87246o + this.f87244m);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int h() {
            return this.f87245n;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean h0(final int tag) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                z0();
                return true;
            }
            if (i10 == 1) {
                l0(8);
                return true;
            }
            if (i10 == 2) {
                l0(O());
                return true;
            }
            if (i10 == 3) {
                j0();
                a(((tag >>> 3) << 3) | 4);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            l0(4);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int i() {
            return this.f87246o + this.f87244m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean i0(final int tag, final CodedOutputStream output) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                long jR = R();
                output.h2(tag);
                output.i2(jR);
                return true;
            }
            if (i10 == 1) {
                long jN = N();
                output.h2(tag);
                output.D1(jN);
                return true;
            }
            if (i10 == 2) {
                u uVarY = y();
                output.h2(tag);
                output.z1(uVarY);
                return true;
            }
            if (i10 == 3) {
                output.h2(tag);
                k0(output);
                int i11 = ((tag >>> 3) << 3) | 4;
                a(i11);
                output.h2(i11);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            int iM = M();
            output.h2(tag);
            output.C1(iM);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean j() throws IOException {
            return this.f87244m == this.f87242k && !C0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void l0(final int size) throws IOException {
            int i10 = this.f87242k;
            int i11 = this.f87244m;
            if (size > i10 - i11 || size < 0) {
                y0(size);
            } else {
                this.f87244m = i11 + size;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void t(final int oldLimit) {
            this.f87247p = oldLimit;
            v0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int u(int byteLimit) throws InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i10 = this.f87246o + this.f87244m + byteLimit;
            if (i10 < 0) {
                throw InvalidProtocolBufferException.i();
            }
            int i11 = this.f87247p;
            if (i10 > i11) {
                throw InvalidProtocolBufferException.n();
            }
            this.f87247p = i10;
            v0();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean v() throws IOException {
            return R() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] w() throws IOException {
            int iO = O();
            int i10 = this.f87242k;
            int i11 = this.f87244m;
            if (iO > i10 - i11 || iO <= 0) {
                if (iO >= 0) {
                    return s0(iO, false);
                }
                throw InvalidProtocolBufferException.h();
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f87241j, i11, i11 + iO);
            this.f87244m += iO;
            return bArrCopyOfRange;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public ByteBuffer x() throws IOException {
            int iO = O();
            int i10 = this.f87242k;
            int i11 = this.f87244m;
            if (iO <= i10 - i11 && iO > 0) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.f87241j, i11, i11 + iO));
                this.f87244m += iO;
                return byteBufferWrap;
            }
            if (iO == 0) {
                return r1.f87003f;
            }
            if (iO >= 0) {
                return ByteBuffer.wrap(s0(iO, true));
            }
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public u y() throws IOException {
            int iO = O();
            int i10 = this.f87242k;
            int i11 = this.f87244m;
            if (iO <= i10 - i11 && iO > 0) {
                u uVarX = u.x(this.f87241j, i11, iO);
                this.f87244m += iO;
                return uVarX;
            }
            if (iO == 0) {
                return u.f87125f;
            }
            if (iO >= 0) {
                return r0(iO);
            }
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public double z() throws IOException {
            return Double.longBitsToDouble(N());
        }

        private d(final InputStream input, int bufferSize) {
            super();
            this.f87247p = Integer.MAX_VALUE;
            this.f87248q = null;
            r1.e(input, "input");
            this.f87240i = input;
            this.f87241j = new byte[bufferSize];
            this.f87242k = 0;
            this.f87244m = 0;
            this.f87246o = 0;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class e extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ByteBuffer f87252i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f87253j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f87254k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f87255l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f87256m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f87257n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f87258o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f87259p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f87260q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f87261r;

        private int n0(long pos) {
            return (int) (pos - this.f87254k);
        }

        static boolean o0() {
            return s4.V();
        }

        private void p0() {
            long j10 = this.f87255l + ((long) this.f87258o);
            this.f87255l = j10;
            int i10 = (int) (j10 - this.f87257n);
            int i11 = this.f87261r;
            if (i10 <= i11) {
                this.f87258o = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f87258o = i12;
            this.f87255l = j10 - ((long) i12);
        }

        private int q0() {
            return (int) (this.f87255l - this.f87256m);
        }

        private void r0() throws IOException {
            if (q0() >= 10) {
                s0();
            } else {
                t0();
            }
        }

        private void s0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.f87256m;
                this.f87256m = 1 + j10;
                if (s4.A(j10) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private void t0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private ByteBuffer u0(long begin, long end) throws IOException {
            int iPosition = this.f87252i.position();
            int iLimit = this.f87252i.limit();
            ByteBuffer byteBuffer = this.f87252i;
            try {
                try {
                    byteBuffer.position((int) (begin - this.f87254k));
                    byteBuffer.limit((int) (end - this.f87254k));
                    return this.f87252i.slice();
                } catch (IllegalArgumentException e10) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionN = InvalidProtocolBufferException.n();
                    invalidProtocolBufferExceptionN.initCause(e10);
                    throw invalidProtocolBufferExceptionN;
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int A() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int B() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long C() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public float D() throws IOException {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T E(final int fieldNumber, final f3<T> parser, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void F(final int fieldNumber, final o2.a builder, final u0 extensionRegistry) throws IOException {
            b();
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a((fieldNumber << 3) | 4);
            this.f87211a--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int G() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long H() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public <T extends o2> T I(final f3<T> parser, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            T tU = parser.u(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
            return tU;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void J(final o2.a builder, final u0 extensionRegistry) throws IOException {
            int iO = O();
            b();
            int iU = u(iO);
            this.f87211a++;
            builder.r7(this, extensionRegistry);
            a(0);
            this.f87211a--;
            if (g() != 0) {
                throw InvalidProtocolBufferException.n();
            }
            t(iU);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte K() throws IOException {
            long j10 = this.f87256m;
            if (j10 == this.f87255l) {
                throw InvalidProtocolBufferException.n();
            }
            this.f87256m = 1 + j10;
            return s4.A(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] L(final int length) throws IOException {
            if (length < 0 || length > q0()) {
                if (length > 0) {
                    throw InvalidProtocolBufferException.n();
                }
                if (length == 0) {
                    return r1.f87002e;
                }
                throw InvalidProtocolBufferException.h();
            }
            byte[] bArr = new byte[length];
            long j10 = this.f87256m;
            long j11 = length;
            u0(j10, j10 + j11).get(bArr);
            this.f87256m += j11;
            return bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int M() throws IOException {
            long j10 = this.f87256m;
            if (this.f87255l - j10 < 4) {
                throw InvalidProtocolBufferException.n();
            }
            this.f87256m = 4 + j10;
            return ((s4.A(j10 + 3) & 255) << 24) | (s4.A(j10) & 255) | ((s4.A(1 + j10) & 255) << 8) | ((s4.A(2 + j10) & 255) << 16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long N() throws IOException {
            long j10 = this.f87256m;
            if (this.f87255l - j10 < 8) {
                throw InvalidProtocolBufferException.n();
            }
            this.f87256m = 8 + j10;
            return ((((long) s4.A(j10 + 7)) & 255) << 56) | (((long) s4.A(j10)) & 255) | ((((long) s4.A(1 + j10)) & 255) << 8) | ((((long) s4.A(2 + j10)) & 255) << 16) | ((((long) s4.A(3 + j10)) & 255) << 24) | ((((long) s4.A(4 + j10)) & 255) << 32) | ((((long) s4.A(5 + j10)) & 255) << 40) | ((((long) s4.A(6 + j10)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.s4.A(r3) < 0) goto L34;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.z
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int O() throws IOException {
            int i10;
            long j10 = this.f87256m;
            if (this.f87255l != j10) {
                long j11 = 1 + j10;
                byte bA = s4.A(j10);
                if (bA >= 0) {
                    this.f87256m = j11;
                    return bA;
                }
                if (this.f87255l - j11 >= 9) {
                    long j12 = 2 + j10;
                    int iA = (s4.A(j11) << 7) ^ bA;
                    if (iA < 0) {
                        i10 = iA ^ androidx.work.z0.f65976n;
                    } else {
                        long j13 = 3 + j10;
                        int iA2 = iA ^ (s4.A(j12) << com.google.common.base.c.f81825p);
                        if (iA2 >= 0) {
                            i10 = iA2 ^ 16256;
                        } else {
                            j12 = 4 + j10;
                            int iA3 = iA2 ^ (s4.A(j13) << com.google.common.base.c.f81834y);
                            if (iA3 < 0) {
                                i10 = (-2080896) ^ iA3;
                            } else {
                                j13 = 5 + j10;
                                byte bA2 = s4.A(j12);
                                int i11 = (iA3 ^ (bA2 << com.google.common.base.c.F)) ^ 266354560;
                                if (bA2 < 0) {
                                    j12 = 6 + j10;
                                    if (s4.A(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (s4.A(j12) < 0) {
                                            j12 = 8 + j10;
                                            if (s4.A(j13) < 0) {
                                                j13 = j10 + 9;
                                                if (s4.A(j12) < 0) {
                                                    j12 = 10 + j10;
                                                }
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                                i10 = i11;
                            }
                        }
                        j12 = j13;
                    }
                    this.f87256m = j12;
                    return i10;
                }
            }
            return (int) S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long R() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.f87256m;
            if (this.f87255l != j13) {
                long j14 = 1 + j13;
                byte bA = s4.A(j13);
                if (bA >= 0) {
                    this.f87256m = j14;
                    return bA;
                }
                if (this.f87255l - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iA = (s4.A(j14) << 7) ^ bA;
                    if (iA >= 0) {
                        long j16 = 3 + j13;
                        int iA2 = iA ^ (s4.A(j15) << com.google.common.base.c.f81825p);
                        if (iA2 >= 0) {
                            j10 = iA2 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iA3 = iA2 ^ (s4.A(j16) << com.google.common.base.c.f81834y);
                            if (iA3 < 0) {
                                i10 = (-2080896) ^ iA3;
                            } else {
                                long j17 = 5 + j13;
                                long jA = ((long) iA3) ^ (((long) s4.A(j15)) << 28);
                                if (jA >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jA2 = jA ^ (((long) s4.A(j17)) << 35);
                                    if (jA2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jA = jA2 ^ (((long) s4.A(j18)) << 42);
                                        if (jA >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jA2 = jA ^ (((long) s4.A(j17)) << 49);
                                            if (jA2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = j13 + 9;
                                                long jA3 = (jA2 ^ (((long) s4.A(j18)) << 56)) ^ 71499008037633920L;
                                                if (jA3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (s4.A(j19) >= 0) {
                                                        j15 = j20;
                                                        j10 = jA3;
                                                    }
                                                } else {
                                                    j10 = jA3;
                                                    j15 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jA2;
                                    j15 = j18;
                                }
                                j10 = j12 ^ jA;
                                j15 = j17;
                            }
                        }
                        this.f87256m = j15;
                        return j10;
                    }
                    i10 = iA ^ androidx.work.z0.f65976n;
                    j10 = i10;
                    this.f87256m = j15;
                    return j10;
                }
            }
            return S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        long S() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bK = K();
                j10 |= ((long) (bK & 127)) << i10;
                if ((bK & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int T() throws IOException {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long U() throws IOException {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int V() throws IOException {
            return z.c(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long W() throws IOException {
            return z.d(R());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String X() throws IOException {
            int iO = O();
            if (iO <= 0 || iO > q0()) {
                if (iO == 0) {
                    return "";
                }
                if (iO < 0) {
                    throw InvalidProtocolBufferException.h();
                }
                throw InvalidProtocolBufferException.n();
            }
            byte[] bArr = new byte[iO];
            long j10 = iO;
            s4.p(this.f87256m, bArr, 0L, j10);
            String str = new String(bArr, r1.f86999b);
            this.f87256m += j10;
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public String Y() throws IOException {
            int iO = O();
            if (iO > 0 && iO <= q0()) {
                String strG = t4.g(this.f87252i, (int) (this.f87256m - this.f87254k), iO);
                this.f87256m += (long) iO;
                return strG;
            }
            if (iO == 0) {
                return "";
            }
            if (iO <= 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int Z() throws IOException {
            if (j()) {
                this.f87259p = 0;
                return 0;
            }
            int iO = O();
            this.f87259p = iO;
            if ((iO >>> 3) != 0) {
                return iO;
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void a(final int value) throws InvalidProtocolBufferException {
            if (this.f87259p != value) {
                throw InvalidProtocolBufferException.c();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int a0() throws IOException {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public long b0() throws IOException {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        @Deprecated
        public void c0(final int fieldNumber, final o2.a builder) throws IOException {
            F(fieldNumber, builder, u0.d());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void d0() {
            this.f87257n = this.f87256m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void f(boolean enabled) {
            this.f87260q = enabled;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int g() {
            int i10 = this.f87261r;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int h() {
            return this.f87259p;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean h0(final int tag) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                r0();
                return true;
            }
            if (i10 == 1) {
                l0(8);
                return true;
            }
            if (i10 == 2) {
                l0(O());
                return true;
            }
            if (i10 == 3) {
                j0();
                a(((tag >>> 3) << 3) | 4);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            l0(4);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int i() {
            return (int) (this.f87256m - this.f87257n);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean i0(final int tag, final CodedOutputStream output) throws IOException {
            int i10 = tag & 7;
            if (i10 == 0) {
                long jR = R();
                output.h2(tag);
                output.i2(jR);
                return true;
            }
            if (i10 == 1) {
                long jN = N();
                output.h2(tag);
                output.D1(jN);
                return true;
            }
            if (i10 == 2) {
                u uVarY = y();
                output.h2(tag);
                output.z1(uVarY);
                return true;
            }
            if (i10 == 3) {
                output.h2(tag);
                k0(output);
                int i11 = ((tag >>> 3) << 3) | 4;
                a(i11);
                output.h2(i11);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            int iM = M();
            output.h2(tag);
            output.C1(iM);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean j() throws IOException {
            return this.f87256m == this.f87255l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void l0(final int length) throws IOException {
            if (length >= 0 && length <= q0()) {
                this.f87256m += (long) length;
            } else {
                if (length >= 0) {
                    throw InvalidProtocolBufferException.n();
                }
                throw InvalidProtocolBufferException.h();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public void t(final int oldLimit) {
            this.f87261r = oldLimit;
            p0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public int u(int byteLimit) throws InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i10 = byteLimit + i();
            int i11 = this.f87261r;
            if (i10 > i11) {
                throw InvalidProtocolBufferException.n();
            }
            this.f87261r = i10;
            p0();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public boolean v() throws IOException {
            return R() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public byte[] w() throws IOException {
            return L(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public ByteBuffer x() throws IOException {
            int iO = O();
            if (iO <= 0 || iO > q0()) {
                if (iO == 0) {
                    return r1.f87003f;
                }
                if (iO < 0) {
                    throw InvalidProtocolBufferException.h();
                }
                throw InvalidProtocolBufferException.n();
            }
            if (this.f87253j || !this.f87260q) {
                byte[] bArr = new byte[iO];
                long j10 = iO;
                s4.p(this.f87256m, bArr, 0L, j10);
                this.f87256m += j10;
                return ByteBuffer.wrap(bArr);
            }
            long j11 = this.f87256m;
            long j12 = iO;
            ByteBuffer byteBufferU0 = u0(j11, j11 + j12);
            this.f87256m += j12;
            return byteBufferU0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public u y() throws IOException {
            int iO = O();
            if (iO <= 0 || iO > q0()) {
                if (iO == 0) {
                    return u.f87125f;
                }
                if (iO < 0) {
                    throw InvalidProtocolBufferException.h();
                }
                throw InvalidProtocolBufferException.n();
            }
            if (this.f87253j && this.f87260q) {
                long j10 = this.f87256m;
                long j11 = iO;
                ByteBuffer byteBufferU0 = u0(j10, j10 + j11);
                this.f87256m += j11;
                return u.E0(byteBufferU0);
            }
            byte[] bArr = new byte[iO];
            long j12 = iO;
            s4.p(this.f87256m, bArr, 0L, j12);
            this.f87256m += j12;
            return u.F0(bArr);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.z
        public double z() throws IOException {
            return Double.longBitsToDouble(N());
        }

        private e(ByteBuffer buffer, boolean immutable) {
            super();
            this.f87261r = Integer.MAX_VALUE;
            this.f87252i = buffer;
            long jK = s4.k(buffer);
            this.f87254k = jK;
            this.f87255l = ((long) buffer.limit()) + jK;
            long jPosition = jK + ((long) buffer.position());
            this.f87256m = jPosition;
            this.f87257n = jPosition;
            this.f87253j = immutable;
        }
    }

    public static int P(final int firstByte, final InputStream input) throws IOException {
        if ((firstByte & 128) == 0) {
            return firstByte;
        }
        int i10 = firstByte & 127;
        int i11 = 7;
        while (i11 < 32) {
            int i12 = input.read();
            if (i12 == -1) {
                throw InvalidProtocolBufferException.n();
            }
            i10 |= (i12 & 127) << i11;
            if ((i12 & 128) == 0) {
                return i10;
            }
            i11 += 7;
        }
        while (i11 < 64) {
            int i13 = input.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferException.n();
            }
            if ((i13 & 128) == 0) {
                return i10;
            }
            i11 += 7;
        }
        throw InvalidProtocolBufferException.g();
    }

    static int Q(final InputStream input) throws IOException {
        int i10 = input.read();
        if (i10 != -1) {
            return P(i10, input);
        }
        throw InvalidProtocolBufferException.n();
    }

    public static int c(final int n10) {
        return (-(n10 & 1)) ^ (n10 >>> 1);
    }

    public static long d(final long n10) {
        return (-(n10 & 1)) ^ (n10 >>> 1);
    }

    public static z k(final InputStream input) {
        return l(input, 4096);
    }

    public static z l(final InputStream input, int bufferSize) {
        if (bufferSize <= 0) {
            throw new IllegalArgumentException("bufferSize must be > 0");
        }
        if (input != null) {
            return new d(input, bufferSize);
        }
        byte[] bArr = r1.f87002e;
        return s(bArr, 0, bArr.length, false);
    }

    public static z m(final Iterable<ByteBuffer> input) {
        return !s4.V() ? l(new s1(input), 4096) : n(input, false);
    }

    static z n(final Iterable<ByteBuffer> bufs, final boolean bufferIsImmutable) {
        int i10 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : bufs) {
            iRemaining += byteBuffer.remaining();
            i10 = byteBuffer.hasArray() ? i10 | 1 : byteBuffer.isDirect() ? i10 | 2 : i10 | 4;
        }
        return i10 == 2 ? new c(bufs, iRemaining, bufferIsImmutable) : l(new s1(bufs), 4096);
    }

    public static z o(ByteBuffer buf) {
        return p(buf, false);
    }

    static z p(ByteBuffer buf, boolean bufferIsImmutable) {
        if (buf.hasArray()) {
            return s(buf.array(), buf.position() + buf.arrayOffset(), buf.remaining(), bufferIsImmutable);
        }
        if (buf.isDirect() && s4.V()) {
            return new e(buf, bufferIsImmutable);
        }
        int iRemaining = buf.remaining();
        byte[] bArr = new byte[iRemaining];
        buf.duplicate().get(bArr);
        return s(bArr, 0, iRemaining, true);
    }

    public static z q(final byte[] buf) {
        return s(buf, 0, buf.length, false);
    }

    public static z r(final byte[] buf, final int off, final int len) {
        return s(buf, off, len, false);
    }

    static z s(final byte[] buf, final int off, final int len, final boolean bufferIsImmutable) {
        b bVar = new b(buf, off, len, bufferIsImmutable);
        try {
            bVar.u(len);
            return bVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract int A() throws IOException;

    public abstract int B() throws IOException;

    public abstract long C() throws IOException;

    public abstract float D() throws IOException;

    public abstract <T extends o2> T E(final int fieldNumber, final f3<T> parser, final u0 extensionRegistry) throws IOException;

    public abstract void F(final int fieldNumber, final o2.a builder, final u0 extensionRegistry) throws IOException;

    public abstract int G() throws IOException;

    public abstract long H() throws IOException;

    public abstract <T extends o2> T I(final f3<T> parser, final u0 extensionRegistry) throws IOException;

    public abstract void J(final o2.a builder, final u0 extensionRegistry) throws IOException;

    public abstract byte K() throws IOException;

    public abstract byte[] L(final int size) throws IOException;

    public abstract int M() throws IOException;

    public abstract long N() throws IOException;

    public abstract int O() throws IOException;

    public abstract long R() throws IOException;

    abstract long S() throws IOException;

    public abstract int T() throws IOException;

    public abstract long U() throws IOException;

    public abstract int V() throws IOException;

    public abstract long W() throws IOException;

    public abstract String X() throws IOException;

    public abstract String Y() throws IOException;

    public abstract int Z() throws IOException;

    public abstract void a(final int value) throws InvalidProtocolBufferException;

    public abstract int a0() throws IOException;

    public void b() throws InvalidProtocolBufferException {
        if (this.f87211a >= this.f87212b) {
            throw InvalidProtocolBufferException.j();
        }
    }

    public abstract long b0() throws IOException;

    @Deprecated
    public abstract void c0(final int fieldNumber, final o2.a builder) throws IOException;

    public abstract void d0();

    final void e() {
        this.f87215e = true;
    }

    public final int e0(final int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Recursion limit cannot be negative: ", limit));
        }
        int i10 = this.f87212b;
        this.f87212b = limit;
        return i10;
    }

    public abstract void f(boolean enabled);

    public final int f0(final int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Size limit cannot be negative: ", limit));
        }
        int i10 = this.f87213c;
        this.f87213c = limit;
        return i10;
    }

    public abstract int g();

    final boolean g0() {
        return this.f87215e;
    }

    public abstract int h();

    public abstract boolean h0(final int tag) throws IOException;

    public abstract int i();

    @Deprecated
    public abstract boolean i0(final int tag, final CodedOutputStream output) throws IOException;

    public abstract boolean j() throws IOException;

    public void j0() throws IOException {
        int iZ;
        do {
            iZ = Z();
            if (iZ == 0) {
                return;
            }
            b();
            this.f87211a++;
            this.f87211a--;
        } while (h0(iZ));
    }

    public void k0(CodedOutputStream output) throws IOException {
        int iZ;
        do {
            iZ = Z();
            if (iZ == 0) {
                return;
            }
            b();
            this.f87211a++;
            this.f87211a--;
        } while (i0(iZ, output));
    }

    public abstract void l0(final int size) throws IOException;

    final void m0() {
        this.f87215e = false;
    }

    public abstract void t(final int oldLimit);

    public abstract int u(int byteLimit) throws InvalidProtocolBufferException;

    public abstract boolean v() throws IOException;

    public abstract byte[] w() throws IOException;

    public abstract ByteBuffer x() throws IOException;

    public abstract u y() throws IOException;

    public abstract double z() throws IOException;

    private z() {
        this.f87212b = f87210h;
        this.f87213c = Integer.MAX_VALUE;
        this.f87215e = false;
    }
}