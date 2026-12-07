package androidx.media3.extractor.mp3;

import androidx.annotation.m1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.n0;
import androidx.media3.extractor.s0;
import java.math.RoundingMode;

/* JADX INFO: compiled from: IndexSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class b implements i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m1
    static final long f55959e = 100000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f55960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f55961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n0 f55963d;

    public b(long j10, long j11, long j12) {
        this.f55963d = new n0(new long[]{j11}, new long[]{0}, j10);
        this.f55960a = j11;
        this.f55961b = j12;
        int i10 = -2147483647;
        if (j10 == -9223372036854775807L) {
            this.f55962c = -2147483647;
            return;
        }
        long jO2 = r1.o2(j11 - j12, 8L, j10, RoundingMode.HALF_UP);
        if (jO2 > 0 && jO2 <= 2147483647L) {
            i10 = (int) jO2;
        }
        this.f55962c = i10;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long a(long j10) {
        return this.f55963d.a(j10);
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        return this.f55963d.b(j10);
    }

    public boolean c(long j10) {
        return this.f55963d.l(j10, f55959e);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return this.f55963d.d();
    }

    @Override // androidx.media3.extractor.mp3.i
    public long f() {
        return this.f55960a;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long h() {
        return this.f55961b;
    }

    @Override // androidx.media3.extractor.mp3.i
    public int j() {
        return this.f55962c;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f55963d.k();
    }

    public void l(long j10, long j11) {
        if (c(j10)) {
            return;
        }
        this.f55963d.c(j10, j11);
    }

    void m(long j10) {
        this.f55963d.m(j10);
    }
}