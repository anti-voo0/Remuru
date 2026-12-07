package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultExtractorInput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class k implements t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f55540i = 65536;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f55541j = 524288;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f55542k = 4096;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.b0 f55544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f55545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f55546e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55549h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f55547f = new byte[65536];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f55543b = new byte[4096];

    static {
        androidx.media3.common.e1.a("media3.extractor");
    }

    public k(androidx.media3.common.b0 b0Var, long j10, long j11) {
        this.f55544c = b0Var;
        this.f55546e = j10;
        this.f55545d = j11;
    }

    private void A(int i10) {
        int i11 = this.f55549h - i10;
        this.f55549h = i11;
        this.f55548g = 0;
        byte[] bArr = this.f55547f;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f55547f = bArr2;
    }

    private void u(int i10) {
        if (i10 != -1) {
            this.f55546e += (long) i10;
        }
    }

    private void v(int i10) {
        int i11 = this.f55548g + i10;
        byte[] bArr = this.f55547f;
        if (i11 > bArr.length) {
            this.f55547f = Arrays.copyOf(this.f55547f, r1.x(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int x(byte[] bArr, int i10, int i11) {
        int i12 = this.f55549h;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f55547f, 0, bArr, i10, iMin);
        A(iMin);
        return iMin;
    }

    private int y(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f55544c.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    private int z(int i10) {
        int iMin = Math.min(this.f55549h, i10);
        A(iMin);
        return iMin;
    }

    @Override // androidx.media3.extractor.t
    public int c(int i10) throws IOException {
        int iZ = z(i10);
        if (iZ == 0) {
            byte[] bArr = this.f55543b;
            iZ = y(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        u(iZ);
        return iZ;
    }

    @Override // androidx.media3.extractor.t
    public boolean d(int i10, boolean z10) throws IOException {
        int iZ = z(i10);
        while (iZ < i10 && iZ != -1) {
            iZ = y(this.f55543b, -iZ, Math.min(i10, this.f55543b.length + iZ), iZ, z10);
        }
        u(iZ);
        return iZ != -1;
    }

    @Override // androidx.media3.extractor.t
    public boolean e(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iX = x(bArr, i10, i11);
        while (iX < i11 && iX != -1) {
            iX = y(bArr, i10, i11, iX, z10);
        }
        u(iX);
        return iX != -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // androidx.media3.extractor.t
    public <E extends Throwable> void g(long j10, E e10) throws Throwable {
        com.google.common.base.j0.d(j10 >= 0);
        this.f55546e = j10;
        throw e10;
    }

    @Override // androidx.media3.extractor.t
    public long getLength() {
        return this.f55545d;
    }

    @Override // androidx.media3.extractor.t
    public long getPosition() {
        return this.f55546e;
    }

    @Override // androidx.media3.extractor.t
    public int h(byte[] bArr, int i10, int i11) throws IOException {
        k kVar;
        int iMin;
        v(i11);
        int i12 = this.f55549h;
        int i13 = this.f55548g;
        int i14 = i12 - i13;
        if (i14 == 0) {
            kVar = this;
            iMin = kVar.y(this.f55547f, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            kVar.f55549h += iMin;
        } else {
            kVar = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(kVar.f55547f, kVar.f55548g, bArr, i10, iMin);
        kVar.f55548g += iMin;
        return iMin;
    }

    @Override // androidx.media3.extractor.t
    public void j(byte[] bArr, int i10, int i11) throws IOException {
        n(bArr, i10, i11, false);
    }

    @Override // androidx.media3.extractor.t
    public boolean n(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!s(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f55547f, this.f55548g - i11, bArr, i10, i11);
        return true;
    }

    @Override // androidx.media3.extractor.t
    public void o() {
        this.f55548g = 0;
    }

    @Override // androidx.media3.extractor.t
    public long p() {
        return this.f55546e + ((long) this.f55548g);
    }

    @Override // androidx.media3.extractor.t
    public void q(int i10) throws IOException {
        s(i10, false);
    }

    @Override // androidx.media3.extractor.t
    public void r(int i10) throws IOException {
        d(i10, false);
    }

    @Override // androidx.media3.extractor.t, androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iX = x(bArr, i10, i11);
        if (iX == 0) {
            iX = y(bArr, i10, i11, 0, true);
        }
        u(iX);
        return iX;
    }

    @Override // androidx.media3.extractor.t
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        e(bArr, i10, i11, false);
    }

    @Override // androidx.media3.extractor.t
    public boolean s(int i10, boolean z10) throws IOException {
        v(i10);
        int iY = this.f55549h - this.f55548g;
        while (iY < i10) {
            int i11 = i10;
            boolean z11 = z10;
            iY = y(this.f55547f, this.f55548g, i11, iY, z11);
            if (iY == -1) {
                return false;
            }
            this.f55549h = this.f55548g + iY;
            i10 = i11;
            z10 = z11;
        }
        this.f55548g += i10;
        return true;
    }

    public androidx.media3.common.b0 w() {
        return this.f55544c;
    }
}