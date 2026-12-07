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
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.time4j.calendar.d;
import net.time4j.calendar.r0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("roc")
public final class MinguoCalendar extends net.time4j.engine.n<net.time4j.h, MinguoCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<e0> f112930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, MinguoCalendar> f112931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<net.time4j.e0, MinguoCalendar> f112932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, MinguoCalendar> f112933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, MinguoCalendar> f112934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, MinguoCalendar> f112935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final r0<MinguoCalendar> f112936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<MinguoCalendar> f112937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<Object, net.time4j.engine.q<?>> f112938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final o<MinguoCalendar> f112939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final net.time4j.engine.j0<net.time4j.h, MinguoCalendar> f112940k;
    private static final long serialVersionUID = -6628190121085147706L;
    private final net.time4j.l0 iso;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112941b = 6;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112942a;

        public SPX() {
        }

        private MinguoCalendar a(ObjectInput objectInput) throws IOException, ClassNotFoundException {
            return (MinguoCalendar) ((net.time4j.l0) net.time4j.l0.class.cast(objectInput.readObject())).j0(MinguoCalendar.class);
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeObject(((MinguoCalendar) this.f112942a).O0());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112942a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
            if (objectInput.readByte() != 6) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112942a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(6);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112942a = obj;
        }
    }

    static class a implements net.time4j.engine.t<MinguoCalendar, net.time4j.engine.l<MinguoCalendar>> {
        a() {
        }

        public net.time4j.engine.l<MinguoCalendar> a(MinguoCalendar minguoCalendar) {
            return MinguoCalendar.f112939j;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<MinguoCalendar> apply(MinguoCalendar minguoCalendar) {
            return MinguoCalendar.f112939j;
        }
    }

    private static class b<V extends Comparable<V>> implements net.time4j.engine.a0<MinguoCalendar, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<V> f112943a;

        private b(net.time4j.engine.q<V> qVar) {
            this.f112943a = qVar;
        }

        static <V extends Comparable<V>> b<V> l(net.time4j.engine.q<V> qVar) {
            return new b<>(qVar);
        }

        private static int m(Object obj) {
            return ((Integer) Integer.class.cast(obj)).intValue();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(MinguoCalendar minguoCalendar) {
            return (net.time4j.engine.q) MinguoCalendar.f112938i.get(this.f112943a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(MinguoCalendar minguoCalendar) {
            return (net.time4j.engine.q) MinguoCalendar.f112938i.get(this.f112943a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public V u(MinguoCalendar minguoCalendar) {
            Object objP;
            net.time4j.engine.q<V> qVar = this.f112943a;
            if (qVar == MinguoCalendar.f112930a) {
                objP = e0.ROC;
            } else if (qVar.equals(MinguoCalendar.f112931b)) {
                objP = minguoCalendar.C0() == e0.ROC ? 999998088 : 1000001911;
            } else if (this.f112943a.equals(MinguoCalendar.f112932c)) {
                objP = net.time4j.e0.DECEMBER;
            } else if (this.f112943a.equals(MinguoCalendar.f112933d)) {
                objP = minguoCalendar.iso.p(net.time4j.l0.f114072v);
            } else {
                if (!this.f112943a.equals(MinguoCalendar.f112934e)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112943a, new StringBuilder("Missing rule for: ")));
                }
                objP = minguoCalendar.iso.p(net.time4j.l0.f114074x);
            }
            return this.f112943a.getType().cast(objP);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public V v(MinguoCalendar minguoCalendar) {
            Object obj;
            net.time4j.engine.q<V> qVar = this.f112943a;
            if (qVar == MinguoCalendar.f112930a) {
                obj = e0.BEFORE_ROC;
            } else if (Integer.class.isAssignableFrom(qVar.getType())) {
                obj = 1;
            } else {
                if (!this.f112943a.equals(MinguoCalendar.f112932c)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112943a, new StringBuilder("Missing rule for: ")));
                }
                obj = net.time4j.e0.JANUARY;
            }
            return this.f112943a.getType().cast(obj);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public V p(MinguoCalendar minguoCalendar) {
            Object objValueOf;
            net.time4j.engine.q<V> qVar = this.f112943a;
            if (qVar == MinguoCalendar.f112930a) {
                objValueOf = minguoCalendar.C0();
            } else if (qVar.equals(MinguoCalendar.f112931b)) {
                objValueOf = Integer.valueOf(minguoCalendar.l());
            } else if (this.f112943a.equals(MinguoCalendar.f112932c)) {
                objValueOf = minguoCalendar.D0();
            } else if (this.f112943a.equals(MinguoCalendar.f112933d)) {
                objValueOf = Integer.valueOf(minguoCalendar.w());
            } else {
                if (!this.f112943a.equals(MinguoCalendar.f112934e)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112943a, new StringBuilder("Missing rule for: ")));
                }
                objValueOf = Integer.valueOf(minguoCalendar.A0());
            }
            return this.f112943a.getType().cast(objValueOf);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(MinguoCalendar minguoCalendar, V v10) {
            if (v10 == null) {
                return false;
            }
            if (this.f112943a == MinguoCalendar.f112930a) {
                return v10.equals(minguoCalendar.C0());
            }
            return v(minguoCalendar).compareTo(v10) <= 0 && v10.compareTo(u(minguoCalendar)) <= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public MinguoCalendar o(MinguoCalendar minguoCalendar, V v10, boolean z10) {
            if (!l(minguoCalendar, v10)) {
                throw new IllegalArgumentException("Out of range: " + v10);
            }
            net.time4j.engine.q<V> qVar = this.f112943a;
            if (qVar == MinguoCalendar.f112930a) {
                return minguoCalendar;
            }
            if (qVar.equals(MinguoCalendar.f112931b)) {
                MinguoCalendar minguoCalendarK0 = MinguoCalendar.K0(minguoCalendar.C0(), m(v10), minguoCalendar.D0(), 1);
                return (MinguoCalendar) minguoCalendarK0.H(MinguoCalendar.f112933d, Math.min(minguoCalendar.w(), minguoCalendarK0.G0()));
            }
            a aVar = null;
            if (this.f112943a.equals(MinguoCalendar.f112932c)) {
                return new MinguoCalendar((net.time4j.l0) minguoCalendar.iso.J(net.time4j.l0.f114070t, net.time4j.e0.class.cast(v10)), aVar);
            }
            if (this.f112943a.equals(MinguoCalendar.f112933d)) {
                return new MinguoCalendar((net.time4j.l0) minguoCalendar.iso.H(net.time4j.l0.f114072v, m(v10)), aVar);
            }
            if (this.f112943a.equals(MinguoCalendar.f112934e)) {
                return new MinguoCalendar((net.time4j.l0) minguoCalendar.iso.H(net.time4j.l0.f114074x, m(v10)), aVar);
            }
            throw new ChronoException(net.time4j.g0.a(this.f112943a, new StringBuilder("Missing rule for: ")));
        }
    }

    private static class c implements net.time4j.engine.u<MinguoCalendar> {
        private c() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MinguoCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (MinguoCalendar) net.time4j.d0.B0(eVar.a()).i1(MinguoCalendar.f112940k, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public MinguoCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            e0 e0Var;
            net.time4j.f fVar = net.time4j.l0.f114066p;
            a aVar = null;
            if (rVar.o(fVar)) {
                return new MinguoCalendar((net.time4j.l0) rVar.v(fVar), aVar);
            }
            net.time4j.engine.q<?> qVar = MinguoCalendar.f112930a;
            if (rVar.o(qVar)) {
                e0Var = (e0) rVar.v(qVar);
            } else {
                if (!z10) {
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Minguo era.");
                    return null;
                }
                e0Var = e0.ROC;
            }
            int iS = rVar.s(MinguoCalendar.f112931b);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Minguo year.");
                return null;
            }
            int iP0 = MinguoCalendar.P0(e0Var, iS);
            o0<net.time4j.e0, MinguoCalendar> o0Var = MinguoCalendar.f112932c;
            if (rVar.o(o0Var)) {
                int iH = ((net.time4j.e0) rVar.v(o0Var)).h();
                int iS2 = rVar.s(MinguoCalendar.f112933d);
                if (iS2 != Integer.MIN_VALUE) {
                    if (MinguoCalendar.f112939j.d(e0Var, iS, iH, iS2)) {
                        return MinguoCalendar.J0(e0Var, iS, iH, iS2);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Minguo date.");
                    return null;
                }
            } else {
                int iS3 = rVar.s(MinguoCalendar.f112934e);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i10 = 1;
                        int i11 = 0;
                        while (i10 <= 12) {
                            int iD = net.time4j.base.b.d(iP0, i10) + i11;
                            if (iS3 <= iD) {
                                return MinguoCalendar.J0(e0Var, iS, i10, iS3 - i11);
                            }
                            i10++;
                            i11 = iD;
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Minguo date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(MinguoCalendar minguoCalendar, net.time4j.engine.d dVar) {
            return minguoCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g() - 1911;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("roc", zVar, locale);
        }

        c(a aVar) {
        }
    }

    private static class d implements net.time4j.engine.o0<MinguoCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.h f112944a;

        d(net.time4j.h hVar) {
            this.f112944a = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public MinguoCalendar b(MinguoCalendar minguoCalendar, long j10) {
            return new MinguoCalendar((net.time4j.l0) minguoCalendar.iso.S(j10, this.f112944a), null);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(MinguoCalendar minguoCalendar, MinguoCalendar minguoCalendar2) {
            return this.f112944a.b(minguoCalendar.iso, minguoCalendar2.iso);
        }
    }

    private static class e implements o<MinguoCalendar> {
        private e() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Arrays.asList(e0.BEFORE_ROC, e0.ROC);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            try {
                return net.time4j.l0.x1(MinguoCalendar.P0((e0) e0.class.cast(jVar), i10), i11, 1).q1();
            } catch (RuntimeException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            }
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            try {
                if (jVar instanceof e0) {
                    int iP0 = MinguoCalendar.P0((e0) e0.class.cast(jVar), i10);
                    if (i10 >= 1 && iP0 <= 999999999 && i11 >= 1 && i11 <= 12 && i12 >= 1) {
                        if (i12 <= net.time4j.base.b.d(iP0, i11)) {
                            return true;
                        }
                    }
                }
            } catch (ArithmeticException unused) {
            }
            return false;
        }

        @Override // net.time4j.engine.l
        public long e() {
            return net.time4j.l0.Y0().y().e();
        }

        @Override // net.time4j.engine.l
        public long g() {
            return net.time4j.l0.Y0().y().g();
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            try {
                return net.time4j.l0.B1(MinguoCalendar.P0((e0) e0.class.cast(jVar), i10), net.time4j.e0.JANUARY, 1).s1();
            } catch (RuntimeException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            }
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(MinguoCalendar minguoCalendar) {
            return ((Long) minguoCalendar.iso.v(net.time4j.engine.b0.UTC)).longValue();
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public MinguoCalendar f(long j10) {
            return new MinguoCalendar(net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC), null);
        }

        e(a aVar) {
        }
    }

    static {
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", MinguoCalendar.class, e0.class, 'G');
        f112930a = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", MinguoCalendar.class, 1, 999998088, 'y', null, null);
        f112931b = jVar;
        net.time4j.calendar.service.i iVar2 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", MinguoCalendar.class, net.time4j.e0.class, 'M');
        f112932c = iVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", MinguoCalendar.class, 1, 31, 'd');
        f112933d = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", MinguoCalendar.class, 1, 365, 'D');
        f112934e = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(MinguoCalendar.class, B0());
        f112935f = kVar;
        r0<MinguoCalendar> r0Var = new r0<>(MinguoCalendar.class, jVar2, kVar);
        f112936g = r0Var;
        f112937h = r0Var;
        HashMap map = new HashMap();
        map.put(iVar, jVar);
        map.put(jVar, iVar2);
        map.put(iVar2, jVar2);
        f112938i = Collections.unmodifiableMap(map);
        e eVar = new e();
        f112939j = eVar;
        j0.c cVarM = j0.c.m(net.time4j.h.class, MinguoCalendar.class, new c(), eVar);
        cVarM.f(iVar, b.l(iVar));
        cVarM.g(jVar, b.l(jVar), net.time4j.h.YEARS);
        cVarM.g(iVar2, b.l(iVar2), net.time4j.h.MONTHS);
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(eVar, jVar3));
        b bVarL = b.l(jVar2);
        net.time4j.h hVar = net.time4j.h.DAYS;
        cVarM.g(jVar2, bVarL, hVar);
        cVarM.g(jVar3, b.l(jVar3), hVar);
        cVarM.g(kVar, new s0(B0(), new a()), hVar);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.h(new d.h(MinguoCalendar.class, jVar2, jVar3, B0()));
        L0(cVarM);
        f112940k = cVarM.c();
    }

    /* synthetic */ MinguoCalendar(net.time4j.l0 l0Var, a aVar) {
        this(l0Var);
    }

    public static i1 B0() {
        return i1.l(g1.SUNDAY, 1);
    }

    public static boolean F0(e0 e0Var, int i10, int i11, int i12) {
        return f112939j.d(e0Var, i10, i11, i12);
    }

    public static MinguoCalendar I0() {
        return (MinguoCalendar) w0.g().f(f112940k);
    }

    public static MinguoCalendar J0(e0 e0Var, int i10, int i11, int i12) {
        return new MinguoCalendar(net.time4j.l0.x1(P0(e0Var, i10), i11, i12));
    }

    public static MinguoCalendar K0(e0 e0Var, int i10, net.time4j.e0 e0Var2, int i11) {
        return J0(e0Var, i10, e0Var2.h(), i11);
    }

    private static void L0(j0.c<net.time4j.h, MinguoCalendar> cVar) {
        EnumSet enumSetRange = EnumSet.range(net.time4j.h.MILLENNIA, net.time4j.h.MONTHS);
        EnumSet enumSetRange2 = EnumSet.range(net.time4j.h.WEEKS, net.time4j.h.DAYS);
        net.time4j.h[] hVarArrValues = net.time4j.h.values();
        int length = hVarArrValues.length;
        int i10 = 0;
        while (i10 < length) {
            net.time4j.h hVar = hVarArrValues[i10];
            j0.c<net.time4j.h, MinguoCalendar> cVar2 = cVar;
            cVar2.j(hVar, new d(hVar), hVar.getLength(), hVar.compareTo(net.time4j.h.WEEKS) < 0 ? enumSetRange : enumSetRange2);
            i10++;
            cVar = cVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int P0(e0 e0Var, int i10) {
        return e0Var == e0.ROC ? net.time4j.base.c.e(i10, 1911) : net.time4j.base.c.l(1912, i10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<net.time4j.h, MinguoCalendar> x0() {
        return f112940k;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public int A0() {
        return ((Integer) this.iso.v(net.time4j.l0.f114074x)).intValue();
    }

    public e0 C0() {
        return this.iso.l() < 1912 ? e0.BEFORE_ROC : e0.ROC;
    }

    public net.time4j.e0 D0() {
        return net.time4j.e0.n(this.iso.u());
    }

    public boolean E0() {
        return this.iso.n1();
    }

    public int G0() {
        return this.iso.q1();
    }

    public int H0() {
        return this.iso.s1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<net.time4j.h, MinguoCalendar> z() {
        return f112940k;
    }

    net.time4j.l0 O0() {
        return this.iso;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MinguoCalendar) {
            return this.iso.equals(((MinguoCalendar) obj).iso);
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return this.iso.hashCode();
    }

    public int l() {
        return C0() == e0.ROC ? this.iso.l() - 1911 : 1912 - this.iso.l();
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(C0());
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(l());
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        int iH = D0().h();
        if (iH < 10) {
            sb2.append('0');
        }
        sb2.append(iH);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        int iW = this.iso.w();
        if (iW < 10) {
            sb2.append('0');
        }
        sb2.append(iW);
        return sb2.toString();
    }

    public net.time4j.u<MinguoCalendar> u0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public net.time4j.u<MinguoCalendar> v0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    public int w() {
        return this.iso.w();
    }

    protected MinguoCalendar y0() {
        return this;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112940k;
    }

    public g1 z0() {
        return (g1) this.iso.v(net.time4j.l0.f114073w);
    }

    private MinguoCalendar(net.time4j.l0 l0Var) {
        this.iso = l0Var;
    }
}