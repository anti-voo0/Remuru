package androidx.media3.common.util;

/* JADX INFO: compiled from: ConstantRateTimestampIterator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class q implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f48973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f48974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f48976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f48977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f48978f;

    public q(@androidx.annotation.g0(from = 1) long j10, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        this(0L, j10, f10);
    }

    private long d(int i10) {
        long jRound = Math.round(this.f48974b * ((double) i10)) + this.f48976d;
        com.google.common.base.j0.g0(jRound >= 0);
        return jRound;
    }

    @Override // androidx.media3.common.util.e1
    public long a() {
        int i10 = this.f48975c;
        return i10 == 0 ? androidx.media3.common.z.f49203b : d(i10 - 1);
    }

    @Override // androidx.media3.common.util.e1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public q b() {
        return new q(this.f48976d, this.f48977e, this.f48973a);
    }

    @Override // androidx.media3.common.util.e1
    public boolean hasNext() {
        return this.f48978f < this.f48975c;
    }

    @Override // androidx.media3.common.util.e1
    public long next() {
        com.google.common.base.j0.g0(hasNext());
        int i10 = this.f48978f;
        this.f48978f = i10 + 1;
        return d(i10);
    }

    public q(@androidx.annotation.g0(from = 0) long j10, @androidx.annotation.g0(from = 1) long j11, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        boolean z10 = false;
        com.google.common.base.j0.d(j11 > 0);
        com.google.common.base.j0.d(f10 > 0.0f);
        if (0 <= j10 && j10 < j11) {
            z10 = true;
        }
        com.google.common.base.j0.d(z10);
        this.f48976d = j10;
        this.f48977e = j11;
        this.f48973a = f10;
        this.f48975c = Math.max(Math.round(((j11 - j10) / 1000000.0f) * f10), 1);
        this.f48974b = 1000000.0f / f10;
    }
}