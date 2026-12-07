package net.time4j.calendar;

import androidx.constraintlayout.core.motion.utils.v;
import java.io.DataInputStream;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.text.ParsePosition;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.time4j.calendar.f0;
import net.time4j.calendar.r0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("japanese")
public final class JapaneseCalendar extends net.time4j.engine.n<i, JapaneseCalendar> implements net.time4j.format.h {
    private static final h A;
    private static final net.time4j.engine.j0<i, JapaneseCalendar> B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112840f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112841g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f112842h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f112843i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f112844j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f112845k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f112846l = 1000000000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f112847m = -36158;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f112848n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f112849o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long[] f112850p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.format.v<f0> f112851q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, JapaneseCalendar> f112852r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final net.time4j.engine.q<Integer> f112853s;
    private static final long serialVersionUID = -153630575450868922L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final net.time4j.format.v<l> f112854t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o0<Integer, JapaneseCalendar> f112855u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, JapaneseCalendar> f112856v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, JapaneseCalendar> f112857w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, JapaneseCalendar> f112858x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final r0<JapaneseCalendar> f112859y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<JapaneseCalendar> f112860z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient f0 f112863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient l f112864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f112865e;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112866b = 9;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112867a;

        public SPX() {
        }

        private JapaneseCalendar a(ObjectInput objectInput) throws IOException {
            return (JapaneseCalendar) JapaneseCalendar.K0().y().f(JapaneseCalendar.k1(objectInput.readInt(), objectInput.readInt()));
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            JapaneseCalendar japaneseCalendar = (JapaneseCalendar) this.f112867a;
            objectOutput.writeInt(japaneseCalendar.X0().s() + (japaneseCalendar.l() - 1));
            objectOutput.writeInt(japaneseCalendar.V0());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112867a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 9) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112867a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(9);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112867a = obj;
        }
    }

    static class a implements net.time4j.engine.t<JapaneseCalendar, net.time4j.engine.l<JapaneseCalendar>> {
        a() {
        }

        public net.time4j.engine.l<JapaneseCalendar> a(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.A;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<JapaneseCalendar> apply(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.A;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f112869b;

        static {
            int[] iArr = new int[i.values().length];
            f112869b = iArr;
            try {
                iArr[i.ERAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112869b[i.YEARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112869b[i.MONTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112869b[i.WEEKS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f112869b[i.DAYS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[net.time4j.format.g.values().length];
            f112868a = iArr2;
            try {
                iArr2[net.time4j.format.g.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f112868a[net.time4j.format.g.SMART.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static class c implements net.time4j.engine.e0<JapaneseCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112870a;

        c(int i10) {
            this.f112870a = i10;
        }

        private static JapaneseCalendar t(JapaneseCalendar japaneseCalendar, int i10) {
            l lVarF = japaneseCalendar.f112864d;
            int number = lVarF.getNumber();
            if (i10 >= 1873) {
                if (lVarF.e()) {
                    lVarF = l.f(lVarF.getNumber());
                }
            } else if (lVarF.e() && JapaneseCalendar.f112848n[i10 - 701] != number + 1) {
                lVarF = l.f(lVarF.getNumber());
            }
            return JapaneseCalendar.O0(japaneseCalendar, i10, lVarF, Math.min(japaneseCalendar.f112865e, JapaneseCalendar.Y0(i10, lVarF)));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(JapaneseCalendar japaneseCalendar) {
            return a(japaneseCalendar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(JapaneseCalendar japaneseCalendar) {
            int i10 = this.f112870a;
            if (i10 == 0) {
                return JapaneseCalendar.f112854t;
            }
            if (i10 == 1) {
                return JapaneseCalendar.f112856v;
            }
            if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
                return null;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112870a);
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(JapaneseCalendar japaneseCalendar) {
            int i10 = this.f112870a;
            if (i10 == 0) {
                return japaneseCalendar.l();
            }
            if (i10 == 1) {
                return JapaneseCalendar.c1(japaneseCalendar.f112861a, japaneseCalendar.f112864d);
            }
            if (i10 == 2) {
                return japaneseCalendar.f112865e;
            }
            if (i10 == 3) {
                return japaneseCalendar.f112862b;
            }
            if (i10 == 4) {
                return japaneseCalendar.f112861a;
            }
            if (i10 == 5) {
                return japaneseCalendar.f112861a + 660;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112870a);
        }

        int f(JapaneseCalendar japaneseCalendar) {
            int i10 = this.f112870a;
            if (i10 == 0) {
                f0 f0Var = japaneseCalendar.f112863c;
                f0 f0VarO = f0Var.o();
                return f0VarO != null ? (f0VarO.s() - f0Var.s()) + 1 : 1000000000 - f0.b.f113184a.y0().s();
            }
            if (i10 == 1) {
                return (japaneseCalendar.f112861a >= 1873 || JapaneseCalendar.f112848n[japaneseCalendar.f112861a + (-701)] == 0) ? 12 : 13;
            }
            if (i10 == 2) {
                return JapaneseCalendar.Y0(japaneseCalendar.f112861a, japaneseCalendar.f112864d);
            }
            if (i10 == 3) {
                return JapaneseCalendar.Z0(japaneseCalendar.f112861a);
            }
            if (i10 == 4) {
                return 999999999;
            }
            if (i10 == 5) {
                return 1000000659;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112870a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(JapaneseCalendar japaneseCalendar) {
            return Integer.valueOf(f(japaneseCalendar));
        }

        int j() {
            int i10 = this.f112870a;
            if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) {
                return 1;
            }
            if (i10 == 4) {
                return v.h.f39500k;
            }
            if (i10 == 5) {
                return 1361;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112870a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer v(JapaneseCalendar japaneseCalendar) {
            return Integer.valueOf(j());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer p(JapaneseCalendar japaneseCalendar) {
            return Integer.valueOf(getInt(japaneseCalendar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean k(JapaneseCalendar japaneseCalendar, int i10) {
            int i11 = this.f112870a;
            if (i11 != 0 && i11 != 1 && i11 != 2 && i11 != 3) {
                if (i11 == 4) {
                    return japaneseCalendar.f112861a == i10;
                }
                if (i11 != 5) {
                    throw new UnsupportedOperationException("Unknown element index: " + this.f112870a);
                }
            }
            return i10 >= 1 && i10 <= f(japaneseCalendar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean l(JapaneseCalendar japaneseCalendar, Integer num) {
            return num != null && k(japaneseCalendar, num.intValue());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public JapaneseCalendar d(JapaneseCalendar japaneseCalendar, int i10, boolean z10) {
            byte b10;
            if (!k(japaneseCalendar, i10)) {
                if (this.f112870a == 4) {
                    throw new IllegalArgumentException("The related gregorian year is read-only.");
                }
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
            }
            int i11 = this.f112870a;
            if (i11 == 0) {
                return t(japaneseCalendar, (japaneseCalendar.f112863c.s() + i10) - 1);
            }
            if (i11 == 1) {
                l lVarG = (japaneseCalendar.f112861a < 1873 && (b10 = JapaneseCalendar.f112848n[japaneseCalendar.f112861a + (-701)]) != 0 && b10 <= i10) ? i10 == b10 ? l.f(i10 - 1).g() : l.f(i10 - 1) : l.f(i10);
                return (JapaneseCalendar) japaneseCalendar.J(JapaneseCalendar.f112854t, lVarG);
            }
            if (i11 == 2) {
                return JapaneseCalendar.O0(japaneseCalendar, japaneseCalendar.f112861a, japaneseCalendar.f112864d, i10);
            }
            if (i11 == 3) {
                return new JapaneseCalendar(japaneseCalendar.f112863c, japaneseCalendar.f112861a, i10, null);
            }
            if (i11 == 4) {
                return japaneseCalendar;
            }
            if (i11 == 5) {
                return t(japaneseCalendar, i10 - 660);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112870a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public JapaneseCalendar o(JapaneseCalendar japaneseCalendar, Integer num, boolean z10) {
            if (num != null) {
                return d(japaneseCalendar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Not nullable.");
        }
    }

    private static class d implements net.time4j.engine.o0<JapaneseCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f112871a;

        d(i iVar) {
            this.f112871a = iVar;
        }

        private static void e(long j10) {
            if (Math.abs(j10) >= 25000) {
                throw new ArithmeticException("Month arithmetic limited to delta smaller than 25000.");
            }
        }

        private static JapaneseCalendar f(JapaneseCalendar japaneseCalendar, long j10) {
            int iS;
            f0 f0VarI = japaneseCalendar.f112863c;
            int iL = japaneseCalendar.l();
            l lVarF = japaneseCalendar.f112864d;
            int i10 = japaneseCalendar.f112865e;
            f0.d dVar = f0.d.NORTHERN_COURT;
            f0VarI.getClass();
            if (dVar.test(f0VarI)) {
                f0VarI = f0.I(japaneseCalendar.f112861a, f0.d.OFFICIAL);
                iL = (japaneseCalendar.f112861a - f0VarI.s()) + 1;
            }
            f0 f0VarF = f0.F(net.time4j.base.c.e(f0VarI.t(), net.time4j.base.c.g(j10)));
            f0 f0VarO = f0VarF.o();
            if (f0VarO != null && iL > (iS = (f0VarO.s() - f0VarF.s()) + 1)) {
                iL = iS;
            }
            int iS2 = f0VarF.s() + (iL - 1);
            if (iS2 >= 1873) {
                if (lVarF.e()) {
                    lVarF = l.f(lVarF.getNumber());
                }
            } else if (lVarF.e() && JapaneseCalendar.f112848n[iS2 - 701] == 0) {
                lVarF = l.f(lVarF.getNumber());
            }
            int iY0 = JapaneseCalendar.Y0(iS2, lVarF);
            if (i10 > iY0) {
                i10 = iY0;
            }
            return JapaneseCalendar.i1(f0VarF, iL, lVarF, i10, net.time4j.format.g.SMART);
        }

        private static int g(JapaneseCalendar japaneseCalendar, JapaneseCalendar japaneseCalendar2) {
            f0 f0VarI = japaneseCalendar.f112863c;
            int iL = japaneseCalendar.l();
            int iC1 = JapaneseCalendar.c1(japaneseCalendar.f112861a, japaneseCalendar.f112864d);
            int i10 = japaneseCalendar.f112865e;
            f0.d dVar = f0.d.NORTHERN_COURT;
            f0VarI.getClass();
            if (dVar.test(f0VarI)) {
                f0VarI = f0.I(japaneseCalendar.f112861a, f0.d.OFFICIAL);
                iL = (japaneseCalendar.f112861a - f0VarI.s()) + 1;
            }
            f0 f0VarI2 = japaneseCalendar2.f112863c;
            int iL2 = japaneseCalendar2.l();
            int iC12 = JapaneseCalendar.c1(japaneseCalendar2.f112861a, japaneseCalendar2.f112864d);
            int i11 = japaneseCalendar2.f112865e;
            f0VarI2.getClass();
            if (dVar.test(f0VarI2)) {
                f0VarI2 = f0.I(japaneseCalendar2.f112861a, f0.d.OFFICIAL);
                iL2 = (japaneseCalendar2.f112861a - f0VarI2.s()) + 1;
            }
            int iT = f0VarI2.t() - f0VarI.t();
            if (iT > 0) {
                if (iL <= iL2) {
                    if (iL != iL2) {
                        return iT;
                    }
                    if (iC1 <= iC12 && (iC1 != iC12 || i10 <= i11)) {
                        return iT;
                    }
                }
                return iT - 1;
            }
            if (iT >= 0) {
                return iT;
            }
            if (iL >= iL2) {
                if (iL != iL2) {
                    return iT;
                }
                if (iC1 >= iC12 && (iC1 != iC12 || i10 >= i11)) {
                    return iT;
                }
            }
            return iT + 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[PHI: r2
          0x008b: PHI (r2v17 int) = (r2v12 int), (r2v18 int) binds: [B:43:0x00a5, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public JapaneseCalendar b(JapaneseCalendar japaneseCalendar, long j10) {
            boolean z10;
            int i10;
            int i11 = b.f112869b[this.f112871a.ordinal()];
            if (i11 == 1) {
                try {
                    return f(japaneseCalendar, j10);
                } catch (IndexOutOfBoundsException e10) {
                    throw new IllegalArgumentException(e10);
                }
            }
            if (i11 == 2) {
                try {
                    int iE = net.time4j.base.c.e(japaneseCalendar.f112861a, net.time4j.base.c.g(j10));
                    l lVarF = japaneseCalendar.f112864d;
                    int number = lVarF.getNumber();
                    if (iE >= 1873) {
                        if (lVarF.e()) {
                            lVarF = l.f(number);
                        }
                    } else if (lVarF.e() && JapaneseCalendar.f112848n[iE - 701] != number + 1) {
                        lVarF = l.f(number);
                    }
                    return JapaneseCalendar.O0(japaneseCalendar, iE, lVarF, Math.min(japaneseCalendar.f112865e, JapaneseCalendar.Y0(iE, lVarF)));
                } catch (IndexOutOfBoundsException e11) {
                    throw new IllegalArgumentException(e11);
                }
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    j10 = net.time4j.base.c.i(j10, 7L);
                } else if (i11 != 5) {
                    throw new UnsupportedOperationException(this.f112871a.name());
                }
                JapaneseCalendar japaneseCalendarF = JapaneseCalendar.A.f(net.time4j.base.c.f(JapaneseCalendar.A.a(japaneseCalendar), j10));
                f0 f0Var = japaneseCalendar.f112863c;
                f0.d dVar = f0.d.NORTHERN_COURT;
                f0Var.getClass();
                return dVar.test(f0Var) ? japaneseCalendarF.l1() : japaneseCalendarF;
            }
            try {
                e(j10);
                int i12 = japaneseCalendar.f112861a;
                int iC1 = JapaneseCalendar.c1(i12, japaneseCalendar.f112864d);
                int i13 = j10 > 0 ? 1 : -1;
                while (j10 != 0) {
                    iC1 += i13;
                    int i14 = 12;
                    if (i12 >= 1873) {
                        if (iC1 == 0) {
                            i10 = i12 - 1;
                            if (i10 < 1873 && JapaneseCalendar.f112848n[i12 - 702] != 0) {
                                i14 = 13;
                            }
                            i12 = i10;
                            iC1 = i14;
                        } else if (iC1 == 13) {
                            i12++;
                            iC1 = 1;
                        }
                    } else if (iC1 == 0) {
                        i10 = i12 - 1;
                        if (JapaneseCalendar.f112848n[i12 - 702] == 0) {
                        }
                        i12 = i10;
                        iC1 = i14;
                    } else {
                        if (JapaneseCalendar.f112848n[i12 - 701] != 0) {
                            i14 = 13;
                        }
                        if (iC1 > i14) {
                            i12++;
                            iC1 = 1;
                        }
                    }
                    j10 -= (long) i13;
                }
                if (i12 >= 1873) {
                    f0 f0VarI = f0.I(i12, f0.d.MODERN);
                    l lVarF2 = l.f(iC1);
                    return JapaneseCalendar.i1(f0VarI, (i12 - f0VarI.s()) + 1, lVarF2, Math.min(japaneseCalendar.f112865e, JapaneseCalendar.Y0(i12, lVarF2)), net.time4j.format.g.SMART);
                }
                byte b10 = JapaneseCalendar.f112848n[i12 - 701];
                if (b10 > 0) {
                    int i15 = b10 <= iC1 ? iC1 - 1 : iC1;
                    z10 = b10 == iC1;
                    iC1 = i15;
                } else {
                    z10 = false;
                }
                l lVarF3 = l.f(iC1);
                if (z10) {
                    lVarF3 = lVarF3.g();
                }
                return JapaneseCalendar.O0(japaneseCalendar, i12, lVarF3, Math.min(japaneseCalendar.f112865e, JapaneseCalendar.Y0(i12, lVarF3)));
            } catch (IndexOutOfBoundsException e12) {
                throw new IllegalArgumentException(e12);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00a7 A[PHI: r4
          0x00a7: PHI (r4v9 int) = (r4v4 int), (r4v10 int) binds: [B:46:0x00bd, B:38:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public long a(JapaneseCalendar japaneseCalendar, JapaneseCalendar japaneseCalendar2) {
            int i10;
            int i11 = b.f112869b[this.f112871a.ordinal()];
            if (i11 == 1) {
                return g(japaneseCalendar, japaneseCalendar2);
            }
            if (i11 == 2) {
                int i12 = japaneseCalendar2.f112861a - japaneseCalendar.f112861a;
                if (i12 == 0) {
                    return 0L;
                }
                int iC1 = JapaneseCalendar.c1(japaneseCalendar2.f112861a, japaneseCalendar2.f112864d);
                int iC12 = JapaneseCalendar.c1(japaneseCalendar.f112861a, japaneseCalendar.f112864d);
                if (i12 > 0) {
                    if (iC12 > iC1 || (iC12 == iC1 && japaneseCalendar.f112865e > japaneseCalendar2.f112865e)) {
                        i12--;
                    }
                } else if (i12 < 0 && (iC12 < iC1 || (iC12 == iC1 && japaneseCalendar.f112865e < japaneseCalendar2.f112865e))) {
                    i12++;
                }
                return i12;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    if (i11 == 5) {
                        return JapaneseCalendar.A.a(japaneseCalendar2) - JapaneseCalendar.A.a(japaneseCalendar);
                    }
                    throw new UnsupportedOperationException(this.f112871a.name());
                }
                i iVar = i.DAYS;
                iVar.getClass();
                return japaneseCalendar.U(japaneseCalendar2, iVar) / 7;
            }
            int i13 = japaneseCalendar2.f112861a;
            int iC13 = JapaneseCalendar.c1(japaneseCalendar2.f112861a, japaneseCalendar2.f112864d);
            int i14 = japaneseCalendar.f112861a;
            int iC14 = JapaneseCalendar.c1(japaneseCalendar.f112861a, japaneseCalendar.f112864d);
            int iW = japaneseCalendar2.W(japaneseCalendar);
            int i15 = 0;
            while (true) {
                if (i14 == i13 && iC14 == iC13) {
                    break;
                }
                iC14 += iW;
                if (i14 >= 1873) {
                    if (iC14 == 0) {
                        i10 = i14 - 1;
                        if (i10 < 1873 && JapaneseCalendar.f112848n[i14 - 702] != 0) {
                            i = 13;
                        }
                        i14 = i10;
                        iC14 = i;
                    } else if (iC14 == 13) {
                        i14++;
                        iC14 = 1;
                    }
                } else if (iC14 == 0) {
                    i10 = i14 - 1;
                    if (JapaneseCalendar.f112848n[i14 - 702] != 0) {
                    }
                    i14 = i10;
                    iC14 = i;
                } else {
                    if (iC14 > (JapaneseCalendar.f112848n[i14 + (-701)] != 0 ? 13 : 12)) {
                    }
                }
                i15 += iW;
                e(i15);
            }
            if (i15 > 0 && japaneseCalendar.f112865e > japaneseCalendar2.f112865e) {
                i15--;
            } else if (i15 < 0 && japaneseCalendar.f112865e < japaneseCalendar2.f112865e) {
                i15++;
            }
            return i15;
        }
    }

    private static class e implements net.time4j.engine.u<JapaneseCalendar> {
        private e() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JapaneseCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.k kVarG;
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                kVarG = (net.time4j.tz.k) dVar.a(cVar);
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                kVarG = net.time4j.tz.l.e0().G();
            }
            return (JapaneseCalendar) net.time4j.d0.B0(eVar.a()).i1(JapaneseCalendar.B, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public JapaneseCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            l lVarG;
            f0 f0Var = (f0) rVar.v(JapaneseCalendar.f112851q);
            if (f0Var == null) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Japanese nengo/era.");
                return null;
            }
            int iS = rVar.s(JapaneseCalendar.f112852r);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Japanese year.");
                return null;
            }
            int iS2 = f0Var.s() + iS;
            int i10 = iS2 - 1;
            net.time4j.format.v<l> vVar = JapaneseCalendar.f112854t;
            if (rVar.o(vVar)) {
                lVarG = (l) rVar.v(vVar);
            } else {
                o0<Integer, JapaneseCalendar> o0Var = JapaneseCalendar.f112855u;
                if (rVar.o(o0Var)) {
                    int iS3 = rVar.s(o0Var);
                    if (i10 >= 1873) {
                        lVarG = l.f(iS3);
                    } else {
                        byte b10 = JapaneseCalendar.f112848n[iS2 - 702];
                        lVarG = iS3 == b10 ? l.f(iS3 - 1).g() : iS3 > b10 ? l.f(iS3 - 1) : l.f(iS3);
                    }
                } else {
                    lVarG = null;
                }
            }
            if (lVarG != null) {
                int iS4 = rVar.s(JapaneseCalendar.f112856v);
                if (iS4 != Integer.MIN_VALUE) {
                    return JapaneseCalendar.i1(f0Var, iS, lVarG, iS4, z10 ? net.time4j.format.g.LAX : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART));
                }
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Japanese day of month.");
                return null;
            }
            int iS5 = rVar.s(JapaneseCalendar.f112857w);
            if (iS5 != Integer.MIN_VALUE && iS5 <= JapaneseCalendar.Z0(i10)) {
                try {
                    return JapaneseCalendar.i1(f0Var, iS, JapaneseCalendar.b1(i10, iS5), JapaneseCalendar.S0(i10, iS5), z10 ? net.time4j.format.g.LAX : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART));
                } catch (IllegalArgumentException unused) {
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Japanese date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(JapaneseCalendar japaneseCalendar, net.time4j.engine.d dVar) {
            return japaneseCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return 100;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("japanese", zVar, locale);
        }

        e(a aVar) {
        }
    }

    private static class f extends k implements net.time4j.engine.a0<JapaneseCalendar, l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f112872b = new f();
        private static final long serialVersionUID = -2978966174642315851L;

        private f() {
        }

        @Override // net.time4j.calendar.k, net.time4j.format.v
        /* JADX INFO: renamed from: C */
        public l z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            int iIntValue = ((Integer) dVar.b(ec.a.W1, 0)).intValue();
            int index = parsePosition.getIndex();
            if (iIntValue == 0) {
                net.time4j.e0 e0Var = (net.time4j.e0) net.time4j.format.b.f(locale).n((net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE), (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT)).d(charSequence, parsePosition, net.time4j.e0.class, dVar);
                if (e0Var != null) {
                    return l.f(e0Var.h());
                }
                parsePosition.setIndex(index);
                parsePosition.setErrorIndex(-1);
            }
            return super.z(charSequence, parsePosition, dVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.f112856v;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.f112856v;
        }

        @Override // net.time4j.calendar.k, net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            if (((Integer) pVar.v(net.time4j.calendar.d.f113148a)).intValue() < 1873) {
                super.J0(pVar, appendable, dVar);
                return;
            }
            int iIntValue = ((Integer) dVar.b(ec.a.W1, 0)).intValue();
            int number = ((l) pVar.v(JapaneseCalendar.f112854t)).getNumber();
            if (iIntValue == 0) {
                appendable.append(net.time4j.format.b.f((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)).n((net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE), (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT)).g(net.time4j.e0.n(number)));
                return;
            }
            net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            char cCharValue = ((Character) dVar.b(net.time4j.format.a.f113531m, Character.valueOf(jVar.j().charAt(0)))).charValue();
            String strA = ec.b.a(jVar, cCharValue, number);
            if (jVar.l()) {
                for (int length = iIntValue - strA.length(); length > 0; length--) {
                    appendable.append(cCharValue);
                }
            }
            appendable.append(strA);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public l u(JapaneseCalendar japaneseCalendar) {
            l lVarF = l.f(12);
            return (japaneseCalendar.f112861a >= 1873 || JapaneseCalendar.f112848n[japaneseCalendar.f112861a + (-701)] != 13) ? lVarF : lVarF.g();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public l v(JapaneseCalendar japaneseCalendar) {
            return l.f(1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public l p(JapaneseCalendar japaneseCalendar) {
            return japaneseCalendar.f112864d;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public boolean l(JapaneseCalendar japaneseCalendar, l lVar) {
            if (lVar == null) {
                return false;
            }
            return japaneseCalendar.f112861a >= 1873 ? !lVar.e() : !lVar.e() || JapaneseCalendar.f112848n[japaneseCalendar.f112861a + (-701)] == lVar.getNumber() + 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public JapaneseCalendar o(JapaneseCalendar japaneseCalendar, l lVar, boolean z10) {
            if (l(japaneseCalendar, lVar)) {
                return JapaneseCalendar.O0(japaneseCalendar, japaneseCalendar.f112861a, lVar, Math.min(japaneseCalendar.f112865e, JapaneseCalendar.Y0(japaneseCalendar.f112861a, lVar)));
            }
            throw new IllegalArgumentException("Invalid month: " + lVar);
        }

        @Override // net.time4j.calendar.k
        protected Object readResolve() throws ObjectStreamException {
            return f112872b;
        }

        f(a aVar) {
        }
    }

    private static class g implements net.time4j.engine.a0<JapaneseCalendar, f0> {
        private g() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.f112852r;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.f112852r;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public f0 u(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.f112851q.y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public f0 v(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.f112851q.Y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public f0 p(JapaneseCalendar japaneseCalendar) {
            return japaneseCalendar.f112863c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(JapaneseCalendar japaneseCalendar, f0 f0Var) {
            return f0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public JapaneseCalendar o(JapaneseCalendar japaneseCalendar, f0 f0Var, boolean z10) {
            int iS;
            int iL = japaneseCalendar.l();
            l lVarF = japaneseCalendar.f112864d;
            int i10 = japaneseCalendar.f112865e;
            f0 f0VarO = f0Var.o();
            if (f0VarO != null && iL > (iS = (f0VarO.s() - f0Var.s()) + 1)) {
                iL = iS;
            }
            int iS2 = f0Var.s() + (iL - 1);
            if (iS2 >= 1873) {
                if (lVarF.e()) {
                    lVarF = l.f(lVarF.getNumber());
                }
            } else if (lVarF.e() && JapaneseCalendar.f112848n[iS2 - 701] == 0) {
                lVarF = l.f(lVarF.getNumber());
            }
            int iY0 = JapaneseCalendar.Y0(iS2, lVarF);
            if (i10 > iY0) {
                i10 = iY0;
            }
            return JapaneseCalendar.i1(f0Var, iL, lVarF, i10, z10 ? net.time4j.format.g.LAX : net.time4j.format.g.SMART);
        }

        g(a aVar) {
        }
    }

    private static class h implements net.time4j.engine.l<JapaneseCalendar> {
        private h() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return f0.B();
        }

        @Override // net.time4j.engine.l
        public long e() {
            return 365241779741L;
        }

        @Override // net.time4j.engine.l
        public long g() {
            return JapaneseCalendar.f112850p[0];
        }

        void i(long j10) {
            if (j10 < g() || j10 > 365241779741L) {
                throw new IllegalArgumentException("Japanese calendar out of supported range.");
            }
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public long a(JapaneseCalendar japaneseCalendar) {
            return JapaneseCalendar.k1(japaneseCalendar.f112861a, japaneseCalendar.f112862b);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public JapaneseCalendar f(long j10) {
            if (j10 >= JapaneseCalendar.f112847m) {
                net.time4j.l0 l0VarC1 = net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC);
                int iL = l0VarC1.l();
                return new JapaneseCalendar(JapaneseCalendar.P0(false, iL, j10), iL, l0VarC1.j1(), l.f(l0VarC1.u()), l0VarC1.w(), null);
            }
            int iQ0 = JapaneseCalendar.Q0(j10);
            if (iQ0 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Out of bounds: ", j10));
            }
            int i10 = iQ0 + v.h.f39500k;
            return new JapaneseCalendar(JapaneseCalendar.P0(false, i10, j10), i10, (int) ((j10 - JapaneseCalendar.f112850p[iQ0]) + 1), null);
        }

        h(a aVar) {
        }
    }

    public enum i implements net.time4j.engine.w {
        ERAS(2.147483647E9d),
        YEARS(3.1556952E7d),
        MONTHS(2592000.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        i(double d10) {
            this.length = d10;
        }

        public long a(JapaneseCalendar japaneseCalendar, JapaneseCalendar japaneseCalendar2) {
            return japaneseCalendar.U(japaneseCalendar2, this);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return this.length;
        }

        @Override // net.time4j.engine.w
        public boolean o() {
            return true;
        }
    }

    private static class j extends net.time4j.calendar.service.j<JapaneseCalendar> implements ec.a {
        private static final long serialVersionUID = -8502388572788955989L;

        /* synthetic */ j(a aVar) {
            this();
        }

        @Override // ec.a
        public void D0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, net.time4j.format.j jVar, char c10, int i10, int i11) throws IOException, ChronoException {
            int iS = pVar.s(this);
            if (iS == 1 && jVar == net.time4j.format.j.ARABIC && ((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)).getLanguage().equals("ja")) {
                appendable.append((char) 20803);
                return;
            }
            String strQ = jVar.q(iS);
            if (jVar.l()) {
                int length = i10 - strQ.length();
                for (int i12 = 0; i12 < length; i12++) {
                    appendable.append(c10);
                }
            }
            appendable.append(strQ);
        }

        @Override // ec.a
        public Integer F(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar, net.time4j.engine.r<?> rVar) {
            return z(charSequence, parsePosition, dVar);
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            net.time4j.engine.c<Character> cVar = net.time4j.format.a.f113531m;
            D0(pVar, appendable, dVar, jVar, dVar.c(cVar) ? ((Character) dVar.a(cVar)).charValue() : jVar.l() ? jVar.j().charAt(0) : '0', 1, 9);
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public Integer z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            int i10;
            net.time4j.engine.c<net.time4j.format.j> cVar = net.time4j.format.a.f113530l;
            net.time4j.format.j jVar = net.time4j.format.j.ARABIC;
            net.time4j.format.j jVar2 = (net.time4j.format.j) dVar.b(cVar, jVar);
            int index = parsePosition.getIndex();
            if (jVar2 == jVar && charSequence.charAt(index) == 20803 && ((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)).getLanguage().equals("ja")) {
                parsePosition.setIndex(index + 1);
                return 1;
            }
            net.time4j.engine.c<Character> cVar2 = net.time4j.format.a.f113531m;
            int iO = 0;
            char cCharValue = dVar.c(cVar2) ? ((Character) dVar.a(cVar2)).charValue() : jVar2.l() ? jVar2.j().charAt(0) : '0';
            net.time4j.format.g gVar = jVar2.l() ? net.time4j.format.g.SMART : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
            if (jVar2.l()) {
                int iMin = Math.min(index + 9, charSequence.length());
                int i11 = index;
                i10 = i11;
                while (i11 < iMin) {
                    int iCharAt = charSequence.charAt(i11) - cCharValue;
                    if (iCharAt < 0 || iCharAt > 9) {
                        break;
                    }
                    iO = (iO * 10) + iCharAt;
                    i10++;
                    i11++;
                }
            } else {
                int length = charSequence.length();
                int i12 = 0;
                for (int i13 = index; i13 < length && jVar2.h(charSequence.charAt(i13)); i13++) {
                    i12++;
                }
                if (i12 > 0) {
                    i10 = index + i12;
                    iO = jVar2.o(charSequence.subSequence(index, i10).toString(), gVar);
                } else {
                    i10 = index;
                }
            }
            if (i10 == index) {
                parsePosition.setErrorIndex(index);
                return null;
            }
            parsePosition.setIndex(i10);
            return Integer.valueOf(iO);
        }

        private j() {
            super("YEAR_OF_ERA", JapaneseCalendar.class, 1, 1000000000 - f0.b.f113184a.y0().s(), 'y', null, null);
        }
    }

    static {
        InputStream inputStreamE = net.time4j.base.d.c().e(net.time4j.base.d.c().f("calendar", JapaneseCalendar.class, "data/tsuchihashi.data"), true);
        if (inputStreamE == null) {
            try {
                try {
                    inputStreamE = net.time4j.base.d.c().d(JapaneseCalendar.class, "data/tsuchihashi.data", true);
                } catch (IOException e10) {
                    throw new IllegalStateException(e10);
                }
            } finally {
            }
        }
        DataInputStream dataInputStream = new DataInputStream(inputStreamE);
        byte[] bArr = new byte[1172];
        int[] iArr = new int[1172];
        long[] jArr = new long[1172];
        long j10 = -464176;
        int i10 = 0;
        for (int i11 = 1172; i10 < i11; i11 = 1172) {
            byte b10 = dataInputStream.readByte();
            int i12 = dataInputStream.readShort();
            bArr[i10] = b10;
            iArr[i10] = i12;
            jArr[i10] = j10;
            int i13 = 1;
            int i14 = 0;
            while (true) {
                if (i13 <= (b10 == 0 ? 12 : 13)) {
                    i14 += (i12 & 1) == 1 ? 30 : 29;
                    i12 >>>= 1;
                    i13++;
                }
            }
            j10 += (long) i14;
            i10++;
        }
        f112848n = bArr;
        f112849o = iArr;
        f112850p = jArr;
        if (inputStreamE != null) {
            try {
                inputStreamE.close();
            } catch (IOException e11) {
                e11.printStackTrace(System.err);
            }
        }
        f0.b bVar = f0.b.f113184a;
        f112851q = bVar;
        j jVar = new j(null);
        f112852r = jVar;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("KOKI_YEAR", JapaneseCalendar.class, 1361, 1000000659, (char) 0, null, null);
        f112853s = jVar2;
        f fVar = new f();
        f112854t = fVar;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("MONTH_AS_ORDINAL", JapaneseCalendar.class, 1, 12, (char) 0, null, null);
        f112855u = jVar3;
        net.time4j.calendar.service.j jVar4 = new net.time4j.calendar.service.j("DAY_OF_MONTH", JapaneseCalendar.class, 1, 31, 'd');
        f112856v = jVar4;
        net.time4j.calendar.service.j jVar5 = new net.time4j.calendar.service.j("DAY_OF_YEAR", JapaneseCalendar.class, 1, 365, 'D');
        f112857w = jVar5;
        Locale locale = Locale.JAPAN;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(JapaneseCalendar.class, i1.k(locale));
        f112858x = kVar;
        r0<JapaneseCalendar> r0Var = new r0<>(JapaneseCalendar.class, jVar4, kVar);
        f112859y = r0Var;
        f112860z = r0Var;
        h hVar = new h();
        A = hVar;
        j0.c cVarM = j0.c.m(i.class, JapaneseCalendar.class, new e(), hVar);
        g gVar = new g();
        i iVar = i.ERAS;
        cVarM.g(bVar, gVar, iVar);
        c cVar = new c(0);
        i iVar2 = i.YEARS;
        cVarM.g(jVar, cVar, iVar2);
        f fVar2 = f.f112872b;
        i iVar3 = i.MONTHS;
        cVarM.g(fVar, fVar2, iVar3);
        cVarM.g(jVar3, new c(1), iVar3);
        c cVar2 = new c(2);
        i iVar4 = i.DAYS;
        cVarM.g(jVar4, cVar2, iVar4);
        cVarM.g(jVar5, new c(3), iVar4);
        cVarM.g(kVar, new s0(i1.k(locale), new a()), iVar4);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.g(jVar2, new c(5), iVar2);
        cVarM.f(net.time4j.calendar.d.f113148a, new c(4));
        d dVar = new d(iVar);
        double length = iVar.getLength();
        Set set = Collections.EMPTY_SET;
        cVarM.j(iVar, dVar, length, set);
        cVarM.j(iVar2, new d(iVar2), iVar2.getLength(), set);
        cVarM.j(iVar3, new d(iVar3), iVar3.getLength(), set);
        i iVar5 = i.WEEKS;
        cVarM.j(iVar5, new d(iVar5), iVar5.getLength(), Collections.singleton(iVar4));
        cVarM.j(iVar4, new d(iVar4), iVar4.getLength(), Collections.singleton(iVar5));
        B = cVarM.c();
    }

    /* synthetic */ JapaneseCalendar(f0 f0Var, int i10, int i11, l lVar, int i12, a aVar) {
        this(f0Var, i10, i11, lVar, i12);
    }

    public static net.time4j.engine.j0<i, JapaneseCalendar> K0() {
        return B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JapaneseCalendar O0(JapaneseCalendar japaneseCalendar, int i10, l lVar, int i11) {
        f0 f0VarH = f0.H(i10);
        JapaneseCalendar japaneseCalendarI1 = i1(f0VarH, (i10 - f0VarH.s()) + 1, lVar, i11, net.time4j.format.g.SMART);
        f0 f0Var = japaneseCalendar.f112863c;
        f0.d dVar = f0.d.NORTHERN_COURT;
        f0Var.getClass();
        return dVar.test(f0Var) ? japaneseCalendarI1.l1() : japaneseCalendarI1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0 P0(boolean z10, int i10, long j10) {
        f0 f0VarP;
        f0 f0VarI = (!z10 || i10 < 1332 || i10 >= 1394) ? f0.I(i10, f0.d.OFFICIAL) : f0.I(i10, f0.d.NORTHERN_COURT);
        while (f0VarI.w() > j10 && (f0VarP = f0VarI.p()) != null) {
            f0VarI = f0VarP;
        }
        return f0VarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int Q0(long j10) {
        int length = f112850p.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >> 1;
            if (f112850p[i11] <= j10) {
                i10 = i11 + 1;
            } else {
                length = i11 - 1;
            }
        }
        return i10 - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int S0(int i10, int i11) {
        l lVarB1 = b1(i10, i11);
        if (i10 >= 1873) {
            int number = lVarB1.getNumber();
            for (int i12 = 1; i12 < number; i12++) {
                i11 -= net.time4j.base.b.d(i10, i12);
            }
            return i11;
        }
        int iC1 = c1(i10, lVarB1);
        int i13 = f112849o[i10 - 701];
        for (int i14 = 1; i14 < iC1; i14++) {
            i11 -= (i13 & 1) == 1 ? 30 : 29;
            i13 >>>= 1;
        }
        return i11;
    }

    public static i1 W0() {
        return i1.k(Locale.JAPAN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int Y0(int i10, l lVar) {
        if (i10 >= 1873) {
            return net.time4j.base.b.d(i10, lVar.getNumber());
        }
        if (i10 == 1872 && lVar.getNumber() == 12) {
            return 2;
        }
        int iC1 = c1(i10, lVar);
        int i11 = f112849o[i10 - 701];
        for (int i12 = 1; i12 <= iC1; i12++) {
            if (i12 == iC1) {
                return (i11 & 1) == 1 ? 30 : 29;
            }
            i11 >>>= 1;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int Z0(int i10) {
        if (i10 >= 1873) {
            return net.time4j.base.b.e(i10) ? 366 : 365;
        }
        if (i10 == 1872) {
            return (int) (f112847m - f112850p[1171]);
        }
        int i11 = i10 - 701;
        int i12 = f112849o[i11];
        int i13 = f112848n[i11] == 0 ? 12 : 13;
        int i14 = 0;
        for (int i15 = 1; i15 <= i13; i15++) {
            i14 += (i12 & 1) == 1 ? 30 : 29;
            i12 >>>= 1;
        }
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l b1(int i10, int i11) {
        if (i11 >= 1) {
            int iD = 0;
            if (i10 >= 1873) {
                for (int i12 = 1; i12 <= 12; i12++) {
                    iD += net.time4j.base.b.d(i10, i12);
                    if (iD >= i11) {
                        return l.f(i12);
                    }
                }
            } else {
                int i13 = i10 - 701;
                byte b10 = f112848n[i13];
                int i14 = f112849o[i13];
                int i15 = b10 != 0 ? 13 : 12;
                int i16 = 1;
                while (i16 <= i15) {
                    iD += (i14 & 1) == 1 ? 30 : 29;
                    i14 >>>= 1;
                    if (iD >= i11) {
                        l lVarF = l.f((b10 <= 0 || b10 > i16) ? i16 : i16 - 1);
                        return i16 == b10 ? lVarF.g() : lVarF;
                    }
                    i16++;
                }
            }
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Day of year out of range: ", i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c1(int i10, l lVar) {
        int number = lVar.getNumber();
        if (i10 < 1873) {
            byte b10 = f112848n[i10 - 701];
            if (lVar.e() || (b10 > 0 && number >= b10)) {
                return number + 1;
            }
        }
        return number;
    }

    public static JapaneseCalendar g1() {
        return (JapaneseCalendar) w0.g().f(B);
    }

    public static JapaneseCalendar h1(f0 f0Var, int i10, l lVar, int i11) {
        return i1(f0Var, i10, lVar, i11, net.time4j.format.g.SMART);
    }

    public static JapaneseCalendar i1(f0 f0Var, int i10, l lVar, int i11, net.time4j.format.g gVar) {
        f0 f0Var2;
        if (i10 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Year of nengo smaller than 1: ", i10));
        }
        if (i11 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Day of month smaller than 1: ", i11));
        }
        int iS = f0Var.s() + i10;
        int i12 = iS - 1;
        f0 f0VarO = f0Var.o();
        if (f0VarO != null && f0VarO.s() < i12) {
            throw new IllegalArgumentException("Year of nengo out of range: " + f0Var + "/" + i10);
        }
        int iD = 0;
        if (i12 < 1873) {
            int i13 = iS - 702;
            int i14 = f112849o[i13];
            int iC1 = c1(i12, lVar);
            if (lVar.e() && iC1 != f112848n[i13]) {
                throw new IllegalArgumentException("Invalid leap month: " + lVar);
            }
            for (int i15 = 1; i15 <= iC1; i15++) {
                int i16 = (i14 & 1) == 1 ? 30 : 29;
                if (i15 != iC1) {
                    iD += i16;
                    i14 >>>= 1;
                } else {
                    if (i11 > i16) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Day of month out of range: ", i11));
                    }
                    iD += i11;
                }
            }
        } else {
            if (lVar.e()) {
                throw new IllegalArgumentException("Lunisolar leap month not valid in modern times: " + lVar);
            }
            if (i11 > net.time4j.base.b.d(i12, lVar.getNumber())) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Day of month out of range: ", i11));
            }
            int number = lVar.getNumber();
            for (int i17 = 1; i17 < number; i17++) {
                iD += net.time4j.base.b.d(i12, i17);
            }
            iD += i11;
        }
        int i18 = iD;
        if (i12 == 1872 && lVar.getNumber() == 12 && i11 >= 3) {
            if (gVar.c()) {
                throw new IllegalArgumentException("Last month of lunisolar calendar had only 2 days.");
            }
            int i19 = i11 - 2;
            return new JapaneseCalendar(f0.f113170u, 1873, i19, l.f(1), i19);
        }
        long jK1 = k1(i12, i18);
        A.i(jK1);
        f0 f0VarP0 = P0(f0.d.NORTHERN_COURT.test(f0Var), i12, jK1);
        int i20 = b.f112868a[gVar.ordinal()];
        if (i20 != 1) {
            if (i20 == 2) {
                f0Var2 = f0VarP0;
            }
            return new JapaneseCalendar(f0Var2, i12, i18, lVar, i11);
        }
        if (f0VarP0 != f0Var) {
            throw new IllegalArgumentException("Nengo should be: " + f0VarP0 + ", but was: " + f0Var);
        }
        f0Var2 = f0Var;
        return new JapaneseCalendar(f0Var2, i12, i18, lVar, i11);
    }

    public static JapaneseCalendar j1(f0 f0Var, int i10, int i11, int i12) {
        if (!f0Var.A() || (f0Var == f0.f113170u && i10 < 6)) {
            throw new IllegalArgumentException("Cannot create modern calendar with lunisolar calendar year.");
        }
        return i1(f0Var, i10, l.f(i11), i12, net.time4j.format.g.SMART);
    }

    static long k1(int i10, int i11) {
        return i10 >= 1873 ? net.time4j.l0.w1(i10, i11).d() : (f112850p[i10 - 701] + ((long) i11)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JapaneseCalendar l1() {
        int i10 = this.f112861a;
        if (i10 < 1332 || i10 >= 1394) {
            return this;
        }
        f0 f0VarI = f0.I(i10, f0.d.NORTHERN_COURT);
        while (f0VarI.w() > d()) {
            f0VarI = f0VarI.p();
        }
        return new JapaneseCalendar(f0VarI, this.f112861a, this.f112862b, this.f112864d, this.f112865e);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public net.time4j.u<JapaneseCalendar> I0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public net.time4j.u<JapaneseCalendar> J0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0, java.lang.Comparable
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public int compareTo(JapaneseCalendar japaneseCalendar) {
        int iCompareTo = super.compareTo(japaneseCalendar);
        if (iCompareTo != 0 || (iCompareTo = this.f112863c.y() - japaneseCalendar.f112863c.y()) != 0) {
            return iCompareTo;
        }
        f0 f0Var = this.f112863c;
        f0.d dVar = f0.d.NORTHERN_COURT;
        f0Var.getClass();
        boolean zTest = dVar.test(f0Var);
        f0 f0Var2 = japaneseCalendar.f112863c;
        f0Var2.getClass();
        boolean zTest2 = dVar.test(f0Var2);
        if (zTest || !zTest2) {
            return (!zTest || zTest2) ? 0 : 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<i, JapaneseCalendar> z() {
        return B;
    }

    protected JapaneseCalendar R0() {
        return this;
    }

    public g1 T0() {
        return g1.k(net.time4j.base.c.d(A.a(this) + 5, 7) + 1);
    }

    public int V0() {
        return this.f112862b;
    }

    @Override // net.time4j.engine.n
    protected int W(net.time4j.engine.h hVar) {
        JapaneseCalendar japaneseCalendarF = hVar instanceof JapaneseCalendar ? (JapaneseCalendar) JapaneseCalendar.class.cast(hVar) : A.f(hVar.d());
        int i10 = this.f112861a;
        int i11 = japaneseCalendarF.f112861a;
        if (i10 < i11) {
            return -1;
        }
        if (i10 > i11) {
            return 1;
        }
        int i12 = this.f112862b;
        int i13 = japaneseCalendarF.f112862b;
        if (i12 < i13) {
            return -1;
        }
        return i12 > i13 ? 1 : 0;
    }

    public f0 X0() {
        return this.f112863c;
    }

    public l a1() {
        return this.f112864d;
    }

    public boolean d1() {
        int i10 = this.f112861a;
        return i10 >= 1873 ? net.time4j.base.b.e(i10) : f112848n[i10 + (-701)] > 0;
    }

    public int e1() {
        return Y0(this.f112861a, this.f112864d);
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JapaneseCalendar) {
            JapaneseCalendar japaneseCalendar = (JapaneseCalendar) obj;
            if (this.f112861a == japaneseCalendar.f112861a && this.f112862b == japaneseCalendar.f112862b && this.f112863c == japaneseCalendar.f112863c && this.f112865e == japaneseCalendar.f112865e && this.f112864d.equals(japaneseCalendar.f112864d)) {
                return true;
            }
        }
        return false;
    }

    public int f1() {
        return Z0(this.f112861a);
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f112862b * 31) + (this.f112861a * 17);
    }

    public int l() {
        return (this.f112861a - this.f112863c.s()) + 1;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f112863c.r(Locale.ROOT, net.time4j.format.x.WIDE));
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(l());
        sb2.append('(');
        sb2.append(this.f112861a);
        sb2.append(")-");
        if (this.f112864d.e()) {
            sb2.append('*');
        }
        int number = this.f112864d.getNumber();
        if (this.f112861a >= 1873 && number < 10) {
            sb2.append('0');
        }
        sb2.append(number);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        int i10 = this.f112865e;
        if (i10 < 10) {
            sb2.append('0');
        }
        sb2.append(i10);
        return sb2.toString();
    }

    public int w() {
        return this.f112865e;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return B;
    }

    /* synthetic */ JapaneseCalendar(f0 f0Var, int i10, int i11, a aVar) {
        this(f0Var, i10, i11);
    }

    private JapaneseCalendar(f0 f0Var, int i10, int i11) {
        this(f0Var, i10, i11, b1(i10, i11), S0(i10, i11));
    }

    private JapaneseCalendar(f0 f0Var, int i10, int i11, l lVar, int i12) {
        this.f112863c = f0Var;
        this.f112861a = i10;
        this.f112862b = i11;
        this.f112864d = lVar;
        this.f112865e = i12;
    }
}