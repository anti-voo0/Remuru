package com.google.common.math;

import com.google.common.base.j0;

/* JADX INFO: compiled from: LinearTransformation.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.math.e
@com.google.common.annotations.d
public abstract class g {

    /* JADX INFO: compiled from: LinearTransformation.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f84313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f84314b;

        public g a(double x22, double y22) {
            j0.d(com.google.common.math.d.d(x22) && com.google.common.math.d.d(y22));
            double d10 = this.f84313a;
            if (x22 != d10) {
                return b((y22 - this.f84314b) / (x22 - d10));
            }
            j0.d(y22 != this.f84314b);
            return new e(this.f84313a);
        }

        public g b(double slope) {
            j0.d(!Double.isNaN(slope));
            return com.google.common.math.d.d(slope) ? new d(slope, this.f84314b - (this.f84313a * slope)) : new e(this.f84313a);
        }

        private b(double x12, double y12) {
            this.f84313a = x12;
            this.f84314b = y12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LinearTransformation.java */
    static final class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f84315a = new c();

        private c() {
        }

        @Override // com.google.common.math.g
        public g c() {
            return this;
        }

        @Override // com.google.common.math.g
        public boolean d() {
            return false;
        }

        @Override // com.google.common.math.g
        public boolean e() {
            return false;
        }

        @Override // com.google.common.math.g
        public double g() {
            return Double.NaN;
        }

        @Override // com.google.common.math.g
        public double h(double x10) {
            return Double.NaN;
        }

        public String toString() {
            return "NaN";
        }
    }

    public static g a() {
        return c.f84315a;
    }

    public static g b(double y10) {
        j0.d(com.google.common.math.d.d(y10));
        return new d(0.0d, y10);
    }

    public static b f(double x12, double y12) {
        j0.d(com.google.common.math.d.d(x12) && com.google.common.math.d.d(y12));
        return new b(x12, y12);
    }

    public static g i(double x10) {
        j0.d(com.google.common.math.d.d(x10));
        return new e(x10);
    }

    public abstract g c();

    public abstract boolean d();

    public abstract boolean e();

    public abstract double g();

    public abstract double h(double x10);

    /* JADX INFO: compiled from: LinearTransformation.java */
    private static final class e extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f84319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z5.b
        @tb.a
        g f84320b;

        e(double x10) {
            this.f84319a = x10;
            this.f84320b = null;
        }

        private g j() {
            return new d(0.0d, this.f84319a, this);
        }

        @Override // com.google.common.math.g
        public g c() {
            g gVar = this.f84320b;
            if (gVar != null) {
                return gVar;
            }
            g gVarJ = j();
            this.f84320b = gVarJ;
            return gVarJ;
        }

        @Override // com.google.common.math.g
        public boolean d() {
            return false;
        }

        @Override // com.google.common.math.g
        public boolean e() {
            return true;
        }

        @Override // com.google.common.math.g
        public double g() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.math.g
        public double h(double x10) {
            throw new IllegalStateException();
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f84319a));
        }

        e(double x10, g inverse) {
            this.f84319a = x10;
            this.f84320b = inverse;
        }
    }

    /* JADX INFO: compiled from: LinearTransformation.java */
    private static final class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f84316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final double f84317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.b
        @tb.a
        g f84318c;

        d(double slope, double yIntercept) {
            this.f84316a = slope;
            this.f84317b = yIntercept;
            this.f84318c = null;
        }

        private g j() {
            double d10 = this.f84316a;
            return d10 != 0.0d ? new d(1.0d / d10, (this.f84317b * (-1.0d)) / d10, this) : new e(this.f84317b, this);
        }

        @Override // com.google.common.math.g
        public g c() {
            g gVar = this.f84318c;
            if (gVar != null) {
                return gVar;
            }
            g gVarJ = j();
            this.f84318c = gVarJ;
            return gVarJ;
        }

        @Override // com.google.common.math.g
        public boolean d() {
            return this.f84316a == 0.0d;
        }

        @Override // com.google.common.math.g
        public boolean e() {
            return false;
        }

        @Override // com.google.common.math.g
        public double g() {
            return this.f84316a;
        }

        @Override // com.google.common.math.g
        public double h(double x10) {
            return (x10 * this.f84316a) + this.f84317b;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f84316a), Double.valueOf(this.f84317b));
        }

        d(double slope, double yIntercept, g inverse) {
            this.f84316a = slope;
            this.f84317b = yIntercept;
            this.f84318c = inverse;
        }
    }
}