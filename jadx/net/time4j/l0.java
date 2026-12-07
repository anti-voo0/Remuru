package net.time4j;

import androidx.compose.foundation.text.u4;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.text.ParseException;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;
import net.time4j.h;
import net.time4j.j1;

/* JADX INFO: compiled from: PlainDate.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("iso8601")
public final class l0 extends net.time4j.engine.n<x, l0> implements net.time4j.base.a, net.time4j.engine.f0<h>, net.time4j.format.h {
    private static final Map<String, Object> A;
    private static final net.time4j.engine.l<l0> B;
    private static final net.time4j.engine.j0<x, l0> C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f114054d = 19;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final l0 f114055e = new l0(-999999999, 1, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final l0 f114056f = new l0(999999999, 12, 31);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Integer f114057g = -999999999;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final Integer f114058h = 999999999;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Integer f114059i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Integer f114060j = 12;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Integer f114061k = 365;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Integer f114062l = 366;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f114063m = {31, 59, 90, 120, org.objectweb.asm.w.L2, org.objectweb.asm.w.f117716p3, 212, 243, 273, 304, 334, 365};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f114064n = {31, 60, 91, org.objectweb.asm.w.f117675h2, 152, org.objectweb.asm.w.f117721q3, 213, 244, 274, 305, 335, 366};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final net.time4j.engine.q<l0> f114065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final net.time4j.f f114066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @net.time4j.engine.d0(format = "u")
    public static final net.time4j.c<Integer, l0> f114067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @net.time4j.engine.d0(format = "Y")
    public static final net.time4j.c<Integer, l0> f114068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "q", format = "Q")
    public static final f0<s0> f114069s;
    private static final long serialVersionUID = -6698431452072325688L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final f0<e0> f114070t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @net.time4j.engine.d0(format = "M")
    public static final q0<Integer, l0> f114071u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final q0<Integer, l0> f114072v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final f0<g1> f114073w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final q0<Integer, l0> f114074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final q0<Integer, l0> f114075y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final j0 f114076z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f114077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient byte f114078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient byte f114079c;

    /* JADX INFO: compiled from: PlainDate.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f114081b;

        static {
            int[] iArr = new int[s0.values().length];
            f114081b = iArr;
            try {
                iArr[s0.Q1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114081b[s0.Q2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            f114080a = iArr2;
            try {
                iArr2[h.MILLENNIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114080a[h.CENTURIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114080a[h.DECADES.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114080a[h.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f114080a[h.QUARTERS.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f114080a[h.MONTHS.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f114080a[h.WEEKS.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f114080a[h.DAYS.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: PlainDate.java */
    private static class b implements net.time4j.engine.a0<l0, l0> {
        private b() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(l0 l0Var) {
            return null;
        }

        public net.time4j.engine.q<?> b(l0 l0Var) {
            return null;
        }

        public net.time4j.engine.q<?> c(l0 l0Var) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public l0 u(l0 l0Var) {
            return l0.f114056f;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public l0 v(l0 l0Var) {
            return l0.f114055e;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public l0 p(l0 l0Var) {
            return l0Var;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(l0 l0Var, l0 l0Var2) {
            return l0Var2 != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public l0 o(l0 l0Var, l0 l0Var2, boolean z10) {
            if (l0Var2 != null) {
                return l0Var2;
            }
            throw new IllegalArgumentException("Missing date value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(l0 l0Var) {
            return null;
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: PlainDate.java */
    private static class c<V extends Enum<V>> implements net.time4j.engine.a0<l0, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f114082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<V> f114083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final V f114084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final V f114085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f114086e;

        c(String str, Class<V> cls, V v10, V v11, int i10) {
            this.f114082a = str;
            this.f114083b = cls;
            this.f114084c = v10;
            this.f114085d = v11;
            this.f114086e = i10;
        }

        private net.time4j.engine.q<?> b() {
            switch (this.f114086e) {
                case 101:
                    return l0.f114072v;
                case 102:
                    return null;
                case org.objectweb.asm.w.P1 /* 103 */:
                    return l0.f114075y;
                default:
                    throw new UnsupportedOperationException(this.f114082a);
            }
        }

        static <V extends Enum<V>> c<V> m(net.time4j.engine.q<V> qVar) {
            return new c<>(qVar.name(), qVar.getType(), qVar.Y0(), qVar.y0(), ((r) qVar).V());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(l0 l0Var) {
            return b();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(l0 l0Var) {
            return b();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public V u(l0 l0Var) {
            return (this.f114086e == 102 && l0Var.f114077a == 999999999 && l0Var.f114078b == 12 && l0Var.f114079c >= 27) ? this.f114083b.cast(g1.FRIDAY) : this.f114085d;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public V v(l0 l0Var) {
            return this.f114084c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public V p(l0 l0Var) {
            Object objN;
            switch (this.f114086e) {
                case 101:
                    objN = e0.n(l0Var.f114078b);
                    break;
                case 102:
                    objN = l0Var.i1();
                    break;
                case org.objectweb.asm.w.P1 /* 103 */:
                    objN = s0.j(((l0Var.f114078b - 1) / 3) + 1);
                    break;
                default:
                    throw new UnsupportedOperationException(this.f114082a);
            }
            return this.f114083b.cast(objN);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean l(l0 l0Var, V v10) {
            if (v10 != null) {
                if (this.f114086e != 102 || l0Var.f114077a != 999999999) {
                    return true;
                }
                try {
                    h(l0Var, v10, false);
                    return true;
                } catch (IllegalArgumentException unused) {
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public l0 o(l0 l0Var, V v10, boolean z10) {
            if (v10 == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            switch (this.f114086e) {
                case 101:
                    return l0Var.L1(((e0) e0.class.cast(v10)).h());
                case 102:
                    return l0Var.I1((g1) g1.class.cast(v10));
                case org.objectweb.asm.w.P1 /* 103 */:
                    return (l0) l0Var.S(((s0) s0.class.cast(v10)).d() - androidx.appcompat.widget.a.a(l0Var.f114078b, 1, 3, 1), h.QUARTERS);
                default:
                    throw new UnsupportedOperationException(this.f114082a);
            }
        }
    }

    /* JADX INFO: compiled from: PlainDate.java */
    private static class d implements net.time4j.engine.e0<l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<?> f114087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f114088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f114089c;

        d(net.time4j.engine.q<Integer> qVar) {
            this(((v) qVar).V(), qVar);
        }

        private net.time4j.engine.q<?> b() {
            switch (this.f114089c) {
                case 14:
                    return l0.f114071u;
                case 15:
                    return l0.f114072v;
                case 16:
                case 17:
                case 18:
                case 19:
                    return null;
                default:
                    throw new UnsupportedOperationException(this.f114088b);
            }
        }

        private static int j(l0 l0Var) {
            int iA = androidx.appcompat.widget.a.a(l0Var.f114078b, 1, 3, 1);
            return iA == 1 ? net.time4j.base.b.e(l0Var.f114077a) ? 91 : 90 : iA == 2 ? 91 : 92;
        }

        private int l(l0 l0Var) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if ((i11 * 7) + l0Var.f114079c > net.time4j.base.b.d(l0Var.f114077a, l0Var.f114078b)) {
                    return ((((i10 * 7) + r5) - 1) / 7) + 1;
                }
                i10 = i11;
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(l0 l0Var) {
            return b();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(l0 l0Var) {
            return b();
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int getInt(l0 l0Var) {
            switch (this.f114089c) {
                case 14:
                    return l0Var.f114077a;
                case 15:
                    return l0Var.f114078b;
                case 16:
                    return l0Var.f114079c;
                case 17:
                    return l0Var.j1();
                case 18:
                    return l0Var.h1();
                case 19:
                    return androidx.appcompat.widget.a.a(l0Var.f114079c, 1, 7, 1);
                default:
                    throw new UnsupportedOperationException(this.f114088b);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(l0 l0Var) {
            switch (this.f114089c) {
                case 14:
                    return l0.f114058h;
                case 15:
                    return l0.f114060j;
                case 16:
                    return Integer.valueOf(net.time4j.base.b.d(l0Var.f114077a, l0Var.f114078b));
                case 17:
                    return net.time4j.base.b.e(l0Var.f114077a) ? l0.f114062l : l0.f114061k;
                case 18:
                    return Integer.valueOf(j(l0Var));
                case 19:
                    return Integer.valueOf(l(l0Var));
                default:
                    throw new UnsupportedOperationException(this.f114088b);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer v(l0 l0Var) {
            switch (this.f114089c) {
                case 14:
                    return l0.f114057g;
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    return l0.f114059i;
                default:
                    throw new UnsupportedOperationException(this.f114088b);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer p(l0 l0Var) {
            return Integer.valueOf(getInt(l0Var));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean k(l0 l0Var, int i10) {
            switch (this.f114089c) {
                case 14:
                    return i10 >= -999999999 && i10 <= 999999999;
                case 15:
                    return i10 >= 1 && i10 <= 12;
                case 16:
                    return i10 >= 1 && i10 <= net.time4j.base.b.d(l0Var.f114077a, l0Var.f114078b);
                case 17:
                    if (i10 >= 1) {
                        if (i10 <= (net.time4j.base.b.e(l0Var.f114077a) ? 366 : 365)) {
                            return true;
                        }
                    }
                    return false;
                case 18:
                    return i10 >= 1 && i10 <= j(l0Var);
                case 19:
                    return i10 >= 1 && i10 <= l(l0Var);
                default:
                    throw new UnsupportedOperationException(this.f114088b);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public boolean l(l0 l0Var, Integer num) {
            return num != null && k(l0Var, num.intValue());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public l0 d(l0 l0Var, int i10, boolean z10) {
            if (z10) {
                return (l0) l0Var.S(net.time4j.base.c.l(i10, getInt(l0Var)), (x) l0.C.g0(this.f114087a));
            }
            switch (this.f114089c) {
                case 14:
                    return l0Var.M1(i10);
                case 15:
                    return l0Var.L1(i10);
                case 16:
                    return l0Var.H1(i10);
                case 17:
                    return l0Var.J1(i10);
                case 18:
                    if (i10 < 1 || i10 > j(l0Var)) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
                    }
                    return (l0) l0Var.S(i10 - l0Var.h1(), h.DAYS);
                case 19:
                    if (z10 || (i10 >= 1 && i10 <= l(l0Var))) {
                        return (l0) l0Var.S(i10 - (((l0Var.f114079c - 1) / 7) + 1), h.WEEKS);
                    }
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
                default:
                    throw new UnsupportedOperationException(this.f114088b);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public l0 o(l0 l0Var, Integer num, boolean z10) {
            if (num != null) {
                return d(l0Var, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing element value.");
        }

        d(int i10, net.time4j.engine.q<?> qVar) {
            this.f114087a = qVar;
            this.f114088b = qVar.name();
            this.f114089c = i10;
        }
    }

    /* JADX INFO: compiled from: PlainDate.java */
    private static class e implements net.time4j.engine.u<l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f114090a = ((int) (net.time4j.base.b.l(net.time4j.engine.b0.MODIFIED_JULIAN_DATE.h(net.time4j.base.c.b(System.currentTimeMillis(), 86400000), net.time4j.engine.b0.UNIX)) >> 32)) + 20;

        private e() {
        }

        private static void e(net.time4j.engine.r<?> rVar, String str) {
            net.time4j.engine.p0 p0Var = net.time4j.engine.p0.ERROR_MESSAGE;
            if (rVar.F(p0Var, str)) {
                rVar.J(p0Var, str);
            }
        }

        private static boolean i(net.time4j.engine.r<?> rVar, int i10, int i11, int i12) {
            if (i12 >= 1 && (i12 <= 28 || i12 <= net.time4j.base.b.d(i10, i11))) {
                return true;
            }
            e(rVar, android.support.v4.media.a.a("DAY_OF_MONTH out of range: ", i12));
            return false;
        }

        private static boolean j(net.time4j.engine.r<?> rVar, boolean z10, s0 s0Var, int i10) {
            int i11 = a.f114081b[s0Var.ordinal()];
            int i12 = 91;
            if (i11 != 1) {
                if (i11 != 2) {
                    i12 = 92;
                }
            } else if (!z10) {
                i12 = 90;
            }
            if (i10 >= 1 && i10 <= i12) {
                return true;
            }
            e(rVar, android.support.v4.media.a.a("DAY_OF_QUARTER out of range: ", i10));
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
        
            if (r4 > (net.time4j.base.b.e(r3) ? 366 : 365)) goto L12;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static boolean l(net.time4j.engine.r<?> rVar, int i10, int i11) {
            if (i11 >= 1) {
                if (i11 > 365) {
                }
                return true;
            }
            e(rVar, android.support.v4.media.a.a("DAY_OF_YEAR out of range: ", i11));
            return false;
        }

        private static boolean m(net.time4j.engine.r<?> rVar, int i10) {
            if (i10 >= 1 && i10 <= 12) {
                return true;
            }
            e(rVar, android.support.v4.media.a.a("MONTH_OF_YEAR out of range: ", i10));
            return false;
        }

        private static boolean n(net.time4j.engine.r<?> rVar, int i10) {
            if (i10 >= -999999999 && i10 <= 999999999) {
                return true;
            }
            e(rVar, android.support.v4.media.a.a("YEAR out of range: ", i10));
            return false;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l0 k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.l lVarE0;
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                lVarE0 = net.time4j.tz.l.c0((net.time4j.tz.k) dVar.a(cVar));
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                lVarE0 = net.time4j.tz.l.e0();
            }
            net.time4j.base.f fVarA = eVar.a();
            return l0.e1(fVarA, lVarE0.I(fVarA));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0169  */
        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public l0 d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            g1 g1Var;
            q0<Integer, l0> q0Var;
            int iS;
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            if (rVar.o(qVar)) {
                return (l0) rVar.v(qVar);
            }
            int iS2 = rVar.s(l0.f114067q);
            if (iS2 == Integer.MIN_VALUE) {
                int iS3 = rVar.s(l0.f114068r);
                if (iS3 != Integer.MIN_VALUE) {
                    i1 i1Var = i1.f113988q;
                    if (rVar.o(i1Var.p())) {
                        int iIntValue = ((Integer) rVar.v(i1Var.p())).intValue();
                        f0<g1> f0Var = l0.f114073w;
                        if (rVar.o(f0Var)) {
                            g1Var = (g1) rVar.v(f0Var);
                        } else if (rVar.o(i1Var.j())) {
                            g1Var = (g1) rVar.v(i1Var.j());
                        }
                        if (iS3 < -999999999 || iS3 > 999999999) {
                            e(rVar, l0.O1(iS3));
                            return null;
                        }
                        l0 l0VarA1 = l0.A1(iS3, iIntValue, g1Var, false);
                        if (l0VarA1 == null) {
                            e(rVar, l0.N1(iIntValue));
                        }
                        return l0VarA1;
                    }
                    net.time4j.engine.b0 b0Var = net.time4j.engine.b0.MODIFIED_JULIAN_DATE;
                    if (rVar.o(b0Var)) {
                        return (l0) l0.B.f(net.time4j.engine.b0.UTC.h(((Long) rVar.v(b0Var)).longValue(), b0Var));
                    }
                    if (rVar instanceof net.time4j.base.f) {
                        return ((n0) n0.f0().d(rVar, dVar, z10, z11)).i0();
                    }
                }
            } else {
                q0<Integer, l0> q0Var2 = l0.f114071u;
                int iS4 = rVar.s(q0Var2);
                if (iS4 == Integer.MIN_VALUE) {
                    f0<e0> f0Var2 = l0.f114070t;
                    if (rVar.o(f0Var2)) {
                        iS4 = ((e0) rVar.v(f0Var2)).h();
                    }
                }
                if (iS4 == Integer.MIN_VALUE || (iS = rVar.s((q0Var = l0.f114072v))) == Integer.MIN_VALUE) {
                    q0<Integer, l0> q0Var3 = l0.f114074x;
                    int iS5 = rVar.s(q0Var3);
                    if (iS5 == Integer.MIN_VALUE) {
                        int iS6 = rVar.s(l0.f114075y);
                        if (iS6 != Integer.MIN_VALUE) {
                            f0<s0> f0Var3 = l0.f114069s;
                            if (rVar.o(f0Var3)) {
                                s0 s0Var = (s0) rVar.v(f0Var3);
                                boolean zE = net.time4j.base.b.e(iS2);
                                int i10 = (zE ? 91 : 90) + iS6;
                                if (s0Var == s0.Q1) {
                                    i10 = iS6;
                                } else if (s0Var == s0.Q3) {
                                    i10 += 91;
                                } else if (s0Var == s0.Q4) {
                                    i10 += org.objectweb.asm.w.f117726r3;
                                }
                                if (z10) {
                                    return (l0) l0.w1(iS2, 1).K(q0Var3.f0(Integer.valueOf(i10)));
                                }
                                if (n(rVar, iS2) && j(rVar, zE, s0Var, iS6)) {
                                    return l0.w1(iS2, i10);
                                }
                            }
                        }
                    } else {
                        if (z10) {
                            return (l0) l0.w1(iS2, 1).K(q0Var3.f0(Integer.valueOf(iS5)));
                        }
                        if (n(rVar, iS2) && l(rVar, iS2, iS5)) {
                            return l0.w1(iS2, iS5);
                        }
                    }
                } else {
                    if (z10) {
                        return (l0) ((l0) l0.x1(iS2, 1, 1).K(q0Var2.f0(Integer.valueOf(iS4)))).K(q0Var.f0(Integer.valueOf(iS)));
                    }
                    if (n(rVar, iS2) && m(rVar, iS4) && i(rVar, iS2, iS4, iS)) {
                        return l0.y1(iS2, iS4, iS, false);
                    }
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(l0 l0Var, net.time4j.engine.d dVar) {
            return l0Var;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return f114090a;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.format.b.t(net.time4j.format.e.b(zVar.a()), locale);
        }

        e(a aVar) {
        }
    }

    /* JADX INFO: compiled from: PlainDate.java */
    private static class f implements net.time4j.engine.l<l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f114091a = -365243219892L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f114092b = 365241779741L;

        private f() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.EMPTY_LIST;
        }

        @Override // net.time4j.engine.l
        public long e() {
            return f114092b;
        }

        @Override // net.time4j.engine.l
        public long g() {
            return f114091a;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(l0 l0Var) {
            return net.time4j.engine.b0.UTC.h(net.time4j.base.b.k(l0Var), net.time4j.engine.b0.MODIFIED_JULIAN_DATE);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public l0 f(long j10) {
            if (j10 == f114091a) {
                return l0.f114055e;
            }
            if (j10 == f114092b) {
                return l0.f114056f;
            }
            long jL = net.time4j.base.b.l(net.time4j.engine.b0.MODIFIED_JULIAN_DATE.h(j10, net.time4j.engine.b0.UTC));
            return l0.x1((int) (jL >> 32), net.time4j.base.b.h(jL), (int) (jL & 255));
        }

        f(a aVar) {
        }
    }

    static {
        k kVar = k.f114043a;
        f114065o = kVar;
        f114066p = kVar;
        v vVarP = v.P("YEAR", 14, -999999999, 999999999, 'u');
        f114067q = vVarP;
        j1 j1Var = j1.f114039g;
        f114068r = j1Var;
        r rVar = new r("QUARTER_OF_YEAR", s0.class, s0.Q1, s0.Q4, org.objectweb.asm.w.P1, 'Q');
        f114069s = rVar;
        r rVar2 = new r("MONTH_OF_YEAR", e0.class, e0.JANUARY, e0.DECEMBER, 101, 'M');
        f114070t = rVar2;
        v vVarP2 = v.P("MONTH_AS_NUMBER", 15, 1, 12, 'M');
        f114071u = vVarP2;
        v vVarP3 = v.P("DAY_OF_MONTH", 16, 1, 31, 'd');
        f114072v = vVarP3;
        r rVar3 = new r("DAY_OF_WEEK", g1.class, g1.MONDAY, g1.SUNDAY, 102, 'E');
        f114073w = rVar3;
        v vVarP4 = v.P("DAY_OF_YEAR", 17, 1, 365, 'D');
        f114074x = vVarP4;
        v vVarP5 = v.P("DAY_OF_QUARTER", 18, 1, 92, (char) 0);
        f114075y = vVarP5;
        h1 h1Var = h1.f113880d;
        f114076z = h1Var;
        HashMap map = new HashMap();
        a1(map, kVar);
        a1(map, vVarP);
        a1(map, j1Var);
        a1(map, rVar);
        a1(map, rVar2);
        a1(map, vVarP2);
        a1(map, vVarP3);
        a1(map, rVar3);
        a1(map, vVarP4);
        a1(map, vVarP5);
        a1(map, h1Var);
        A = Collections.unmodifiableMap(map);
        f fVar = new f();
        B = fVar;
        j0.c cVarM = j0.c.m(x.class, l0.class, new e(), fVar);
        b bVar = new b();
        h hVar = h.DAYS;
        cVarM.g(kVar, bVar, hVar);
        cVarM.g(vVarP, new d(vVarP), h.YEARS);
        cVarM.g(j1Var, new j1.b(), f1.f113519a);
        cVarM.g(rVar, c.m(rVar), h.QUARTERS);
        c cVarM2 = c.m(rVar2);
        h hVar2 = h.MONTHS;
        cVarM.g(rVar2, cVarM2, hVar2);
        cVarM.g(vVarP2, new d(vVarP2), hVar2);
        cVarM.g(vVarP3, new d(vVarP3), hVar);
        cVarM.g(rVar3, c.m(rVar3), hVar);
        cVarM.g(vVarP4, new d(vVarP4), hVar);
        cVarM.g(vVarP5, new d(vVarP5), hVar);
        cVarM.g(h1Var, new d(19, h1Var), h.WEEKS);
        G1(cVarM);
        F1(cVarM);
        C = cVarM.c();
    }

    private l0(int i10, int i11, int i12) {
        this.f114077a = i10;
        this.f114078b = (byte) i11;
        this.f114079c = (byte) i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l0 A1(int i10, int i11, g1 g1Var, boolean z10) {
        if (i11 < 1 || i11 > 53) {
            if (z10) {
                throw new IllegalArgumentException(N1(i11));
            }
            return null;
        }
        if (z10 && (i10 < f114057g.intValue() || i10 > f114058h.intValue())) {
            throw new IllegalArgumentException(O1(i10));
        }
        int iD = g1.k(net.time4j.base.b.c(i10, 1, 1)).d();
        int iD2 = (g1Var.d() + u4.a(i11, 1, 7, iD <= 4 ? 2 - iD : 9 - iD)) - 1;
        if (iD2 <= 0) {
            i10--;
            iD2 += net.time4j.base.b.e(i10) ? 366 : 365;
        } else {
            int i12 = net.time4j.base.b.e(i10) ? 366 : 365;
            if (iD2 > i12) {
                iD2 -= i12;
                i10++;
            }
        }
        l0 l0VarW1 = w1(i10, iD2);
        if (i11 != 53 || l0VarW1.m1() == 53) {
            return l0VarW1;
        }
        if (z10) {
            throw new IllegalArgumentException(N1(i11));
        }
        return null;
    }

    public static l0 B1(int i10, e0 e0Var, int i11) {
        return y1(i10, e0Var.h(), i11, true);
    }

    public static l0 C1(long j10, net.time4j.engine.b0 b0Var) {
        return B.f(net.time4j.engine.b0.UTC.h(j10, b0Var));
    }

    public static l0 D1(String str, net.time4j.format.t<l0> tVar) {
        try {
            return tVar.j(str);
        } catch (ParseException e10) {
            throw new ChronoException(e10.getMessage(), (Throwable) e10);
        }
    }

    private static void F1(j0.c<x, l0> cVar) {
        for (net.time4j.engine.s sVar : net.time4j.base.d.c().g(net.time4j.engine.s.class)) {
            if (sVar.c(l0.class)) {
                cVar.h(sVar);
            }
        }
        cVar.h(new e1());
    }

    private static void G1(j0.c<x, l0> cVar) {
        EnumSet enumSetRange = EnumSet.range(h.MILLENNIA, h.MONTHS);
        EnumSet enumSetRange2 = EnumSet.range(h.WEEKS, h.DAYS);
        h[] hVarArrValues = h.values();
        int length = hVarArrValues.length;
        int i10 = 0;
        while (i10 < length) {
            h hVar = hVarArrValues[i10];
            j0.c<x, l0> cVar2 = cVar;
            cVar2.j(hVar, new h.j(hVar, 0), hVar.getLength(), hVar.compareTo(h.WEEKS) < 0 ? enumSetRange : enumSetRange2);
            i10++;
            cVar = cVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l0 H1(int i10) {
        return this.f114079c == i10 ? this : y1(this.f114077a, this.f114078b, i10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l0 I1(g1 g1Var) {
        if (i1() == g1Var) {
            return this;
        }
        net.time4j.engine.l<l0> lVar = B;
        return lVar.f(net.time4j.base.c.f(lVar.a(this), g1Var.d() - r0.d()));
    }

    private static l0 J0(l0 l0Var, long j10) {
        long jF = net.time4j.base.c.f(l0Var.f114079c, j10);
        if (jF >= 1 && jF <= 28) {
            return y1(l0Var.f114077a, l0Var.f114078b, (int) jF, true);
        }
        long jF2 = net.time4j.base.c.f(l0Var.j1(), j10);
        if (jF2 >= 1 && jF2 <= 365) {
            return w1(l0Var.f114077a, (int) jF2);
        }
        net.time4j.engine.l<l0> lVar = B;
        return lVar.f(net.time4j.base.c.f(lVar.a(l0Var), j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l0 J1(int i10) {
        return j1() == i10 ? this : w1(this.f114077a, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l0 L1(int i10) {
        if (this.f114078b == i10) {
            return this;
        }
        return y1(this.f114077a, i10, Math.min(net.time4j.base.b.d(this.f114077a, i10), (int) this.f114079c), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l0 M1(int i10) {
        if (this.f114077a == i10) {
            return this;
        }
        return y1(i10, this.f114078b, Math.min(net.time4j.base.b.d(i10, this.f114078b), (int) this.f114079c), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String N1(int i10) {
        return android.support.v4.media.a.a("WEEK_OF_YEAR (ISO) out of range: ", i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String O1(int i10) {
        return android.support.v4.media.a.a("YEAR_OF_WEEKDATE (ISO) out of range: ", i10);
    }

    private d0 P0(net.time4j.tz.l lVar) {
        net.time4j.tz.m mVarF = lVar.F();
        if (mVarF != null) {
            m0 m0Var = m0.f114107p;
            net.time4j.tz.q qVarE = mVarF.e(this, m0Var);
            return (qVarE == null || !qVarE.j()) ? n0.E0(this, m0Var).q0(lVar) : d0.b1(qVarE.e(), net.time4j.scale.f.POSIX);
        }
        throw new UnsupportedOperationException("Timezone repository does not expose its transition history: " + net.time4j.tz.l.L());
    }

    private n0 T0(net.time4j.tz.m mVar) {
        if (mVar == null) {
            throw new UnsupportedOperationException("Timezone repository does not expose its transition history: " + net.time4j.tz.l.L());
        }
        m0 m0Var = m0.f114107p;
        net.time4j.tz.q qVarE = mVar.e(this, m0Var);
        if (qVarE == null || !qVarE.j()) {
            return n0.E0(this, m0Var);
        }
        long jE = qVarE.e() + ((long) qVarE.i());
        l0 l0VarC1 = C1(net.time4j.base.c.b(jE, 86400), net.time4j.engine.b0.UNIX);
        int iD = net.time4j.base.c.d(jE, 86400);
        int i10 = iD % 60;
        int i11 = iD / 60;
        return n0.E0(l0VarC1, m0.h1(i11 / 60, i11 % 60, i10));
    }

    public static <S> net.time4j.engine.x<S> X0(net.time4j.engine.y<S, l0> yVar) {
        return new net.time4j.engine.g(yVar, C);
    }

    public static net.time4j.engine.j0<x, l0> Y0() {
        return C;
    }

    static l0 Z0(h hVar, l0 l0Var, long j10, int i10) {
        switch (a.f114080a[hVar.ordinal()]) {
            case 1:
                return Z0(h.MONTHS, l0Var, net.time4j.base.c.i(j10, 12000L), i10);
            case 2:
                return Z0(h.MONTHS, l0Var, net.time4j.base.c.i(j10, 1200L), i10);
            case 3:
                return Z0(h.MONTHS, l0Var, net.time4j.base.c.i(j10, 120L), i10);
            case 4:
                return Z0(h.MONTHS, l0Var, net.time4j.base.c.i(j10, 12L), i10);
            case 5:
                return Z0(h.MONTHS, l0Var, net.time4j.base.c.i(j10, 3L), i10);
            case 6:
                return f1(l0Var, net.time4j.base.c.f(l0Var.l1(), j10), l0Var.f114079c, i10);
            case 7:
                return Z0(h.DAYS, l0Var, net.time4j.base.c.i(j10, 7L), i10);
            case 8:
                return J0(l0Var, j10);
            default:
                throw new UnsupportedOperationException(hVar.name());
        }
    }

    private static void a1(Map<String, Object> map, net.time4j.engine.q<?> qVar) {
        map.put(qVar.name(), qVar);
    }

    private static void b1(StringBuilder sb2, int i10) {
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (i10 < 10) {
            sb2.append('0');
        }
        sb2.append(i10);
    }

    private static void c1(StringBuilder sb2, int i10) {
        int iJ;
        if (i10 < 0) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
            iJ = net.time4j.base.c.j(i10);
        } else {
            iJ = i10;
        }
        if (iJ >= 10000) {
            if (i10 > 0) {
                sb2.append('+');
            }
        } else if (iJ < 1000) {
            sb2.append('0');
            if (iJ < 100) {
                sb2.append('0');
                if (iJ < 10) {
                    sb2.append('0');
                }
            }
        }
        sb2.append(iJ);
    }

    public static l0 d1(net.time4j.base.a aVar) {
        return aVar instanceof l0 ? (l0) aVar : y1(aVar.l(), aVar.u(), aVar.w(), true);
    }

    static l0 e1(net.time4j.base.f fVar, net.time4j.tz.p pVar) {
        long j10 = fVar.j() + ((long) pVar.m());
        int iL = pVar.l() + fVar.a();
        if (iL < 0) {
            j10--;
        } else if (iL >= 1000000000) {
            j10++;
        }
        long jL = net.time4j.base.b.l(net.time4j.engine.b0.MODIFIED_JULIAN_DATE.h(net.time4j.base.c.b(j10, 86400), net.time4j.engine.b0.UNIX));
        return y1((int) (jL >> 32), net.time4j.base.b.h(jL), (int) (jL & 255), true);
    }

    private static l0 f1(l0 l0Var, long j10, int i10, int i11) {
        if (i11 == 5 && l0Var.f114079c == l0Var.q1()) {
            i11 = 2;
        }
        int iG = net.time4j.base.c.g(net.time4j.base.c.f(net.time4j.base.c.b(j10, 12), 1970L));
        int iD = net.time4j.base.c.d(j10, 12) + 1;
        int iD2 = net.time4j.base.b.d(iG, iD);
        if (i10 <= iD2) {
            if (i10 < iD2 && i11 == 2) {
            }
            return y1(iG, iD, i10, true);
        }
        switch (i11) {
            case 0:
            case 2:
            case 5:
            case 6:
                break;
            case 1:
                return f1(l0Var, net.time4j.base.c.f(j10, 1L), 1, i11);
            case 3:
                return f1(l0Var, net.time4j.base.c.f(j10, 1L), i10 - iD2, i11);
            case 4:
                StringBuilder sbA = androidx.fragment.app.a.a(32, "Day of month out of range: ");
                c1(sbA, iG);
                b1(sbA, iD);
                b1(sbA, i10);
                throw new ChronoException(sbA.toString());
            default:
                throw new UnsupportedOperationException(android.support.v4.media.a.a("Overflow policy not implemented: ", i11));
        }
        return y1(iG, iD, i10, true);
        i10 = iD2;
        return y1(iG, iD, i10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h1() {
        switch (this.f114078b) {
            case 1:
            case 4:
            case 7:
            case 10:
                return this.f114079c;
            case 2:
            case 8:
            case 11:
                return this.f114079c + com.google.common.base.c.I;
            case 3:
                return (net.time4j.base.b.e(this.f114077a) ? (byte) 60 : (byte) 59) + this.f114079c;
            case 5:
                return this.f114079c + com.google.common.base.c.H;
            case 6:
            case 12:
                return this.f114079c + 61;
            case 9:
                return this.f114079c + 62;
            default:
                throw new AssertionError("Unknown month: " + ((int) this.f114078b));
        }
    }

    public static boolean o1(int i10, int i11, int i12) {
        return net.time4j.base.b.f(i10, i11, i12);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    static Object t1(String str) {
        return A.get(str);
    }

    public static l0 v1() {
        return k1.g().h();
    }

    public static l0 w1(int i10, int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Day of year out of range: ", i11));
        }
        if (i11 <= 31) {
            return y1(i10, 1, i11, true);
        }
        int[] iArr = net.time4j.base.b.e(i10) ? f114064n : f114063m;
        for (int i12 = i11 > iArr[6] ? 7 : 1; i12 < 12; i12++) {
            if (i11 <= iArr[i12]) {
                return y1(i10, i12 + 1, i11 - iArr[i12 - 1], false);
            }
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Day of year out of range: ", i11));
    }

    private Object writeReplace() {
        return new SPX(this, 1);
    }

    public static l0 x1(int i10, int i11, int i12) {
        return y1(i10, i11, i12, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l0 y1(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            net.time4j.base.b.a(i10, i11, i12);
        }
        return new l0(i10, i11, i12);
    }

    public static l0 z1(int i10, int i11, g1 g1Var) {
        return A1(i10, i11, g1Var, true);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public String E1(net.time4j.format.t<l0> tVar) {
        return tVar.b(this);
    }

    public n0 K0(m0 m0Var) {
        return n0.E0(this, m0Var);
    }

    l0 K1(long j10) {
        return B.f(j10);
    }

    public d0 L0(String str) {
        return P0(net.time4j.tz.l.Z(str));
    }

    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    protected net.time4j.engine.j0<x, l0> z() {
        return C;
    }

    public d0 O0(net.time4j.tz.k kVar) {
        return P0(net.time4j.tz.l.c0(kVar));
    }

    public n0 Q0() {
        return n0.E0(this, m0.f114107p);
    }

    public n0 R0(String str) {
        return T0(net.time4j.tz.l.Z(str).F());
    }

    public n0 S0(net.time4j.tz.k kVar) {
        return T0(net.time4j.tz.l.c0(kVar).F());
    }

    public n0 V0(int i10, int i11) {
        return n0.E0(this, m0.g1(i10, i11));
    }

    @Override // net.time4j.engine.n
    protected int W(net.time4j.engine.h hVar) {
        if (!(hVar instanceof l0)) {
            return super.W(hVar);
        }
        l0 l0Var = (l0) hVar;
        int i10 = this.f114077a - l0Var.f114077a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f114078b - l0Var.f114078b;
        return i11 == 0 ? this.f114079c - l0Var.f114079c : i11;
    }

    public n0 W0(int i10, int i11, int i12) {
        return n0.E0(this, m0.h1(i10, i11, i12));
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l0) {
            l0 l0Var = (l0) obj;
            if (this.f114079c == l0Var.f114079c && this.f114078b == l0Var.f114078b && this.f114077a == l0Var.f114077a) {
                return true;
            }
        }
        return false;
    }

    protected l0 g1() {
        return this;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        int i10 = this.f114077a;
        return (((i10 << 11) + (this.f114078b << 6)) + this.f114079c) ^ (i10 & (-2048));
    }

    public g1 i1() {
        return g1.k(net.time4j.base.b.c(this.f114077a, this.f114078b, this.f114079c));
    }

    public int j1() {
        byte b10 = this.f114078b;
        if (b10 == 1) {
            return this.f114079c;
        }
        if (b10 == 2) {
            return this.f114079c + com.google.common.base.c.I;
        }
        return (net.time4j.base.b.e(this.f114077a) ? 1 : 0) + f114063m[b10 - 2] + this.f114079c;
    }

    long k1() {
        return B.a(this);
    }

    @Override // net.time4j.base.a
    public int l() {
        return this.f114077a;
    }

    long l1() {
        return ((((long) (this.f114077a - 1970)) * 12) + ((long) this.f114078b)) - 1;
    }

    int m1() {
        return ((Integer) v(i1.f113988q.p())).intValue();
    }

    public boolean n1() {
        return net.time4j.base.b.e(this.f114077a);
    }

    public boolean p1(Locale locale) {
        return G(i1.k(locale).q());
    }

    public int q1() {
        return net.time4j.base.b.d(this.f114077a, this.f114078b);
    }

    public int s1() {
        return net.time4j.base.b.e(this.f114077a) ? 366 : 365;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        c1(sb2, this.f114077a);
        b1(sb2, this.f114078b);
        b1(sb2, this.f114079c);
        return sb2.toString();
    }

    @Override // net.time4j.base.a
    public int u() {
        return this.f114078b;
    }

    @Override // net.time4j.engine.f0
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public p<h> g(net.time4j.engine.n0<? extends h> n0Var) {
        return (p) V(T(n0Var), p.R());
    }

    @Override // net.time4j.base.a
    public int w() {
        return this.f114079c;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return C;
    }
}