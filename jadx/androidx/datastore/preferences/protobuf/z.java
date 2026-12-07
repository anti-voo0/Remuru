package androidx.datastore.preferences.protobuf;

import androidx.camera.camera2.internal.y4;
import androidx.datastore.preferences.protobuf.i2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f45237f = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f45238g = 100;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f45239h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f45240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f45241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f45242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a0 f45243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45244e;

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class b extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f45245i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f45246j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f45247k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f45248l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f45249m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f45250n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f45251o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f45252p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f45253q;

        private void m0() {
            int i10 = this.f45247k + this.f45248l;
            this.f45247k = i10;
            int i11 = i10 - this.f45250n;
            int i12 = this.f45253q;
            if (i11 <= i12) {
                this.f45248l = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f45248l = i13;
            this.f45247k = i10 - i13;
        }

        private void n0() throws IOException {
            if (this.f45247k - this.f45249m >= 10) {
                o0();
            } else {
                p0();
            }
        }

        private void o0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f45245i;
                int i11 = this.f45249m;
                this.f45249m = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void p0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int A() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long B() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T D(int i10, d3<T> d3Var, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            T tR = d3Var.r(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void E(int i10, i2.a aVar, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            aVar.x6(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int F() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long G() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T H(d3<T> d3Var, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            T tR = d3Var.r(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void I(i2.a aVar, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            aVar.x6(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte J() throws IOException {
            int i10 = this.f45249m;
            if (i10 == this.f45247k) {
                throw InvalidProtocolBufferException.l();
            }
            byte[] bArr = this.f45245i;
            this.f45249m = i10 + 1;
            return bArr[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] K(int i10) throws IOException {
            if (i10 > 0) {
                int i11 = this.f45247k;
                int i12 = this.f45249m;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f45249m = i13;
                    return Arrays.copyOfRange(this.f45245i, i12, i13);
                }
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.l();
            }
            if (i10 == 0) {
                return p1.f45013d;
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int L() throws IOException {
            int i10 = this.f45249m;
            if (this.f45247k - i10 < 4) {
                throw InvalidProtocolBufferException.l();
            }
            byte[] bArr = this.f45245i;
            this.f45249m = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long M() throws IOException {
            int i10 = this.f45249m;
            if (this.f45247k - i10 < 8) {
                throw InvalidProtocolBufferException.l();
            }
            byte[] bArr = this.f45245i;
            this.f45249m = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int N() throws IOException {
            int i10;
            int i11 = this.f45249m;
            int i12 = this.f45247k;
            if (i12 != i11) {
                byte[] bArr = this.f45245i;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f45249m = i13;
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
                    this.f45249m = i14;
                    return i10;
                }
            }
            return (int) R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long Q() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f45249m;
            int i11 = this.f45247k;
            if (i11 != i10) {
                byte[] bArr = this.f45245i;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f45249m = i12;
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
                    this.f45249m = i13;
                    return j10;
                }
            }
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bJ = J();
                j10 |= ((long) (bJ & 127)) << i10;
                if ((bJ & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int S() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long T() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int U() throws IOException {
            return z.b(N());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long V() throws IOException {
            return z.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String W() throws IOException {
            int iN = N();
            if (iN > 0) {
                int i10 = this.f45247k;
                int i11 = this.f45249m;
                if (iN <= i10 - i11) {
                    String str = new String(this.f45245i, i11, iN, p1.f45010a);
                    this.f45249m += iN;
                    return str;
                }
            }
            if (iN == 0) {
                return "";
            }
            if (iN < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String X() throws IOException {
            int iN = N();
            if (iN > 0) {
                int i10 = this.f45247k;
                int i11 = this.f45249m;
                if (iN <= i10 - i11) {
                    String strH = r4.h(this.f45245i, i11, iN);
                    this.f45249m += iN;
                    return strH;
                }
            }
            if (iN == 0) {
                return "";
            }
            if (iN <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Y() throws IOException {
            if (i()) {
                this.f45251o = 0;
                return 0;
            }
            int iN = N();
            this.f45251o = iN;
            if ((iN >>> 3) != 0) {
                return iN;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Z() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f45251o != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long a0() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        @Deprecated
        public void b0(int i10, i2.a aVar) throws IOException {
            E(i10, aVar, s0.d());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void c0() {
            this.f45250n = this.f45249m;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void e(boolean z10) {
            this.f45252p = z10;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int f() {
            int i10 = this.f45253q;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - h();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int g() {
            return this.f45251o;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean g0(int i10) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                n0();
                return true;
            }
            if (i11 == 1) {
                k0(8);
                return true;
            }
            if (i11 == 2) {
                k0(N());
                return true;
            }
            if (i11 == 3) {
                i0();
                a(((i10 >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            k0(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int h() {
            return this.f45249m - this.f45250n;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                long jQ = Q();
                codedOutputStream.h2(i10);
                codedOutputStream.i2(jQ);
                return true;
            }
            if (i11 == 1) {
                long jM = M();
                codedOutputStream.h2(i10);
                codedOutputStream.D1(jM);
                return true;
            }
            if (i11 == 2) {
                w wVarX = x();
                codedOutputStream.h2(i10);
                codedOutputStream.z1(wVarX);
                return true;
            }
            if (i11 == 3) {
                codedOutputStream.h2(i10);
                j0(codedOutputStream);
                int i12 = ((i10 >>> 3) << 3) | 4;
                a(i12);
                codedOutputStream.h2(i12);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            int iL = L();
            codedOutputStream.h2(i10);
            codedOutputStream.C1(iL);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean i() throws IOException {
            return this.f45249m == this.f45247k;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void i0() throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (g0(iY));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void j0(CodedOutputStream codedOutputStream) throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (h0(iY, codedOutputStream));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void k0(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f45247k;
                int i12 = this.f45249m;
                if (i10 <= i11 - i12) {
                    this.f45249m = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw InvalidProtocolBufferException.l();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void s(int i10) {
            this.f45253q = i10;
            m0();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iH = i10 + h();
            int i11 = this.f45253q;
            if (iH > i11) {
                throw InvalidProtocolBufferException.l();
            }
            this.f45253q = iH;
            m0();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean u() throws IOException {
            return Q() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] v() throws IOException {
            return K(N());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public ByteBuffer w() throws IOException {
            int iN = N();
            if (iN > 0) {
                int i10 = this.f45247k;
                int i11 = this.f45249m;
                if (iN <= i10 - i11) {
                    ByteBuffer byteBufferWrap = (this.f45246j || !this.f45252p) ? ByteBuffer.wrap(Arrays.copyOfRange(this.f45245i, i11, i11 + iN)) : ByteBuffer.wrap(this.f45245i, i11, iN).slice();
                    this.f45249m += iN;
                    return byteBufferWrap;
                }
            }
            if (iN == 0) {
                return p1.f45014e;
            }
            if (iN < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public w x() throws IOException {
            int iN = N();
            if (iN > 0) {
                int i10 = this.f45247k;
                int i11 = this.f45249m;
                if (iN <= i10 - i11) {
                    w wVarA0 = (this.f45246j && this.f45252p) ? w.A0(this.f45245i, i11, iN) : w.x(this.f45245i, i11, iN);
                    this.f45249m += iN;
                    return wVarA0;
                }
            }
            return iN == 0 ? w.f45174e : w.z0(K(iN));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int z() throws IOException {
            return N();
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f45253q = Integer.MAX_VALUE;
            this.f45245i = bArr;
            this.f45247k = i11 + i10;
            this.f45249m = i10;
            this.f45250n = i10;
            this.f45246j = z10;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class c extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Iterable<ByteBuffer> f45254i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Iterator<ByteBuffer> f45255j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ByteBuffer f45256k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f45257l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f45258m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f45259n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f45260o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f45261p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f45262q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f45263r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f45264s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f45265t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f45266u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private long f45267v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private long f45268w;

        private long m0() {
            return this.f45268w - this.f45265t;
        }

        private void n0() throws InvalidProtocolBufferException {
            if (!this.f45255j.hasNext()) {
                throw InvalidProtocolBufferException.l();
            }
            t0();
        }

        private void o0(byte[] bArr, int i10, int i11) throws IOException {
            if (i11 < 0 || i11 > q0()) {
                if (i11 > 0) {
                    throw InvalidProtocolBufferException.l();
                }
                if (i11 != 0) {
                    throw InvalidProtocolBufferException.g();
                }
                return;
            }
            int i12 = i11;
            while (i12 > 0) {
                if (m0() == 0) {
                    n0();
                }
                int iMin = Math.min(i12, (int) m0());
                long j10 = iMin;
                q4.n(this.f45265t, bArr, (i11 - i12) + i10, j10);
                i12 -= iMin;
                this.f45265t += j10;
            }
        }

        private void p0() {
            int i10 = this.f45259n + this.f45260o;
            this.f45259n = i10;
            int i11 = i10 - this.f45264s;
            int i12 = this.f45261p;
            if (i11 <= i12) {
                this.f45260o = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f45260o = i13;
            this.f45259n = i10 - i13;
        }

        private int q0() {
            return (int) ((((long) (this.f45259n - this.f45263r)) - this.f45265t) + this.f45266u);
        }

        private void r0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private ByteBuffer s0(int i10, int i11) throws IOException {
            int iPosition = this.f45256k.position();
            int iLimit = this.f45256k.limit();
            try {
                try {
                    this.f45256k.position(i10);
                    this.f45256k.limit(i11);
                    return this.f45256k.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.l();
                }
            } finally {
                this.f45256k.position(iPosition);
                this.f45256k.limit(iLimit);
            }
        }

        private void t0() {
            ByteBuffer next = this.f45255j.next();
            this.f45256k = next;
            this.f45263r += (int) (this.f45265t - this.f45266u);
            long jPosition = next.position();
            this.f45265t = jPosition;
            this.f45266u = jPosition;
            this.f45268w = this.f45256k.limit();
            long jI = q4.i(this.f45256k);
            this.f45267v = jI;
            this.f45265t += jI;
            this.f45266u += jI;
            this.f45268w += jI;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int A() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long B() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T D(int i10, d3<T> d3Var, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            T tR = d3Var.r(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void E(int i10, i2.a aVar, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            aVar.x6(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int F() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long G() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T H(d3<T> d3Var, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            T tR = d3Var.r(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void I(i2.a aVar, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            aVar.x6(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte J() throws IOException {
            if (m0() == 0) {
                n0();
            }
            long j10 = this.f45265t;
            this.f45265t = 1 + j10;
            return q4.y(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] K(int i10) throws IOException {
            if (i10 >= 0) {
                long j10 = i10;
                if (j10 <= m0()) {
                    byte[] bArr = new byte[i10];
                    q4.n(this.f45265t, bArr, 0L, j10);
                    this.f45265t += j10;
                    return bArr;
                }
            }
            if (i10 >= 0 && i10 <= q0()) {
                byte[] bArr2 = new byte[i10];
                o0(bArr2, 0, i10);
                return bArr2;
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.l();
            }
            if (i10 == 0) {
                return p1.f45013d;
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int L() throws IOException {
            if (m0() < 4) {
                return (J() & 255) | ((J() & 255) << 8) | ((J() & 255) << 16) | ((J() & 255) << 24);
            }
            long j10 = this.f45265t;
            this.f45265t = 4 + j10;
            return ((q4.y(j10 + 3) & 255) << 24) | (q4.y(j10) & 255) | ((q4.y(1 + j10) & 255) << 8) | ((q4.y(2 + j10) & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long M() throws IOException {
            char c10;
            long J;
            byte bJ;
            if (m0() >= 8) {
                long j10 = this.f45265t;
                this.f45265t = 8 + j10;
                c10 = '8';
                J = (((long) q4.y(j10)) & 255) | ((((long) q4.y(1 + j10)) & 255) << 8) | ((((long) q4.y(2 + j10)) & 255) << 16) | ((((long) q4.y(3 + j10)) & 255) << 24) | ((((long) q4.y(4 + j10)) & 255) << 32) | ((((long) q4.y(5 + j10)) & 255) << 40) | ((((long) q4.y(6 + j10)) & 255) << 48);
                bJ = q4.y(j10 + 7);
            } else {
                c10 = '8';
                J = (((long) J()) & 255) | ((((long) J()) & 255) << 8) | ((((long) J()) & 255) << 16) | ((((long) J()) & 255) << 24) | ((((long) J()) & 255) << 32) | ((((long) J()) & 255) << 40) | ((((long) J()) & 255) << 48);
                bJ = J();
            }
            return J | ((((long) bJ) & 255) << c10);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int N() throws IOException {
            int i10;
            long j10 = this.f45265t;
            if (this.f45268w != j10) {
                long j11 = j10 + 1;
                byte bY = q4.y(j10);
                if (bY >= 0) {
                    this.f45265t++;
                    return bY;
                }
                if (this.f45268w - this.f45265t >= 10) {
                    long j12 = 2 + j10;
                    int iY = (q4.y(j11) << 7) ^ bY;
                    if (iY < 0) {
                        i10 = iY ^ androidx.work.z0.f65976n;
                    } else {
                        long j13 = 3 + j10;
                        int iY2 = (q4.y(j12) << com.google.common.base.c.f81825p) ^ iY;
                        if (iY2 >= 0) {
                            i10 = iY2 ^ 16256;
                        } else {
                            long j14 = 4 + j10;
                            int iY3 = iY2 ^ (q4.y(j13) << com.google.common.base.c.f81834y);
                            if (iY3 < 0) {
                                i10 = (-2080896) ^ iY3;
                            } else {
                                j13 = 5 + j10;
                                byte bY2 = q4.y(j14);
                                int i11 = (iY3 ^ (bY2 << com.google.common.base.c.F)) ^ 266354560;
                                if (bY2 < 0) {
                                    j14 = 6 + j10;
                                    if (q4.y(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (q4.y(j14) < 0) {
                                            j14 = 8 + j10;
                                            if (q4.y(j13) < 0) {
                                                j13 = 9 + j10;
                                                if (q4.y(j14) < 0) {
                                                    long j15 = j10 + 10;
                                                    if (q4.y(j13) >= 0) {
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
                    this.f45265t = j12;
                    return i10;
                }
            }
            return (int) R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long Q() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13 = this.f45265t;
            if (this.f45268w != j13) {
                long j14 = j13 + 1;
                byte bY = q4.y(j13);
                if (bY >= 0) {
                    this.f45265t++;
                    return bY;
                }
                if (this.f45268w - this.f45265t >= 10) {
                    long j15 = 2 + j13;
                    int iY = (q4.y(j14) << 7) ^ bY;
                    if (iY < 0) {
                        j10 = iY ^ androidx.work.z0.f65976n;
                    } else {
                        long j16 = 3 + j13;
                        int iY2 = (q4.y(j15) << com.google.common.base.c.f81825p) ^ iY;
                        if (iY2 >= 0) {
                            j10 = iY2 ^ 16256;
                            j15 = j16;
                        } else {
                            long j17 = 4 + j13;
                            int iY3 = iY2 ^ (q4.y(j16) << com.google.common.base.c.f81834y);
                            if (iY3 < 0) {
                                j10 = (-2080896) ^ iY3;
                                j15 = j17;
                            } else {
                                long j18 = 5 + j13;
                                long jY = (((long) q4.y(j17)) << 28) ^ ((long) iY3);
                                if (jY >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j19 = 6 + j13;
                                    long jY2 = jY ^ (((long) q4.y(j18)) << 35);
                                    if (jY2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j18 = 7 + j13;
                                        jY = jY2 ^ (((long) q4.y(j19)) << 42);
                                        if (jY >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j13;
                                            jY2 = jY ^ (((long) q4.y(j18)) << 49);
                                            if (jY2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j18 = 9 + j13;
                                                long jY3 = (jY2 ^ (((long) q4.y(j19)) << 56)) ^ 71499008037633920L;
                                                if (jY3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (q4.y(j18) >= 0) {
                                                        j15 = j20;
                                                        j10 = jY3;
                                                    }
                                                } else {
                                                    j10 = jY3;
                                                    j15 = j18;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jY2;
                                    j15 = j19;
                                }
                                j10 = j12 ^ jY;
                                j15 = j18;
                            }
                        }
                    }
                    this.f45265t = j15;
                    return j10;
                }
            }
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bJ = J();
                j10 |= ((long) (bJ & 127)) << i10;
                if ((bJ & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int S() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long T() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int U() throws IOException {
            return z.b(N());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long V() throws IOException {
            return z.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String W() throws IOException {
            int iN = N();
            if (iN > 0) {
                long j10 = iN;
                long j11 = this.f45268w;
                long j12 = this.f45265t;
                if (j10 <= j11 - j12) {
                    byte[] bArr = new byte[iN];
                    q4.n(j12, bArr, 0L, j10);
                    String str = new String(bArr, p1.f45010a);
                    this.f45265t += j10;
                    return str;
                }
            }
            if (iN > 0 && iN <= q0()) {
                byte[] bArr2 = new byte[iN];
                o0(bArr2, 0, iN);
                return new String(bArr2, p1.f45010a);
            }
            if (iN == 0) {
                return "";
            }
            if (iN < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String X() throws IOException {
            int iN = N();
            if (iN > 0) {
                long j10 = iN;
                long j11 = this.f45268w;
                long j12 = this.f45265t;
                if (j10 <= j11 - j12) {
                    String strG = r4.g(this.f45256k, (int) (j12 - this.f45266u), iN);
                    this.f45265t += j10;
                    return strG;
                }
            }
            if (iN >= 0 && iN <= q0()) {
                byte[] bArr = new byte[iN];
                o0(bArr, 0, iN);
                return r4.h(bArr, 0, iN);
            }
            if (iN == 0) {
                return "";
            }
            if (iN <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Y() throws IOException {
            if (i()) {
                this.f45262q = 0;
                return 0;
            }
            int iN = N();
            this.f45262q = iN;
            if ((iN >>> 3) != 0) {
                return iN;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Z() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f45262q != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long a0() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        @Deprecated
        public void b0(int i10, i2.a aVar) throws IOException {
            E(i10, aVar, s0.d());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void c0() {
            this.f45264s = (int) ((((long) this.f45263r) + this.f45265t) - this.f45266u);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void e(boolean z10) {
            this.f45258m = z10;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int f() {
            int i10 = this.f45261p;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - h();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int g() {
            return this.f45262q;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean g0(int i10) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                r0();
                return true;
            }
            if (i11 == 1) {
                k0(8);
                return true;
            }
            if (i11 == 2) {
                k0(N());
                return true;
            }
            if (i11 == 3) {
                i0();
                a(((i10 >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            k0(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int h() {
            return (int) ((((long) (this.f45263r - this.f45264s)) + this.f45265t) - this.f45266u);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                long jQ = Q();
                codedOutputStream.h2(i10);
                codedOutputStream.i2(jQ);
                return true;
            }
            if (i11 == 1) {
                long jM = M();
                codedOutputStream.h2(i10);
                codedOutputStream.D1(jM);
                return true;
            }
            if (i11 == 2) {
                w wVarX = x();
                codedOutputStream.h2(i10);
                codedOutputStream.z1(wVarX);
                return true;
            }
            if (i11 == 3) {
                codedOutputStream.h2(i10);
                j0(codedOutputStream);
                int i12 = ((i10 >>> 3) << 3) | 4;
                a(i12);
                codedOutputStream.h2(i12);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            int iL = L();
            codedOutputStream.h2(i10);
            codedOutputStream.C1(iL);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean i() throws IOException {
            return (((long) this.f45263r) + this.f45265t) - this.f45266u == ((long) this.f45259n);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void i0() throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (g0(iY));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void j0(CodedOutputStream codedOutputStream) throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (h0(iY, codedOutputStream));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void k0(int i10) throws IOException {
            if (i10 < 0 || i10 > (((long) (this.f45259n - this.f45263r)) - this.f45265t) + this.f45266u) {
                if (i10 >= 0) {
                    throw InvalidProtocolBufferException.l();
                }
                throw InvalidProtocolBufferException.g();
            }
            while (i10 > 0) {
                if (m0() == 0) {
                    n0();
                }
                int iMin = Math.min(i10, (int) m0());
                i10 -= iMin;
                this.f45265t += (long) iMin;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void s(int i10) {
            this.f45261p = i10;
            p0();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iH = i10 + h();
            int i11 = this.f45261p;
            if (iH > i11) {
                throw InvalidProtocolBufferException.l();
            }
            this.f45261p = iH;
            p0();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean u() throws IOException {
            return Q() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] v() throws IOException {
            return K(N());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public ByteBuffer w() throws IOException {
            int iN = N();
            if (iN > 0) {
                long j10 = iN;
                if (j10 <= m0()) {
                    if (this.f45257l || !this.f45258m) {
                        byte[] bArr = new byte[iN];
                        q4.n(this.f45265t, bArr, 0L, j10);
                        this.f45265t += j10;
                        return ByteBuffer.wrap(bArr);
                    }
                    long j11 = this.f45265t + j10;
                    this.f45265t = j11;
                    long j12 = this.f45267v;
                    return s0((int) ((j11 - j12) - j10), (int) (j11 - j12));
                }
            }
            if (iN > 0 && iN <= q0()) {
                byte[] bArr2 = new byte[iN];
                o0(bArr2, 0, iN);
                return ByteBuffer.wrap(bArr2);
            }
            if (iN == 0) {
                return p1.f45014e;
            }
            if (iN < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public w x() throws IOException {
            int iN = N();
            if (iN > 0) {
                long j10 = iN;
                long j11 = this.f45268w;
                long j12 = this.f45265t;
                if (j10 <= j11 - j12) {
                    if (this.f45257l && this.f45258m) {
                        int i10 = (int) (j12 - this.f45267v);
                        w wVarY0 = w.y0(s0(i10, iN + i10));
                        this.f45265t += j10;
                        return wVarY0;
                    }
                    byte[] bArr = new byte[iN];
                    q4.n(j12, bArr, 0L, j10);
                    this.f45265t += j10;
                    return w.z0(bArr);
                }
            }
            if (iN > 0 && iN <= q0()) {
                byte[] bArr2 = new byte[iN];
                o0(bArr2, 0, iN);
                return w.z0(bArr2);
            }
            if (iN == 0) {
                return w.f45174e;
            }
            if (iN < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int z() throws IOException {
            return N();
        }

        private c(Iterable<ByteBuffer> iterable, int i10, boolean z10) {
            super();
            this.f45261p = Integer.MAX_VALUE;
            this.f45259n = i10;
            this.f45254i = iterable;
            this.f45255j = iterable.iterator();
            this.f45257l = z10;
            this.f45263r = 0;
            this.f45264s = 0;
            if (i10 != 0) {
                t0();
                return;
            }
            this.f45256k = p1.f45014e;
            this.f45265t = 0L;
            this.f45266u = 0L;
            this.f45268w = 0L;
            this.f45267v = 0L;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class d extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final InputStream f45269i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final byte[] f45270j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f45271k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f45272l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f45273m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f45274n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f45275o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f45276p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private a f45277q;

        /* JADX INFO: compiled from: CodedInputStream.java */
        private interface a {
            void a();
        }

        /* JADX INFO: compiled from: CodedInputStream.java */
        private class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f45278a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private ByteArrayOutputStream f45279b;

            private b() {
                this.f45278a = d.this.f45273m;
            }

            @Override // androidx.datastore.preferences.protobuf.z.d.a
            public void a() {
                if (this.f45279b == null) {
                    this.f45279b = new ByteArrayOutputStream();
                }
                this.f45279b.write(d.this.f45270j, this.f45278a, d.this.f45273m - this.f45278a);
                this.f45278a = 0;
            }

            ByteBuffer b() {
                ByteArrayOutputStream byteArrayOutputStream = this.f45279b;
                if (byteArrayOutputStream == null) {
                    return ByteBuffer.wrap(d.this.f45270j, this.f45278a, d.this.f45273m - this.f45278a);
                }
                byteArrayOutputStream.write(d.this.f45270j, this.f45278a, d.this.f45273m);
                return ByteBuffer.wrap(this.f45279b.toByteArray());
            }
        }

        private w o0(int i10) throws IOException {
            byte[] bArrQ0 = q0(i10);
            if (bArrQ0 != null) {
                return w.w(bArrQ0);
            }
            int i11 = this.f45273m;
            int i12 = this.f45271k;
            int length = i12 - i11;
            this.f45275o += i12;
            this.f45273m = 0;
            this.f45271k = 0;
            List<byte[]> listR0 = r0(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f45270j, i11, bArr, 0, length);
            ArrayList arrayList = (ArrayList) listR0;
            int size = arrayList.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj = arrayList.get(i13);
                i13++;
                byte[] bArr2 = (byte[]) obj;
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return w.z0(bArr);
        }

        private byte[] p0(int i10, boolean z10) throws IOException {
            byte[] bArrQ0 = q0(i10);
            if (bArrQ0 != null) {
                return z10 ? (byte[]) bArrQ0.clone() : bArrQ0;
            }
            int i11 = this.f45273m;
            int i12 = this.f45271k;
            int length = i12 - i11;
            this.f45275o += i12;
            this.f45273m = 0;
            this.f45271k = 0;
            List<byte[]> listR0 = r0(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f45270j, i11, bArr, 0, length);
            ArrayList arrayList = (ArrayList) listR0;
            int size = arrayList.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj = arrayList.get(i13);
                i13++;
                byte[] bArr2 = (byte[]) obj;
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] q0(int i10) throws IOException {
            if (i10 == 0) {
                return p1.f45013d;
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = this.f45275o;
            int i12 = this.f45273m;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f45242c > 0) {
                throw InvalidProtocolBufferException.k();
            }
            int i14 = this.f45276p;
            if (i13 > i14) {
                k0((i14 - i11) - i12);
                throw InvalidProtocolBufferException.l();
            }
            int i15 = this.f45271k - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > this.f45269i.available()) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f45270j, this.f45273m, bArr, 0, i15);
            this.f45275o += this.f45271k;
            this.f45273m = 0;
            this.f45271k = 0;
            while (i15 < i10) {
                int i17 = this.f45269i.read(bArr, i15, i10 - i15);
                if (i17 == -1) {
                    throw InvalidProtocolBufferException.l();
                }
                this.f45275o += i17;
                i15 += i17;
            }
            return bArr;
        }

        private List<byte[]> r0(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f45269i.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw InvalidProtocolBufferException.l();
                    }
                    this.f45275o += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void s0() {
            int i10 = this.f45271k + this.f45272l;
            this.f45271k = i10;
            int i11 = this.f45275o + i10;
            int i12 = this.f45276p;
            if (i11 <= i12) {
                this.f45272l = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f45272l = i13;
            this.f45271k = i10 - i13;
        }

        private void t0(int i10) throws IOException {
            if (y0(i10)) {
                return;
            }
            if (i10 <= (this.f45242c - this.f45275o) - this.f45273m) {
                throw InvalidProtocolBufferException.l();
            }
            throw InvalidProtocolBufferException.k();
        }

        private void u0(int i10) throws IOException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = this.f45275o;
            int i12 = this.f45273m;
            int i13 = i11 + i12 + i10;
            int i14 = this.f45276p;
            if (i13 > i14) {
                k0((i14 - i11) - i12);
                throw InvalidProtocolBufferException.l();
            }
            int i15 = 0;
            if (this.f45277q == null) {
                this.f45275o = i11 + i12;
                int i16 = this.f45271k - i12;
                this.f45271k = 0;
                this.f45273m = 0;
                i15 = i16;
                while (i15 < i10) {
                    try {
                        long j10 = i10 - i15;
                        long jSkip = this.f45269i.skip(j10);
                        if (jSkip < 0 || jSkip > j10) {
                            throw new IllegalStateException(this.f45269i.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                        }
                        if (jSkip == 0) {
                            break;
                        } else {
                            i15 += (int) jSkip;
                        }
                    } finally {
                        this.f45275o += i15;
                        s0();
                    }
                }
            }
            if (i15 >= i10) {
                return;
            }
            int i17 = this.f45271k;
            int i18 = i17 - this.f45273m;
            this.f45273m = i17;
            t0(1);
            while (true) {
                int i19 = i10 - i18;
                int i20 = this.f45271k;
                if (i19 <= i20) {
                    this.f45273m = i19;
                    return;
                } else {
                    i18 += i20;
                    this.f45273m = i20;
                    t0(1);
                }
            }
        }

        private void v0() throws IOException {
            if (this.f45271k - this.f45273m >= 10) {
                w0();
            } else {
                x0();
            }
        }

        private void w0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f45270j;
                int i11 = this.f45273m;
                this.f45273m = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void x0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean y0(int i10) throws IOException {
            int i11 = this.f45273m;
            if (i11 + i10 <= this.f45271k) {
                throw new IllegalStateException(y4.a("refillBuffer() called when ", i10, " bytes were already available in buffer"));
            }
            int i12 = this.f45242c;
            int i13 = this.f45275o;
            if (i10 > (i12 - i13) - i11 || i13 + i11 + i10 > this.f45276p) {
                return false;
            }
            a aVar = this.f45277q;
            if (aVar != null) {
                aVar.a();
            }
            int i14 = this.f45273m;
            if (i14 > 0) {
                int i15 = this.f45271k;
                if (i15 > i14) {
                    byte[] bArr = this.f45270j;
                    System.arraycopy(bArr, i14, bArr, 0, i15 - i14);
                }
                this.f45275o += i14;
                this.f45271k -= i14;
                this.f45273m = 0;
            }
            InputStream inputStream = this.f45269i;
            byte[] bArr2 = this.f45270j;
            int i16 = this.f45271k;
            int i17 = inputStream.read(bArr2, i16, Math.min(bArr2.length - i16, (this.f45242c - this.f45275o) - i16));
            if (i17 == 0 || i17 < -1 || i17 > this.f45270j.length) {
                throw new IllegalStateException(this.f45269i.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
            }
            if (i17 <= 0) {
                return false;
            }
            this.f45271k += i17;
            s0();
            if (this.f45271k >= i10) {
                return true;
            }
            return y0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int A() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long B() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T D(int i10, d3<T> d3Var, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            T tR = d3Var.r(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void E(int i10, i2.a aVar, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            aVar.x6(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int F() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long G() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T H(d3<T> d3Var, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            T tR = d3Var.r(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void I(i2.a aVar, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            aVar.x6(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte J() throws IOException {
            if (this.f45273m == this.f45271k) {
                t0(1);
            }
            byte[] bArr = this.f45270j;
            int i10 = this.f45273m;
            this.f45273m = i10 + 1;
            return bArr[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] K(int i10) throws IOException {
            int i11 = this.f45273m;
            if (i10 > this.f45271k - i11 || i10 <= 0) {
                return p0(i10, false);
            }
            int i12 = i10 + i11;
            this.f45273m = i12;
            return Arrays.copyOfRange(this.f45270j, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int L() throws IOException {
            int i10 = this.f45273m;
            if (this.f45271k - i10 < 4) {
                t0(4);
                i10 = this.f45273m;
            }
            byte[] bArr = this.f45270j;
            this.f45273m = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long M() throws IOException {
            int i10 = this.f45273m;
            if (this.f45271k - i10 < 8) {
                t0(8);
                i10 = this.f45273m;
            }
            byte[] bArr = this.f45270j;
            this.f45273m = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int N() throws IOException {
            int i10;
            int i11 = this.f45273m;
            int i12 = this.f45271k;
            if (i12 != i11) {
                byte[] bArr = this.f45270j;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f45273m = i13;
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
                    this.f45273m = i14;
                    return i10;
                }
            }
            return (int) R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long Q() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f45273m;
            int i11 = this.f45271k;
            if (i11 != i10) {
                byte[] bArr = this.f45270j;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f45273m = i12;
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
                    this.f45273m = i13;
                    return j10;
                }
            }
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bJ = J();
                j10 |= ((long) (bJ & 127)) << i10;
                if ((bJ & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int S() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long T() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int U() throws IOException {
            return z.b(N());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long V() throws IOException {
            return z.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String W() throws IOException {
            int iN = N();
            if (iN > 0) {
                int i10 = this.f45271k;
                int i11 = this.f45273m;
                if (iN <= i10 - i11) {
                    String str = new String(this.f45270j, i11, iN, p1.f45010a);
                    this.f45273m += iN;
                    return str;
                }
            }
            if (iN == 0) {
                return "";
            }
            if (iN > this.f45271k) {
                return new String(p0(iN, false), p1.f45010a);
            }
            t0(iN);
            String str2 = new String(this.f45270j, this.f45273m, iN, p1.f45010a);
            this.f45273m += iN;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String X() throws IOException {
            byte[] bArrP0;
            int iN = N();
            int i10 = this.f45273m;
            int i11 = this.f45271k;
            if (iN <= i11 - i10 && iN > 0) {
                bArrP0 = this.f45270j;
                this.f45273m = i10 + iN;
            } else {
                if (iN == 0) {
                    return "";
                }
                i10 = 0;
                if (iN <= i11) {
                    t0(iN);
                    bArrP0 = this.f45270j;
                    this.f45273m = iN;
                } else {
                    bArrP0 = p0(iN, false);
                }
            }
            return r4.h(bArrP0, i10, iN);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Y() throws IOException {
            if (i()) {
                this.f45274n = 0;
                return 0;
            }
            int iN = N();
            this.f45274n = iN;
            if ((iN >>> 3) != 0) {
                return iN;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Z() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f45274n != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long a0() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        @Deprecated
        public void b0(int i10, i2.a aVar) throws IOException {
            E(i10, aVar, s0.d());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void c0() {
            this.f45275o = -this.f45273m;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void e(boolean z10) {
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int f() {
            int i10 = this.f45276p;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - (this.f45275o + this.f45273m);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int g() {
            return this.f45274n;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean g0(int i10) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                v0();
                return true;
            }
            if (i11 == 1) {
                k0(8);
                return true;
            }
            if (i11 == 2) {
                k0(N());
                return true;
            }
            if (i11 == 3) {
                i0();
                a(((i10 >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            k0(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int h() {
            return this.f45275o + this.f45273m;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                long jQ = Q();
                codedOutputStream.h2(i10);
                codedOutputStream.i2(jQ);
                return true;
            }
            if (i11 == 1) {
                long jM = M();
                codedOutputStream.h2(i10);
                codedOutputStream.D1(jM);
                return true;
            }
            if (i11 == 2) {
                w wVarX = x();
                codedOutputStream.h2(i10);
                codedOutputStream.z1(wVarX);
                return true;
            }
            if (i11 == 3) {
                codedOutputStream.h2(i10);
                j0(codedOutputStream);
                int i12 = ((i10 >>> 3) << 3) | 4;
                a(i12);
                codedOutputStream.h2(i12);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            int iL = L();
            codedOutputStream.h2(i10);
            codedOutputStream.C1(iL);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean i() throws IOException {
            return this.f45273m == this.f45271k && !y0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void i0() throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (g0(iY));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void j0(CodedOutputStream codedOutputStream) throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (h0(iY, codedOutputStream));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void k0(int i10) throws IOException {
            int i11 = this.f45271k;
            int i12 = this.f45273m;
            if (i10 > i11 - i12 || i10 < 0) {
                u0(i10);
            } else {
                this.f45273m = i12 + i10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void s(int i10) {
            this.f45276p = i10;
            s0();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i11 = this.f45275o + this.f45273m + i10;
            int i12 = this.f45276p;
            if (i11 > i12) {
                throw InvalidProtocolBufferException.l();
            }
            this.f45276p = i11;
            s0();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean u() throws IOException {
            return Q() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] v() throws IOException {
            int iN = N();
            int i10 = this.f45271k;
            int i11 = this.f45273m;
            if (iN > i10 - i11 || iN <= 0) {
                return p0(iN, false);
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f45270j, i11, i11 + iN);
            this.f45273m += iN;
            return bArrCopyOfRange;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public ByteBuffer w() throws IOException {
            int iN = N();
            int i10 = this.f45271k;
            int i11 = this.f45273m;
            if (iN > i10 - i11 || iN <= 0) {
                return iN == 0 ? p1.f45014e : ByteBuffer.wrap(p0(iN, true));
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.f45270j, i11, i11 + iN));
            this.f45273m += iN;
            return byteBufferWrap;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public w x() throws IOException {
            int iN = N();
            int i10 = this.f45271k;
            int i11 = this.f45273m;
            if (iN > i10 - i11 || iN <= 0) {
                return iN == 0 ? w.f45174e : o0(iN);
            }
            w wVarX = w.x(this.f45270j, i11, iN);
            this.f45273m += iN;
            return wVarX;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int z() throws IOException {
            return N();
        }

        private d(InputStream inputStream, int i10) {
            super();
            this.f45276p = Integer.MAX_VALUE;
            this.f45277q = null;
            p1.e(inputStream, "input");
            this.f45269i = inputStream;
            this.f45270j = new byte[i10];
            this.f45271k = 0;
            this.f45273m = 0;
            this.f45275o = 0;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class e extends z {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ByteBuffer f45281i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f45282j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f45283k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f45284l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f45285m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f45286n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f45287o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f45288p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f45289q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f45290r;

        private int m0(long j10) {
            return (int) (j10 - this.f45283k);
        }

        static boolean n0() {
            return q4.T();
        }

        private void o0() {
            long j10 = this.f45284l + ((long) this.f45287o);
            this.f45284l = j10;
            int i10 = (int) (j10 - this.f45286n);
            int i11 = this.f45290r;
            if (i10 <= i11) {
                this.f45287o = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f45287o = i12;
            this.f45284l = j10 - ((long) i12);
        }

        private int p0() {
            return (int) (this.f45284l - this.f45285m);
        }

        private void q0() throws IOException {
            if (p0() >= 10) {
                r0();
            } else {
                s0();
            }
        }

        private void r0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.f45285m;
                this.f45285m = 1 + j10;
                if (q4.y(j10) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void s0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private ByteBuffer t0(long j10, long j11) throws IOException {
            int iPosition = this.f45281i.position();
            int iLimit = this.f45281i.limit();
            try {
                try {
                    this.f45281i.position((int) (j10 - this.f45283k));
                    this.f45281i.limit((int) (j11 - this.f45283k));
                    return this.f45281i.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.l();
                }
            } finally {
                this.f45281i.position(iPosition);
                this.f45281i.limit(iLimit);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int A() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long B() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public float C() throws IOException {
            return Float.intBitsToFloat(L());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T D(int i10, d3<T> d3Var, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            T tR = d3Var.r(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void E(int i10, i2.a aVar, s0 s0Var) throws IOException {
            int i11 = this.f45240a;
            if (i11 >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            this.f45240a = i11 + 1;
            aVar.x6(this, s0Var);
            a((i10 << 3) | 4);
            this.f45240a--;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int F() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long G() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public <T extends i2> T H(d3<T> d3Var, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            T tR = d3Var.r(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
            return tR;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void I(i2.a aVar, s0 s0Var) throws IOException {
            int iN = N();
            if (this.f45240a >= this.f45241b) {
                throw InvalidProtocolBufferException.i();
            }
            int iT = t(iN);
            this.f45240a++;
            aVar.x6(this, s0Var);
            a(0);
            this.f45240a--;
            s(iT);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte J() throws IOException {
            long j10 = this.f45285m;
            if (j10 == this.f45284l) {
                throw InvalidProtocolBufferException.l();
            }
            this.f45285m = 1 + j10;
            return q4.y(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] K(int i10) throws IOException {
            if (i10 < 0 || i10 > p0()) {
                if (i10 > 0) {
                    throw InvalidProtocolBufferException.l();
                }
                if (i10 == 0) {
                    return p1.f45013d;
                }
                throw InvalidProtocolBufferException.g();
            }
            byte[] bArr = new byte[i10];
            long j10 = this.f45285m;
            long j11 = i10;
            t0(j10, j10 + j11).get(bArr);
            this.f45285m += j11;
            return bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int L() throws IOException {
            long j10 = this.f45285m;
            if (this.f45284l - j10 < 4) {
                throw InvalidProtocolBufferException.l();
            }
            this.f45285m = 4 + j10;
            return ((q4.y(j10 + 3) & 255) << 24) | (q4.y(j10) & 255) | ((q4.y(1 + j10) & 255) << 8) | ((q4.y(2 + j10) & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long M() throws IOException {
            long j10 = this.f45285m;
            if (this.f45284l - j10 < 8) {
                throw InvalidProtocolBufferException.l();
            }
            this.f45285m = 8 + j10;
            return ((((long) q4.y(j10 + 7)) & 255) << 56) | (((long) q4.y(j10)) & 255) | ((((long) q4.y(1 + j10)) & 255) << 8) | ((((long) q4.y(2 + j10)) & 255) << 16) | ((((long) q4.y(3 + j10)) & 255) << 24) | ((((long) q4.y(4 + j10)) & 255) << 32) | ((((long) q4.y(5 + j10)) & 255) << 40) | ((((long) q4.y(6 + j10)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (androidx.datastore.preferences.protobuf.q4.y(r3) < 0) goto L34;
         */
        @Override // androidx.datastore.preferences.protobuf.z
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int N() throws IOException {
            int i10;
            long j10 = this.f45285m;
            if (this.f45284l != j10) {
                long j11 = 1 + j10;
                byte bY = q4.y(j10);
                if (bY >= 0) {
                    this.f45285m = j11;
                    return bY;
                }
                if (this.f45284l - j11 >= 9) {
                    long j12 = 2 + j10;
                    int iY = (q4.y(j11) << 7) ^ bY;
                    if (iY < 0) {
                        i10 = iY ^ androidx.work.z0.f65976n;
                    } else {
                        long j13 = 3 + j10;
                        int iY2 = iY ^ (q4.y(j12) << com.google.common.base.c.f81825p);
                        if (iY2 >= 0) {
                            i10 = iY2 ^ 16256;
                        } else {
                            j12 = 4 + j10;
                            int iY3 = iY2 ^ (q4.y(j13) << com.google.common.base.c.f81834y);
                            if (iY3 < 0) {
                                i10 = (-2080896) ^ iY3;
                            } else {
                                j13 = 5 + j10;
                                byte bY2 = q4.y(j12);
                                int i11 = (iY3 ^ (bY2 << com.google.common.base.c.F)) ^ 266354560;
                                if (bY2 < 0) {
                                    j12 = 6 + j10;
                                    if (q4.y(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (q4.y(j12) < 0) {
                                            j12 = 8 + j10;
                                            if (q4.y(j13) < 0) {
                                                j13 = j10 + 9;
                                                if (q4.y(j12) < 0) {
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
                    this.f45285m = j12;
                    return i10;
                }
            }
            return (int) R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long Q() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.f45285m;
            if (this.f45284l != j13) {
                long j14 = 1 + j13;
                byte bY = q4.y(j13);
                if (bY >= 0) {
                    this.f45285m = j14;
                    return bY;
                }
                if (this.f45284l - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iY = (q4.y(j14) << 7) ^ bY;
                    if (iY >= 0) {
                        long j16 = 3 + j13;
                        int iY2 = iY ^ (q4.y(j15) << com.google.common.base.c.f81825p);
                        if (iY2 >= 0) {
                            j10 = iY2 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iY3 = iY2 ^ (q4.y(j16) << com.google.common.base.c.f81834y);
                            if (iY3 < 0) {
                                i10 = (-2080896) ^ iY3;
                            } else {
                                long j17 = 5 + j13;
                                long jY = ((long) iY3) ^ (((long) q4.y(j15)) << 28);
                                if (jY >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jY2 = jY ^ (((long) q4.y(j17)) << 35);
                                    if (jY2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jY = jY2 ^ (((long) q4.y(j18)) << 42);
                                        if (jY >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jY2 = jY ^ (((long) q4.y(j17)) << 49);
                                            if (jY2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = j13 + 9;
                                                long jY3 = (jY2 ^ (((long) q4.y(j18)) << 56)) ^ 71499008037633920L;
                                                if (jY3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (q4.y(j19) >= 0) {
                                                        j15 = j20;
                                                        j10 = jY3;
                                                    }
                                                } else {
                                                    j10 = jY3;
                                                    j15 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jY2;
                                    j15 = j18;
                                }
                                j10 = j12 ^ jY;
                                j15 = j17;
                            }
                        }
                        this.f45285m = j15;
                        return j10;
                    }
                    i10 = iY ^ androidx.work.z0.f65976n;
                    j10 = i10;
                    this.f45285m = j15;
                    return j10;
                }
            }
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        long R() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bJ = J();
                j10 |= ((long) (bJ & 127)) << i10;
                if ((bJ & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int S() throws IOException {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long T() throws IOException {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int U() throws IOException {
            return z.b(N());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long V() throws IOException {
            return z.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String W() throws IOException {
            int iN = N();
            if (iN <= 0 || iN > p0()) {
                if (iN == 0) {
                    return "";
                }
                if (iN < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.l();
            }
            byte[] bArr = new byte[iN];
            long j10 = iN;
            q4.n(this.f45285m, bArr, 0L, j10);
            String str = new String(bArr, p1.f45010a);
            this.f45285m += j10;
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public String X() throws IOException {
            int iN = N();
            if (iN > 0 && iN <= p0()) {
                String strG = r4.g(this.f45281i, (int) (this.f45285m - this.f45283k), iN);
                this.f45285m += (long) iN;
                return strG;
            }
            if (iN == 0) {
                return "";
            }
            if (iN <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.l();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Y() throws IOException {
            if (i()) {
                this.f45288p = 0;
                return 0;
            }
            int iN = N();
            this.f45288p = iN;
            if ((iN >>> 3) != 0) {
                return iN;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int Z() throws IOException {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void a(int i10) throws InvalidProtocolBufferException {
            if (this.f45288p != i10) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public long a0() throws IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        @Deprecated
        public void b0(int i10, i2.a aVar) throws IOException {
            E(i10, aVar, s0.d());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void c0() {
            this.f45286n = this.f45285m;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void e(boolean z10) {
            this.f45289q = z10;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int f() {
            int i10 = this.f45290r;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - h();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int g() {
            return this.f45288p;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean g0(int i10) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                q0();
                return true;
            }
            if (i11 == 1) {
                k0(8);
                return true;
            }
            if (i11 == 2) {
                k0(N());
                return true;
            }
            if (i11 == 3) {
                i0();
                a(((i10 >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            k0(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int h() {
            return (int) (this.f45285m - this.f45286n);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int i11 = i10 & 7;
            if (i11 == 0) {
                long jQ = Q();
                codedOutputStream.h2(i10);
                codedOutputStream.i2(jQ);
                return true;
            }
            if (i11 == 1) {
                long jM = M();
                codedOutputStream.h2(i10);
                codedOutputStream.D1(jM);
                return true;
            }
            if (i11 == 2) {
                w wVarX = x();
                codedOutputStream.h2(i10);
                codedOutputStream.z1(wVarX);
                return true;
            }
            if (i11 == 3) {
                codedOutputStream.h2(i10);
                j0(codedOutputStream);
                int i12 = ((i10 >>> 3) << 3) | 4;
                a(i12);
                codedOutputStream.h2(i12);
                return true;
            }
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            int iL = L();
            codedOutputStream.h2(i10);
            codedOutputStream.C1(iL);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean i() throws IOException {
            return this.f45285m == this.f45284l;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void i0() throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (g0(iY));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void j0(CodedOutputStream codedOutputStream) throws IOException {
            int iY;
            do {
                iY = Y();
                if (iY == 0) {
                    return;
                }
            } while (h0(iY, codedOutputStream));
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void k0(int i10) throws IOException {
            if (i10 >= 0 && i10 <= p0()) {
                this.f45285m += (long) i10;
            } else {
                if (i10 >= 0) {
                    throw InvalidProtocolBufferException.l();
                }
                throw InvalidProtocolBufferException.g();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public void s(int i10) {
            this.f45290r = i10;
            o0();
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int t(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int iH = i10 + h();
            int i11 = this.f45290r;
            if (iH > i11) {
                throw InvalidProtocolBufferException.l();
            }
            this.f45290r = iH;
            o0();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public boolean u() throws IOException {
            return Q() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public byte[] v() throws IOException {
            return K(N());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public ByteBuffer w() throws IOException {
            int iN = N();
            if (iN <= 0 || iN > p0()) {
                if (iN == 0) {
                    return p1.f45014e;
                }
                if (iN < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.l();
            }
            if (this.f45282j || !this.f45289q) {
                byte[] bArr = new byte[iN];
                long j10 = iN;
                q4.n(this.f45285m, bArr, 0L, j10);
                this.f45285m += j10;
                return ByteBuffer.wrap(bArr);
            }
            long j11 = this.f45285m;
            long j12 = iN;
            ByteBuffer byteBufferT0 = t0(j11, j11 + j12);
            this.f45285m += j12;
            return byteBufferT0;
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public w x() throws IOException {
            int iN = N();
            if (iN <= 0 || iN > p0()) {
                if (iN == 0) {
                    return w.f45174e;
                }
                if (iN < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                throw InvalidProtocolBufferException.l();
            }
            if (this.f45282j && this.f45289q) {
                long j10 = this.f45285m;
                long j11 = iN;
                ByteBuffer byteBufferT0 = t0(j10, j10 + j11);
                this.f45285m += j11;
                return w.y0(byteBufferT0);
            }
            byte[] bArr = new byte[iN];
            long j12 = iN;
            q4.n(this.f45285m, bArr, 0L, j12);
            this.f45285m += j12;
            return w.z0(bArr);
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public double y() throws IOException {
            return Double.longBitsToDouble(M());
        }

        @Override // androidx.datastore.preferences.protobuf.z
        public int z() throws IOException {
            return N();
        }

        private e(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.f45290r = Integer.MAX_VALUE;
            this.f45281i = byteBuffer;
            long jI = q4.i(byteBuffer);
            this.f45283k = jI;
            this.f45284l = ((long) byteBuffer.limit()) + jI;
            long jPosition = jI + ((long) byteBuffer.position());
            this.f45285m = jPosition;
            this.f45286n = jPosition;
            this.f45282j = z10;
        }
    }

    public static int O(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferException.l();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException.l();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw InvalidProtocolBufferException.f();
    }

    static int P(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        if (i10 != -1) {
            return O(i10, inputStream);
        }
        throw InvalidProtocolBufferException.l();
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static z j(InputStream inputStream) {
        return k(inputStream, 4096);
    }

    public static z k(InputStream inputStream, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("bufferSize must be > 0");
        }
        if (inputStream != null) {
            return new d(inputStream, i10);
        }
        byte[] bArr = p1.f45013d;
        return r(bArr, 0, bArr.length, false);
    }

    public static z l(Iterable<ByteBuffer> iterable) {
        return !q4.T() ? k(new q1(iterable), 4096) : m(iterable, false);
    }

    static z m(Iterable<ByteBuffer> iterable, boolean z10) {
        int i10 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : iterable) {
            iRemaining += byteBuffer.remaining();
            i10 = byteBuffer.hasArray() ? i10 | 1 : byteBuffer.isDirect() ? i10 | 2 : i10 | 4;
        }
        return i10 == 2 ? new c(iterable, iRemaining, z10) : k(new q1(iterable), 4096);
    }

    public static z n(ByteBuffer byteBuffer) {
        return o(byteBuffer, false);
    }

    static z o(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return r(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && q4.T()) {
            return new e(byteBuffer, z10);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return r(bArr, 0, iRemaining, true);
    }

    public static z p(byte[] bArr) {
        return r(bArr, 0, bArr.length, false);
    }

    public static z q(byte[] bArr, int i10, int i11) {
        return r(bArr, i10, i11, false);
    }

    static z r(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.t(i11);
            return bVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract int A() throws IOException;

    public abstract long B() throws IOException;

    public abstract float C() throws IOException;

    public abstract <T extends i2> T D(int i10, d3<T> d3Var, s0 s0Var) throws IOException;

    public abstract void E(int i10, i2.a aVar, s0 s0Var) throws IOException;

    public abstract int F() throws IOException;

    public abstract long G() throws IOException;

    public abstract <T extends i2> T H(d3<T> d3Var, s0 s0Var) throws IOException;

    public abstract void I(i2.a aVar, s0 s0Var) throws IOException;

    public abstract byte J() throws IOException;

    public abstract byte[] K(int i10) throws IOException;

    public abstract int L() throws IOException;

    public abstract long M() throws IOException;

    public abstract int N() throws IOException;

    public abstract long Q() throws IOException;

    abstract long R() throws IOException;

    public abstract int S() throws IOException;

    public abstract long T() throws IOException;

    public abstract int U() throws IOException;

    public abstract long V() throws IOException;

    public abstract String W() throws IOException;

    public abstract String X() throws IOException;

    public abstract int Y() throws IOException;

    public abstract int Z() throws IOException;

    public abstract void a(int i10) throws InvalidProtocolBufferException;

    public abstract long a0() throws IOException;

    @Deprecated
    public abstract void b0(int i10, i2.a aVar) throws IOException;

    public abstract void c0();

    final void d() {
        this.f45244e = true;
    }

    public final int d0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Recursion limit cannot be negative: ", i10));
        }
        int i11 = this.f45241b;
        this.f45241b = i10;
        return i11;
    }

    public abstract void e(boolean z10);

    public final int e0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Size limit cannot be negative: ", i10));
        }
        int i11 = this.f45242c;
        this.f45242c = i10;
        return i11;
    }

    public abstract int f();

    final boolean f0() {
        return this.f45244e;
    }

    public abstract int g();

    public abstract boolean g0(int i10) throws IOException;

    public abstract int h();

    @Deprecated
    public abstract boolean h0(int i10, CodedOutputStream codedOutputStream) throws IOException;

    public abstract boolean i() throws IOException;

    public abstract void i0() throws IOException;

    public abstract void j0(CodedOutputStream codedOutputStream) throws IOException;

    public abstract void k0(int i10) throws IOException;

    final void l0() {
        this.f45244e = false;
    }

    public abstract void s(int i10);

    public abstract int t(int i10) throws InvalidProtocolBufferException;

    public abstract boolean u() throws IOException;

    public abstract byte[] v() throws IOException;

    public abstract ByteBuffer w() throws IOException;

    public abstract w x() throws IOException;

    public abstract double y() throws IOException;

    public abstract int z() throws IOException;

    private z() {
        this.f45241b = 100;
        this.f45242c = Integer.MAX_VALUE;
        this.f45244e = false;
    }
}