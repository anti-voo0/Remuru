package net.time4j.calendar;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.time4j.calendar.d;
import net.time4j.calendar.r0;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("julian")
public final class JulianCalendar extends net.time4j.engine.n<j, JulianCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112888d = 999999999;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112889e = 720200;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112890f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112891g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f112892h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final net.time4j.engine.q<net.time4j.history.h> f112893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<net.time4j.history.j> f112894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final net.time4j.engine.q<Integer> f112895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final net.time4j.format.v<Integer> f112896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final net.time4j.engine.q<Integer> f112897m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final net.time4j.engine.q<Integer> f112898n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final net.time4j.engine.q<g1> f112899o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final r0<JulianCalendar> f112900p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<JulianCalendar> f112901q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final o<JulianCalendar> f112902r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final net.time4j.engine.j0<j, JulianCalendar> f112903s;
    private static final long serialVersionUID = 3038883058279104976L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112906c;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112907b = 7;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112908a;

        public SPX() {
        }

        private JulianCalendar a(ObjectInput objectInput) throws IOException {
            int iL = objectInput.readInt();
            int i10 = objectInput.readInt();
            int i11 = objectInput.readInt();
            net.time4j.history.j jVar = iL >= 1 ? net.time4j.history.j.AD : net.time4j.history.j.BC;
            if (iL < 1) {
                iL = net.time4j.base.c.l(1, iL);
            }
            return JulianCalendar.O0(jVar, iL, i10, i11);
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            JulianCalendar julianCalendar = (JulianCalendar) this.f112908a;
            objectOutput.writeInt(julianCalendar.F0());
            objectOutput.writeInt(julianCalendar.E0().h());
            objectOutput.writeInt(julianCalendar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112908a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 7) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112908a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(7);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112908a = obj;
        }
    }

    static class a implements net.time4j.engine.t<JulianCalendar, net.time4j.engine.l<JulianCalendar>> {
        a() {
        }

        public net.time4j.engine.l<JulianCalendar> a(JulianCalendar julianCalendar) {
            return JulianCalendar.f112902r;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<JulianCalendar> apply(JulianCalendar julianCalendar) {
            return JulianCalendar.f112902r;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112909a;

        static {
            int[] iArr = new int[j.values().length];
            f112909a = iArr;
            try {
                iArr[j.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112909a[j.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112909a[j.WEEKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112909a[j.DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class c implements net.time4j.engine.a0<JulianCalendar, net.time4j.history.h> {
        private c() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(JulianCalendar julianCalendar) {
            return null;
        }

        public net.time4j.engine.q<?> b(JulianCalendar julianCalendar) {
            return null;
        }

        public net.time4j.engine.q<?> c(JulianCalendar julianCalendar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.h u(JulianCalendar julianCalendar) {
            return net.time4j.history.h.g(net.time4j.history.j.AD, 999999999, 12, 31);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.h v(JulianCalendar julianCalendar) {
            return net.time4j.history.h.g(net.time4j.history.j.BC, 999999999, 1, 1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.h p(JulianCalendar julianCalendar) {
            return net.time4j.history.h.g(julianCalendar.D0(), julianCalendar.l(), julianCalendar.f112905b, julianCalendar.f112906c);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(JulianCalendar julianCalendar, net.time4j.history.h hVar) {
            if (hVar == null) {
                return false;
            }
            return JulianCalendar.f112902r.d(hVar.c(), hVar.e(), hVar.d(), hVar.b());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public JulianCalendar o(JulianCalendar julianCalendar, net.time4j.history.h hVar, boolean z10) {
            if (hVar != null) {
                return JulianCalendar.O0(hVar.c(), hVar.e(), hVar.d(), hVar.b());
            }
            throw new IllegalArgumentException("Missing historic date value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(JulianCalendar julianCalendar) {
            return null;
        }

        c(a aVar) {
        }
    }

    private static class d implements net.time4j.engine.a0<JulianCalendar, net.time4j.history.j> {
        private d() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(JulianCalendar julianCalendar) {
            return JulianCalendar.f112895k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(JulianCalendar julianCalendar) {
            return JulianCalendar.f112895k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j u(JulianCalendar julianCalendar) {
            return net.time4j.history.j.AD;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j v(JulianCalendar julianCalendar) {
            return net.time4j.history.j.BC;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.history.j p(JulianCalendar julianCalendar) {
            return julianCalendar.D0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(JulianCalendar julianCalendar, net.time4j.history.j jVar) {
            return julianCalendar.D0().equals(jVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public JulianCalendar o(JulianCalendar julianCalendar, net.time4j.history.j jVar, boolean z10) {
            if (l(julianCalendar, jVar)) {
                return julianCalendar;
            }
            throw new IllegalArgumentException("Julian era cannot be changed.");
        }

        d(a aVar) {
        }
    }

    private static class e implements net.time4j.engine.a0<JulianCalendar, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112910a;

        e(int i10) {
            this.f112910a = i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(JulianCalendar julianCalendar) {
            if (this.f112910a == 0) {
                return JulianCalendar.f112896l;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(JulianCalendar julianCalendar) {
            if (this.f112910a == 0) {
                return JulianCalendar.f112896l;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer u(JulianCalendar julianCalendar) {
            int i10 = this.f112910a;
            if (i10 == 0) {
                return 999999999;
            }
            if (i10 == 2) {
                return Integer.valueOf(JulianCalendar.J0(julianCalendar.f112904a, julianCalendar.f112905b));
            }
            if (i10 == 3) {
                return Integer.valueOf(julianCalendar.f112904a % 4 == 0 ? 366 : 365);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112910a);
        }

        public Integer f(JulianCalendar julianCalendar) {
            int i10 = this.f112910a;
            if (i10 == 0 || i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112910a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(JulianCalendar julianCalendar) {
            int i10 = this.f112910a;
            if (i10 == 0) {
                return Integer.valueOf(julianCalendar.l());
            }
            if (i10 == 2) {
                return Integer.valueOf(julianCalendar.f112906c);
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112910a);
            }
            int iJ0 = 0;
            for (int i11 = 1; i11 < julianCalendar.f112905b; i11++) {
                iJ0 += JulianCalendar.J0(julianCalendar.f112904a, i11);
            }
            return Integer.valueOf(iJ0 + julianCalendar.f112906c);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(JulianCalendar julianCalendar, Integer num) {
            if (num == null) {
                return false;
            }
            f(julianCalendar);
            Integer num2 = 1;
            return num2.compareTo(num) <= 0 && u(julianCalendar).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public JulianCalendar o(JulianCalendar julianCalendar, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            int i10 = this.f112910a;
            if (i10 == 0) {
                int iIntValue = num.intValue();
                return JulianCalendar.O0(julianCalendar.D0(), iIntValue, julianCalendar.f112905b, Math.min(julianCalendar.f112906c, JulianCalendar.J0(julianCalendar.D0() == net.time4j.history.j.AD ? iIntValue : net.time4j.base.c.l(1, iIntValue), julianCalendar.f112905b)));
            }
            if (i10 == 2) {
                return JulianCalendar.O0(julianCalendar.D0(), julianCalendar.l(), julianCalendar.f112905b, num.intValue());
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112910a);
            }
            int iIntValue2 = num.intValue();
            if (iIntValue2 >= 1 && iIntValue2 <= julianCalendar.K0()) {
                return julianCalendar.f0(net.time4j.engine.i.i(num.intValue() - p(julianCalendar).intValue()));
            }
            throw new IllegalArgumentException("Invalid day of year: " + num);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(JulianCalendar julianCalendar) {
            f(julianCalendar);
            return 1;
        }
    }

    private static class f implements net.time4j.engine.o0<JulianCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f112911a;

        f(j jVar) {
            this.f112911a = jVar;
        }

        private static long e(JulianCalendar julianCalendar) {
            return ((((long) julianCalendar.f112904a) * 12) + ((long) julianCalendar.f112905b)) - 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public JulianCalendar b(JulianCalendar julianCalendar, long j10) {
            int i10 = b.f112909a[this.f112911a.ordinal()];
            if (i10 == 1) {
                j10 = net.time4j.base.c.i(j10, 12L);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    j10 = net.time4j.base.c.i(j10, 7L);
                } else if (i10 != 4) {
                    throw new UnsupportedOperationException(this.f112911a.name());
                }
                return (JulianCalendar) JulianCalendar.f112902r.f(net.time4j.base.c.f(JulianCalendar.f112902r.a(julianCalendar), j10));
            }
            long jF = net.time4j.base.c.f(e(julianCalendar), j10);
            int iG = net.time4j.base.c.g(net.time4j.base.c.b(jF, 12));
            int iD = net.time4j.base.c.d(jF, 12) + 1;
            int iMin = Math.min(julianCalendar.f112906c, JulianCalendar.J0(iG, iD));
            net.time4j.history.j jVar = iG >= 1 ? net.time4j.history.j.AD : net.time4j.history.j.BC;
            if (iG < 1) {
                iG = net.time4j.base.c.l(1, iG);
            }
            return JulianCalendar.O0(jVar, iG, iD, iMin);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(JulianCalendar julianCalendar, JulianCalendar julianCalendar2) {
            int i10 = b.f112909a[this.f112911a.ordinal()];
            if (i10 == 1) {
                return julianCalendar.U(julianCalendar2, j.MONTHS) / 12;
            }
            if (i10 == 2) {
                long jE = e(julianCalendar2) - e(julianCalendar);
                return (jE <= 0 || julianCalendar2.f112906c >= julianCalendar.f112906c) ? (jE >= 0 || julianCalendar2.f112906c <= julianCalendar.f112906c) ? jE : jE + 1 : jE - 1;
            }
            if (i10 == 3) {
                return julianCalendar.U(julianCalendar2, j.DAYS) / 7;
            }
            if (i10 == 4) {
                return JulianCalendar.f112902r.a(julianCalendar2) - JulianCalendar.f112902r.a(julianCalendar);
            }
            throw new UnsupportedOperationException(this.f112911a.name());
        }
    }

    private static class g implements net.time4j.engine.u<JulianCalendar> {
        private g() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JulianCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (JulianCalendar) net.time4j.d0.B0(eVar.a()).i1(JulianCalendar.f112903s, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public JulianCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            int iS;
            net.time4j.engine.q<?> qVar = JulianCalendar.f112894j;
            if (!rVar.o(qVar)) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Julian era.");
                return null;
            }
            net.time4j.history.j jVar = (net.time4j.history.j) rVar.v(qVar);
            int iS2 = rVar.s(JulianCalendar.f112895k);
            if (iS2 == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Julian year.");
                return null;
            }
            int iS3 = rVar.s(JulianCalendar.f112896l);
            if (iS3 != Integer.MIN_VALUE && (iS = rVar.s(JulianCalendar.f112897m)) != Integer.MIN_VALUE) {
                if (JulianCalendar.f112902r.d(jVar, iS2, iS3, iS)) {
                    return JulianCalendar.O0(jVar, iS2, iS3, iS);
                }
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Julian date.");
            }
            int iS4 = rVar.s(JulianCalendar.f112898n);
            if (iS4 != Integer.MIN_VALUE) {
                if (iS4 > 0) {
                    int i10 = 1;
                    int iL = jVar == net.time4j.history.j.AD ? iS2 : net.time4j.base.c.l(1, iS2);
                    int i11 = 0;
                    while (i10 <= 12) {
                        int iJ0 = JulianCalendar.J0(iL, i10) + i11;
                        if (iS4 <= iJ0) {
                            return JulianCalendar.O0(jVar, iS2, i10, iS4 - i11);
                        }
                        i10++;
                        i11 = iJ0;
                    }
                }
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Julian date.");
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(JulianCalendar julianCalendar, net.time4j.engine.d dVar) {
            return julianCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g();
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("generic", zVar, locale);
        }

        g(a aVar) {
        }
    }

    private static class h implements net.time4j.engine.a0<JulianCalendar, Integer> {
        private h() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(JulianCalendar julianCalendar) {
            return JulianCalendar.f112897m;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(JulianCalendar julianCalendar) {
            return JulianCalendar.f112897m;
        }

        public Integer e(JulianCalendar julianCalendar) {
            return 12;
        }

        public Integer f(JulianCalendar julianCalendar) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(JulianCalendar julianCalendar) {
            return Integer.valueOf(julianCalendar.f112905b);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(JulianCalendar julianCalendar, Integer num) {
            int iIntValue;
            return num != null && (iIntValue = num.intValue()) >= 1 && iIntValue <= 12;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public JulianCalendar o(JulianCalendar julianCalendar, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing month.");
            }
            int iIntValue = num.intValue();
            return new JulianCalendar(julianCalendar.f112904a, iIntValue, Math.min(julianCalendar.f112906c, JulianCalendar.J0(julianCalendar.f112904a, iIntValue)), null);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer u(JulianCalendar julianCalendar) {
            return 12;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(JulianCalendar julianCalendar) {
            return 1;
        }

        h(a aVar) {
        }
    }

    private static class i implements o<JulianCalendar> {
        private i() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.unmodifiableList(Arrays.asList(net.time4j.history.j.BC, net.time4j.history.j.AD));
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            int iL;
            if (jVar == net.time4j.history.j.AD) {
                iL = i10;
            } else {
                if (jVar != net.time4j.history.j.BC) {
                    throw new IllegalArgumentException("Invalid era: " + jVar);
                }
                iL = net.time4j.base.c.l(1, i10);
            }
            if (i10 < 1 || i10 > 999999999 || i11 < 1 || i11 > 12) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Out of bounds: year=", i10, ", month=", i11));
            }
            return JulianCalendar.J0(iL, i11);
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            int iL;
            if (jVar != net.time4j.history.j.AD) {
                if (jVar == net.time4j.history.j.BC) {
                    iL = net.time4j.base.c.l(1, i10);
                }
            }
            iL = i10;
            return i10 >= 1 && i10 <= 999999999 && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= JulianCalendar.J0(iL, i11);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return a(new JulianCalendar(999999999, 12, 31, null));
        }

        @Override // net.time4j.engine.l
        public long g() {
            int i10 = 1;
            return a(new JulianCalendar(-999999998, i10, i10, null));
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            int iL;
            if (jVar == net.time4j.history.j.AD) {
                iL = i10;
            } else {
                if (jVar != net.time4j.history.j.BC) {
                    throw new IllegalArgumentException("Invalid era: " + jVar);
                }
                iL = net.time4j.base.c.l(1, i10);
            }
            if (i10 < 1 || i10 > 999999999) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: year=", i10));
            }
            return iL % 4 == 0 ? 366 : 365;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(JulianCalendar julianCalendar) {
            long j10 = julianCalendar.f112904a;
            int i10 = julianCalendar.f112905b;
            if (i10 < 3) {
                j10--;
                i10 += 12;
            }
            return ((((net.time4j.base.c.b(j10, 4) + (365 * j10)) + ((long) (((i10 + 1) * 153) / 5))) - 123) + ((long) julianCalendar.f112906c)) - 720200;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public JulianCalendar f(long j10) {
            long jM;
            int i10;
            int i11;
            try {
                long jF = net.time4j.base.c.f(j10, 720200L);
                long jB = net.time4j.base.c.b(jF, 1461);
                int iD = net.time4j.base.c.d(jF, 1461);
                if (iD == 1460) {
                    jM = (jB + 1) * 4;
                    i11 = 2;
                    i10 = 29;
                } else {
                    int i12 = iD / 365;
                    int i13 = iD % 365;
                    jM = (jB * 4) + ((long) i12);
                    int i14 = ((i13 + 31) * 5) / 153;
                    int i15 = i14 + 2;
                    int i16 = (i13 - (((i14 + 3) * 153) / 5)) + org.objectweb.asm.w.f117685j2;
                    if (i15 > 12) {
                        jM++;
                        int i17 = i14 - 10;
                        i10 = i16;
                        i11 = i17;
                    } else {
                        i10 = i16;
                        i11 = i15;
                    }
                }
                net.time4j.history.j jVar = jM >= 1 ? net.time4j.history.j.AD : net.time4j.history.j.BC;
                if (jM < 1) {
                    jM = net.time4j.base.c.m(1L, jM);
                }
                return JulianCalendar.O0(jVar, net.time4j.base.c.g(jM), i11, i10);
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        i(a aVar) {
        }
    }

    public enum j implements net.time4j.engine.w {
        YEARS(3.15576E7d),
        MONTHS(2629800.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        j(double d10) {
            this.length = d10;
        }

        public int a(JulianCalendar julianCalendar, JulianCalendar julianCalendar2) {
            return net.time4j.base.c.g(julianCalendar.U(julianCalendar2, this));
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

    static {
        net.time4j.history.d dVar = net.time4j.history.d.f113900r;
        net.time4j.engine.q<net.time4j.history.h> qVarF = dVar.f();
        f112893i = qVarF;
        net.time4j.engine.q<net.time4j.history.j> qVarI = dVar.i();
        f112894j = qVarI;
        net.time4j.format.v<Integer> vVarM = dVar.M();
        f112895k = vVarM;
        net.time4j.format.v<Integer> vVarC = dVar.C();
        f112896l = vVarC;
        net.time4j.engine.q<Integer> qVarG = dVar.g();
        f112897m = qVarG;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("DAY_OF_YEAR", JulianCalendar.class, 1, 365, 'D');
        f112898n = jVar;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(JulianCalendar.class, C0());
        f112899o = kVar;
        r0<JulianCalendar> r0Var = new r0<>(JulianCalendar.class, qVarG, kVar);
        f112900p = r0Var;
        f112901q = r0Var;
        i iVar = new i();
        f112902r = iVar;
        j0.c cVarM = j0.c.m(j.class, JulianCalendar.class, new g(), iVar);
        cVarM.f(qVarF, new c());
        cVarM.f(qVarI, new d());
        e eVar = new e(0);
        j jVar2 = j.YEARS;
        cVarM.g(vVarM, eVar, jVar2);
        h hVar = new h();
        j jVar3 = j.MONTHS;
        cVarM.g(vVarC, hVar, jVar3);
        e eVar2 = new e(2);
        j jVar4 = j.DAYS;
        cVarM.g(qVarG, eVar2, jVar4);
        cVarM.g(jVar, new e(3), jVar4);
        cVarM.g(kVar, new s0(C0(), new a()), jVar4);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(iVar, jVar));
        cVarM.j(jVar2, new f(jVar2), jVar2.getLength(), Collections.singleton(jVar3));
        cVarM.j(jVar3, new f(jVar3), jVar3.getLength(), Collections.singleton(jVar2));
        j jVar5 = j.WEEKS;
        cVarM.j(jVar5, new f(jVar5), jVar5.getLength(), Collections.singleton(jVar4));
        cVarM.j(jVar4, new f(jVar4), jVar4.getLength(), Collections.singleton(jVar5));
        cVarM.h(new d.h(JulianCalendar.class, qVarG, jVar, C0()));
        f112903s = cVarM.c();
    }

    /* synthetic */ JulianCalendar(int i10, int i11, int i12, a aVar) {
        this(i10, i11, i12);
    }

    public static i1 C0() {
        return i1.l(g1.SUNDAY, 1);
    }

    public static boolean H0(net.time4j.history.j jVar, int i10, int i11, int i12) {
        return f112902r.d(jVar, i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int J0(int i10, int i11) {
        return i11 != 2 ? (i11 == 4 || i11 == 6 || i11 == 9 || i11 == 11) ? 30 : 31 : i10 % 4 == 0 ? 29 : 28;
    }

    public static JulianCalendar L0() {
        return (JulianCalendar) w0.g().f(f112903s);
    }

    public static JulianCalendar O0(net.time4j.history.j jVar, int i10, int i11, int i12) {
        if (jVar == null) {
            throw new NullPointerException("Missing Julian era.");
        }
        if (f112902r.d(jVar, i10, i11, i12)) {
            return jVar == net.time4j.history.j.AD ? new JulianCalendar(i10, i11, i12) : new JulianCalendar(net.time4j.base.c.l(1, i10), i11, i12);
        }
        throw new IllegalArgumentException("Out of bounds: " + Q0(jVar, i10, i11, i12));
    }

    public static JulianCalendar P0(net.time4j.history.j jVar, int i10, net.time4j.e0 e0Var, int i11) {
        return O0(jVar, i10, e0Var.h(), i11);
    }

    private static String Q0(net.time4j.engine.j jVar, int i10, int i11, int i12) {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "JULIAN-");
        sbA.append(jVar.name());
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        String strValueOf = String.valueOf(i10);
        for (int length = strValueOf.length(); length < 4; length++) {
            sbA.append('0');
        }
        sbA.append(strValueOf);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (i11 < 10) {
            sbA.append('0');
        }
        sbA.append(i11);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (i12 < 10) {
            sbA.append('0');
        }
        sbA.append(i12);
        return sbA.toString();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<j, JulianCalendar> y0() {
        return f112903s;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public g1 A0() {
        return g1.k(net.time4j.base.c.d(f112902r.a(this) + 5, 7) + 1);
    }

    public int B0() {
        return ((Integer) v(f112898n)).intValue();
    }

    public net.time4j.history.j D0() {
        return this.f112904a >= 1 ? net.time4j.history.j.AD : net.time4j.history.j.BC;
    }

    public net.time4j.e0 E0() {
        return net.time4j.e0.n(this.f112905b);
    }

    int F0() {
        return this.f112904a;
    }

    public boolean G0() {
        return this.f112904a % 4 == 0;
    }

    public int I0() {
        return J0(this.f112904a, this.f112905b);
    }

    public int K0() {
        return G0() ? 366 : 365;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<j, JulianCalendar> z() {
        return f112903s;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JulianCalendar) {
            JulianCalendar julianCalendar = (JulianCalendar) obj;
            if (this.f112906c == julianCalendar.f112906c && this.f112905b == julianCalendar.f112905b && this.f112904a == julianCalendar.f112904a) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f112904a * 37) + (this.f112905b * 31) + (this.f112906c * 17);
    }

    public int l() {
        int i10 = this.f112904a;
        return i10 >= 1 ? i10 : net.time4j.base.c.l(1, i10);
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        return Q0(D0(), l(), this.f112905b, this.f112906c);
    }

    public net.time4j.u<JulianCalendar> v0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public int w() {
        return this.f112906c;
    }

    public net.time4j.u<JulianCalendar> x0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112903s;
    }

    protected JulianCalendar z0() {
        return this;
    }

    private JulianCalendar(int i10, int i11, int i12) {
        this.f112904a = i10;
        this.f112905b = i11;
        this.f112906c = i12;
    }
}