package androidx.media3.exoplayer.source;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.p1;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.extractor.a1;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: SampleDataQueue.java */
/* JADX INFO: loaded from: classes3.dex */
class n1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f53411h = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f53412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f53413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.s0 f53414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f53415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f53416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f53417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f53418g;

    /* JADX INFO: compiled from: SampleDataQueue.java */
    private static final class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f53419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f53420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public androidx.media3.exoplayer.upstream.a f53421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public a f53422d;

        public a(long j10, int i10) {
            d(j10, i10);
        }

        @Override // androidx.media3.exoplayer.upstream.b.a
        public androidx.media3.exoplayer.upstream.a a() {
            androidx.media3.exoplayer.upstream.a aVar = this.f53421c;
            aVar.getClass();
            return aVar;
        }

        public a b() {
            this.f53421c = null;
            a aVar = this.f53422d;
            this.f53422d = null;
            return aVar;
        }

        public void c(androidx.media3.exoplayer.upstream.a aVar, a aVar2) {
            this.f53421c = aVar;
            this.f53422d = aVar2;
        }

        public void d(long j10, int i10) {
            com.google.common.base.j0.g0(this.f53421c == null);
            this.f53419a = j10;
            this.f53420b = j10 + ((long) i10);
        }

        public int e(long j10) {
            return ((int) (j10 - this.f53419a)) + this.f53421c.f54103b;
        }

        @Override // androidx.media3.exoplayer.upstream.b.a
        @androidx.annotation.q0
        public b.a next() {
            a aVar = this.f53422d;
            if (aVar == null || aVar.f53421c == null) {
                return null;
            }
            return aVar;
        }
    }

    public n1(androidx.media3.exoplayer.upstream.b bVar) {
        this.f53412a = bVar;
        int iF = bVar.f();
        this.f53413b = iF;
        this.f53414c = new androidx.media3.common.util.s0(32);
        a aVar = new a(0L, iF);
        this.f53415d = aVar;
        this.f53416e = aVar;
        this.f53417f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f53421c == null) {
            return;
        }
        this.f53412a.b(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j10) {
        while (j10 >= aVar.f53420b) {
            aVar = aVar.f53422d;
        }
        return aVar;
    }

    private void g(int i10) {
        long j10 = this.f53418g + ((long) i10);
        this.f53418g = j10;
        a aVar = this.f53417f;
        if (j10 == aVar.f53420b) {
            this.f53417f = aVar.f53422d;
        }
    }

    private int h(int i10) {
        a aVar = this.f53417f;
        if (aVar.f53421c == null) {
            androidx.media3.exoplayer.upstream.a aVarC = this.f53412a.c();
            a aVar2 = new a(this.f53417f.f53420b, this.f53413b);
            aVar.f53421c = aVarC;
            aVar.f53422d = aVar2;
        }
        return Math.min(i10, (int) (this.f53417f.f53420b - this.f53418g));
    }

    private static a i(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarD = d(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarD.f53420b - j10));
            byteBuffer.put(aVarD.f53421c.f54102a, aVarD.e(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f53420b) {
                aVarD = aVarD.f53422d;
            }
        }
        return aVarD;
    }

    private static a j(a aVar, long j10, byte[] bArr, int i10) {
        a aVarD = d(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarD.f53420b - j10));
            System.arraycopy(aVarD.f53421c.f54102a, aVarD.e(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f53420b) {
                aVarD = aVarD.f53422d;
            }
        }
        return aVarD;
    }

    private static a k(a aVar, DecoderInputBuffer decoderInputBuffer, p1.b bVar, androidx.media3.common.util.s0 s0Var) {
        long j10 = bVar.f53479b;
        int iC0 = 1;
        s0Var.f0(1);
        a aVarJ = j(aVar, j10, s0Var.f(), 1);
        long j11 = j10 + 1;
        byte b10 = s0Var.f()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        androidx.media3.decoder.c cVar = decoderInputBuffer.f50211c;
        byte[] bArr = cVar.f50221a;
        if (bArr == null) {
            cVar.f50221a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j11, cVar.f50221a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            s0Var.f0(2);
            aVarJ2 = j(aVarJ2, j12, s0Var.f(), 2);
            j12 += 2;
            iC0 = s0Var.c0();
        }
        int i11 = iC0;
        int[] iArr = cVar.f50224d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f50225e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            s0Var.f0(i12);
            aVarJ2 = j(aVarJ2, j12, s0Var.f(), i12);
            j12 += (long) i12;
            s0Var.j0(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = s0Var.c0();
                iArr4[i13] = s0Var.Y();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f53478a - ((int) (j12 - bVar.f53479b));
        }
        a1.a aVar2 = bVar.f53480c;
        androidx.media3.common.util.r1.o(aVar2);
        cVar.c(i11, iArr2, iArr4, aVar2.f55100b, cVar.f50221a, aVar2.f55099a, aVar2.f55101c, aVar2.f55102d);
        long j13 = bVar.f53479b;
        int i14 = (int) (j12 - j13);
        bVar.f53479b = j13 + ((long) i14);
        bVar.f53478a -= i14;
        return aVarJ2;
    }

    private static a l(a aVar, DecoderInputBuffer decoderInputBuffer, p1.b bVar, androidx.media3.common.util.s0 s0Var) {
        if (decoderInputBuffer.s()) {
            aVar = k(aVar, decoderInputBuffer, bVar, s0Var);
        }
        if (!decoderInputBuffer.i()) {
            decoderInputBuffer.q(bVar.f53478a);
            return i(aVar, bVar.f53479b, decoderInputBuffer.f50212d, bVar.f53478a);
        }
        s0Var.f0(4);
        a aVarJ = j(aVar, bVar.f53479b, s0Var.f(), 4);
        int iY = s0Var.Y();
        bVar.f53479b += 4;
        bVar.f53478a -= 4;
        decoderInputBuffer.q(iY);
        a aVarI = i(aVarJ, bVar.f53479b, decoderInputBuffer.f50212d, iY);
        bVar.f53479b += (long) iY;
        int i10 = bVar.f53478a - iY;
        bVar.f53478a = i10;
        decoderInputBuffer.u(i10);
        return i(aVarI, bVar.f53479b, decoderInputBuffer.f50215g, bVar.f53478a);
    }

    public void b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f53415d;
            if (j10 < aVar.f53420b) {
                break;
            }
            this.f53412a.d(aVar.f53421c);
            this.f53415d = this.f53415d.b();
        }
        if (this.f53416e.f53419a < aVar.f53419a) {
            this.f53416e = aVar;
        }
    }

    public void c(long j10) {
        com.google.common.base.j0.d(j10 <= this.f53418g);
        this.f53418g = j10;
        if (j10 != 0) {
            a aVar = this.f53415d;
            if (j10 != aVar.f53419a) {
                while (this.f53418g > aVar.f53420b) {
                    aVar = aVar.f53422d;
                }
                a aVar2 = aVar.f53422d;
                aVar2.getClass();
                a(aVar2);
                a aVar3 = new a(aVar.f53420b, this.f53413b);
                aVar.f53422d = aVar3;
                if (this.f53418g == aVar.f53420b) {
                    aVar = aVar3;
                }
                this.f53417f = aVar;
                if (this.f53416e == aVar2) {
                    this.f53416e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f53415d);
        a aVar4 = new a(this.f53418g, this.f53413b);
        this.f53415d = aVar4;
        this.f53416e = aVar4;
        this.f53417f = aVar4;
    }

    public long e() {
        return this.f53418g;
    }

    public void f(DecoderInputBuffer decoderInputBuffer, p1.b bVar) {
        l(this.f53416e, decoderInputBuffer, bVar, this.f53414c);
    }

    public void m(DecoderInputBuffer decoderInputBuffer, p1.b bVar) {
        this.f53416e = l(this.f53416e, decoderInputBuffer, bVar, this.f53414c);
    }

    public void n() {
        a(this.f53415d);
        this.f53415d.d(0L, this.f53413b);
        a aVar = this.f53415d;
        this.f53416e = aVar;
        this.f53417f = aVar;
        this.f53418g = 0L;
        this.f53412a.trim();
    }

    public void o() {
        this.f53416e = this.f53415d;
    }

    public int p(androidx.media3.common.b0 b0Var, int i10, boolean z10) throws IOException {
        int iH = h(i10);
        a aVar = this.f53417f;
        int i11 = b0Var.read(aVar.f53421c.f54102a, aVar.e(this.f53418g), iH);
        if (i11 != -1) {
            g(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(androidx.media3.common.util.s0 s0Var, int i10) {
        while (i10 > 0) {
            int iH = h(i10);
            a aVar = this.f53417f;
            s0Var.w(aVar.f53421c.f54102a, aVar.e(this.f53418g), iH);
            i10 -= iH;
            g(iH);
        }
    }
}