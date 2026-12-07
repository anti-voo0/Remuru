package androidx.media3.extractor;

import androidx.annotation.c1;

/* JADX INFO: compiled from: StartOffsetExtractorInput.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class x0 extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f57819c;

    public x0(t tVar, long j10) {
        super(tVar);
        com.google.common.base.j0.d(tVar.getPosition() >= j10);
        this.f57819c = j10;
    }

    @Override // androidx.media3.extractor.d0, androidx.media3.extractor.t
    public <E extends Throwable> void g(long j10, E e10) throws Throwable {
        super.g(j10 + this.f57819c, e10);
    }

    @Override // androidx.media3.extractor.d0, androidx.media3.extractor.t
    public long getLength() {
        return super.getLength() - this.f57819c;
    }

    @Override // androidx.media3.extractor.d0, androidx.media3.extractor.t
    public long getPosition() {
        return super.getPosition() - this.f57819c;
    }

    @Override // androidx.media3.extractor.d0, androidx.media3.extractor.t
    public long p() {
        return super.p() - this.f57819c;
    }
}