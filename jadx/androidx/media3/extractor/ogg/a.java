package androidx.media3.extractor.ogg;

import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.t0;
import androidx.media3.extractor.v;
import com.google.common.base.j0;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: compiled from: DefaultOggSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class a implements g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f56358m = 72000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56359n = 100000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56360o = 30000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56361p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56362q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f56363r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f56364s = 3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f56365t = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f56366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f56367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f56368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f56369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f56371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f56372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f56373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f56374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f56375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f56376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f56377l;

    /* JADX INFO: compiled from: DefaultOggSeeker.java */
    private final class b implements s0 {
        private b() {
        }

        @Override // androidx.media3.extractor.s0
        public s0.a b(long j10) {
            long jC = a.this.f56369d.c(j10);
            t0 t0Var = new t0(j10, r1.y((BigInteger.valueOf(jC).multiply(BigInteger.valueOf(a.this.f56368c - a.this.f56367b)).divide(BigInteger.valueOf(a.this.f56371f)).longValue() + a.this.f56367b) - 30000, a.this.f56367b, a.this.f56368c - 1));
            return new s0.a(t0Var, t0Var);
        }

        @Override // androidx.media3.extractor.s0
        public boolean d() {
            return true;
        }

        @Override // androidx.media3.extractor.s0
        public long k() {
            return a.this.f56369d.b(a.this.f56371f);
        }
    }

    public a(i iVar, long j10, long j11, long j12, long j13, boolean z10) {
        j0.d(j10 >= 0 && j11 > j10);
        this.f56369d = iVar;
        this.f56367b = j10;
        this.f56368c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f56371f = j13;
            this.f56370e = 4;
        } else {
            this.f56370e = 0;
        }
        this.f56366a = new f();
    }

    private long i(t tVar) throws IOException {
        if (this.f56374i == this.f56375j) {
            return -1L;
        }
        long position = tVar.getPosition();
        if (!this.f56366a.d(tVar, this.f56375j)) {
            long j10 = this.f56374i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f56366a.a(tVar, false);
        tVar.o();
        long j11 = this.f56373h;
        f fVar = this.f56366a;
        long j12 = fVar.f56405c;
        long j13 = j11 - j12;
        int i10 = fVar.f56410h + fVar.f56411i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f56375j = position;
            this.f56377l = j12;
        } else {
            this.f56374i = tVar.getPosition() + ((long) i10);
            this.f56376k = this.f56366a.f56405c;
        }
        long j14 = this.f56375j;
        long j15 = this.f56374i;
        if (j14 - j15 < 100000) {
            this.f56375j = j15;
            return j15;
        }
        long position2 = tVar.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f56375j;
        long j17 = this.f56374i;
        return r1.y((((j16 - j17) * j13) / (this.f56377l - this.f56376k)) + position2, j17, j16 - 1);
    }

    private void k(t tVar) throws IOException {
        while (true) {
            this.f56366a.c(tVar);
            this.f56366a.a(tVar, false);
            f fVar = this.f56366a;
            if (fVar.f56405c > this.f56373h) {
                tVar.o();
                return;
            } else {
                tVar.r(fVar.f56410h + fVar.f56411i);
                this.f56374i = tVar.getPosition();
                this.f56376k = this.f56366a.f56405c;
            }
        }
    }

    @Override // androidx.media3.extractor.ogg.g
    public long a(t tVar) throws IOException {
        int i10 = this.f56370e;
        if (i10 == 0) {
            long position = tVar.getPosition();
            this.f56372g = position;
            this.f56370e = 1;
            long j10 = this.f56368c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jI = i(tVar);
                if (jI != -1) {
                    return jI;
                }
                this.f56370e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(tVar);
            this.f56370e = 4;
            return -(this.f56376k + 2);
        }
        this.f56371f = j(tVar);
        this.f56370e = 4;
        return this.f56372g;
    }

    @Override // androidx.media3.extractor.ogg.g
    public void c(long j10) {
        this.f56373h = r1.y(j10, 0L, this.f56371f - 1);
        this.f56370e = 2;
        this.f56374i = this.f56367b;
        this.f56375j = this.f56368c;
        this.f56376k = 0L;
        this.f56377l = this.f56371f;
    }

    @Override // androidx.media3.extractor.ogg.g
    @q0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f56371f != 0) {
            return new b();
        }
        return null;
    }

    @m1
    long j(t tVar) throws IOException {
        this.f56366a.b();
        if (!this.f56366a.d(tVar, -1L)) {
            throw new EOFException();
        }
        this.f56366a.a(tVar, false);
        f fVar = this.f56366a;
        tVar.r(fVar.f56410h + fVar.f56411i);
        long j10 = this.f56366a.f56405c;
        while (true) {
            f fVar2 = this.f56366a;
            if ((fVar2.f56404b & 4) == 4 || !fVar2.d(tVar, -1L) || tVar.getPosition() >= this.f56368c || !this.f56366a.a(tVar, true)) {
                break;
            }
            f fVar3 = this.f56366a;
            if (!v.f(tVar, fVar3.f56410h + fVar3.f56411i)) {
                break;
            }
            j10 = this.f56366a.f56405c;
        }
        return j10;
    }
}