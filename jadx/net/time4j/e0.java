package net.time4j;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Locale;

/* JADX INFO: compiled from: Month.java */
/* JADX INFO: loaded from: classes7.dex */
public enum e0 implements net.time4j.engine.o<net.time4j.base.a>, net.time4j.engine.v<l0> {
    JANUARY,
    FEBRUARY,
    MARCH,
    APRIL,
    MAY,
    JUNE,
    JULY,
    AUGUST,
    SEPTEMBER,
    OCTOBER,
    NOVEMBER,
    DECEMBER;

    private static final e0[] ENUMS = values();

    /* JADX INFO: compiled from: Month.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f113445b;

        static {
            int[] iArr = new int[s0.values().length];
            f113445b = iArr;
            try {
                iArr[s0.Q1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113445b[s0.Q2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113445b[s0.Q3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e0.values().length];
            f113444a = iArr2;
            try {
                iArr2[e0.JANUARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113444a[e0.FEBRUARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113444a[e0.MARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f113444a[e0.APRIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f113444a[e0.MAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f113444a[e0.JUNE.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f113444a[e0.JULY.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f113444a[e0.AUGUST.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f113444a[e0.SEPTEMBER.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static e0 b(s0 s0Var) {
        int i10 = a.f113445b[s0Var.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? DECEMBER : SEPTEMBER : JUNE : MARCH;
    }

    public static e0 c(s0 s0Var) {
        int i10 = a.f113445b[s0Var.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? OCTOBER : JULY : APRIL : JANUARY;
    }

    public static e0 j(CharSequence charSequence, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) throws ParseException {
        ParsePosition parsePosition = new ParsePosition(0);
        e0 e0Var = (e0) net.time4j.format.b.f(locale).n(xVar, mVar).c(charSequence, parsePosition, e0.class);
        if (e0Var != null) {
            return e0Var;
        }
        throw new ParseException("Cannot parse: " + ((Object) charSequence), parsePosition.getErrorIndex());
    }

    public static e0 n(int i10) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[i10 - 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.time4j.engine.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l0 apply(l0 l0Var) {
        return (l0) l0Var.J(l0.f114070t, this);
    }

    public String d(Locale locale) {
        return e(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public String e(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.f(locale).n(xVar, mVar).g(this);
    }

    public int f(int i10) {
        return net.time4j.base.b.d(i10, h());
    }

    public s0 g() {
        switch (a.f113444a[ordinal()]) {
            case 1:
            case 2:
            case 3:
                return s0.Q1;
            case 4:
            case 5:
            case 6:
                return s0.Q2;
            case 7:
            case 8:
            case 9:
                return s0.Q3;
            default:
                return s0.Q4;
        }
    }

    public int h() {
        return ordinal() + 1;
    }

    public e0 i() {
        return l(1);
    }

    public e0 k() {
        return l(-1);
    }

    public e0 l(int i10) {
        return n(((((i10 % 12) + 12) + ordinal()) % 12) + 1);
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public boolean test(net.time4j.base.a aVar) {
        return aVar.u() == h();
    }
}