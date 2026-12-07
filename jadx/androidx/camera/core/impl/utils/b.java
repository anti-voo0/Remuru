package androidx.camera.core.impl.utils;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Comparator;

/* JADX INFO: compiled from: AspectRatioUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rational f4706a = new Rational(4, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Rational f4707b = new Rational(3, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rational f4708c = new Rational(16, 9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Rational f4709d = new Rational(9, 16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f4710e = 16;

    /* JADX INFO: compiled from: AspectRatioUtil.java */
    public static final class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rational f4711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RectF f4712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rational f4713c;

        public a(@o0 Rational rational, @q0 Rational rational2) {
            this.f4711a = rational;
            this.f4713c = rational2 == null ? new Rational(4, 3) : rational2;
            this.f4712b = h(rational);
        }

        private float d(RectF rectF) {
            return rectF.height() * rectF.width();
        }

        private float g(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        private RectF h(Rational rational) {
            return rational.floatValue() == this.f4713c.floatValue() ? new RectF(0.0f, 0.0f, this.f4713c.getNumerator(), this.f4713c.getDenominator()) : rational.floatValue() > this.f4713c.floatValue() ? new RectF(0.0f, 0.0f, this.f4713c.getNumerator(), (rational.getDenominator() * this.f4713c.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.f4713c.getDenominator()) / rational.getDenominator(), this.f4713c.getDenominator());
        }

        private boolean k(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFH = h(rational);
            RectF rectFH2 = h(rational2);
            boolean zK = k(rectFH, this.f4712b);
            boolean zK2 = k(rectFH2, this.f4712b);
            if (zK && zK2) {
                return (int) Math.signum((rectFH.height() * rectFH.width()) - (rectFH2.height() * rectFH2.width()));
            }
            if (zK) {
                return -1;
            }
            if (zK2) {
                return 1;
            }
            return -((int) Math.signum(g(rectFH, this.f4712b) - g(rectFH2, this.f4712b)));
        }
    }

    private b() {
    }

    public static boolean a(@o0 Size size, @q0 Rational rational) {
        return b(size, rational, androidx.camera.core.internal.utils.c.f5072c);
    }

    public static boolean b(@o0 Size size, @q0 Rational rational, @o0 Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (androidx.camera.core.internal.utils.c.c(size) >= androidx.camera.core.internal.utils.c.c(size2)) {
            return c(size, rational);
        }
        return false;
    }

    private static boolean c(@o0 Size size, @o0 Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            return d(Math.max(0, height + (-16)), width, rational) || d(Math.max(0, width + (-16)), height, rational2);
        }
        if (i10 == 0) {
            return d(height, width, rational);
        }
        if (height % 16 == 0) {
            return d(width, height, rational2);
        }
        return false;
    }

    private static boolean d(int i10, int i11, Rational rational) {
        androidx.core.util.t.a(i11 % 16 == 0);
        double numerator = ((double) (rational.getNumerator() * i10)) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i11 + (-16))) && numerator < ((double) (i11 + 16));
    }
}