package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.o1;
import java.math.RoundingMode;

/* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class p1 implements o1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f51103i = 250000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f51104j = 750000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f51105k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f51106l = 250000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f51107m = 50000000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f51108n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f51109o = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f51110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f51111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f51112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f51113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f51114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f51115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f51116h;

    /* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f51117a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f51118b = p1.f51104j;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f51119c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f51120d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f51121e = p1.f51107m;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f51122f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f51123g = 4;

        public p1 h() {
            return new p1(this);
        }

        @y5.a
        public a i(int i10) {
            this.f51122f = i10;
            return this;
        }

        @y5.a
        public a j(int i10) {
            this.f51123g = i10;
            return this;
        }

        @y5.a
        public a k(int i10) {
            this.f51118b = i10;
            return this;
        }

        @y5.a
        public a l(int i10) {
            this.f51117a = i10;
            return this;
        }

        @y5.a
        public a m(int i10) {
            this.f51121e = i10;
            return this;
        }

        @y5.a
        public a n(int i10) {
            this.f51120d = i10;
            return this;
        }

        @y5.a
        public a o(int i10) {
            this.f51119c = i10;
            return this;
        }
    }

    protected p1(a aVar) {
        this.f51110b = aVar.f51117a;
        this.f51111c = aVar.f51118b;
        this.f51112d = aVar.f51119c;
        this.f51113e = aVar.f51120d;
        this.f51114f = aVar.f51121e;
        this.f51115g = aVar.f51122f;
        this.f51116h = aVar.f51123g;
    }

    protected static int b(int i10, int i11, int i12) {
        return com.google.common.primitives.l.e(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    private static int d(int i10) {
        int iB = androidx.media3.extractor.v.b(i10);
        com.google.common.base.j0.g0(iB != -2147483647);
        return iB;
    }

    @Override // androidx.media3.exoplayer.audio.o1.e
    public int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10) {
        return (((Math.max(i10, (int) (((double) c(i10, i11, i12, i13, i14, i15)) * d10)) + i13) - 1) / i13) * i13;
    }

    protected int c(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 == 0) {
            return g(i10, i14, i13);
        }
        if (i12 == 1) {
            return e(i11);
        }
        if (i12 == 2) {
            return f(i11, i15);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i10) {
        return com.google.common.primitives.l.e((((long) this.f51114f) * ((long) d(i10))) / 1000000);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected int f(int i10, int i11) {
        int i12;
        int i13 = this.f51113e;
        if (i10 != 5) {
            if (i10 == 8) {
                i12 = this.f51116h;
            }
            return com.google.common.primitives.l.e((((long) i13) * ((long) (i11 == -1 ? com.google.common.math.f.g(i11, 8, RoundingMode.CEILING) : d(i10)))) / 1000000);
        }
        i12 = this.f51115g;
        i13 *= i12;
        return com.google.common.primitives.l.e((((long) i13) * ((long) (i11 == -1 ? com.google.common.math.f.g(i11, 8, RoundingMode.CEILING) : d(i10)))) / 1000000);
    }

    protected int g(int i10, int i11, int i12) {
        return androidx.media3.common.util.r1.x(i10 * this.f51112d, b(this.f51110b, i11, i12), b(this.f51111c, i11, i12));
    }
}