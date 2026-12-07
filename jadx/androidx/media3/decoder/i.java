package androidx.media3.decoder;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.e;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: VideoDecoderOutputBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class i extends e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f50253r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f50254s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f50255t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f50256u = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f50257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f50258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    public ByteBuffer f50259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f50260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f50261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    public m0 f50262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    public ByteBuffer[] f50263k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    public int[] f50264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f50265m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f50266n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f50267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    public ByteBuffer f50268p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e.a<i> f50269q;

    public i(e.a<i> aVar) {
        this.f50269q = aVar;
    }

    private static boolean u(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            return false;
        }
        return i11 <= 0 || i10 < Integer.MAX_VALUE / i11;
    }

    @Override // androidx.media3.decoder.e
    public void p() {
        this.f50269q.a(this);
    }

    public void q(long j10, int i10, @q0 ByteBuffer byteBuffer) {
        this.f50233b = j10;
        this.f50258f = i10;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            this.f50268p = null;
            return;
        }
        e(268435456);
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBuffer2 = this.f50268p;
        if (byteBuffer2 == null || byteBuffer2.capacity() < iLimit) {
            this.f50268p = ByteBuffer.allocate(iLimit);
        } else {
            this.f50268p.clear();
        }
        this.f50268p.put(byteBuffer);
        this.f50268p.flip();
        byteBuffer.position(0);
    }

    public boolean r(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (this.f50263k == null) {
            this.f50263k = new ByteBuffer[3];
        }
        ByteBuffer byteBuffer = this.f50259g;
        if (byteBuffer == null) {
            return false;
        }
        this.f50260h = i11;
        this.f50261i = i12;
        this.f50265m = i15;
        ByteBuffer[] byteBufferArr = this.f50263k;
        int i17 = i13 * i12;
        int i18 = (i12 >> 1) * i14;
        int i19 = i13 * i16;
        byteBuffer.position(i10);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferArr[0] = byteBufferSlice;
        byteBufferSlice.limit(i17);
        byteBuffer.position(i19 + i10);
        ByteBuffer byteBufferSlice2 = byteBuffer.slice();
        byteBufferArr[1] = byteBufferSlice2;
        byteBufferSlice2.limit(i18);
        byteBuffer.position(i19 + ((i16 >> 1) * i14) + i10);
        ByteBuffer byteBufferSlice3 = byteBuffer.slice();
        byteBufferArr[2] = byteBufferSlice3;
        byteBufferSlice3.limit(i18);
        if (this.f50264l == null) {
            this.f50264l = new int[3];
        }
        int[] iArr = this.f50264l;
        iArr[0] = i13;
        iArr[1] = i14;
        iArr[2] = i14;
        return true;
    }

    public void s(int i10, int i11) {
        this.f50260h = i10;
        this.f50261i = i11;
    }

    public boolean t(int i10, int i11, int i12, int i13, int i14) {
        this.f50260h = i10;
        this.f50261i = i11;
        this.f50265m = i14;
        this.f50266n = i12;
        this.f50267o = i13;
        int i15 = (int) ((((long) i11) + 1) / 2);
        if (u(i12, i11) && u(i13, i15)) {
            int i16 = i11 * i12;
            int i17 = i15 * i13;
            int i18 = (i17 * 2) + i16;
            if (u(i17, 2) && i18 >= i16) {
                ByteBuffer byteBuffer = this.f50259g;
                if (byteBuffer == null || byteBuffer.capacity() < i18) {
                    this.f50259g = ByteBuffer.allocateDirect(i18);
                } else {
                    this.f50259g.position(0);
                    this.f50259g.limit(i18);
                }
                if (this.f50263k == null) {
                    this.f50263k = new ByteBuffer[3];
                }
                ByteBuffer byteBuffer2 = this.f50259g;
                ByteBuffer[] byteBufferArr = this.f50263k;
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferArr[0] = byteBufferSlice;
                byteBufferSlice.limit(i16);
                byteBuffer2.position(i16);
                ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
                byteBufferArr[1] = byteBufferSlice2;
                byteBufferSlice2.limit(i17);
                byteBuffer2.position(i16 + i17);
                ByteBuffer byteBufferSlice3 = byteBuffer2.slice();
                byteBufferArr[2] = byteBufferSlice3;
                byteBufferSlice3.limit(i17);
                if (this.f50264l == null) {
                    this.f50264l = new int[3];
                }
                int[] iArr = this.f50264l;
                iArr[0] = i12;
                iArr[1] = i13;
                iArr[2] = i13;
                return true;
            }
        }
        return false;
    }
}