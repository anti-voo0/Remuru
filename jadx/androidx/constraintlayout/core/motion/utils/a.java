package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: compiled from: ArcCurveFit.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f39087g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f39088h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f39089i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f39090j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f39091k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f39092l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f39093m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f39094n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f39095o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f39096p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f39097q = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double[] f39098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    C0313a[] f39099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f39100f = true;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArcCurveFit.java */
    private static class C0313a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f39101s = "Arc";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static double[] f39102t = new double[91];

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final double f39103u = 0.001d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double[] f39104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f39105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f39106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f39107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f39108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f39109f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f39110g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f39111h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f39112i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        double f39113j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        double f39114k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f39115l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f39116m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f39117n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f39118o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f39119p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f39120q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f39121r;

        C0313a(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            this.f39121r = false;
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            if (i10 == 1) {
                this.f39120q = true;
            } else if (i10 == 4) {
                this.f39120q = d17 > 0.0d;
            } else if (i10 != 5) {
                this.f39120q = false;
            } else {
                this.f39120q = d17 < 0.0d;
            }
            this.f39106c = d10;
            this.f39107d = d11;
            this.f39112i = 1.0d / (d11 - d10);
            if (3 == i10) {
                this.f39121r = true;
            }
            if (!this.f39121r && Math.abs(d16) >= f39103u && Math.abs(d17) >= f39103u) {
                this.f39104a = new double[101];
                boolean z10 = this.f39120q;
                this.f39113j = d16 * ((double) (z10 ? -1 : 1));
                this.f39114k = d17 * ((double) (z10 ? 1 : -1));
                this.f39115l = z10 ? d14 : d12;
                this.f39116m = z10 ? d13 : d15;
                a(d12, d13, d14, d15);
                this.f39117n = this.f39105b * this.f39112i;
                return;
            }
            this.f39121r = true;
            this.f39108e = d12;
            this.f39109f = d14;
            this.f39110g = d13;
            this.f39111h = d15;
            double dHypot = Math.hypot(d17, d16);
            this.f39105b = dHypot;
            this.f39117n = dHypot * this.f39112i;
            double d18 = this.f39107d;
            double d19 = this.f39106c;
            this.f39115l = d16 / (d18 - d19);
            this.f39116m = d17 / (d18 - d19);
        }

        private void a(double d10, double d11, double d12, double d13) {
            double d14 = d12 - d10;
            double d15 = d11 - d13;
            int i10 = 0;
            double dHypot = 0.0d;
            double d16 = 0.0d;
            double d17 = 0.0d;
            while (true) {
                if (i10 >= f39102t.length) {
                    break;
                }
                int i11 = i10;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (r15.length - 1)));
                double dSin = Math.sin(radians) * d14;
                double dCos = Math.cos(radians) * d15;
                if (i11 > 0) {
                    dHypot += Math.hypot(dSin - d16, dCos - d17);
                    f39102t[i11] = dHypot;
                }
                i10 = i11 + 1;
                d16 = dSin;
                d17 = dCos;
            }
            this.f39105b = dHypot;
            int i12 = 0;
            while (true) {
                double[] dArr = f39102t;
                if (i12 >= dArr.length) {
                    break;
                }
                dArr[i12] = dArr[i12] / dHypot;
                i12++;
            }
            int i13 = 0;
            while (true) {
                if (i13 >= this.f39104a.length) {
                    return;
                }
                double length = ((double) i13) / ((double) (r1.length - 1));
                int iBinarySearch = Arrays.binarySearch(f39102t, length);
                if (iBinarySearch >= 0) {
                    this.f39104a[i13] = ((double) iBinarySearch) / ((double) (f39102t.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f39104a[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double[] dArr2 = f39102t;
                    double d18 = dArr2[i15];
                    this.f39104a[i13] = (((length - d18) / (dArr2[i14 - 1] - d18)) + ((double) i15)) / ((double) (dArr2.length - 1));
                }
                i13++;
            }
        }

        double b() {
            double d10 = this.f39113j * this.f39119p;
            double dHypot = this.f39117n / Math.hypot(d10, (-this.f39114k) * this.f39118o);
            return this.f39120q ? (-d10) * dHypot : d10 * dHypot;
        }

        double c() {
            double d10 = this.f39113j * this.f39119p;
            double d11 = (-this.f39114k) * this.f39118o;
            double dHypot = this.f39117n / Math.hypot(d10, d11);
            return this.f39120q ? (-d11) * dHypot : d11 * dHypot;
        }

        public double d(double d10) {
            return this.f39115l;
        }

        public double e(double d10) {
            return this.f39116m;
        }

        public double f(double d10) {
            double d11 = (d10 - this.f39106c) * this.f39112i;
            double d12 = this.f39108e;
            return b0.f.a(this.f39109f, d12, d11, d12);
        }

        public double g(double d10) {
            double d11 = (d10 - this.f39106c) * this.f39112i;
            double d12 = this.f39110g;
            return b0.f.a(this.f39111h, d12, d11, d12);
        }

        double h() {
            return (this.f39113j * this.f39118o) + this.f39115l;
        }

        double i() {
            return (this.f39114k * this.f39119p) + this.f39116m;
        }

        double j(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f39104a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return b0.f.a(dArr[i10 + 1], d12, d11, d12);
        }

        void k(double d10) {
            double dJ = j((this.f39120q ? this.f39107d - d10 : d10 - this.f39106c) * this.f39112i) * 1.5707963267948966d;
            this.f39118o = Math.sin(dJ);
            this.f39119p = Math.cos(dJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f39098d = dArr;
        this.f39099e = new C0313a[dArr.length - 1];
        int i10 = 1;
        int i11 = 1;
        int i12 = 0;
        while (true) {
            C0313a[] c0313aArr = this.f39099e;
            if (i12 >= c0313aArr.length) {
                return;
            }
            int i13 = iArr[i12];
            int i14 = 3;
            if (i13 != 0) {
                if (i13 == 1) {
                    i10 = 1;
                    i14 = i10;
                } else {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            i14 = 4;
                            if (i13 != 4) {
                                i14 = 5;
                                if (i13 != 5) {
                                    i14 = i11;
                                }
                            }
                        } else {
                            if (i10 == 1) {
                            }
                            i14 = i10;
                        }
                    }
                    i10 = 2;
                    i14 = i10;
                }
            }
            double d10 = dArr[i12];
            int i15 = i12 + 1;
            double d11 = dArr[i15];
            double[] dArr3 = dArr2[i12];
            double d12 = dArr3[0];
            double d13 = dArr3[1];
            double[] dArr4 = dArr2[i15];
            c0313aArr[i12] = new C0313a(i14, d10, d11, d12, d13, dArr4[0], dArr4[1]);
            i12 = i15;
            i11 = i14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public double c(double d10, int i10) {
        int i11 = 0;
        if (this.f39100f) {
            C0313a[] c0313aArr = this.f39099e;
            C0313a c0313a = c0313aArr[0];
            double d11 = c0313a.f39106c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0313a.f39121r) {
                    if (i10 == 0) {
                        return (d12 * this.f39099e[0].d(d11)) + c0313a.f(d11);
                    }
                    return (d12 * this.f39099e[0].e(d11)) + c0313a.g(d11);
                }
                c0313a.k(d11);
                if (i10 == 0) {
                    return (d12 * this.f39099e[0].b()) + this.f39099e[0].h();
                }
                return (d12 * this.f39099e[0].c()) + this.f39099e[0].i();
            }
            if (d10 > c0313aArr[c0313aArr.length - 1].f39107d) {
                double d13 = c0313aArr[c0313aArr.length - 1].f39107d;
                double d14 = d10 - d13;
                int length = c0313aArr.length - 1;
                if (i10 == 0) {
                    return (d14 * this.f39099e[length].d(d13)) + c0313aArr[length].f(d13);
                }
                return (d14 * this.f39099e[length].e(d13)) + c0313aArr[length].g(d13);
            }
        } else {
            C0313a[] c0313aArr2 = this.f39099e;
            double d15 = c0313aArr2[0].f39106c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0313aArr2[c0313aArr2.length - 1].f39107d) {
                d10 = c0313aArr2[c0313aArr2.length - 1].f39107d;
            }
        }
        while (true) {
            C0313a[] c0313aArr3 = this.f39099e;
            if (i11 >= c0313aArr3.length) {
                return Double.NaN;
            }
            C0313a c0313a2 = c0313aArr3[i11];
            if (d10 <= c0313a2.f39107d) {
                if (c0313a2.f39121r) {
                    return i10 == 0 ? c0313a2.f(d10) : c0313a2.g(d10);
                }
                c0313a2.k(d10);
                return i10 == 0 ? this.f39099e[i11].h() : this.f39099e[i11].i();
            }
            i11++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public void d(double d10, double[] dArr) {
        if (this.f39100f) {
            C0313a[] c0313aArr = this.f39099e;
            C0313a c0313a = c0313aArr[0];
            double d11 = c0313a.f39106c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0313a.f39121r) {
                    dArr[0] = (this.f39099e[0].d(d11) * d12) + c0313a.f(d11);
                    dArr[1] = (d12 * this.f39099e[0].e(d11)) + this.f39099e[0].g(d11);
                    return;
                }
                c0313a.k(d11);
                dArr[0] = (this.f39099e[0].b() * d12) + this.f39099e[0].h();
                dArr[1] = (d12 * this.f39099e[0].c()) + this.f39099e[0].i();
                return;
            }
            if (d10 > c0313aArr[c0313aArr.length - 1].f39107d) {
                double d13 = c0313aArr[c0313aArr.length - 1].f39107d;
                double d14 = d10 - d13;
                int length = c0313aArr.length - 1;
                C0313a c0313a2 = c0313aArr[length];
                if (c0313a2.f39121r) {
                    dArr[0] = (this.f39099e[length].d(d13) * d14) + c0313a2.f(d13);
                    dArr[1] = (d14 * this.f39099e[length].e(d13)) + this.f39099e[length].g(d13);
                    return;
                }
                c0313a2.k(d10);
                dArr[0] = (this.f39099e[length].b() * d14) + this.f39099e[length].h();
                dArr[1] = (d14 * this.f39099e[length].c()) + this.f39099e[length].i();
                return;
            }
        } else {
            C0313a[] c0313aArr2 = this.f39099e;
            double d15 = c0313aArr2[0].f39106c;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > c0313aArr2[c0313aArr2.length - 1].f39107d) {
                d10 = c0313aArr2[c0313aArr2.length - 1].f39107d;
            }
        }
        int i10 = 0;
        while (true) {
            C0313a[] c0313aArr3 = this.f39099e;
            if (i10 >= c0313aArr3.length) {
                return;
            }
            C0313a c0313a3 = c0313aArr3[i10];
            if (d10 <= c0313a3.f39107d) {
                if (c0313a3.f39121r) {
                    dArr[0] = c0313a3.f(d10);
                    dArr[1] = this.f39099e[i10].g(d10);
                    return;
                } else {
                    c0313a3.k(d10);
                    dArr[0] = this.f39099e[i10].h();
                    dArr[1] = this.f39099e[i10].i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public void e(double d10, float[] fArr) {
        if (this.f39100f) {
            C0313a[] c0313aArr = this.f39099e;
            C0313a c0313a = c0313aArr[0];
            double d11 = c0313a.f39106c;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c0313a.f39121r) {
                    fArr[0] = (float) ((this.f39099e[0].d(d11) * d12) + c0313a.f(d11));
                    fArr[1] = (float) ((d12 * this.f39099e[0].e(d11)) + this.f39099e[0].g(d11));
                    return;
                }
                c0313a.k(d11);
                fArr[0] = (float) ((this.f39099e[0].b() * d12) + this.f39099e[0].h());
                fArr[1] = (float) ((d12 * this.f39099e[0].c()) + this.f39099e[0].i());
                return;
            }
            if (d10 > c0313aArr[c0313aArr.length - 1].f39107d) {
                double d13 = c0313aArr[c0313aArr.length - 1].f39107d;
                double d14 = d10 - d13;
                int length = c0313aArr.length - 1;
                C0313a c0313a2 = c0313aArr[length];
                if (!c0313a2.f39121r) {
                    c0313a2.k(d10);
                    fArr[0] = (float) this.f39099e[length].h();
                    fArr[1] = (float) this.f39099e[length].i();
                    return;
                } else {
                    fArr[0] = (float) ((this.f39099e[length].d(d13) * d14) + c0313a2.f(d13));
                    fArr[1] = (float) ((d14 * this.f39099e[length].e(d13)) + this.f39099e[length].g(d13));
                    return;
                }
            }
        } else {
            C0313a[] c0313aArr2 = this.f39099e;
            double d15 = c0313aArr2[0].f39106c;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c0313aArr2[c0313aArr2.length - 1].f39107d) {
                d10 = c0313aArr2[c0313aArr2.length - 1].f39107d;
            }
        }
        int i10 = 0;
        while (true) {
            C0313a[] c0313aArr3 = this.f39099e;
            if (i10 >= c0313aArr3.length) {
                return;
            }
            C0313a c0313a3 = c0313aArr3[i10];
            if (d10 <= c0313a3.f39107d) {
                if (c0313a3.f39121r) {
                    fArr[0] = (float) c0313a3.f(d10);
                    fArr[1] = (float) this.f39099e[i10].g(d10);
                    return;
                } else {
                    c0313a3.k(d10);
                    fArr[0] = (float) this.f39099e[i10].h();
                    fArr[1] = (float) this.f39099e[i10].i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public double f(double d10, int i10) {
        C0313a[] c0313aArr = this.f39099e;
        int i11 = 0;
        double d11 = c0313aArr[0].f39106c;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > c0313aArr[c0313aArr.length - 1].f39107d) {
            d10 = c0313aArr[c0313aArr.length - 1].f39107d;
        }
        while (true) {
            C0313a[] c0313aArr2 = this.f39099e;
            if (i11 >= c0313aArr2.length) {
                return Double.NaN;
            }
            C0313a c0313a = c0313aArr2[i11];
            if (d10 <= c0313a.f39107d) {
                if (c0313a.f39121r) {
                    return i10 == 0 ? c0313a.d(d10) : c0313a.e(d10);
                }
                c0313a.k(d10);
                return i10 == 0 ? this.f39099e[i11].b() : this.f39099e[i11].c();
            }
            i11++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public void g(double d10, double[] dArr) {
        C0313a[] c0313aArr = this.f39099e;
        double d11 = c0313aArr[0].f39106c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0313aArr[c0313aArr.length - 1].f39107d) {
            d10 = c0313aArr[c0313aArr.length - 1].f39107d;
        }
        int i10 = 0;
        while (true) {
            C0313a[] c0313aArr2 = this.f39099e;
            if (i10 >= c0313aArr2.length) {
                return;
            }
            C0313a c0313a = c0313aArr2[i10];
            if (d10 <= c0313a.f39107d) {
                if (c0313a.f39121r) {
                    dArr[0] = c0313a.d(d10);
                    dArr[1] = this.f39099e[i10].e(d10);
                    return;
                } else {
                    c0313a.k(d10);
                    dArr[0] = this.f39099e[i10].b();
                    dArr[1] = this.f39099e[i10].c();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.b
    public double[] h() {
        return this.f39098d;
    }
}