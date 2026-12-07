package net.time4j.calendar;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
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
@net.time4j.format.c("juche")
public final class JucheCalendar extends net.time4j.engine.n<net.time4j.h, JucheCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<c0> f112873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, JucheCalendar> f112874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<net.time4j.e0, JucheCalendar> f112875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, JucheCalendar> f112876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, JucheCalendar> f112877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, JucheCalendar> f112878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final r0<JucheCalendar> f112879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<JucheCalendar> f112880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<Object, net.time4j.engine.q<?>> f112881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final o<JucheCalendar> f112882j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final net.time4j.engine.j0<net.time4j.h, JucheCalendar> f112883k;
    private static final long serialVersionUID = 757676060690932159L;
    private final net.time4j.l0 iso;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112884b = 17;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112885a;

        public SPX() {
        }

        private JucheCalendar a(ObjectInput objectInput) throws IOException, ClassNotFoundException {
            return new JucheCalendar((net.time4j.l0) net.time4j.l0.class.cast(objectInput.readObject()));
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeObject(((JucheCalendar) this.f112885a).O0());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112885a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
            if (objectInput.readByte() != 17) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112885a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(17);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112885a = obj;
        }
    }

    static class a implements net.time4j.engine.t<JucheCalendar, net.time4j.engine.l<JucheCalendar>> {
        a() {
        }

        public net.time4j.engine.l<JucheCalendar> a(JucheCalendar jucheCalendar) {
            return JucheCalendar.f112882j;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<JucheCalendar> apply(JucheCalendar jucheCalendar) {
            return JucheCalendar.f112882j;
        }
    }

    private static class b<V extends Comparable<V>> implements net.time4j.engine.a0<JucheCalendar, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<V> f112886a;

        private b(net.time4j.engine.q<V> qVar) {
            this.f112886a = qVar;
        }

        static <V extends Comparable<V>> b<V> l(net.time4j.engine.q<V> qVar) {
            return new b<>(qVar);
        }

        private static int m(Object obj) {
            return ((Integer) Integer.class.cast(obj)).intValue();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(JucheCalendar jucheCalendar) {
            return (net.time4j.engine.q) JucheCalendar.f112881i.get(this.f112886a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(JucheCalendar jucheCalendar) {
            return (net.time4j.engine.q) JucheCalendar.f112881i.get(this.f112886a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public V u(JucheCalendar jucheCalendar) {
            Object objP;
            net.time4j.engine.q<V> qVar = this.f112886a;
            if (qVar == JucheCalendar.f112873a) {
                objP = c0.JUCHE;
            } else if (qVar.equals(JucheCalendar.f112874b)) {
                objP = 999998088;
            } else if (this.f112886a.equals(JucheCalendar.f112875c)) {
                objP = net.time4j.e0.DECEMBER;
            } else if (this.f112886a.equals(JucheCalendar.f112876d)) {
                objP = jucheCalendar.iso.p(net.time4j.l0.f114072v);
            } else {
                if (!this.f112886a.equals(JucheCalendar.f112877e)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112886a, new StringBuilder("Missing rule for: ")));
                }
                objP = jucheCalendar.iso.p(net.time4j.l0.f114074x);
            }
            return this.f112886a.getType().cast(objP);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public V v(JucheCalendar jucheCalendar) {
            Object obj;
            net.time4j.engine.q<V> qVar = this.f112886a;
            if (qVar == JucheCalendar.f112873a) {
                obj = c0.JUCHE;
            } else if (Integer.class.isAssignableFrom(qVar.getType())) {
                obj = 1;
            } else {
                if (!this.f112886a.equals(JucheCalendar.f112875c)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112886a, new StringBuilder("Missing rule for: ")));
                }
                obj = net.time4j.e0.JANUARY;
            }
            return this.f112886a.getType().cast(obj);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public V p(JucheCalendar jucheCalendar) {
            Object objValueOf;
            net.time4j.engine.q<V> qVar = this.f112886a;
            if (qVar == JucheCalendar.f112873a) {
                objValueOf = c0.JUCHE;
            } else if (qVar.equals(JucheCalendar.f112874b)) {
                objValueOf = Integer.valueOf(jucheCalendar.l());
            } else if (this.f112886a.equals(JucheCalendar.f112875c)) {
                objValueOf = jucheCalendar.D0();
            } else if (this.f112886a.equals(JucheCalendar.f112876d)) {
                objValueOf = Integer.valueOf(jucheCalendar.w());
            } else {
                if (!this.f112886a.equals(JucheCalendar.f112877e)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112886a, new StringBuilder("Missing rule for: ")));
                }
                objValueOf = Integer.valueOf(jucheCalendar.A0());
            }
            return this.f112886a.getType().cast(objValueOf);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(JucheCalendar jucheCalendar, V v10) {
            if (v10 == null) {
                return false;
            }
            if (this.f112886a == JucheCalendar.f112873a) {
                return true;
            }
            return v(jucheCalendar).compareTo(v10) <= 0 && v10.compareTo(u(jucheCalendar)) <= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public JucheCalendar o(JucheCalendar jucheCalendar, V v10, boolean z10) {
            if (!l(jucheCalendar, v10)) {
                throw new IllegalArgumentException("Out of range: " + v10);
            }
            net.time4j.engine.q<V> qVar = this.f112886a;
            if (qVar == JucheCalendar.f112873a) {
                return jucheCalendar;
            }
            if (qVar.equals(JucheCalendar.f112874b)) {
                JucheCalendar jucheCalendarK0 = JucheCalendar.K0(m(v10), jucheCalendar.D0(), 1);
                return (JucheCalendar) jucheCalendarK0.H(JucheCalendar.f112876d, Math.min(jucheCalendar.w(), jucheCalendarK0.G0()));
            }
            if (this.f112886a.equals(JucheCalendar.f112875c)) {
                return new JucheCalendar((net.time4j.l0) jucheCalendar.iso.J(net.time4j.l0.f114070t, net.time4j.e0.class.cast(v10)));
            }
            if (this.f112886a.equals(JucheCalendar.f112876d)) {
                return new JucheCalendar((net.time4j.l0) jucheCalendar.iso.H(net.time4j.l0.f114072v, m(v10)));
            }
            if (this.f112886a.equals(JucheCalendar.f112877e)) {
                return new JucheCalendar((net.time4j.l0) jucheCalendar.iso.H(net.time4j.l0.f114074x, m(v10)));
            }
            throw new ChronoException(net.time4j.g0.a(this.f112886a, new StringBuilder("Missing rule for: ")));
        }
    }

    private static class c implements net.time4j.engine.o0<JucheCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.h f112887a;

        c(net.time4j.h hVar) {
            this.f112887a = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public JucheCalendar b(JucheCalendar jucheCalendar, long j10) {
            return new JucheCalendar((net.time4j.l0) jucheCalendar.iso.S(j10, this.f112887a));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(JucheCalendar jucheCalendar, JucheCalendar jucheCalendar2) {
            return this.f112887a.b(jucheCalendar.iso, jucheCalendar2.iso);
        }
    }

    private static class d implements net.time4j.engine.u<JucheCalendar> {
        private d() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JucheCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (JucheCalendar) net.time4j.d0.B0(eVar.a()).i1(JucheCalendar.f112883k, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public JucheCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            net.time4j.f fVar = net.time4j.l0.f114066p;
            if (rVar.o(fVar)) {
                return new JucheCalendar((net.time4j.l0) rVar.v(fVar));
            }
            int iS = rVar.s(JucheCalendar.f112874b);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Juche year.");
                return null;
            }
            int iE = net.time4j.base.c.e(iS, 1911);
            o0<net.time4j.e0, JucheCalendar> o0Var = JucheCalendar.f112875c;
            if (rVar.o(o0Var)) {
                int iH = ((net.time4j.e0) rVar.v(o0Var)).h();
                int iS2 = rVar.s(JucheCalendar.f112876d);
                if (iS2 != Integer.MIN_VALUE) {
                    if (JucheCalendar.f112882j.d(c0.JUCHE, iS, iH, iS2)) {
                        return JucheCalendar.J0(iS, iH, iS2);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Juche date.");
                    return null;
                }
            } else {
                int iS3 = rVar.s(JucheCalendar.f112877e);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i10 = 1;
                        int i11 = 0;
                        while (i10 <= 12) {
                            int iD = net.time4j.base.b.d(iE, i10) + i11;
                            if (iS3 <= iD) {
                                return JucheCalendar.J0(iS, i10, iS3 - i11);
                            }
                            i10++;
                            i11 = iD;
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Juche date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(JucheCalendar jucheCalendar, net.time4j.engine.d dVar) {
            return jucheCalendar;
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

        d(a aVar) {
        }
    }

    private static class e implements o<JucheCalendar> {
        private e() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(c0.JUCHE);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            try {
                return net.time4j.l0.x1(JucheCalendar.q0(i10), i11, 1).q1();
            } catch (RuntimeException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            }
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            try {
                if (jVar instanceof c0) {
                    int iQ0 = JucheCalendar.q0(i10);
                    if (i10 >= 1 && iQ0 <= 999999999 && i11 >= 1 && i11 <= 12 && i12 >= 1) {
                        if (i12 <= net.time4j.base.b.d(iQ0, i11)) {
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
            return -21915L;
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            try {
                return net.time4j.l0.B1(JucheCalendar.q0(i10), net.time4j.e0.JANUARY, 1).s1();
            } catch (RuntimeException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            }
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(JucheCalendar jucheCalendar) {
            return ((Long) jucheCalendar.iso.v(net.time4j.engine.b0.UTC)).longValue();
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public JucheCalendar f(long j10) {
            return new JucheCalendar(net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC));
        }

        e(a aVar) {
        }
    }

    static {
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", JucheCalendar.class, c0.class, 'G');
        f112873a = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", JucheCalendar.class, 1, 999998088, 'y', null, null);
        f112874b = jVar;
        net.time4j.calendar.service.i iVar2 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", JucheCalendar.class, net.time4j.e0.class, 'M');
        f112875c = iVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", JucheCalendar.class, 1, 31, 'd');
        f112876d = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", JucheCalendar.class, 1, 365, 'D');
        f112877e = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(JucheCalendar.class, B0());
        f112878f = kVar;
        r0<JucheCalendar> r0Var = new r0<>(JucheCalendar.class, jVar2, kVar);
        f112879g = r0Var;
        f112880h = r0Var;
        HashMap map = new HashMap();
        map.put(iVar, jVar);
        map.put(jVar, iVar2);
        map.put(iVar2, jVar2);
        f112881i = Collections.unmodifiableMap(map);
        e eVar = new e();
        f112882j = eVar;
        j0.c cVarM = j0.c.m(net.time4j.h.class, JucheCalendar.class, new d(), eVar);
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
        cVarM.h(new d.h(JucheCalendar.class, jVar2, jVar3, B0()));
        L0(cVarM);
        f112883k = cVarM.c();
    }

    JucheCalendar(net.time4j.l0 l0Var) {
        if (l0Var.l() < 1912) {
            throw new IllegalArgumentException("Juche calendar not valid before gregorian year 1912.");
        }
        this.iso = l0Var;
    }

    public static i1 B0() {
        return i1.k(new Locale("ko", "KP"));
    }

    public static boolean F0(int i10, int i11, int i12) {
        return f112882j.d(c0.JUCHE, i10, i11, i12);
    }

    public static JucheCalendar I0() {
        return (JucheCalendar) w0.g().f(f112883k);
    }

    public static JucheCalendar J0(int i10, int i11, int i12) {
        return new JucheCalendar(net.time4j.l0.x1(net.time4j.base.c.e(i10, 1911), i11, i12));
    }

    public static JucheCalendar K0(int i10, net.time4j.e0 e0Var, int i11) {
        return J0(i10, e0Var.h(), i11);
    }

    private static void L0(j0.c<net.time4j.h, JucheCalendar> cVar) {
        EnumSet enumSetRange = EnumSet.range(net.time4j.h.MILLENNIA, net.time4j.h.MONTHS);
        EnumSet enumSetRange2 = EnumSet.range(net.time4j.h.WEEKS, net.time4j.h.DAYS);
        net.time4j.h[] hVarArrValues = net.time4j.h.values();
        int length = hVarArrValues.length;
        int i10 = 0;
        while (i10 < length) {
            net.time4j.h hVar = hVarArrValues[i10];
            j0.c<net.time4j.h, JucheCalendar> cVar2 = cVar;
            cVar2.j(hVar, new c(hVar), hVar.getLength(), hVar.compareTo(net.time4j.h.WEEKS) < 0 ? enumSetRange : enumSetRange2);
            i10++;
            cVar = cVar2;
        }
    }

    private static int P0(int i10) {
        return net.time4j.base.c.e(i10, 1911);
    }

    static int q0(int i10) {
        return net.time4j.base.c.e(i10, 1911);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<net.time4j.h, JucheCalendar> x0() {
        return f112883k;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public int A0() {
        return this.iso.s(net.time4j.l0.f114074x);
    }

    public c0 C0() {
        return c0.JUCHE;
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
    public net.time4j.engine.j0<net.time4j.h, JucheCalendar> z() {
        return f112883k;
    }

    net.time4j.l0 O0() {
        return this.iso;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JucheCalendar) {
            return this.iso.equals(((JucheCalendar) obj).iso);
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return this.iso.hashCode();
    }

    public int l() {
        return this.iso.l() - 1911;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(c0.JUCHE);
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

    public net.time4j.u<JucheCalendar> u0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public net.time4j.u<JucheCalendar> v0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    public int w() {
        return this.iso.w();
    }

    protected JucheCalendar y0() {
        return this;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112883k;
    }

    public g1 z0() {
        return (g1) this.iso.v(net.time4j.l0.f114073w);
    }
}