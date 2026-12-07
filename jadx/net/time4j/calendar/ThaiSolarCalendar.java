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
@net.time4j.format.c("buddhist")
public final class ThaiSolarCalendar extends net.time4j.engine.n<net.time4j.h, ThaiSolarCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final net.time4j.l0 f112975a = net.time4j.l0.x1(-542, 4, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<q0> f112976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, ThaiSolarCalendar> f112977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<net.time4j.e0, ThaiSolarCalendar> f112978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, ThaiSolarCalendar> f112979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, ThaiSolarCalendar> f112980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, ThaiSolarCalendar> f112981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final r0<ThaiSolarCalendar> f112982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<ThaiSolarCalendar> f112983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Object, net.time4j.engine.q<?>> f112984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final o<ThaiSolarCalendar> f112985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final net.time4j.engine.j0<net.time4j.h, ThaiSolarCalendar> f112986l;
    private static final long serialVersionUID = -6628190121085147706L;
    private final net.time4j.l0 iso;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112987b = 8;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112988a;

        public SPX() {
        }

        private ThaiSolarCalendar a(ObjectInput objectInput) throws IOException, ClassNotFoundException {
            return (ThaiSolarCalendar) ((net.time4j.l0) net.time4j.l0.class.cast(objectInput.readObject())).j0(ThaiSolarCalendar.class);
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeObject(((ThaiSolarCalendar) this.f112988a).P0());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112988a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
            if (objectInput.readByte() != 8) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112988a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(8);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112988a = obj;
        }
    }

    static class a implements net.time4j.engine.t<ThaiSolarCalendar, net.time4j.engine.l<ThaiSolarCalendar>> {
        a() {
        }

        public net.time4j.engine.l<ThaiSolarCalendar> a(ThaiSolarCalendar thaiSolarCalendar) {
            return ThaiSolarCalendar.f112985k;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<ThaiSolarCalendar> apply(ThaiSolarCalendar thaiSolarCalendar) {
            return ThaiSolarCalendar.f112985k;
        }
    }

    private static class b<V extends Comparable<V>> implements net.time4j.engine.a0<ThaiSolarCalendar, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.q<V> f112989a;

        private b(net.time4j.engine.q<V> qVar) {
            this.f112989a = qVar;
        }

        static <V extends Comparable<V>> b<V> l(net.time4j.engine.q<V> qVar) {
            return new b<>(qVar);
        }

        private static int m(Object obj) {
            return ((Integer) Integer.class.cast(obj)).intValue();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(ThaiSolarCalendar thaiSolarCalendar) {
            return (net.time4j.engine.q) ThaiSolarCalendar.f112984j.get(this.f112989a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(ThaiSolarCalendar thaiSolarCalendar) {
            return (net.time4j.engine.q) ThaiSolarCalendar.f112984j.get(this.f112989a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public V u(ThaiSolarCalendar thaiSolarCalendar) {
            Object objValueOf;
            net.time4j.engine.q<V> qVar = this.f112989a;
            if (qVar == ThaiSolarCalendar.f112976b) {
                objValueOf = q0.BUDDHIST;
            } else if (qVar.equals(ThaiSolarCalendar.f112977c)) {
                objValueOf = 1000000542;
            } else if (this.f112989a.equals(ThaiSolarCalendar.f112978d)) {
                objValueOf = thaiSolarCalendar.l() >= 2483 ? net.time4j.e0.DECEMBER : net.time4j.e0.MARCH;
            } else if (this.f112989a.equals(ThaiSolarCalendar.f112979e)) {
                objValueOf = Integer.valueOf(thaiSolarCalendar.G0());
            } else {
                if (!this.f112989a.equals(ThaiSolarCalendar.f112980f)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112989a, new StringBuilder("Missing rule for: ")));
                }
                objValueOf = Integer.valueOf(thaiSolarCalendar.H0());
            }
            return this.f112989a.getType().cast(objValueOf);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public V v(ThaiSolarCalendar thaiSolarCalendar) {
            Object obj;
            net.time4j.engine.q<V> qVar = this.f112989a;
            if (qVar == ThaiSolarCalendar.f112976b) {
                obj = q0.BUDDHIST;
            } else if (Integer.class.isAssignableFrom(qVar.getType())) {
                obj = 1;
            } else {
                if (!this.f112989a.equals(ThaiSolarCalendar.f112978d)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112989a, new StringBuilder("Missing rule for: ")));
                }
                obj = thaiSolarCalendar.iso.l() >= 1941 ? net.time4j.e0.JANUARY : net.time4j.e0.APRIL;
            }
            return this.f112989a.getType().cast(obj);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public V p(ThaiSolarCalendar thaiSolarCalendar) {
            Object objValueOf;
            net.time4j.engine.q<V> qVar = this.f112989a;
            if (qVar == ThaiSolarCalendar.f112976b) {
                thaiSolarCalendar.getClass();
                objValueOf = q0.BUDDHIST;
            } else if (qVar.equals(ThaiSolarCalendar.f112977c)) {
                objValueOf = Integer.valueOf(thaiSolarCalendar.l());
            } else if (this.f112989a.equals(ThaiSolarCalendar.f112978d)) {
                objValueOf = thaiSolarCalendar.D0();
            } else if (this.f112989a.equals(ThaiSolarCalendar.f112979e)) {
                objValueOf = Integer.valueOf(thaiSolarCalendar.w());
            } else {
                if (!this.f112989a.equals(ThaiSolarCalendar.f112980f)) {
                    throw new ChronoException(net.time4j.g0.a(this.f112989a, new StringBuilder("Missing rule for: ")));
                }
                objValueOf = Integer.valueOf(thaiSolarCalendar.A0());
            }
            return this.f112989a.getType().cast(objValueOf);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(ThaiSolarCalendar thaiSolarCalendar, V v10) {
            if (v10 == null) {
                return false;
            }
            if (this.f112989a.getType().isEnum()) {
                return (this.f112989a.equals(ThaiSolarCalendar.f112978d) && thaiSolarCalendar.l() == 2483 && ((net.time4j.e0) net.time4j.e0.class.cast(v10)).h() < 4) ? false : true;
            }
            return v(thaiSolarCalendar).compareTo(v10) <= 0 && v10.compareTo(u(thaiSolarCalendar)) <= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public ThaiSolarCalendar o(ThaiSolarCalendar thaiSolarCalendar, V v10, boolean z10) {
            if (!l(thaiSolarCalendar, v10)) {
                throw new IllegalArgumentException("Out of range: " + v10);
            }
            net.time4j.engine.q<V> qVar = this.f112989a;
            if (qVar == ThaiSolarCalendar.f112976b) {
                return thaiSolarCalendar;
            }
            if (qVar.equals(ThaiSolarCalendar.f112977c)) {
                ThaiSolarCalendar thaiSolarCalendarL0 = ThaiSolarCalendar.L0(m(v10), thaiSolarCalendar.D0(), 1);
                return (ThaiSolarCalendar) thaiSolarCalendarL0.H(ThaiSolarCalendar.f112979e, Math.min(thaiSolarCalendar.w(), thaiSolarCalendarL0.G0()));
            }
            if (this.f112989a.equals(ThaiSolarCalendar.f112978d)) {
                ThaiSolarCalendar thaiSolarCalendarL02 = ThaiSolarCalendar.L0(thaiSolarCalendar.l(), (net.time4j.e0) net.time4j.e0.class.cast(v10), 1);
                return (ThaiSolarCalendar) thaiSolarCalendarL02.H(ThaiSolarCalendar.f112979e, Math.min(thaiSolarCalendar.w(), thaiSolarCalendarL02.G0()));
            }
            a aVar = null;
            if (this.f112989a.equals(ThaiSolarCalendar.f112979e)) {
                return new ThaiSolarCalendar((net.time4j.l0) thaiSolarCalendar.iso.H(net.time4j.l0.f114072v, m(v10)), aVar);
            }
            if (!this.f112989a.equals(ThaiSolarCalendar.f112980f)) {
                throw new ChronoException(net.time4j.g0.a(this.f112989a, new StringBuilder("Missing rule for: ")));
            }
            return new ThaiSolarCalendar((net.time4j.l0) ThaiSolarCalendar.J0(q0.BUDDHIST, thaiSolarCalendar.l(), thaiSolarCalendar.iso.l() >= 1941 ? 1 : 4, 1).iso.S(m(v10) - 1, net.time4j.h.DAYS), aVar);
        }
    }

    private static class c implements net.time4j.engine.u<ThaiSolarCalendar> {
        private c() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThaiSolarCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (ThaiSolarCalendar) net.time4j.d0.B0(eVar.a()).i1(ThaiSolarCalendar.f112986l, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ThaiSolarCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            q0 q0Var;
            int i10;
            int i11;
            net.time4j.f fVar = net.time4j.l0.f114066p;
            a aVar = null;
            if (rVar.o(fVar)) {
                return new ThaiSolarCalendar((net.time4j.l0) rVar.v(fVar), aVar);
            }
            net.time4j.engine.q<?> qVar = ThaiSolarCalendar.f112976b;
            if (rVar.o(qVar)) {
                q0Var = (q0) rVar.v(qVar);
            } else {
                if (!z10) {
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Thai era.");
                    return null;
                }
                q0Var = q0.BUDDHIST;
            }
            int iS = rVar.s(ThaiSolarCalendar.f112977c);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Thai year.");
                return null;
            }
            o0<net.time4j.e0, ThaiSolarCalendar> o0Var = ThaiSolarCalendar.f112978d;
            if (rVar.o(o0Var)) {
                int iH = ((net.time4j.e0) rVar.v(o0Var)).h();
                int iS2 = rVar.s(ThaiSolarCalendar.f112979e);
                if (iS2 != Integer.MIN_VALUE) {
                    if (ThaiSolarCalendar.f112985k.d(q0Var, iS, iH, iS2)) {
                        return ThaiSolarCalendar.J0(q0Var, iS, iH, iS2);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Thai calendar date.");
                    return null;
                }
            } else {
                int iS3 = rVar.s(ThaiSolarCalendar.f112980f);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i12 = 0;
                        int i13 = (q0Var == q0.RATTANAKOSIN || iS < 2484) ? 3 : 0;
                        int iD = q0Var.d(iS, 4);
                        int i14 = i13 + 1;
                        while (i14 <= i13 + 12) {
                            if (i14 <= 12) {
                                i10 = iD;
                                i11 = i14;
                            } else {
                                if (q0Var == q0.BUDDHIST && iD == 1940) {
                                    break;
                                }
                                i10 = iD + 1;
                                i11 = i14 - 12;
                            }
                            int iD2 = net.time4j.base.b.d(i10, i11) + i12;
                            if (iS3 <= iD2) {
                                return ThaiSolarCalendar.J0(q0Var, iS, i11, iS3 - i12);
                            }
                            i14++;
                            i12 = iD2;
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Thai calendar date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(ThaiSolarCalendar thaiSolarCalendar, net.time4j.engine.d dVar) {
            return thaiSolarCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g() + 543;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("buddhist", zVar, locale);
        }

        c(a aVar) {
        }
    }

    private static class d implements net.time4j.engine.o0<ThaiSolarCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.h f112990a;

        d(net.time4j.h hVar) {
            this.f112990a = hVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ThaiSolarCalendar b(ThaiSolarCalendar thaiSolarCalendar, long j10) {
            return new ThaiSolarCalendar((net.time4j.l0) thaiSolarCalendar.iso.S(j10, this.f112990a), null);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(ThaiSolarCalendar thaiSolarCalendar, ThaiSolarCalendar thaiSolarCalendar2) {
            return this.f112990a.b(thaiSolarCalendar.iso, thaiSolarCalendar2.iso);
        }
    }

    private static class e implements o<ThaiSolarCalendar> {
        private e() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Arrays.asList(q0.RATTANAKOSIN, q0.BUDDHIST);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            try {
                return net.time4j.base.b.d(((q0) q0.class.cast(jVar)).d(i10, i11), i11);
            } catch (RuntimeException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            }
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            int iD;
            try {
                if ((jVar instanceof q0) && i10 >= 1 && (iD = ((q0) q0.class.cast(jVar)).d(i10, i11)) <= 999999999 && i11 >= 1 && i11 <= 12 && i12 >= 1) {
                    if (i12 <= net.time4j.base.b.d(iD, i11)) {
                        return true;
                    }
                }
            } catch (RuntimeException unused) {
            }
            return false;
        }

        @Override // net.time4j.engine.l
        public long e() {
            return net.time4j.l0.Y0().y().e();
        }

        @Override // net.time4j.engine.l
        public long g() {
            return ThaiSolarCalendar.f112975a.d();
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            if (i10 < 1) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: ", i10));
            }
            if (!jVar.equals(q0.BUDDHIST)) {
                if (jVar.equals(q0.RATTANAKOSIN)) {
                    return net.time4j.base.b.e(i10 + 1782) ? 366 : 365;
                }
                throw new IllegalArgumentException("Invalid calendar era: " + jVar);
            }
            int i11 = i10 - 543;
            if (i11 == 1940) {
                return 275;
            }
            if (i11 < 1940) {
                i11 = i10 - 542;
            }
            return net.time4j.base.b.e(i11) ? 366 : 365;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(ThaiSolarCalendar thaiSolarCalendar) {
            return ((Long) thaiSolarCalendar.iso.v(net.time4j.engine.b0.UTC)).longValue();
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public ThaiSolarCalendar f(long j10) {
            return new ThaiSolarCalendar(net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC), null);
        }

        e(a aVar) {
        }
    }

    static {
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", ThaiSolarCalendar.class, q0.class, 'G');
        f112976b = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", ThaiSolarCalendar.class, 1, 1000000542, 'y', null, null);
        f112977c = jVar;
        net.time4j.calendar.service.i iVar2 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", ThaiSolarCalendar.class, net.time4j.e0.class, 'M');
        f112978d = iVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", ThaiSolarCalendar.class, 1, 31, 'd');
        f112979e = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", ThaiSolarCalendar.class, 1, 365, 'D');
        f112980f = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(ThaiSolarCalendar.class, B0());
        f112981g = kVar;
        r0<ThaiSolarCalendar> r0Var = new r0<>(ThaiSolarCalendar.class, jVar2, kVar);
        f112982h = r0Var;
        f112983i = r0Var;
        HashMap map = new HashMap();
        map.put(iVar, jVar);
        map.put(jVar, iVar2);
        map.put(iVar2, jVar2);
        f112984j = Collections.unmodifiableMap(map);
        e eVar = new e();
        f112985k = eVar;
        j0.c cVarM = j0.c.m(net.time4j.h.class, ThaiSolarCalendar.class, new c(), eVar);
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
        cVarM.h(new d.h(ThaiSolarCalendar.class, jVar2, jVar3, B0()));
        O0(cVarM);
        f112986l = cVarM.c();
    }

    /* synthetic */ ThaiSolarCalendar(net.time4j.l0 l0Var, a aVar) {
        this(l0Var);
    }

    public static i1 B0() {
        return i1.l(g1.SUNDAY, 1);
    }

    public static boolean F0(q0 q0Var, int i10, int i11, int i12) {
        return f112985k.d(q0Var, i10, i11, i12);
    }

    public static ThaiSolarCalendar I0() {
        return (ThaiSolarCalendar) w0.g().f(f112986l);
    }

    public static ThaiSolarCalendar J0(q0 q0Var, int i10, int i11, int i12) {
        return new ThaiSolarCalendar(net.time4j.l0.x1(q0Var.d(i10, i11), i11, i12));
    }

    public static ThaiSolarCalendar K0(int i10, int i11, int i12) {
        return J0(q0.BUDDHIST, i10, i11, i12);
    }

    public static ThaiSolarCalendar L0(int i10, net.time4j.e0 e0Var, int i11) {
        return J0(q0.BUDDHIST, i10, e0Var.h(), i11);
    }

    private static void O0(j0.c<net.time4j.h, ThaiSolarCalendar> cVar) {
        EnumSet enumSetRange = EnumSet.range(net.time4j.h.MILLENNIA, net.time4j.h.MONTHS);
        EnumSet enumSetRange2 = EnumSet.range(net.time4j.h.WEEKS, net.time4j.h.DAYS);
        net.time4j.h[] hVarArrValues = net.time4j.h.values();
        int length = hVarArrValues.length;
        int i10 = 0;
        while (i10 < length) {
            net.time4j.h hVar = hVarArrValues[i10];
            j0.c<net.time4j.h, ThaiSolarCalendar> cVar2 = cVar;
            cVar2.j(hVar, new d(hVar), hVar.getLength(), hVar.compareTo(net.time4j.h.WEEKS) < 0 ? enumSetRange : enumSetRange2);
            i10++;
            cVar = cVar2;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<net.time4j.h, ThaiSolarCalendar> x0() {
        return f112986l;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public int A0() {
        int iIntValue = ((Integer) this.iso.v(net.time4j.l0.f114074x)).intValue();
        if (this.iso.l() >= 1941) {
            return iIntValue;
        }
        if (this.iso.u() >= 4) {
            return iIntValue - (this.iso.n1() ? 91 : 90);
        }
        return iIntValue + 275;
    }

    public q0 C0() {
        return q0.BUDDHIST;
    }

    public net.time4j.e0 D0() {
        return net.time4j.e0.n(this.iso.u());
    }

    public boolean E0() {
        return H0() == 366;
    }

    public int G0() {
        return this.iso.q1();
    }

    public int H0() {
        int iL = this.iso.l();
        if (iL >= 1941) {
            return this.iso.s1();
        }
        if (this.iso.u() < 4) {
            return this.iso.n1() ? 366 : 365;
        }
        if (iL == 1940) {
            return 275;
        }
        return net.time4j.base.b.e(iL + 1) ? 366 : 365;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<net.time4j.h, ThaiSolarCalendar> z() {
        return f112986l;
    }

    net.time4j.l0 P0() {
        return this.iso;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ThaiSolarCalendar) {
            return this.iso.equals(((ThaiSolarCalendar) obj).iso);
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return this.iso.hashCode();
    }

    public int l() {
        int iL = this.iso.l();
        return (iL >= 1941 || this.iso.u() >= 4) ? iL + 543 : iL + 542;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(q0.BUDDHIST);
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

    public net.time4j.u<ThaiSolarCalendar> u0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public net.time4j.u<ThaiSolarCalendar> v0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    public int w() {
        return this.iso.w();
    }

    protected ThaiSolarCalendar y0() {
        return this;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112986l;
    }

    public g1 z0() {
        return this.iso.i1();
    }

    private ThaiSolarCalendar(net.time4j.l0 l0Var) {
        if (!l0Var.h(f112975a)) {
            this.iso = l0Var;
        } else {
            throw new IllegalArgumentException("Before buddhist era: " + l0Var);
        }
    }
}