package net.time4j.format.expert;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.time4j.format.expert.c;
import net.time4j.i1;
import net.time4j.m0;

/* JADX INFO: compiled from: PatternType.java */
/* JADX INFO: loaded from: classes7.dex */
public enum a0 {
    CLDR,
    SIMPLE_DATE_FORMAT,
    CLDR_24,
    CLDR_DATE,
    DYNAMIC;

    /* JADX INFO: compiled from: PatternType.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113568a;

        static {
            int[] iArr = new int[a0.values().length];
            f113568a = iArr;
            try {
                iArr[a0.CLDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113568a[a0.SIMPLE_DATE_FORMAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113568a[a0.CLDR_24.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113568a[a0.CLDR_DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113568a[a0.DYNAMIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void a(c.d<?> dVar, net.time4j.engine.q<? extends Enum> qVar, int i10) {
        dVar.C(qVar, i10, 9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void b(c.d<?> dVar, net.time4j.engine.q<? extends Enum> qVar) {
        dVar.K(qVar);
    }

    private static void c(c.d<?> dVar, int i10) {
        if (i10 == 1) {
            dVar.p(net.time4j.l0.f114071u, 1, 2);
            return;
        }
        if (i10 == 2) {
            dVar.l(net.time4j.l0.f114071u, 2);
            return;
        }
        if (i10 == 3) {
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.ABBREVIATED);
            dVar.K(net.time4j.l0.f114070t);
            dVar.a0();
        } else if (i10 == 4) {
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            dVar.K(net.time4j.l0.f114070t);
            dVar.a0();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters for month: ", i10));
            }
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.NARROW);
            dVar.K(net.time4j.l0.f114070t);
            dVar.a0();
        }
    }

    private static <V extends Enum<V>> void d(c.d<?> dVar, int i10, net.time4j.format.v<?> vVar) {
        if (i10 == 1 || i10 == 2) {
            if (!Enum.class.isAssignableFrom(vVar.getType())) {
                dVar.t0(ec.a.W1, i10);
                dVar.M(vVar);
                dVar.a0();
                return;
            } else if (i10 == 1) {
                dVar.C(vVar, 1, 2);
                return;
            } else {
                if (i10 == 2) {
                    dVar.m(vVar, 2);
                    return;
                }
                return;
            }
        }
        if (i10 == 3) {
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.ABBREVIATED);
            dVar.M(vVar);
            dVar.a0();
        } else if (i10 == 4) {
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            dVar.M(vVar);
            dVar.a0();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters for month: ", i10));
            }
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.NARROW);
            dVar.M(vVar);
            dVar.a0();
        }
    }

    private static void e(net.time4j.engine.q<Integer> qVar, char c10, c.d<?> dVar, int i10, boolean z10) {
        if (i10 == 1) {
            dVar.p(qVar, 1, 2);
            return;
        }
        if (i10 == 2 || z10) {
            dVar.l(qVar, i10);
            return;
        }
        throw new IllegalArgumentException("Too many pattern letters (" + c10 + "): " + i10);
    }

    private static void f(c.d<?> dVar, char c10, int i10, boolean z10) {
        if (i10 == 1) {
            dVar.R(net.time4j.format.e.SHORT, false, Collections.singletonList(z10 ? "Z" : "+00"));
            return;
        }
        if (i10 == 2) {
            dVar.R(net.time4j.format.e.MEDIUM, false, Collections.singletonList(z10 ? "Z" : "+0000"));
            return;
        }
        if (i10 == 3) {
            dVar.R(net.time4j.format.e.MEDIUM, true, Collections.singletonList(z10 ? "Z" : "+00:00"));
            return;
        }
        if (i10 == 4) {
            dVar.R(net.time4j.format.e.LONG, false, Collections.singletonList(z10 ? "Z" : "+0000"));
            return;
        }
        if (i10 == 5) {
            dVar.R(net.time4j.format.e.LONG, true, Collections.singletonList(z10 ? "Z" : "+00:00"));
            return;
        }
        throw new IllegalArgumentException("Too many pattern letters (" + c10 + "): " + i10);
    }

    private static void g(c.d<?> dVar, int i10) {
        if (i10 == 1 || i10 == 2) {
            dVar.m(net.time4j.l0.f114069s, i10);
            return;
        }
        if (i10 == 3) {
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.ABBREVIATED);
            dVar.K(net.time4j.l0.f114069s);
            dVar.a0();
        } else if (i10 == 4) {
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            dVar.K(net.time4j.l0.f114069s);
            dVar.a0();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters for quarter-of-year: ", i10));
            }
            dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.NARROW);
            dVar.K(net.time4j.l0.f114069s);
            dVar.a0();
        }
    }

    private static int h(int i10) {
        return (i10 < 65 || i10 > 90) ? i10 - 32 : i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T i(Object obj) {
        return obj;
    }

    private Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> j(c.d<?> dVar, Locale locale, char c10, int i10) {
        net.time4j.engine.x<?> xVarT = t(dVar);
        if (w(c10) && !x(xVarT)) {
            return r(dVar, xVarT, c10, i10, locale);
        }
        if (c10 != 'h' || !s(xVarT).equals("ethiopic")) {
            return l(dVar, xVarT, locale, c10, i10, false);
        }
        net.time4j.engine.q<Integer> qVarQ = q(xVarT);
        if (qVarQ == null) {
            throw new IllegalArgumentException("Ethiopian time not available.");
        }
        e(qVarQ, c10, dVar, i10, false);
        return Collections.EMPTY_MAP;
    }

    private Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> k(c.d<?> dVar, Locale locale, char c10, int i10) {
        if (c10 != 'H') {
            return j(dVar, locale, c10, i10);
        }
        e(m0.f114118y, c10, dVar, i10, false);
        return Collections.EMPTY_MAP;
    }

    private Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> l(c.d<?> dVar, net.time4j.engine.x<?> xVar, Locale locale, char c10, int i10, boolean z10) {
        net.time4j.format.x xVar2;
        net.time4j.format.x xVar3;
        switch (c10) {
            case 'A':
                dVar.p(m0.G, i10, 8);
                break;
            case 'B':
                dVar.u0(net.time4j.format.a.f113525g, v(i10));
                dVar.g();
                dVar.a0();
                break;
            case 'C':
            case org.objectweb.asm.d0.f117365u /* 73 */:
            case org.objectweb.asm.d0.f117366v /* 74 */:
            case androidx.media3.container.b.f49507r /* 78 */:
            case 'P':
            case org.objectweb.asm.w.f117739u1 /* 82 */:
            case org.objectweb.asm.w.f117749w1 /* 84 */:
            case org.objectweb.asm.w.f117754x1 /* 85 */:
            case org.objectweb.asm.w.D1 /* 91 */:
            case org.objectweb.asm.w.E1 /* 92 */:
            case org.objectweb.asm.w.F1 /* 93 */:
            case org.objectweb.asm.w.G1 /* 94 */:
            case org.objectweb.asm.w.H1 /* 95 */:
            case '`':
            case 'f':
            case 'i':
            case org.objectweb.asm.w.S1 /* 106 */:
            case 'l':
            case org.objectweb.asm.w.W1 /* 110 */:
            case org.objectweb.asm.w.X1 /* 111 */:
            case org.objectweb.asm.w.Y1 /* 112 */:
            case 't':
            case org.objectweb.asm.w.f117660e2 /* 118 */:
            default:
                throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("Unsupported pattern symbol: ", c10));
            case org.objectweb.asm.d0.f117360p /* 68 */:
                if (i10 < 3) {
                    dVar.p(net.time4j.l0.f114074x, i10, 3);
                } else {
                    if (i10 != 3 && !z10) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (D): ", i10));
                    }
                    dVar.l(net.time4j.l0.f114074x, i10);
                }
                break;
            case org.objectweb.asm.d0.f117361q /* 69 */:
                if (i10 <= 3) {
                    xVar2 = net.time4j.format.x.ABBREVIATED;
                } else if (i10 == 4 || z10) {
                    xVar2 = net.time4j.format.x.WIDE;
                } else if (i10 == 5) {
                    xVar2 = net.time4j.format.x.NARROW;
                } else {
                    if (i10 != 6) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (E): ", i10));
                    }
                    xVar2 = net.time4j.format.x.SHORT;
                }
                dVar.u0(net.time4j.format.a.f113525g, xVar2);
                dVar.K(net.time4j.l0.f114073w);
                dVar.a0();
                break;
            case org.objectweb.asm.d0.f117362r /* 70 */:
                if (i10 != 1 && !z10) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (F): ", i10));
                }
                dVar.l(net.time4j.l0.f114076z, i10);
                break;
                break;
            case 'G':
                if (i10 <= 3) {
                    xVar3 = net.time4j.format.x.ABBREVIATED;
                } else if (i10 == 4 || z10) {
                    xVar3 = net.time4j.format.x.WIDE;
                } else {
                    if (i10 != 5) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (G): ", i10));
                    }
                    xVar3 = net.time4j.format.x.NARROW;
                }
                dVar.u0(net.time4j.format.a.f113525g, xVar3);
                net.time4j.history.d dVarD = net.time4j.history.d.D(locale);
                dVar.M((net.time4j.format.v) net.time4j.format.v.class.cast(dVarD.i()));
                dVar.a0();
                HashMap map = new HashMap();
                map.put(net.time4j.l0.f114067q, dVarD.M());
                map.put(net.time4j.l0.f114070t, dVarD.C());
                map.put(net.time4j.l0.f114071u, dVarD.C());
                map.put(net.time4j.l0.f114072v, dVarD.g());
                map.put(net.time4j.l0.f114074x, dVarD.h());
                return map;
            case 'H':
                e(m0.f114117x, c10, dVar, i10, z10);
                break;
            case 'K':
                e(m0.f114116w, c10, dVar, i10, z10);
                break;
            case 'L':
                dVar.u0(net.time4j.format.a.f113526h, net.time4j.format.m.STANDALONE);
                c(dVar, Math.min(i10, z10 ? 4 : i10));
                dVar.a0();
                break;
            case 'M':
                c(dVar, Math.min(i10, z10 ? 4 : i10));
                break;
            case org.objectweb.asm.w.f117724r1 /* 79 */:
                if (i10 == 1) {
                    dVar.H();
                } else {
                    if (i10 != 4) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Count of pattern letters is not 1 or 4: ", i10));
                    }
                    dVar.w();
                }
                break;
            case org.objectweb.asm.w.f117734t1 /* 81 */:
                g(dVar, i10);
                break;
            case org.objectweb.asm.w.f117744v1 /* 83 */:
                dVar.n(m0.F, i10, i10, false);
                break;
            case org.objectweb.asm.w.f117759y1 /* 86 */:
                if (i10 != 2) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Count of pattern letters is not 2: ", i10));
                }
                try {
                    dVar.N();
                } catch (IllegalStateException e10) {
                    throw new IllegalArgumentException(e10.getMessage());
                }
                break;
                break;
            case org.objectweb.asm.w.f117764z1 /* 87 */:
                if (i10 != 1) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (W): ", i10));
                }
                dVar.l(i1.k(locale).o(), 1);
                break;
                break;
            case 'X':
                f(dVar, c10, i10, true);
                break;
            case 'Y':
                if (i10 != 2) {
                    dVar.T(net.time4j.l0.f114068r, i10, false);
                } else {
                    dVar.S(net.time4j.l0.f114068r);
                }
                break;
            case 'Z':
                if (i10 < 4) {
                    dVar.R(net.time4j.format.e.LONG, false, Collections.singletonList("+0000"));
                } else if (i10 == 4) {
                    dVar.w();
                } else {
                    if (i10 != 5) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (Z): ", i10));
                    }
                    dVar.R(net.time4j.format.e.LONG, true, Collections.singletonList("Z"));
                }
                break;
            case org.objectweb.asm.w.J1 /* 97 */:
                dVar.u0(net.time4j.format.a.f113525g, z10 ? net.time4j.format.x.ABBREVIATED : v(i10));
                dVar.K(m0.f114113t);
                dVar.a0();
                if (s(xVar).equals("ethiopic")) {
                    net.time4j.engine.q<Integer> qVarQ = q(xVar);
                    if (qVarQ == null) {
                        throw new IllegalArgumentException("Ethiopian time not available.");
                    }
                    HashMap map2 = new HashMap();
                    map2.put(qVarQ, m0.f114114u);
                    return map2;
                }
                break;
            case org.objectweb.asm.w.K1 /* 98 */:
                dVar.u0(net.time4j.format.a.f113525g, v(i10));
                dVar.h();
                dVar.a0();
                break;
            case org.objectweb.asm.w.L1 /* 99 */:
                if (i10 == 2) {
                    throw new IllegalArgumentException("Invalid pattern count of 2 for symbol 'c'.");
                }
                dVar.u0(net.time4j.format.a.f113526h, net.time4j.format.m.STANDALONE);
                if (i10 == 1) {
                    dVar.m(i1.k(locale).j(), 1);
                } else {
                    l(dVar, xVar, locale, 'E', i10, z10);
                }
                dVar.a0();
                break;
                break;
            case 'd':
                e(net.time4j.l0.f114072v, c10, dVar, i10, z10);
                break;
            case 'e':
                if (i10 > 2) {
                    l(dVar, xVar, locale, 'E', i10, z10);
                } else {
                    dVar.m(i1.k(locale).j(), i10);
                }
                break;
            case org.objectweb.asm.w.P1 /* 103 */:
                dVar.x(net.time4j.engine.b0.MODIFIED_JULIAN_DATE, i10, 18, b0.SHOW_WHEN_NEGATIVE);
                break;
            case 'h':
                e(m0.f114114u, c10, dVar, i10, z10);
                break;
            case org.objectweb.asm.w.T1 /* 107 */:
                e(m0.f114115v, c10, dVar, i10, z10);
                break;
            case 'm':
                e(m0.f114119z, c10, dVar, i10, z10);
                break;
            case org.objectweb.asm.w.Z1 /* 113 */:
                dVar.u0(net.time4j.format.a.f113526h, net.time4j.format.m.STANDALONE);
                g(dVar, i10);
                dVar.a0();
                break;
            case org.objectweb.asm.w.f117640a2 /* 114 */:
                dVar.u0(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
                dVar.s0(net.time4j.format.a.f113531m, '0');
                dVar.T(net.time4j.l0.f114067q, i10, true);
                dVar.a0();
                dVar.a0();
                break;
            case org.objectweb.asm.w.f117645b2 /* 115 */:
                e(m0.B, c10, dVar, i10, z10);
                break;
            case org.objectweb.asm.w.f117655d2 /* 117 */:
                dVar.T(net.time4j.l0.f114067q, i10, true);
                break;
            case org.objectweb.asm.w.f117665f2 /* 119 */:
                if (i10 > 2) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (w): ", i10));
                }
                net.time4j.c<Integer, net.time4j.l0> cVarP = i1.k(locale).p();
                Iterator it = xVar.N().iterator();
                while (true) {
                    if (it.hasNext()) {
                        net.time4j.engine.q qVar = (net.time4j.engine.q) it.next();
                        if (qVar.l() == c10) {
                            i1 i1Var = i1.f113988q;
                            if (qVar.equals(i1Var.p())) {
                                cVarP = i1Var.p();
                            }
                        }
                    }
                }
                e(cVarP, c10, dVar, i10, z10);
                break;
                break;
            case 'x':
                f(dVar, c10, i10, false);
                break;
            case org.objectweb.asm.w.f117675h2 /* 121 */:
                if (i10 != 2) {
                    dVar.T(net.time4j.l0.f114067q, i10, false);
                } else {
                    dVar.S(net.time4j.l0.f114067q);
                }
                break;
            case 'z':
                try {
                    if (i10 >= 4) {
                        if (i10 != 4 && !z10) {
                            throw new IllegalArgumentException("Too many pattern letters (z): " + i10);
                        }
                        dVar.y();
                    } else {
                        dVar.I();
                    }
                } catch (IllegalStateException e11) {
                    throw new IllegalArgumentException(e11.getMessage());
                }
                break;
        }
        return Collections.EMPTY_MAP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> m(c.d<?> dVar, char c10, int i10, Locale locale) {
        boolean z10;
        boolean z11 = c10 >= 'A' && c10 <= 'Z';
        net.time4j.engine.q<?> qVarO = o(t(dVar), locale, c10);
        if (qVarO == null) {
            throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("Cannot resolve symbol: ", c10));
        }
        if (z11 && (((z10 = qVarO instanceof net.time4j.format.v)) || Enum.class.isAssignableFrom(qVarO.getType()))) {
            if (i10 == 1) {
                dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.NARROW);
            } else if (i10 == 2) {
                dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.SHORT);
            } else if (i10 == 3) {
                dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.ABBREVIATED);
            } else {
                if (i10 != 4) {
                    throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("Illegal count of symbols: ", c10));
                }
                dVar.u0(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            }
            if (z10) {
                dVar.M((net.time4j.format.v) qVarO);
            } else {
                dVar.K(qVarO);
            }
            dVar.a0();
        } else if (qVarO.getType() == Integer.class) {
            dVar.p(qVarO, i10, 9);
        } else {
            if (!Enum.class.isAssignableFrom(qVarO.getType())) {
                throw new IllegalArgumentException("Can only handle enum or integer elements in a numerical way: " + qVarO);
            }
            dVar.C(qVarO, i10, 9);
        }
        return Collections.EMPTY_MAP;
    }

    private static net.time4j.engine.q<?> n(Set<net.time4j.engine.q<?>> set, char c10, String str) {
        char c11 = c10 == 'L' ? 'M' : c10 == 'c' ? 'e' : c10;
        for (net.time4j.engine.q<?> qVar : set) {
            if (qVar.s0() && qVar.l() == c11 && (c11 != 'M' || !qVar.name().equals("MONTH_AS_NUMBER"))) {
                return qVar;
            }
        }
        if (c10 == 'y' && str.equals("net.time4j.PlainDate")) {
            return net.time4j.l0.f114067q;
        }
        throw new IllegalArgumentException("Cannot find any chronological date element for symbol " + c10 + " in \"" + str + "\".");
    }

    private static net.time4j.engine.q<?> o(net.time4j.engine.x<?> xVar, Locale locale, int i10) {
        net.time4j.engine.q<?> qVarP = p(xVar, locale, i10, false);
        return qVarP == null ? p(xVar, locale, i10, true) : qVarP;
    }

    private static net.time4j.engine.q<?> p(net.time4j.engine.x<?> xVar, Locale locale, int i10, boolean z10) {
        if (z10) {
            i10 = h(i10);
        }
        for (net.time4j.engine.q<?> qVar : xVar.N()) {
            int iL = qVar.l();
            if (z10) {
                iL = h(iL);
            }
            if (iL == i10) {
                return qVar;
            }
        }
        Iterator it = xVar.K().iterator();
        while (it.hasNext()) {
            for (net.time4j.engine.q<?> qVar2 : ((net.time4j.engine.s) it.next()).b(locale, net.time4j.format.a.f())) {
                int iL2 = qVar2.l();
                if (z10) {
                    iL2 = h(iL2);
                }
                if (iL2 == i10) {
                    return qVar2;
                }
            }
        }
        return null;
    }

    private static net.time4j.engine.q<Integer> q(net.time4j.engine.x<?> xVar) {
        Iterator it = xVar.K().iterator();
        while (it.hasNext()) {
            for (net.time4j.engine.q<Integer> qVar : ((net.time4j.engine.s) it.next()).b(Locale.ROOT, net.time4j.format.a.f())) {
                if (qVar.name().equals("ETHIOPIAN_HOUR")) {
                    return qVar;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> r(c.d<?> dVar, net.time4j.engine.x<?> xVar, char c10, int i10, Locale locale) {
        net.time4j.format.v vVar;
        net.time4j.engine.q<?> qVar;
        net.time4j.format.x xVar2;
        net.time4j.format.x xVar3;
        net.time4j.format.x xVar4;
        if (c10 == 'g') {
            dVar.x(net.time4j.engine.b0.MODIFIED_JULIAN_DATE, i10, 18, b0.SHOW_WHEN_NEGATIVE);
            return Collections.EMPTY_MAP;
        }
        if (c10 == 'G' && xVar == net.time4j.l0.Y0()) {
            return l(dVar, xVar, locale, c10, i10, false);
        }
        Set<net.time4j.engine.q<?>> setU = u(xVar, c10, locale);
        String name = dVar.e0().D().getName();
        net.time4j.engine.q<?> qVarN = n(setU, c10, name);
        if (Integer.class.isAssignableFrom(qVarN.getType())) {
            vVar = qVarN instanceof ec.a ? (net.time4j.format.v) qVarN : null;
            qVar = qVarN;
        } else {
            if (!(qVarN instanceof net.time4j.format.v)) {
                throw new IllegalStateException("Implementation error: " + qVarN + " in \"" + name + "\"");
            }
            vVar = (net.time4j.format.v) qVarN;
            qVar = null;
        }
        if (c10 == 'L') {
            dVar.u0(net.time4j.format.a.f113526h, net.time4j.format.m.STANDALONE);
            d(dVar, i10, vVar);
            dVar.a0();
        } else if (c10 == 'M') {
            d(dVar, i10, vVar);
        } else if (c10 != 'U') {
            boolean z10 = true;
            if (c10 == 'W') {
                if (i10 != 1) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (W): ", i10));
                }
                dVar.l(qVar, 1);
            } else if (c10 == 'r') {
                dVar.u0(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
                dVar.s0(net.time4j.format.a.f113531m, '0');
                dVar.T(qVar, i10, true);
                dVar.a0();
                dVar.a0();
            } else if (c10 == 'w') {
                e(qVar, c10, dVar, i10, false);
            } else if (c10 != 'y') {
                switch (c10) {
                    case org.objectweb.asm.d0.f117360p /* 68 */:
                        if (i10 < 3) {
                            dVar.p(qVar, i10, 3);
                        } else {
                            if (i10 != 3) {
                                throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (D): ", i10));
                            }
                            dVar.l(qVar, i10);
                        }
                        break;
                    case org.objectweb.asm.d0.f117361q /* 69 */:
                        if (i10 <= 3) {
                            xVar3 = net.time4j.format.x.ABBREVIATED;
                        } else if (i10 == 4) {
                            xVar3 = net.time4j.format.x.WIDE;
                        } else if (i10 == 5) {
                            xVar3 = net.time4j.format.x.NARROW;
                        } else {
                            if (i10 != 6) {
                                throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (E): ", i10));
                            }
                            xVar3 = net.time4j.format.x.SHORT;
                        }
                        dVar.u0(net.time4j.format.a.f113525g, xVar3);
                        dVar.M(vVar);
                        dVar.a0();
                        break;
                    case org.objectweb.asm.d0.f117362r /* 70 */:
                        if (i10 != 1) {
                            throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (F): ", i10));
                        }
                        dVar.l(qVar, i10);
                        break;
                        break;
                    case 'G':
                        if (i10 <= 3) {
                            xVar4 = net.time4j.format.x.ABBREVIATED;
                        } else if (i10 == 4) {
                            xVar4 = net.time4j.format.x.WIDE;
                        } else {
                            if (i10 != 5) {
                                throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (G): ", i10));
                            }
                            xVar4 = net.time4j.format.x.NARROW;
                        }
                        dVar.u0(net.time4j.format.a.f113525g, xVar4);
                        dVar.M(vVar);
                        dVar.a0();
                        break;
                    default:
                        switch (c10) {
                            case org.objectweb.asm.w.L1 /* 99 */:
                                if (i10 == 2) {
                                    throw new IllegalArgumentException("Invalid pattern count of 2 for symbol 'c'.");
                                }
                                dVar.u0(net.time4j.format.a.f113526h, net.time4j.format.m.STANDALONE);
                                if (i10 == 1) {
                                    dVar.m(qVarN, 1);
                                } else {
                                    r(dVar, xVar, 'E', i10, locale);
                                }
                                dVar.a0();
                                break;
                                break;
                            case 'd':
                                if (qVar != null) {
                                    e(qVar, c10, dVar, i10, false);
                                } else {
                                    if (i10 > 2) {
                                        throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters for day-of-month: ", i10));
                                    }
                                    dVar.t0(ec.a.W1, i10);
                                    dVar.M(vVar);
                                    dVar.a0();
                                }
                                break;
                            case 'e':
                                if (i10 > 2) {
                                    r(dVar, xVar, 'E', i10, locale);
                                } else {
                                    dVar.m(qVarN, i10);
                                }
                                break;
                            default:
                                throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("Unsupported pattern symbol: ", c10));
                        }
                        break;
                }
            } else {
                if (locale.getLanguage().equals("am") && s(xVar).equals("ethiopic")) {
                    dVar.u0(net.time4j.format.a.f113530l, net.time4j.format.j.ETHIOPIC);
                } else {
                    z10 = false;
                }
                if (i10 == 2) {
                    dVar.S(qVar);
                } else {
                    dVar.T(qVar, i10, false);
                }
                if (z10) {
                    dVar.a0();
                }
            }
        } else {
            if (vVar == null) {
                throw new IllegalStateException("Implementation error: " + qVarN + " in \"" + name + "\"");
            }
            if (i10 <= 3) {
                xVar2 = net.time4j.format.x.ABBREVIATED;
            } else if (i10 == 4) {
                xVar2 = net.time4j.format.x.WIDE;
            } else {
                if (i10 != 5) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (U): ", i10));
                }
                xVar2 = net.time4j.format.x.NARROW;
            }
            dVar.u0(net.time4j.format.a.f113525g, xVar2);
            dVar.M(vVar);
            dVar.a0();
        }
        return Collections.EMPTY_MAP;
    }

    private static String s(net.time4j.engine.x<?> xVar) {
        net.time4j.format.c cVar = (net.time4j.format.c) xVar.D().getAnnotation(net.time4j.format.c.class);
        return cVar == null ? "iso8601" : cVar.value();
    }

    private static net.time4j.engine.x<?> t(c.d<?> dVar) {
        net.time4j.engine.x<?> xVarE0 = dVar.e0();
        while (xVarE0 instanceof net.time4j.engine.g) {
            xVarE0 = xVarE0.a();
        }
        return xVarE0;
    }

    private static Set<net.time4j.engine.q<?>> u(net.time4j.engine.x<?> xVar, char c10, Locale locale) {
        if (c10 != 'w' && c10 != 'W' && c10 != 'e' && c10 != 'c') {
            return xVar.N();
        }
        Iterator it = xVar.K().iterator();
        while (it.hasNext()) {
            for (net.time4j.engine.q qVar : ((net.time4j.engine.s) it.next()).b(locale, net.time4j.format.a.f())) {
                if (((c10 == 'e' || c10 == 'c') && qVar.name().equals("LOCAL_DAY_OF_WEEK")) || ((c10 == 'w' && qVar.name().equals("WEEK_OF_YEAR")) || (c10 == 'W' && qVar.name().equals("WEEK_OF_MONTH")))) {
                    HashSet hashSet = new HashSet();
                    hashSet.add(qVar);
                    return hashSet;
                }
            }
        }
        return Collections.EMPTY_SET;
    }

    private static net.time4j.format.x v(int i10) {
        if (i10 <= 3) {
            return net.time4j.format.x.ABBREVIATED;
        }
        if (i10 == 4) {
            return net.time4j.format.x.WIDE;
        }
        if (i10 == 5) {
            return net.time4j.format.x.NARROW;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters: ", i10));
    }

    private static boolean w(char c10) {
        if (c10 == 'L' || c10 == 'M' || c10 == 'U' || c10 == 'W' || c10 == 'g' || c10 == 'r' || c10 == 'w' || c10 == 'y') {
            return true;
        }
        switch (c10) {
            case org.objectweb.asm.d0.f117360p /* 68 */:
            case org.objectweb.asm.d0.f117361q /* 69 */:
            case org.objectweb.asm.d0.f117362r /* 70 */:
            case 'G':
                return true;
            default:
                switch (c10) {
                    case org.objectweb.asm.w.L1 /* 99 */:
                    case 'd':
                    case 'e':
                        return true;
                    default:
                        return false;
                }
        }
    }

    private static boolean x(net.time4j.engine.x<?> xVar) {
        return s(xVar).equals("iso8601");
    }

    private Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> z(c.d<?> dVar, net.time4j.engine.x<?> xVar, Locale locale, char c10, int i10) {
        char c11;
        if (c10 != 'B' && c10 != 'O' && c10 != 'Q') {
            if (c10 == 'S') {
                dVar.l(m0.D, i10);
            } else if (c10 == 'Z') {
                f(dVar, c10, 2, false);
            } else if (c10 == 'e' || c10 == 'g') {
                c11 = c10;
            } else if (c10 == 'u') {
                dVar.m(net.time4j.l0.f114073w, i10);
            } else if (c10 == 'x' || c10 == 'b' || c10 == 'c' || c10 == 'q' || c10 == 'r') {
                c11 = c10;
            } else {
                switch (c10) {
                    case org.objectweb.asm.w.f117754x1 /* 85 */:
                    case org.objectweb.asm.w.f117759y1 /* 86 */:
                        c11 = c10;
                        break;
                    case org.objectweb.asm.w.f117764z1 /* 87 */:
                        dVar.l(i1.k(locale).a(), i10);
                        break;
                    case 'X':
                        if (i10 < 4) {
                            return l(dVar, xVar, locale, 'X', i10, true);
                        }
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Too many pattern letters (X): ", i10));
                    default:
                        return l(dVar, xVar, locale, c10, i10, true);
                }
            }
            return Collections.EMPTY_MAP;
        }
        c11 = c10;
        throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("CLDR pattern symbol not supported in SimpleDateFormat-style: ", c11));
    }

    Map<net.time4j.engine.q<?>, net.time4j.engine.q<?>> y(c.d<?> dVar, Locale locale, char c10, int i10) {
        net.time4j.engine.x<?> xVarT = t(dVar);
        int i11 = a.f113568a[ordinal()];
        if (i11 == 1) {
            return j(dVar, locale, c10, i10);
        }
        if (i11 == 2) {
            return z(dVar, xVarT, locale, c10, i10);
        }
        if (i11 == 3) {
            return k(dVar, locale, c10, i10);
        }
        if (i11 != 4) {
            if (i11 != 5) {
                throw new UnsupportedOperationException(name());
            }
            m(dVar, c10, i10, locale);
            return Collections.EMPTY_MAP;
        }
        Class clsD = xVarT.D();
        if (net.time4j.engine.n.class.isAssignableFrom(clsD) || net.time4j.engine.m.class.isAssignableFrom(clsD)) {
            return r(dVar, xVarT, c10, i10, locale);
        }
        throw new IllegalArgumentException("No calendar chronology.");
    }
}