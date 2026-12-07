package com.google.common.math;

import com.google.common.base.j0;
import java.lang.Comparable;
import java.lang.Number;
import java.math.RoundingMode;

/* JADX INFO: compiled from: ToDoubleRounder.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@e
abstract class p<X extends Number & Comparable<X>> {

    /* JADX INFO: compiled from: ToDoubleRounder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84358a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f84358a = iArr;
            try {
                iArr[RoundingMode.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84358a[RoundingMode.HALF_EVEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84358a[RoundingMode.HALF_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84358a[RoundingMode.HALF_UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f84358a[RoundingMode.FLOOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f84358a[RoundingMode.CEILING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f84358a[RoundingMode.UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f84358a[RoundingMode.UNNECESSARY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    p() {
    }

    abstract X a(X a10, X b10);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final double b(X x10, RoundingMode mode) {
        Number numberE;
        double dNextUp;
        int iCompareTo;
        j0.F(x10, "x");
        j0.F(mode, "mode");
        double dC = c(x10);
        if (Double.isInfinite(dC)) {
            switch (a.f84358a[mode.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return ((double) d(x10)) * Double.MAX_VALUE;
                case 5:
                    return dC == Double.POSITIVE_INFINITY ? Double.MAX_VALUE : Double.NEGATIVE_INFINITY;
                case 6:
                    return dC == Double.POSITIVE_INFINITY ? Double.POSITIVE_INFINITY : -1.7976931348623157E308d;
                case 7:
                    break;
                case 8:
                    throw new ArithmeticException(x10 + " cannot be represented precisely as a double");
                default:
                    Number numberE2 = e(dC, RoundingMode.UNNECESSARY);
                    int iCompareTo2 = ((Comparable) x10).compareTo(numberE2);
                    int[] iArr = a.f84358a;
                    switch (iArr[mode.ordinal()]) {
                        case 1:
                            if (d(x10) >= 0) {
                                if (iCompareTo2 < 0) {
                                    return -Math.nextUp(-dC);
                                }
                            } else if (iCompareTo2 > 0) {
                                return Math.nextUp(dC);
                            }
                        case 2:
                        case 3:
                        case 4:
                            if (iCompareTo2 >= 0) {
                                dNextUp = Math.nextUp(dC);
                                if (dNextUp != Double.POSITIVE_INFINITY) {
                                    numberE = e(dNextUp, RoundingMode.CEILING);
                                    iCompareTo = ((Comparable) a(x10, numberE2)).compareTo(a(numberE, x10));
                                    if (iCompareTo >= 0) {
                                        if (iCompareTo <= 0) {
                                            int i10 = iArr[mode.ordinal()];
                                            if (i10 != 2) {
                                                if (i10 != 3) {
                                                    if (i10 != 4) {
                                                        throw new AssertionError("impossible");
                                                    }
                                                    if (d(x10) >= 0) {
                                                    }
                                                } else if (d(x10) >= 0) {
                                                }
                                            } else if ((Double.doubleToRawLongBits(dC) & 1) == 0) {
                                            }
                                        }
                                        return dNextUp;
                                    }
                                    return dC;
                                }
                            } else {
                                double d10 = -Math.nextUp(-dC);
                                if (d10 != Double.NEGATIVE_INFINITY) {
                                    Number numberE3 = e(d10, RoundingMode.FLOOR);
                                    numberE = numberE2;
                                    numberE2 = numberE3;
                                    dNextUp = dC;
                                    dC = d10;
                                    iCompareTo = ((Comparable) a(x10, numberE2)).compareTo(a(numberE, x10));
                                    if (iCompareTo >= 0) {
                                    }
                                    return dC;
                                }
                            }
                        case 5:
                            if (iCompareTo2 < 0) {
                                return -Math.nextUp(-dC);
                            }
                            break;
                        case 6:
                            if (iCompareTo2 > 0) {
                                return Math.nextUp(dC);
                            }
                            break;
                        case 7:
                            if (d(x10) >= 0) {
                                if (iCompareTo2 > 0) {
                                    return Math.nextUp(dC);
                                }
                            } else if (iCompareTo2 < 0) {
                                return -Math.nextUp(-dC);
                            }
                        case 8:
                            i.k(iCompareTo2 == 0);
                            return dC;
                        default:
                            throw new AssertionError("impossible");
                    }
                    break;
            }
        }
        return dC;
    }

    abstract double c(X x10);

    abstract int d(X x10);

    abstract X e(double d10, RoundingMode mode);
}