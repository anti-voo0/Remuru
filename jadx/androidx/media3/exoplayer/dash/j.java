package androidx.media3.exoplayer.dash;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: DashWrappingSegmentIndex.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class j implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.extractor.g f51423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f51424c;

    public j(androidx.media3.extractor.g gVar, long j10) {
        this.f51423b = gVar;
        this.f51424c = j10;
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long a(long j10) {
        return this.f51423b.f55472e[(int) j10] - this.f51424c;
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long b(long j10, long j11) {
        return this.f51423b.f55471d[(int) j10];
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long c(long j10, long j11) {
        return 0L;
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long d(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long e(long j10, long j11) {
        return this.f51423b.c(j10 + this.f51424c);
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long f(long j10) {
        return this.f51423b.f55468a;
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long g() {
        return 0L;
    }

    @Override // androidx.media3.exoplayer.dash.h
    public androidx.media3.exoplayer.dash.manifest.i h(long j10) {
        return new androidx.media3.exoplayer.dash.manifest.i(null, this.f51423b.f55470c[(int) j10], r1.f55469b[r7]);
    }

    @Override // androidx.media3.exoplayer.dash.h
    public boolean i() {
        return true;
    }

    @Override // androidx.media3.exoplayer.dash.h
    public long j(long j10, long j11) {
        return this.f51423b.f55468a;
    }
}