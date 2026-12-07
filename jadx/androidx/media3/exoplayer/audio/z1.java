package androidx.media3.exoplayer.audio;

import androidx.datastore.preferences.protobuf.n2;
import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SilenceSkippingAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class z1 extends androidx.media3.common.audio.q {
    public static final long A = 2000000;

    @Deprecated
    public static final long B = 20000;
    private static final int C = 0;
    private static final int D = 1;
    private static final int E = 0;
    private static final int F = 1;
    private static final int G = 2;
    private static final int H = 3;
    private static final int I = 1000;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final float f51195w = 0.2f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f51196x = 10;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final short f51197y = 1024;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final long f51198z = 100000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f51199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final short f51200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f51201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f51202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f51203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f51204n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f51205o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f51206p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f51207q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f51208r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f51209s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f51210t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f51211u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f51212v;

    public z1() {
        this(f51198z, 0.2f, A, 10, f51197y);
    }

    private void A(byte[] bArr, int i10, int i11) {
        com.google.common.base.j0.k(i10 % this.f51204n == 0, "byteOutput size is not aligned to frame size %s", i10);
        y(bArr, i10, i11);
        n(i10).put(bArr, 0, i10).flip();
    }

    private void B(boolean z10) {
        int length;
        int iS;
        int i10 = this.f51211u;
        byte[] bArr = this.f51209s;
        if (i10 == bArr.length || z10) {
            if (this.f51208r == 0) {
                if (z10) {
                    C(i10, 3);
                    length = i10;
                } else {
                    com.google.common.base.j0.g0(i10 >= bArr.length / 2);
                    length = this.f51209s.length / 2;
                    C(length, 0);
                }
                iS = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iS2 = s(length2) + (this.f51209s.length / 2);
                C(iS2, 2);
                iS = iS2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iS = s(length);
                C(iS, 1);
            }
            com.google.common.base.j0.n0(length % this.f51204n == 0, "bytesConsumed is not aligned to frame size: %s", length);
            com.google.common.base.j0.g0(i10 >= iS);
            this.f51211u -= length;
            int i11 = this.f51210t + length;
            this.f51210t = i11;
            this.f51210t = i11 % this.f51209s.length;
            int i12 = this.f51208r;
            int i13 = this.f51204n;
            this.f51208r = (iS / i13) + i12;
            this.f51207q += (long) ((length - iS) / i13);
        }
    }

    private void C(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        com.google.common.base.j0.d(this.f51211u >= i10);
        if (i11 == 2) {
            int i12 = this.f51210t;
            int i13 = this.f51211u;
            int i14 = i12 + i13;
            byte[] bArr = this.f51209s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, (i12 + i13) - i10, this.f51212v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f51212v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f51212v, 0, i15);
                    System.arraycopy(this.f51209s, 0, this.f51212v, i15, length);
                }
            }
        } else {
            int i16 = this.f51210t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f51209s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f51212v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f51212v, 0, length2);
                System.arraycopy(this.f51209s, 0, this.f51212v, length2, i10 - length2);
            }
        }
        com.google.common.base.j0.k(i10 % this.f51204n == 0, "sizeToOutput is not aligned to frame size: %s", i10);
        com.google.common.base.j0.g0(this.f51210t < this.f51209s.length);
        A(this.f51212v, i10, i11);
    }

    private void D(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f51209s.length));
        int iU = u(byteBuffer);
        if (iU == byteBuffer.position()) {
            this.f51206p = 1;
        } else {
            byteBuffer.limit(Math.min(iU, byteBuffer.capacity()));
            z(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void E(byte[] bArr, int i10, int i11) {
        if (i11 >= 32767) {
            bArr[i10] = -1;
            bArr[i10 + 1] = 127;
        } else if (i11 <= -32768) {
            bArr[i10] = 0;
            bArr[i10 + 1] = -128;
        } else {
            bArr[i10] = (byte) (i11 & 255);
            bArr[i10 + 1] = (byte) (i11 >> 8);
        }
    }

    private void G(ByteBuffer byteBuffer) {
        int length;
        int i10;
        com.google.common.base.j0.g0(this.f51210t < this.f51209s.length);
        int iLimit = byteBuffer.limit();
        int iV = v(byteBuffer);
        int iPosition = iV - byteBuffer.position();
        int i11 = this.f51210t;
        int i12 = this.f51211u;
        int i13 = i11 + i12;
        byte[] bArr = this.f51209s;
        if (i13 < bArr.length) {
            length = bArr.length - (i12 + i11);
            i10 = i11 + i12;
        } else {
            int length2 = i12 - (bArr.length - i11);
            length = i11 - length2;
            i10 = length2;
        }
        boolean z10 = iV < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f51209s, i10, iMin);
        int i14 = this.f51211u + iMin;
        this.f51211u = i14;
        com.google.common.base.j0.g0(i14 <= this.f51209s.length);
        boolean z11 = z10 && iPosition < length;
        B(z11);
        if (z11) {
            this.f51206p = 0;
            this.f51208r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int H(byte b10, byte b11) {
        return (b10 << 8) | (b11 & 255);
    }

    private int o(float f10) {
        return p((int) f10);
    }

    private int p(int i10) {
        int i11 = this.f51204n;
        return (i10 / i11) * i11;
    }

    private int q(int i10, int i11) {
        int i12 = this.f51201k;
        return ((((i10 * 1000) * (100 - i12)) / i11) / 1000) + i12;
    }

    private int r(int i10, int i11) {
        return ((((i10 * 1000) / i11) * (this.f51201k - 100)) / 1000) + 100;
    }

    private int s(int i10) {
        int iT = ((t(this.f51203m) - this.f51208r) * this.f51204n) - (this.f51209s.length / 2);
        com.google.common.base.j0.g0(iT >= 0);
        return p((int) Math.min((i10 * this.f51199i) + 0.5f, iT));
    }

    private int t(long j10) {
        return (int) ((j10 * ((long) this.f47754b.f47606a)) / 1000000);
    }

    private int u(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (x(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i10 = this.f51204n;
                return n2.a(iLimit, i10, i10, i10);
            }
        }
        return byteBuffer.position();
    }

    private int v(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (x(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i10 = this.f51204n;
                return (iPosition / i10) * i10;
            }
        }
        return byteBuffer.limit();
    }

    private boolean x(byte b10, byte b11) {
        return Math.abs(H(b10, b11)) > this.f51200j;
    }

    private void y(byte[] bArr, int i10, int i11) {
        if (i11 == 3) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12 += 2) {
            E(bArr, i12, (H(bArr[i12 + 1], bArr[i12]) * (i11 == 0 ? r(i12, i10 - 1) : i11 == 2 ? q(i12, i10 - 1) : this.f51201k)) / 100);
        }
    }

    private void z(ByteBuffer byteBuffer) {
        n(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    public void F(boolean z10) {
        this.f51205o = z10;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i10 = this.f51206p;
            if (i10 == 0) {
                D(byteBuffer);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                G(byteBuffer);
            }
        }
    }

    @Override // androidx.media3.common.audio.q
    protected AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f47608c == 2) {
            return aVar.f47606a == -1 ? AudioProcessor.a.f47605e : aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // androidx.media3.common.audio.q, androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return super.isActive() && this.f51205o;
    }

    @Override // androidx.media3.common.audio.q
    public void k(AudioProcessor.b bVar) {
        if (isActive()) {
            this.f51204n = this.f47754b.f47607b * 2;
            int iP = p(t(this.f51202l) / 2) * 2;
            if (this.f51209s.length != iP) {
                this.f51209s = new byte[iP];
                this.f51212v = new byte[iP];
            }
        }
        this.f51206p = 0;
        this.f51207q = 0L;
        this.f51208r = 0;
        this.f51210t = 0;
        this.f51211u = 0;
    }

    @Override // androidx.media3.common.audio.q
    public void l() {
        if (this.f51211u > 0) {
            B(true);
            this.f51208r = 0;
        }
    }

    @Override // androidx.media3.common.audio.q
    public void m() {
        this.f51205o = false;
        byte[] bArr = androidx.media3.common.util.r1.f48988f;
        this.f51209s = bArr;
        this.f51212v = bArr;
    }

    public long w() {
        return this.f51207q;
    }

    @Deprecated
    public z1(long j10, long j11, short s10) {
        this(j10, j11 / j10, j10, 0, s10);
    }

    public z1(long j10, float f10, long j11, int i10, short s10) {
        boolean z10 = false;
        this.f51208r = 0;
        this.f51210t = 0;
        this.f51211u = 0;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        com.google.common.base.j0.d(z10);
        this.f51202l = j10;
        this.f51199i = f10;
        this.f51203m = j11;
        this.f51201k = i10;
        this.f51200j = s10;
        byte[] bArr = androidx.media3.common.util.r1.f48988f;
        this.f51209s = bArr;
        this.f51212v = bArr;
    }
}