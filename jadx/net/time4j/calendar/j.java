package net.time4j.calendar;

import java.util.Locale;
import net.time4j.calendar.j;
import net.time4j.calendar.m0;
import net.time4j.calendar.n;
import net.time4j.g1;

/* JADX INFO: compiled from: EastAsianCalendar.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class j<U, D extends j<U, D>> extends net.time4j.engine.n<U, D> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f113308g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f113309h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f113310i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f113311j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f113312k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f113313l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f113314m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f113315n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f113316o = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f113317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f113318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient l f113319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f113320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient long f113321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f113322f;

    /* JADX INFO: compiled from: EastAsianCalendar.java */
    private static class b<D extends j<?, D>> implements net.time4j.engine.a0<D, g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<?> f113323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f113324b;

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(D d10) {
            return this.f113323a;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(D d10) {
            return this.f113323a;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public g u(D d10) {
            return g.r(d10.t0() == 94 ? 56 : 60);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public g v(D d10) {
            return this.f113324b ? d10.t0() == 75 ? g.r(10) : g.r(1) : d10.t0() == 72 ? g.r(22) : g.r(1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public g p(D d10) {
            return d10.J0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(D d10, g gVar) {
            return gVar != null && v(d10).compareTo(gVar) <= 0 && u(d10).compareTo(gVar) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public D o(D d10, g gVar, boolean z10) {
            if (!l(d10, gVar)) {
                throw new IllegalArgumentException("Invalid cyclic year: " + gVar);
            }
            h<D> hVarS0 = d10.s0();
            int iW = d10.w();
            l lVarB0 = d10.B0();
            int number = gVar.getNumber();
            int iT0 = d10.t0();
            if (lVarB0.e() && lVarB0.getNumber() != hVarS0.k(iT0, number)) {
                lVarB0 = l.f(lVarB0.getNumber());
            }
            l lVar = lVarB0;
            if (iW <= 29) {
                return (D) hVarS0.i(iT0, number, lVar, iW, hVarS0.y(iT0, number, lVar, iW));
            }
            long jY = hVarS0.y(iT0, number, lVar, 1);
            int iMin = Math.min(iW, hVarS0.f(jY).O0());
            return (D) hVarS0.i(iT0, number, lVar, iMin, (jY + ((long) iMin)) - 1);
        }

        private b(net.time4j.engine.q<?> qVar, boolean z10) {
            this.f113323a = qVar;
            this.f113324b = z10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: EastAsianCalendar.java */
    static class c<D extends j<?, D>> implements net.time4j.engine.o0<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113325a;

        c(int i10) {
            this.f113325a = i10;
        }

        private static <D extends j<?, D>> long e(D d10, D d11, int i10) {
            int iA;
            D d12;
            D d13;
            int iK;
            h<D> hVarS0 = d10.s0();
            if (i10 == 0) {
                return e(d10, d11, 1) / 60;
            }
            if (i10 == 1) {
                int number = ((d11.J0().getNumber() + (d11.t0() * 60)) - (d10.t0() * 60)) - d10.J0().getNumber();
                if (number > 0) {
                    int iA2 = d10.B0().compareTo(d11.B0());
                    if (iA2 > 0 || (iA2 == 0 && d10.w() > d11.w())) {
                        number--;
                    }
                } else if (number < 0 && ((iA = d10.B0().compareTo(d11.B0())) < 0 || (iA == 0 && d10.w() < d11.w()))) {
                    number++;
                }
                return number;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    return (d11.d() - d10.d()) / 7;
                }
                if (i10 == 4) {
                    return d11.d() - d10.d();
                }
                throw new UnsupportedOperationException();
            }
            boolean Z = d10.n(d11);
            if (Z) {
                d13 = d10;
                d12 = d11;
            } else {
                d12 = d10;
                d13 = d11;
            }
            int iT0 = d12.t0();
            int number2 = d12.J0().getNumber();
            l lVarB0 = d12.B0();
            int number3 = lVarB0.getNumber();
            boolean zE = lVarB0.e();
            int iK2 = hVarS0.k(iT0, number2);
            int i11 = 0;
            while (true) {
                if (iT0 == d13.t0() && number2 == d13.J0().getNumber() && lVarB0.equals(d13.B0())) {
                    break;
                }
                if (zE) {
                    number3++;
                    zE = false;
                } else if (iK2 == number3) {
                    zE = true;
                } else {
                    number3++;
                }
                if (!zE) {
                    if (number3 == 13) {
                        number2++;
                        if (number2 == 61) {
                            iT0++;
                            number2 = 1;
                        }
                        iK = hVarS0.k(iT0, number2);
                        number3 = 1;
                    } else if (number3 == 0) {
                        number2--;
                        if (number2 == 0) {
                            iT0--;
                            number2 = 60;
                        }
                        iK = hVarS0.k(iT0, number2);
                        number3 = 12;
                    }
                    iK2 = iK;
                }
                lVarB0 = l.f(number3);
                if (zE) {
                    lVarB0 = lVarB0.g();
                }
                i11++;
            }
            if (i11 > 0 && d12.w() > d13.w()) {
                i11--;
            }
            if (Z) {
                i11 = -i11;
            }
            return i11;
        }

        private static void f(long j10) {
            if (j10 > 1200 || j10 < -1200) {
                throw new ArithmeticException("Month arithmetic limited to delta not greater than 1200.");
            }
        }

        private static <D extends j<?, D>> D g(int i10, int i11, l lVar, int i12, h<D> hVar) {
            if (i12 <= 29) {
                return (D) hVar.i(i10, i11, lVar, i12, hVar.y(i10, i11, lVar, i12));
            }
            long jY = hVar.y(i10, i11, lVar, 1);
            int iMin = Math.min(i12, hVar.f(jY).O0());
            return (D) hVar.i(i10, i11, lVar, iMin, (jY + ((long) iMin)) - 1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1, types: [int] */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v11 */
        /* JADX WARN: Type inference failed for: r14v12 */
        /* JADX WARN: Type inference failed for: r14v13 */
        /* JADX WARN: Type inference failed for: r14v14 */
        /* JADX WARN: Type inference failed for: r14v15 */
        /* JADX WARN: Type inference failed for: r14v16 */
        /* JADX WARN: Type inference failed for: r14v17 */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Type inference failed for: r14v5 */
        /* JADX WARN: Type inference failed for: r14v6 */
        /* JADX WARN: Type inference failed for: r14v7 */
        /* JADX WARN: Type inference failed for: r14v8 */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v3, types: [int] */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v6, types: [int] */
        /* JADX WARN: Type inference failed for: r5v7 */
        /* JADX WARN: Type inference failed for: r5v9, types: [int] */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public D b(D d10, long j10) {
            boolean z10;
            ?? r14;
            long jI = j10;
            h<D> hVarS0 = d10.s0();
            int iW = d10.w();
            int iT0 = d10.t0();
            int number = d10.J0().getNumber();
            l lVarB0 = d10.B0();
            int i10 = this.f113325a;
            boolean z11 = true;
            if (i10 == 0) {
                jI = net.time4j.base.c.i(jI, 60L);
            } else if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        jI = net.time4j.base.c.i(jI, 7L);
                    } else if (i10 != 4) {
                        throw new UnsupportedOperationException();
                    }
                    return (D) hVarS0.f(net.time4j.base.c.f(d10.d(), jI));
                }
                f(jI);
                long j11 = 0;
                int i11 = jI > 0 ? 1 : -1;
                int number2 = lVarB0.getNumber();
                boolean zE = lVarB0.e();
                int iK = hVarS0.k(iT0, number);
                ?? r52 = number;
                ?? r142 = number2;
                while (jI != j11) {
                    if (zE) {
                        zE = false;
                        ?? r143 = r142;
                        if (i11 == z11) {
                            r143 = r142 + 1;
                        }
                        z10 = z11;
                        r14 = r143;
                    } else if (i11 == z11 && iK == r142) {
                        zE = z11;
                        z10 = zE;
                        r14 = r142;
                    } else {
                        if (i11 == -1) {
                            z10 = z11;
                            if (iK == r142 - 1) {
                                zE = z10;
                                r14 = r142 - 1;
                            }
                        } else {
                            z10 = z11;
                        }
                        r14 = r142 + i11;
                    }
                    if (!zE) {
                        if (r14 == 13) {
                            int i12 = r52 + 1;
                            r52 = i12;
                            if (i12 == 61) {
                                iT0++;
                                r52 = z10;
                            }
                            iK = hVarS0.k(iT0, r52);
                            r14 = z10;
                        } else if (r14 == 0) {
                            int i13 = r52 - 1;
                            r52 = i13;
                            if (i13 == 0) {
                                iT0--;
                                r52 = 60;
                            }
                            r14 = 12;
                            iK = hVarS0.k(iT0, r52);
                        }
                    }
                    jI -= (long) i11;
                    z11 = z10;
                    j11 = 0;
                    r52 = r52;
                    r142 = r14;
                }
                l lVarF = l.f(r142);
                if (zE) {
                    lVarF = lVarF.g();
                }
                return (D) g(iT0, r52, lVarF, iW, hVarS0);
            }
            long jF = net.time4j.base.c.f(((iT0 * 60) + number) - 1, jI);
            int iG = net.time4j.base.c.g(net.time4j.base.c.b(jF, 60));
            int iD = net.time4j.base.c.d(jF, 60) + 1;
            if (lVarB0.e() && hVarS0.k(iG, iD) != lVarB0.getNumber()) {
                lVarB0 = l.f(lVarB0.getNumber());
            }
            return (D) g(iG, iD, lVarB0, iW, hVarS0);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(D d10, D d11) {
            return e(d10, d11, this.f113325a);
        }
    }

    /* JADX INFO: compiled from: EastAsianCalendar.java */
    private static class d<D extends j<?, D>> implements net.time4j.engine.e0<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<?> f113326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f113327b;

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(D d10) {
            return this.f113326a;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(D d10) {
            return this.f113326a;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(D d10) {
            int i10 = this.f113327b;
            if (i10 == 0) {
                return d10.w();
            }
            if (i10 == 1) {
                return d10.y0();
            }
            if (i10 == 2) {
                int number = d10.B0().getNumber();
                int iA0 = d10.A0();
                return ((iA0 <= 0 || iA0 >= number) && !d10.B0().e()) ? number : number + 1;
            }
            if (i10 == 3) {
                return d10.t0();
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113327b);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer u(D d10) {
            int iO0;
            int i10 = this.f113327b;
            if (i10 == 0) {
                iO0 = d10.O0();
            } else if (i10 == 1) {
                iO0 = d10.P0();
            } else if (i10 == 2) {
                iO0 = d10.L0() ? 13 : 12;
            } else {
                if (i10 != 3) {
                    throw new UnsupportedOperationException("Unknown element index: " + this.f113327b);
                }
                h<D> hVarS0 = d10.s0();
                iO0 = hVarS0.f(hVarS0.e()).t0();
            }
            return Integer.valueOf(iO0);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer v(D d10) {
            if (this.f113327b != 3) {
                return 1;
            }
            h<D> hVarS0 = d10.s0();
            return Integer.valueOf(hVarS0.f(hVarS0.g()).t0());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer p(D d10) {
            return Integer.valueOf(getInt(d10));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean k(D d10, int i10) {
            if (i10 < 1) {
                return false;
            }
            int i11 = this.f113327b;
            if (i11 == 0) {
                if (i10 > 30) {
                    return false;
                }
                if (i10 == 30 && d10.O0() != 30) {
                    return false;
                }
            } else if (i11 == 1) {
                if (i10 > d10.P0()) {
                    return false;
                }
            } else if (i11 == 2) {
                if (i10 > 12 && (i10 != 13 || d10.A0() <= 0)) {
                    return false;
                }
            } else {
                if (i11 != 3) {
                    throw new UnsupportedOperationException("Unknown element index: " + this.f113327b);
                }
                h<D> hVarS0 = d10.s0();
                int iT0 = hVarS0.f(hVarS0.g()).t0();
                int iT02 = hVarS0.f(hVarS0.e()).t0();
                if (i10 < iT0 || i10 > iT02) {
                    return false;
                }
            }
            return true;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean l(D d10, Integer num) {
            return num != null && k(d10, num.intValue());
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public D d(D d10, int i10, boolean z10) {
            int i11 = this.f113327b;
            if (i11 == 0) {
                if (z10) {
                    return (D) d10.s0().f((d10.d() + ((long) i10)) - ((long) d10.w()));
                }
                if (i10 < 1 || i10 > 30 || (i10 == 30 && d10.O0() < 30)) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Day of month out of range: ", i10));
                }
                return (D) d10.s0().i(d10.t0(), d10.J0().getNumber(), d10.B0(), i10, (d10.d() + ((long) i10)) - ((long) d10.w()));
            }
            if (i11 == 1) {
                if (z10 || (i10 >= 1 && i10 <= d10.P0())) {
                    return (D) d10.s0().f((d10.d() + ((long) i10)) - ((long) d10.y0()));
                }
                throw new IllegalArgumentException(android.support.v4.media.a.a("Day of year out of range: ", i10));
            }
            boolean z11 = false;
            if (i11 != 2) {
                if (i11 == 3) {
                    if (k(d10, i10)) {
                        return (D) new c(0).b(d10, i10 - d10.t0());
                    }
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Sexagesimal cycle out of range: ", i10));
                }
                throw new UnsupportedOperationException("Unknown element index: " + this.f113327b);
            }
            if (!k(d10, i10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Ordinal month out of range: ", i10));
            }
            int iA0 = d10.A0();
            if (iA0 > 0 && iA0 < i10) {
                boolean z12 = i10 == iA0 + 1;
                i10--;
                z11 = z12;
            }
            l lVarF = l.f(i10);
            if (z11) {
                lVarF = lVarF.g();
            }
            return (D) e.l(d10, lVarF);
        }

        @Override // net.time4j.engine.a0
        public D o(D d10, Integer num, boolean z10) {
            if (num != null) {
                return (D) d(d10, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing element value.");
        }

        private d(int i10, net.time4j.engine.q<?> qVar) {
            this.f113327b = i10;
            this.f113326a = qVar;
        }
    }

    /* JADX INFO: compiled from: EastAsianCalendar.java */
    private static class e<D extends j<?, D>> implements net.time4j.engine.a0<D, l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<?> f113328a;

        static <D extends j<?, D>> D l(D d10, l lVar) {
            h<D> hVarS0 = d10.s0();
            int iW = d10.w();
            int number = d10.J0().getNumber();
            if (iW <= 29) {
                return (D) hVarS0.i(d10.t0(), number, lVar, iW, hVarS0.y(d10.t0(), number, lVar, iW));
            }
            long jY = hVarS0.y(d10.t0(), number, lVar, 1);
            int iMin = Math.min(iW, hVarS0.f(jY).O0());
            return (D) hVarS0.i(d10.t0(), number, lVar, iMin, (jY + ((long) iMin)) - 1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(D d10) {
            return this.f113328a;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(D d10) {
            return this.f113328a;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public l u(D d10) {
            return l.f(12);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public l v(D d10) {
            return l.f(1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public l p(D d10) {
            return d10.B0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(D d10, l lVar) {
            if (lVar != null) {
                return !lVar.e() || lVar.getNumber() == d10.A0();
            }
            return false;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public D o(D d10, l lVar, boolean z10) {
            if (l(d10, lVar)) {
                return (D) l(d10, lVar);
            }
            throw new IllegalArgumentException("Invalid month: " + lVar);
        }

        private e(net.time4j.engine.q<?> qVar) {
            this.f113328a = qVar;
        }
    }

    j(int i10, int i11, l lVar, int i12, long j10) {
        this.f113317a = i10;
        this.f113318b = i11;
        this.f113319c = lVar;
        this.f113320d = i12;
        this.f113321e = j10;
        this.f113322f = s0().k(i10, i11);
    }

    static <D extends j<?, D>> net.time4j.engine.a0<D, Integer> C0(net.time4j.engine.q<?> qVar) {
        return new d(2, qVar);
    }

    static <D extends j<?, D>> net.time4j.engine.a0<D, l> D0(net.time4j.engine.q<?> qVar) {
        return new e(qVar);
    }

    static <D extends j<?, D>> net.time4j.engine.o0<D> H0(int i10) {
        return new c(i10);
    }

    static <D extends j<?, D>> net.time4j.engine.a0<D, g> I0(net.time4j.engine.q<?> qVar) {
        return new b(qVar, true);
    }

    static <D extends j<?, D>> net.time4j.engine.a0<D, g> K0(net.time4j.engine.q<?> qVar) {
        return new b(qVar, false);
    }

    private long Q0(int i10) {
        return s0().v(this.f113317a, this.f113318b + i10);
    }

    static <D extends j<?, D>> net.time4j.engine.a0<D, Integer> u0(net.time4j.engine.q<?> qVar) {
        return new d(3, qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <D extends j<?, D>> net.time4j.engine.a0<D, Integer> v0() {
        return new d(0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <D extends j<?, D>> net.time4j.engine.a0<D, Integer> z0() {
        return new d(1, null);
    }

    int A0() {
        return this.f113322f;
    }

    public l B0() {
        return this.f113319c;
    }

    public m0 E0() {
        int iD = net.time4j.base.c.d(net.time4j.engine.b0.RATA_DIE.h(this.f113321e, net.time4j.engine.b0.UTC) - 45, 60);
        return m0.j(iD != 0 ? iD : 60);
    }

    public m0 F0() {
        int iC = net.time4j.base.c.c(G0().d() + 1, 12);
        m0.a aVar = m0.a.values()[iC];
        int iF = new n.a(((Integer) v(net.time4j.calendar.d.f113148a)).intValue()).f();
        if (iC <= 2) {
            long jD = n0.MINOR_11_DAXUE_255.o(d0(net.time4j.engine.i.i(this.f113321e - Q0(0)))).d();
            long j10 = this.f113321e;
            if (j10 >= jD && j10 < Q0(1)) {
                iF++;
            }
        }
        return m0.k(m0.b.values()[net.time4j.base.c.c(((iF - 1) * 12) + iC + 2, 10)], aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n0 G0() {
        return m.H().p((j) A());
    }

    public g J0() {
        return g.r(this.f113318b);
    }

    public boolean L0() {
        return this.f113322f > 0;
    }

    public int O0() {
        return (int) (((((long) this.f113320d) + s0().u(this.f113321e + 1)) - this.f113321e) - 1);
    }

    public int P0() {
        int i10 = this.f113317a;
        int i11 = 1;
        int i12 = this.f113318b + 1;
        if (i12 > 60) {
            i10++;
        } else {
            i11 = i12;
        }
        return (int) (s0().v(i10, i11) - s0().v(this.f113317a, this.f113318b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public D R0() {
        j jVarF = (j) A();
        h<D> hVarS0 = jVarF.s0();
        int iT0 = jVarF.t0();
        int number = jVarF.J0().getNumber();
        while (true) {
            int iK = hVarS0.k(iT0, number);
            if (iK > 0) {
                l lVarG = l.f(iK).g();
                if (jVarF.B0().compareTo(lVarG) < 0) {
                    return (D) hVarS0.f(hVarS0.y(iT0, number, lVarG, 1));
                }
            }
            number++;
            if (number > 60) {
                iT0++;
                number = 1;
            }
            jVarF = hVarS0.f(hVarS0.y(iT0, number, l.f(1), 1));
        }
    }

    @Override // net.time4j.engine.n, net.time4j.engine.h
    public long d() {
        return this.f113321e;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f113317a == jVar.f113317a && this.f113318b == jVar.f113318b && this.f113320d == jVar.f113320d && this.f113319c.equals(jVar.f113319c) && this.f113321e == jVar.f113321e) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        long j10 = this.f113321e;
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public net.time4j.u<D> k0(net.time4j.m0 m0Var) {
        return net.time4j.u.g((net.time4j.engine.n) A(), m0Var);
    }

    public net.time4j.u<D> q0(int i10, int i11) {
        return k0(net.time4j.m0.g1(i10, i11));
    }

    public l r0() {
        int iK = s0().k(t0(), J0().getNumber());
        if (iK == 0) {
            return null;
        }
        return l.f(iK).g();
    }

    abstract h<D> s0();

    int t0() {
        return this.f113317a;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strValue = ((net.time4j.format.c) getClass().getAnnotation(net.time4j.format.c.class)).value();
        if (strValue.equals("dangi")) {
            strValue = "korean";
        }
        sb2.append(strValue);
        sb2.append('[');
        sb2.append(J0().g(Locale.ROOT));
        sb2.append('(');
        sb2.append(s(net.time4j.calendar.d.f113148a));
        sb2.append(")-");
        sb2.append(this.f113319c.toString());
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f113320d < 10) {
            sb2.append('0');
        }
        return androidx.collection.j0.a(sb2, this.f113320d, ']');
    }

    public int w() {
        return this.f113320d;
    }

    public g1 x0() {
        return g1.k(net.time4j.base.c.d(this.f113321e + 5, 7) + 1);
    }

    public int y0() {
        return (int) ((this.f113321e - s0().v(this.f113317a, this.f113318b)) + 1);
    }
}