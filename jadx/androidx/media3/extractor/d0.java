package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import java.io.IOException;

/* JADX INFO: compiled from: ForwardingExtractorInput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class d0 implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f55299b;

    public d0(t tVar) {
        this.f55299b = tVar;
    }

    @Override // androidx.media3.extractor.t
    public int c(int i10) throws IOException {
        return this.f55299b.c(i10);
    }

    @Override // androidx.media3.extractor.t
    public boolean d(int i10, boolean z10) throws IOException {
        return this.f55299b.d(i10, z10);
    }

    @Override // androidx.media3.extractor.t
    public boolean e(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f55299b.e(bArr, i10, i11, z10);
    }

    @Override // androidx.media3.extractor.t
    public <E extends Throwable> void g(long j10, E e10) throws Throwable {
        this.f55299b.g(j10, e10);
    }

    @Override // androidx.media3.extractor.t
    public long getLength() {
        return this.f55299b.getLength();
    }

    @Override // androidx.media3.extractor.t
    public long getPosition() {
        return this.f55299b.getPosition();
    }

    @Override // androidx.media3.extractor.t
    public int h(byte[] bArr, int i10, int i11) throws IOException {
        return this.f55299b.h(bArr, i10, i11);
    }

    @Override // androidx.media3.extractor.t
    public void j(byte[] bArr, int i10, int i11) throws IOException {
        this.f55299b.j(bArr, i10, i11);
    }

    @Override // androidx.media3.extractor.t
    public boolean n(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f55299b.n(bArr, i10, i11, z10);
    }

    @Override // androidx.media3.extractor.t
    public void o() {
        this.f55299b.o();
    }

    @Override // androidx.media3.extractor.t
    public long p() {
        return this.f55299b.p();
    }

    @Override // androidx.media3.extractor.t
    public void q(int i10) throws IOException {
        this.f55299b.q(i10);
    }

    @Override // androidx.media3.extractor.t
    public void r(int i10) throws IOException {
        this.f55299b.r(i10);
    }

    @Override // androidx.media3.extractor.t, androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f55299b.read(bArr, i10, i11);
    }

    @Override // androidx.media3.extractor.t
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f55299b.readFully(bArr, i10, i11);
    }

    @Override // androidx.media3.extractor.t
    public boolean s(int i10, boolean z10) throws IOException {
        return this.f55299b.s(i10, z10);
    }
}