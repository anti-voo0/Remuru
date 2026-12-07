package androidx.media3.extractor.mp3;

import androidx.media3.extractor.o0;

/* JADX INFO: compiled from: ConstantBitrateSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class a extends androidx.media3.extractor.j implements i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f55954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f55955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f55956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f55957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f55958m;

    public a(long j10, long j11, o0.a aVar, boolean z10) {
        this(j10, j11, aVar.f56356f, aVar.f56353c, z10, true);
    }

    @Override // androidx.media3.extractor.mp3.i
    public long a(long j10) {
        return l(j10);
    }

    @Override // androidx.media3.extractor.mp3.i
    public long f() {
        return this.f55954i;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long h() {
        return this.f55958m;
    }

    @Override // androidx.media3.extractor.mp3.i
    public int j() {
        return this.f55955j;
    }

    public a n(long j10) {
        return new a(j10, this.f55954i, this.f55955j, this.f55956k, this.f55957l, false);
    }

    public a(long j10, long j11, int i10, int i11, boolean z10) {
        this(j10, j11, i10, i11, z10, true);
    }

    private a(long j10, long j11, int i10, int i11, boolean z10, boolean z11) {
        super(j10, j11, i10, i11, z10, z11);
        long j12 = j10;
        this.f55954i = j11;
        this.f55955j = i10;
        this.f55956k = i11;
        this.f55957l = z10;
        this.f55958m = j12 == -1 ? -1L : j12;
    }
}