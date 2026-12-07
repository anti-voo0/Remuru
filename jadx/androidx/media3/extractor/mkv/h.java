package androidx.media3.extractor.mkv;

import androidx.media3.extractor.t;
import java.io.IOException;

/* JADX INFO: compiled from: VarintReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f55948d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f55949e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long[] f55950f = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f55951a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55953c;

    public static long a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f55950f[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int c(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f55950f;
            if (i11 >= jArr.length) {
                return -1;
            }
            if ((jArr[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
            i11++;
        }
    }

    public int b() {
        return this.f55953c;
    }

    public long d(t tVar, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f55952b == 0) {
            if (!tVar.e(this.f55951a, 0, 1, z10)) {
                return -1L;
            }
            int iC = c(this.f55951a[0] & 255);
            this.f55953c = iC;
            if (iC == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f55952b = 1;
        }
        int i11 = this.f55953c;
        if (i11 > i10) {
            this.f55952b = 0;
            return -2L;
        }
        if (i11 != 1) {
            tVar.readFully(this.f55951a, 1, i11 - 1);
        }
        this.f55952b = 0;
        return a(this.f55951a, this.f55953c, z11);
    }

    public void e() {
        this.f55952b = 0;
        this.f55953c = 0;
    }
}