package androidx.media3.common.audio;

import com.google.common.base.j0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: Sonic.java */
/* JADX INFO: loaded from: classes3.dex */
final class b0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f47616r = 65;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f47617s = 400;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f47618t = 4000;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f47619u = 1.00001f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f47620v = 0.99999f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f47621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f47622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f47623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f47624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f47625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f47626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f47627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f47628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b<?> f47629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f47630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f47631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f47632l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f47633m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f47634n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f47635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f47636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f47637q;

    /* JADX INFO: compiled from: Sonic.java */
    private final class a implements b<float[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float[] f47638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float[] f47639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float[] f47640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float[] f47641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private double f47642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private double f47643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private double f47644g;

        a() {
            this.f47638a = new float[b0.this.f47628h];
            this.f47639b = new float[b0.this.f47628h * b0.this.f47622b];
            this.f47640c = new float[b0.this.f47628h * b0.this.f47622b];
            this.f47641d = new float[b0.this.f47628h * b0.this.f47622b];
        }

        private float[] r(float[] fArr, int i10, int i11) {
            int length = fArr.length / b0.this.f47622b;
            return i10 + i11 <= length ? fArr : Arrays.copyOf(fArr, androidx.datastore.preferences.protobuf.r.a(length, 3, 2, i11) * b0.this.f47622b);
        }

        private int s(float[] fArr, int i10, int i11, int i12) {
            int i13 = b0.this.f47622b * i10;
            double d10 = 1.0d;
            int i14 = 0;
            double d11 = 0.0d;
            int i15 = 255;
            int i16 = i11;
            while (i16 <= i12) {
                double dAbs = 0.0d;
                for (int i17 = 0; i17 < i16; i17++) {
                    dAbs += (double) Math.abs(fArr[i13 + i17] - fArr[(i13 + i16) + i17]);
                }
                int i18 = i13;
                double d12 = i16;
                if (((double) i14) * dAbs < d10 * d12) {
                    i14 = i16;
                    d10 = dAbs;
                }
                if (((double) i15) * dAbs > d12 * d11) {
                    i15 = i16;
                    d11 = dAbs;
                }
                i16++;
                i13 = i18;
            }
            this.f47642e = d10 / ((double) i14);
            this.f47643f = d11 / ((double) i15);
            return i14;
        }

        private float w(float[] fArr, int i10, long j10, long j11) {
            float f10 = fArr[i10];
            float f11 = fArr[i10 + b0.this.f47622b];
            long j12 = ((long) b0.this.f47634n) * j10;
            long j13 = ((long) b0.this.f47633m) * j11;
            long j14 = ((long) (b0.this.f47633m + 1)) * j11;
            long j15 = j14 - j12;
            return (((r3 - j15) * f11) + (j15 * f10)) / (j14 - j13);
        }

        private void x(int i10, int i11, float[] fArr, int i12, float[] fArr2, int i13, float[] fArr3, int i14) {
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = (i12 * i11) + i15;
                int i17 = (i14 * i11) + i15;
                int i18 = (i13 * i11) + i15;
                for (int i19 = 0; i19 < i10; i19++) {
                    fArr[i16] = ((fArr3[i17] * i19) + (fArr2[i18] * (i10 - i19))) / i10;
                    i16 += i11;
                    i18 += i11;
                    i17 += i11;
                }
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public void a(int i10, int i11) {
            for (int i12 = 0; i12 < b0.this.f47622b * i11; i12++) {
                this.f47639b[i10 + i12] = 0.0f;
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public void b(int i10) {
            this.f47640c = r(this.f47640c, b0.this.f47631k, i10);
        }

        @Override // androidx.media3.common.audio.b0.b
        public boolean c() {
            if (this.f47642e == 0.0d || b0.this.f47636p == 0) {
                return false;
            }
            double d10 = this.f47643f;
            double d11 = this.f47642e;
            return d10 <= d11 * 3.0d && d11 * 2.0d > this.f47644g * 3.0d;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void d(int i10) {
            this.f47639b = r(this.f47639b, b0.this.f47630j, i10);
        }

        @Override // androidx.media3.common.audio.b0.b
        public float[] e() {
            return this.f47639b;
        }

        @Override // androidx.media3.common.audio.b0.b
        public int f() {
            return 4;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void flush() {
            this.f47644g = 0.0d;
            this.f47642e = 0.0d;
            this.f47643f = 0.0d;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void g(ByteBuffer byteBuffer, int i10) {
            byteBuffer.asFloatBuffer().put(this.f47640c, 0, b0.this.f47622b * i10);
            byteBuffer.position((i10 * 4 * b0.this.f47622b) + byteBuffer.position());
        }

        @Override // androidx.media3.common.audio.b0.b
        public void h(int i10, int i11) {
            int i12 = b0.this.f47628h / i11;
            int i13 = b0.this.f47622b * i11;
            int i14 = i10 * b0.this.f47622b;
            for (int i15 = 0; i15 < i12; i15++) {
                double d10 = 0.0d;
                for (int i16 = 0; i16 < i13; i16++) {
                    d10 += (double) this.f47639b[androidx.compose.runtime.composer.gapbuffer.b.a(i15, i13, i14, i16)];
                }
                this.f47638a[i15] = (float) (d10 / ((double) i13));
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public int i(int i10, int i11, int i12) {
            return s(this.f47639b, i10, i11, i12);
        }

        @Override // androidx.media3.common.audio.b0.b
        public void j(int i10, int i11, int i12, int i13, int i14) {
            float[] fArr = this.f47640c;
            float[] fArr2 = this.f47639b;
            x(i10, i11, fArr, i12, fArr2, i13, fArr2, i14);
        }

        @Override // androidx.media3.common.audio.b0.b
        public int k(int i10, int i11, int i12) {
            return s(this.f47638a, i10, i11, i12);
        }

        @Override // androidx.media3.common.audio.b0.b
        public void l(int i10, long j10, long j11) {
            int i11 = 0;
            while (i11 < b0.this.f47622b) {
                long j12 = j10;
                this.f47640c[(b0.this.f47631k * b0.this.f47622b) + i11] = w(this.f47641d, (b0.this.f47622b * i10) + i11, j12, j11);
                i11++;
                j10 = j12;
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public void m() {
            this.f47644g = this.f47642e;
        }

        @Override // androidx.media3.common.audio.b0.b
        public float[] n() {
            return this.f47640c;
        }

        @Override // androidx.media3.common.audio.b0.b
        public float[] o() {
            return this.f47641d;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void p(ByteBuffer byteBuffer, int i10) {
            byteBuffer.asFloatBuffer().get(this.f47639b, b0.this.f47630j * b0.this.f47622b, i10 / 4);
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // androidx.media3.common.audio.b0.b
        public void q(int i10) {
            this.f47641d = r(this.f47641d, b0.this.f47632l, i10);
        }

        public float[] t() {
            return this.f47639b;
        }

        public float[] u() {
            return this.f47640c;
        }

        public float[] v() {
            return this.f47641d;
        }
    }

    /* JADX INFO: compiled from: Sonic.java */
    private interface b<T> {
        void a(int i10, int i11);

        void b(int i10);

        boolean c();

        void d(int i10);

        T e();

        int f();

        void flush();

        void g(ByteBuffer byteBuffer, int i10);

        void h(int i10, int i11);

        int i(int i10, int i11, int i12);

        void j(int i10, int i11, int i12, int i13, int i14);

        int k(int i10, int i11, int i12);

        void l(int i10, long j10, long j11);

        void m();

        T n();

        T o();

        void p(ByteBuffer byteBuffer, int i10);

        void q(int i10);
    }

    /* JADX INFO: compiled from: Sonic.java */
    private final class c implements b<short[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short[] f47646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private short[] f47647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private short[] f47648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private short[] f47649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f47650e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f47651f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f47652g;

        c() {
            this.f47646a = new short[b0.this.f47628h];
            this.f47647b = new short[b0.this.f47628h * b0.this.f47622b];
            this.f47648c = new short[b0.this.f47628h * b0.this.f47622b];
            this.f47649d = new short[b0.this.f47628h * b0.this.f47622b];
        }

        private short[] r(short[] sArr, int i10, int i11) {
            int length = sArr.length / b0.this.f47622b;
            return i10 + i11 <= length ? sArr : Arrays.copyOf(sArr, androidx.datastore.preferences.protobuf.r.a(length, 3, 2, i11) * b0.this.f47622b);
        }

        private int s(short[] sArr, int i10, int i11, int i12) {
            int i13 = i10 * b0.this.f47622b;
            int i14 = 255;
            int i15 = 1;
            int i16 = 0;
            int i17 = 0;
            while (i11 <= i12) {
                int iAbs = 0;
                for (int i18 = 0; i18 < i11; i18++) {
                    iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
                }
                if (iAbs * i16 < i15 * i11) {
                    i16 = i11;
                    i15 = iAbs;
                }
                if (iAbs * i14 > i17 * i11) {
                    i14 = i11;
                    i17 = iAbs;
                }
                i11++;
            }
            this.f47650e = i15 / i16;
            this.f47651f = i17 / i14;
            return i16;
        }

        private short w(short[] sArr, int i10, long j10, long j11) {
            short s10 = sArr[i10];
            short s11 = sArr[i10 + b0.this.f47622b];
            long j12 = ((long) b0.this.f47634n) * j10;
            long j13 = ((long) b0.this.f47633m) * j11;
            long j14 = ((long) (b0.this.f47633m + 1)) * j11;
            long j15 = j14 - j12;
            long j16 = j14 - j13;
            return (short) ((((j16 - j15) * ((long) s11)) + (((long) s10) * j15)) / j16);
        }

        private void x(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = (i12 * i11) + i15;
                int i17 = (i14 * i11) + i15;
                int i18 = (i13 * i11) + i15;
                for (int i19 = 0; i19 < i10; i19++) {
                    sArr[i16] = (short) (((sArr3[i17] * i19) + ((i10 - i19) * sArr2[i18])) / i10);
                    i16 += i11;
                    i18 += i11;
                    i17 += i11;
                }
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public void a(int i10, int i11) {
            for (int i12 = 0; i12 < b0.this.f47622b * i11; i12++) {
                this.f47647b[i10 + i12] = 0;
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public void b(int i10) {
            this.f47648c = r(this.f47648c, b0.this.f47631k, i10);
        }

        @Override // androidx.media3.common.audio.b0.b
        public boolean c() {
            if (this.f47650e == 0 || b0.this.f47636p == 0) {
                return false;
            }
            int i10 = this.f47651f;
            int i11 = this.f47650e;
            return i10 <= i11 * 3 && i11 * 2 > this.f47652g * 3;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void d(int i10) {
            this.f47647b = r(this.f47647b, b0.this.f47630j, i10);
        }

        @Override // androidx.media3.common.audio.b0.b
        public short[] e() {
            return this.f47647b;
        }

        @Override // androidx.media3.common.audio.b0.b
        public int f() {
            return 2;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void flush() {
            this.f47652g = 0;
            this.f47650e = 0;
            this.f47651f = 0;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void g(ByteBuffer byteBuffer, int i10) {
            byteBuffer.asShortBuffer().put(this.f47648c, 0, b0.this.f47622b * i10);
            byteBuffer.position((i10 * 2 * b0.this.f47622b) + byteBuffer.position());
        }

        @Override // androidx.media3.common.audio.b0.b
        public void h(int i10, int i11) {
            short[] sArr = this.f47647b;
            int i12 = b0.this.f47628h / i11;
            int i13 = b0.this.f47622b * i11;
            int i14 = i10 * b0.this.f47622b;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = 0;
                for (int i17 = 0; i17 < i13; i17++) {
                    i16 += sArr[androidx.compose.runtime.composer.gapbuffer.b.a(i15, i13, i14, i17)];
                }
                this.f47646a[i15] = (short) (i16 / i13);
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public int i(int i10, int i11, int i12) {
            return s(this.f47647b, i10, i11, i12);
        }

        @Override // androidx.media3.common.audio.b0.b
        public void j(int i10, int i11, int i12, int i13, int i14) {
            short[] sArr = this.f47648c;
            short[] sArr2 = this.f47647b;
            x(i10, i11, sArr, i12, sArr2, i13, sArr2, i14);
        }

        @Override // androidx.media3.common.audio.b0.b
        public int k(int i10, int i11, int i12) {
            return s(this.f47646a, i10, i11, i12);
        }

        @Override // androidx.media3.common.audio.b0.b
        public void l(int i10, long j10, long j11) {
            int i11 = 0;
            while (i11 < b0.this.f47622b) {
                long j12 = j10;
                this.f47648c[(b0.this.f47631k * b0.this.f47622b) + i11] = w(this.f47649d, (b0.this.f47622b * i10) + i11, j12, j11);
                i11++;
                j10 = j12;
            }
        }

        @Override // androidx.media3.common.audio.b0.b
        public void m() {
            this.f47652g = this.f47650e;
        }

        @Override // androidx.media3.common.audio.b0.b
        public short[] n() {
            return this.f47648c;
        }

        @Override // androidx.media3.common.audio.b0.b
        public short[] o() {
            return this.f47649d;
        }

        @Override // androidx.media3.common.audio.b0.b
        public void p(ByteBuffer byteBuffer, int i10) {
            byteBuffer.asShortBuffer().get(this.f47647b, b0.this.f47630j * b0.this.f47622b, i10 / 2);
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // androidx.media3.common.audio.b0.b
        public void q(int i10) {
            this.f47649d = r(this.f47649d, b0.this.f47632l, i10);
        }

        public short[] t() {
            return this.f47647b;
        }

        public short[] u() {
            return this.f47648c;
        }

        public short[] v() {
            return this.f47649d;
        }
    }

    public b0(int i10, int i11, float f10, float f11, int i12, boolean z10) {
        this.f47621a = i10;
        this.f47622b = i11;
        this.f47623c = f10;
        this.f47624d = f11;
        this.f47625e = i10 / i12;
        this.f47626f = i10 / 400;
        int i13 = i10 / 65;
        this.f47627g = i13;
        this.f47628h = i13 * 2;
        this.f47629i = z10 ? new a() : new c();
    }

    private void A(int i10) {
        if (i10 == 0) {
            return;
        }
        System.arraycopy(this.f47629i.o(), this.f47622b * i10, this.f47629i.o(), 0, (this.f47632l - i10) * this.f47622b);
        this.f47632l -= i10;
    }

    private void B(int i10) {
        int i11 = this.f47630j - i10;
        System.arraycopy(this.f47629i.e(), i10 * this.f47622b, this.f47629i.e(), 0, this.f47622b * i11);
        this.f47630j = i11;
    }

    private int C(int i10, double d10, int i11) {
        int i12;
        if (d10 >= 2.0d) {
            double d11 = (((double) i11) / (d10 - 1.0d)) + this.f47637q;
            int iRound = (int) Math.round(d11);
            this.f47637q = d11 - ((double) iRound);
            i12 = iRound;
        } else {
            double d12 = (((2.0d - d10) * ((double) i11)) / (d10 - 1.0d)) + this.f47637q;
            int iRound2 = (int) Math.round(d12);
            this.f47635o = iRound2;
            this.f47637q = d12 - ((double) iRound2);
            i12 = i11;
        }
        this.f47629i.b(i12);
        this.f47629i.j(i12, this.f47622b, this.f47631k, i10, i10 + i11);
        this.f47631k += i12;
        return i12;
    }

    private void i(float f10, int i10) {
        int i11;
        int i12;
        if (this.f47631k == i10) {
            return;
        }
        int i13 = this.f47621a;
        long j10 = (long) (i13 / f10);
        long j11 = i13;
        while (j10 != 0 && j11 != 0 && j10 % 2 == 0 && j11 % 2 == 0) {
            j10 /= 2;
            j11 /= 2;
        }
        w(i10);
        int i14 = 0;
        while (true) {
            int i15 = this.f47632l;
            if (i14 >= i15 - 1) {
                A(i15 - 1);
                return;
            }
            while (true) {
                i11 = this.f47633m;
                long j12 = ((long) (i11 + 1)) * j10;
                i12 = this.f47634n;
                if (j12 <= ((long) i12) * j11) {
                    break;
                }
                this.f47629i.b(1);
                this.f47629i.l(i14, j11, j10);
                this.f47634n++;
                this.f47631k++;
            }
            int i16 = i11 + 1;
            this.f47633m = i16;
            if (i16 == j11) {
                this.f47633m = 0;
                j0.g0(((long) i12) == j10);
                this.f47634n = 0;
            }
            i14++;
        }
    }

    static long j(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 20, roundingMode);
        BigDecimal bigDecimalDivide2 = bigDecimal2.divide(bigDecimal3, 20, roundingMode);
        RoundingMode roundingMode2 = RoundingMode.FLOOR;
        return bigDecimalDivide.multiply(bigDecimalDivide2.subtract(bigDecimalDivide2.setScale(0, roundingMode2))).setScale(0, roundingMode2).longValueExact();
    }

    private void k(double d10) {
        int iV;
        int i10 = this.f47630j;
        if (i10 < this.f47628h) {
            return;
        }
        int iC = 0;
        do {
            if (this.f47635o > 0) {
                iV = l(iC);
            } else {
                int iN = n(iC);
                if (d10 > 1.0d) {
                    iC = iN + C(iC, d10, iN) + iC;
                } else {
                    iV = v(iC, d10, iN);
                }
            }
            iC += iV;
        } while (this.f47628h + iC <= i10);
        B(iC);
    }

    private int l(int i10) {
        int iMin = Math.min(this.f47628h, this.f47635o);
        m(i10, iMin);
        this.f47635o -= iMin;
        return iMin;
    }

    private void m(int i10, int i11) {
        this.f47629i.b(i11);
        Object objE = this.f47629i.e();
        int i12 = i10 * this.f47622b;
        Object objN = this.f47629i.n();
        int i13 = this.f47631k;
        int i14 = this.f47622b;
        System.arraycopy(objE, i12, objN, i13 * i14, i14 * i11);
        this.f47631k += i11;
    }

    private int n(int i10) {
        int iK;
        int i11 = this.f47621a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f47622b == 1 && i12 == 1) {
            iK = this.f47629i.i(i10, this.f47626f, this.f47627g);
        } else {
            this.f47629i.h(i10, i12);
            int iK2 = this.f47629i.k(0, this.f47626f / i12, this.f47627g / i12);
            if (i12 != 1) {
                int i13 = iK2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f47626f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f47627g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f47622b == 1) {
                    iK = this.f47629i.i(i10, i15, i16);
                } else {
                    this.f47629i.h(i10, 1);
                    iK = this.f47629i.k(0, i15, i16);
                }
            } else {
                iK = iK2;
            }
        }
        int i19 = this.f47629i.c() ? this.f47636p : iK;
        this.f47629i.m();
        this.f47636p = iK;
        return i19;
    }

    public static long p(int i10, int i11, float f10, float f11, long j10) {
        float f12 = (i10 / i11) * f11;
        double d10 = f10 / f11;
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f12));
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j10);
        if (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) {
            bigDecimalValueOf = bigDecimalValueOf.divide(BigDecimal.valueOf(d10), RoundingMode.HALF_EVEN);
        }
        return f12 == 1.0f ? bigDecimalValueOf.longValueExact() : bigDecimalValueOf.divide(bigDecimal, RoundingMode.HALF_EVEN).longValueExact() - j(bigDecimalValueOf, BigDecimal.valueOf(i10), bigDecimal);
    }

    static long q(int i10, int i11, float f10, float f11, long j10) {
        long jR = r(BigDecimal.valueOf(i10), new BigDecimal(String.valueOf((i10 / i11) * f11)), BigDecimal.valueOf(j10));
        double d10 = f10 / f11;
        return (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) ? BigDecimal.valueOf(jR).multiply(BigDecimal.valueOf(d10)).setScale(0, RoundingMode.FLOOR).longValueExact() : jR;
    }

    private static long r(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.FLOOR;
        return bigDecimal.multiply(bigDecimal3).divide(bigDecimal.divide(bigDecimal2, 0, roundingMode), 0, roundingMode).longValueExact();
    }

    private int v(int i10, double d10, int i11) {
        int iRound;
        if (d10 < 0.5d) {
            double d11 = ((((double) i11) * d10) / (1.0d - d10)) + this.f47637q;
            iRound = (int) Math.round(d11);
            this.f47637q = d11 - ((double) iRound);
        } else {
            double d12 = ((((2.0d * d10) - 1.0d) * ((double) i11)) / (1.0d - d10)) + this.f47637q;
            int iRound2 = (int) Math.round(d12);
            this.f47635o = iRound2;
            this.f47637q = d12 - ((double) iRound2);
            iRound = i11;
        }
        int i12 = i11 + iRound;
        this.f47629i.b(i12);
        Object objE = this.f47629i.e();
        int i13 = this.f47622b * i10;
        Object objN = this.f47629i.n();
        int i14 = this.f47631k;
        int i15 = this.f47622b;
        System.arraycopy(objE, i13, objN, i14 * i15, i15 * i11);
        this.f47629i.j(iRound, this.f47622b, this.f47631k + i11, i10 + i11, i10);
        this.f47631k += i12;
        return iRound;
    }

    private void w(int i10) {
        int i11 = this.f47631k - i10;
        this.f47629i.q(i11);
        Object objN = this.f47629i.n();
        int i12 = this.f47622b * i10;
        Object objO = this.f47629i.o();
        int i13 = this.f47632l;
        int i14 = this.f47622b;
        System.arraycopy(objN, i12, objO, i13 * i14, i14 * i11);
        this.f47631k = i10;
        this.f47632l += i11;
    }

    private void x() {
        int i10 = this.f47631k;
        float f10 = this.f47623c;
        float f11 = this.f47624d;
        double d10 = f10 / f11;
        float f12 = this.f47625e * f11;
        if (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) {
            k(d10);
        } else {
            m(0, this.f47630j);
            this.f47630j = 0;
        }
        if (f12 != 1.0f) {
            i(f12, i10);
        }
    }

    public void o() {
        this.f47630j = 0;
        this.f47631k = 0;
        this.f47632l = 0;
        this.f47633m = 0;
        this.f47634n = 0;
        this.f47635o = 0;
        this.f47636p = 0;
        this.f47637q = 0.0d;
        this.f47629i.flush();
    }

    public void s(ByteBuffer byteBuffer) {
        j0.g0(this.f47631k >= 0);
        int iMin = Math.min(byteBuffer.remaining() / (this.f47622b * this.f47629i.f()), this.f47631k);
        this.f47629i.g(byteBuffer, iMin);
        this.f47631k -= iMin;
        System.arraycopy(this.f47629i.n(), iMin * this.f47622b, this.f47629i.n(), 0, this.f47631k * this.f47622b);
    }

    public int t() {
        j0.g0(this.f47631k >= 0);
        return this.f47631k * this.f47622b * this.f47629i.f();
    }

    public int u() {
        return this.f47630j * this.f47622b * this.f47629i.f();
    }

    public void y() {
        int i10 = this.f47630j;
        float f10 = this.f47623c;
        float f11 = this.f47624d;
        double d10 = f10 / f11;
        double d11 = this.f47625e * f11;
        int i11 = this.f47635o;
        int i12 = this.f47631k + ((int) ((((((((double) (i10 - i11)) / d10) + ((double) i11)) + this.f47637q) + ((double) this.f47632l)) / d11) + 0.5d));
        this.f47637q = 0.0d;
        this.f47629i.d((this.f47628h * 2) + i10);
        this.f47629i.a(i10 * this.f47622b, this.f47628h * 2);
        this.f47630j = (this.f47628h * 2) + this.f47630j;
        x();
        if (this.f47631k > i12) {
            this.f47631k = Math.max(i12, 0);
        }
        this.f47630j = 0;
        this.f47635o = 0;
        this.f47632l = 0;
    }

    public void z(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int iF = iRemaining / (this.f47622b * this.f47629i.f());
        this.f47629i.d(iF);
        this.f47629i.p(byteBuffer, iRemaining);
        this.f47630j += iF;
        x();
    }
}