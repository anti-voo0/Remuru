package net.time4j.calendar;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import net.time4j.engine.j0;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("hebrew")
public final class HebrewTime extends net.time4j.engine.m0<i, HebrewTime> implements net.time4j.engine.i0<HebrewTime> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f112742c = 1080;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112743d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112744e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112745f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final net.time4j.engine.q<d> f112746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "h")
    public static final o0<Integer, HebrewTime> f112747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "H")
    public static final o0<Integer, HebrewTime> f112748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(dynamic = true, format = "P")
    public static final o0<Integer, HebrewTime> f112749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HebrewTime f112750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HebrewTime f112751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final net.time4j.engine.j0<i, HebrewTime> f112752m;
    private static final long serialVersionUID = -6206874394178665128L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112754b;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112755b = 13;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112756a;

        public SPX() {
        }

        private HebrewTime a(ObjectInput objectInput) throws IOException {
            return HebrewTime.y0(objectInput.readByte(), objectInput.readShort());
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            HebrewTime hebrewTime = (HebrewTime) this.f112756a;
            objectOutput.writeByte(hebrewTime.h0());
            objectOutput.writeShort(hebrewTime.i0());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112756a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 13) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112756a = HebrewTime.y0(objectInput.readByte(), objectInput.readShort());
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(13);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112756a = obj;
        }
    }

    static class a implements net.time4j.engine.t<net.time4j.d0, HebrewTime> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.time4j.calendar.astro.j f112757a;

        a(net.time4j.calendar.astro.j jVar) {
            this.f112757a = jVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00dc  */
        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public HebrewTime apply(net.time4j.d0 d0Var) {
            net.time4j.d0 d0Var2;
            d dVar;
            int iFloor;
            net.time4j.n0 n0VarO1 = d0Var.o1(net.time4j.tz.p.e(new BigDecimal(this.f112757a.getLongitude())));
            net.time4j.d0 d0Var3 = (net.time4j.d0) n0VarO1.K0().y(this.f112757a.L());
            a aVar = null;
            if (d0Var3 != null) {
                if (d0Var.h(d0Var3)) {
                    d0Var2 = (net.time4j.d0) n0VarO1.K0().y(this.f112757a.J());
                    if (d0Var2 == null) {
                        dVar = null;
                        d0Var3 = null;
                        d0Var2 = null;
                        if (dVar != null && d0Var3 != null && d0Var2 != null) {
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            double dU = ((((d0Var3.U(d0Var, timeUnit) * androidx.media3.common.z.f49248k) + ((long) d0Var.a())) - ((long) d0Var3.a())) * 12960.0d) / (((d0Var3.U(d0Var2, timeUnit) * androidx.media3.common.z.f49248k) + ((long) d0Var2.a())) - ((long) d0Var3.a()));
                            iFloor = (int) Math.floor(dU / 1080.0d);
                            int iFloor2 = (int) Math.floor(dU - ((double) (iFloor * HebrewTime.f112742c)));
                            if (iFloor == 0) {
                                iFloor = 12;
                            }
                            return new HebrewTime(dVar, iFloor, iFloor2, aVar);
                        }
                    } else {
                        if (d0Var.h(d0Var2)) {
                            d0Var3 = (net.time4j.d0) ((net.time4j.l0) n0VarO1.K0().Q(1L, net.time4j.h.DAYS)).y(this.f112757a.L());
                            if (d0Var3 != null) {
                                dVar = d.NIGHT;
                            }
                        } else {
                            dVar = d.DAY;
                            d0Var2 = d0Var3;
                            d0Var3 = d0Var2;
                        }
                        if (dVar != null) {
                            TimeUnit timeUnit2 = TimeUnit.SECONDS;
                            double dU2 = ((((d0Var3.U(d0Var, timeUnit2) * androidx.media3.common.z.f49248k) + ((long) d0Var.a())) - ((long) d0Var3.a())) * 12960.0d) / (((d0Var3.U(d0Var2, timeUnit2) * androidx.media3.common.z.f49248k) + ((long) d0Var2.a())) - ((long) d0Var3.a()));
                            iFloor = (int) Math.floor(dU2 / 1080.0d);
                            int iFloor22 = (int) Math.floor(dU2 - ((double) (iFloor * HebrewTime.f112742c)));
                            if (iFloor == 0) {
                            }
                            return new HebrewTime(dVar, iFloor, iFloor22, aVar);
                        }
                    }
                } else {
                    net.time4j.d0 d0Var4 = (net.time4j.d0) ((net.time4j.l0) n0VarO1.K0().S(1L, net.time4j.h.DAYS)).y(this.f112757a.J());
                    if (d0Var4 != null) {
                        d0Var2 = d0Var4;
                        dVar = d.NIGHT;
                    }
                    if (dVar != null) {
                    }
                }
            }
            return null;
        }
    }

    static class b implements net.time4j.engine.t<net.time4j.d0, HebrewTime> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ net.time4j.tz.k f112758a;

        b(net.time4j.tz.k kVar) {
            this.f112758a = kVar;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HebrewTime apply(net.time4j.d0 d0Var) {
            net.time4j.m0 m0VarK0 = d0Var.o1(this.f112758a).k0();
            return new HebrewTime((m0VarK0.b() + 6) % 24, ((BigDecimal) m0VarK0.v(net.time4j.m0.L)).subtract(new BigDecimal(m0VarK0.b())).multiply(new BigDecimal(HebrewTime.f112742c)).intValue(), (a) null);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112759a;

        static {
            int[] iArr = new int[i.values().length];
            f112759a = iArr;
            try {
                iArr[i.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112759a[i.HALAKIM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum d {
        NIGHT,
        DAY
    }

    private static class e implements net.time4j.engine.o0<HebrewTime> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f112760a;

        /* synthetic */ e(i iVar, a aVar) {
            this(iVar);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public HebrewTime b(HebrewTime hebrewTime, long j10) {
            int iD;
            int iD2;
            if (j10 == 0) {
                return hebrewTime;
            }
            int i10 = c.f112759a[this.f112760a.ordinal()];
            if (i10 == 1) {
                int iD3 = net.time4j.base.c.d(net.time4j.base.c.f(hebrewTime.f112753a, j10), 24);
                iD = hebrewTime.f112754b;
                iD2 = iD3;
            } else {
                if (i10 != 2) {
                    throw new UnsupportedOperationException(this.f112760a.name());
                }
                long jF = net.time4j.base.c.f(hebrewTime.f112754b, j10);
                iD = net.time4j.base.c.d(jF, HebrewTime.f112742c);
                iD2 = net.time4j.base.c.d(net.time4j.base.c.f(hebrewTime.f112753a, net.time4j.base.c.b(jF, HebrewTime.f112742c)), 24);
            }
            return new HebrewTime(iD2, iD, (a) null);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(HebrewTime hebrewTime, HebrewTime hebrewTime2) {
            long jJ0 = hebrewTime2.j0() - hebrewTime.j0();
            int i10 = c.f112759a[this.f112760a.ordinal()];
            if (i10 == 1) {
                return jJ0 / 1080;
            }
            if (i10 == 2) {
                return jJ0;
            }
            throw new UnsupportedOperationException(this.f112760a.name());
        }

        private e(i iVar) {
            this.f112760a = iVar;
        }
    }

    private static class f implements net.time4j.engine.a0<HebrewTime, d> {
        private f() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HebrewTime hebrewTime) {
            return HebrewTime.f112747h;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HebrewTime hebrewTime) {
            return HebrewTime.f112747h;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public d u(HebrewTime hebrewTime) {
            return d.DAY;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public d v(HebrewTime hebrewTime) {
            return d.NIGHT;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public d p(HebrewTime hebrewTime) {
            return hebrewTime.f112753a < 12 ? d.NIGHT : d.DAY;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HebrewTime hebrewTime, d dVar) {
            return dVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HebrewTime o(HebrewTime hebrewTime, d dVar, boolean z10) {
            if (dVar != null) {
                return new HebrewTime(dVar, hebrewTime.f0(), hebrewTime.i0(), null);
            }
            throw new IllegalArgumentException("Missing Hebrew cycle.");
        }

        f(a aVar) {
        }
    }

    private static class g implements net.time4j.engine.a0<HebrewTime, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112761a;

        g(int i10) {
            this.f112761a = i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HebrewTime hebrewTime) {
            return a(hebrewTime);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HebrewTime hebrewTime) {
            int i10 = this.f112761a;
            if (i10 == 0 || i10 == 1) {
                return HebrewTime.f112749j;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer u(HebrewTime hebrewTime) {
            int i10 = this.f112761a;
            if (i10 == 0) {
                return 12;
            }
            if (i10 == 1) {
                return 23;
            }
            if (i10 == 2) {
                return 1079;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112761a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer v(HebrewTime hebrewTime) {
            int i10 = this.f112761a;
            if (i10 == 0) {
                return 1;
            }
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112761a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(HebrewTime hebrewTime) {
            int i10 = this.f112761a;
            if (i10 == 0) {
                return Integer.valueOf(hebrewTime.f0());
            }
            if (i10 == 1) {
                return Integer.valueOf(hebrewTime.f112753a);
            }
            if (i10 == 2) {
                return Integer.valueOf(hebrewTime.f112754b);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112761a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HebrewTime hebrewTime, Integer num) {
            return num != null && v(hebrewTime).compareTo(num) <= 0 && u(hebrewTime).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HebrewTime o(HebrewTime hebrewTime, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            int iIntValue = num.intValue();
            int i10 = this.f112761a;
            if (i10 == 0) {
                return z10 ? hebrewTime.S(net.time4j.base.c.l(iIntValue, hebrewTime.f0()), i.HOURS) : hebrewTime.r0() ? HebrewTime.x0(iIntValue, hebrewTime.f112754b) : HebrewTime.z0(iIntValue, hebrewTime.f112754b);
            }
            if (i10 == 1) {
                return z10 ? hebrewTime.S(net.time4j.base.c.l(iIntValue, hebrewTime.f112753a), i.HOURS) : HebrewTime.y0(iIntValue, hebrewTime.f112754b);
            }
            if (i10 == 2) {
                return z10 ? hebrewTime.S(net.time4j.base.c.l(iIntValue, hebrewTime.f112754b), i.HALAKIM) : HebrewTime.y0(hebrewTime.f112753a, iIntValue);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112761a);
        }
    }

    private static class h implements net.time4j.engine.u<HebrewTime> {
        private h() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HebrewTime k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return ((b) HebrewTime.b0(kVarG)).apply(net.time4j.d0.B0(eVar.a()));
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public HebrewTime d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            int iS;
            o0<Integer, HebrewTime> o0Var = HebrewTime.f112749j;
            a aVar = null;
            if (rVar.o(o0Var)) {
                iS = rVar.s(o0Var);
                if (iS < 0 || iS >= HebrewTime.f112742c) {
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "PART_OF_HOUR out of range: " + iS);
                    return null;
                }
            } else {
                iS = 0;
            }
            net.time4j.engine.q<?> qVar = HebrewTime.f112746g;
            if (rVar.o(qVar)) {
                o0<Integer, HebrewTime> o0Var2 = HebrewTime.f112747h;
                if (rVar.o(o0Var2)) {
                    d dVar2 = (d) rVar.v(qVar);
                    int iS2 = rVar.s(o0Var2);
                    if (iS2 >= 1 && iS2 <= 12) {
                        return new HebrewTime(dVar2, iS2, iS, aVar);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "CLOCK_HOUR out of range: " + iS2);
                    return null;
                }
            }
            o0<Integer, HebrewTime> o0Var3 = HebrewTime.f112748i;
            if (!rVar.o(o0Var3)) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing cycle or hour of cycle.");
                return null;
            }
            int iS3 = rVar.s(o0Var3);
            if (iS3 >= 0 && iS3 <= 23) {
                return new HebrewTime(iS3, iS, aVar);
            }
            rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "DIGITAL_HOUR out of range: " + iS3);
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(HebrewTime hebrewTime, net.time4j.engine.d dVar) {
            return hebrewTime;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return 100;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113461b;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            throw new UnsupportedOperationException("Localized format patterns are not available.");
        }

        h(a aVar) {
        }
    }

    public enum i implements net.time4j.engine.w {
        HOURS(3600.0d),
        HALAKIM(3.3333333333333335d);

        private final transient double length;

        i(double d10) {
            this.length = d10;
        }

        public int a(HebrewTime hebrewTime, HebrewTime hebrewTime2) {
            return (int) hebrewTime.U(hebrewTime2, this);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return this.length;
        }

        @Override // net.time4j.engine.w
        public boolean o() {
            return false;
        }
    }

    private static class j implements net.time4j.engine.v<HebrewTime> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f112762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f112763b;

        /* synthetic */ j(i iVar, boolean z10, a aVar) {
            this(iVar, z10);
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HebrewTime apply(HebrewTime hebrewTime) {
            return hebrewTime.S(this.f112763b ? -1L : 1L, this.f112762a);
        }

        private j(i iVar, boolean z10) {
            this.f112762a = iVar;
            this.f112763b = z10;
        }
    }

    static {
        boolean z10 = false;
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("CLOCK_CYCLE", HebrewTime.class, d.class, (char) 0);
        f112746g = iVar;
        i iVar2 = i.HOURS;
        boolean z11 = true;
        a aVar = null;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("CLOCK_HOUR", HebrewTime.class, 1, 12, 'h', new j(iVar2, z11, aVar), new j(iVar2, z10, aVar));
        f112747h = jVar;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DIGITAL_HOUR", HebrewTime.class, 0, 23, 'H', new j(iVar2, z11, aVar), new j(iVar2, z10, aVar));
        f112748i = jVar2;
        i iVar3 = i.HALAKIM;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("PART_OF_HOUR", HebrewTime.class, 0, 1079, 'P', new j(iVar3, z11, aVar), new j(iVar3, z10, aVar));
        f112749j = jVar3;
        HebrewTime hebrewTime = new HebrewTime(0, 0);
        f112750k = hebrewTime;
        HebrewTime hebrewTime2 = new HebrewTime(23, 1079);
        f112751l = hebrewTime2;
        j0.c cVarN = j0.c.n(i.class, HebrewTime.class, new h(), hebrewTime, hebrewTime2);
        cVarN.f(iVar, new f());
        cVarN.g(jVar, new g(0), iVar2);
        cVarN.g(jVar2, new g(1), iVar2);
        cVarN.g(jVar3, new g(2), iVar3);
        C0(cVarN);
        f112752m = cVarN.c();
    }

    /* synthetic */ HebrewTime(int i10, int i11, a aVar) {
        this(i10, i11);
    }

    private static void C0(j0.c<i, HebrewTime> cVar) {
        EnumSet enumSetAllOf = EnumSet.allOf(i.class);
        for (i iVar : i.values()) {
            cVar.j(iVar, new e(iVar, null), iVar.getLength(), enumSetAllOf);
        }
    }

    public static net.time4j.engine.t<net.time4j.d0, HebrewTime> Z(net.time4j.calendar.astro.j jVar) {
        return new a(jVar);
    }

    public static net.time4j.engine.t<net.time4j.d0, HebrewTime> b0(net.time4j.tz.k kVar) {
        return new b(kVar);
    }

    public static net.time4j.engine.j0<i, HebrewTime> c0() {
        return f112752m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j0() {
        return (this.f112753a * f112742c) + this.f112754b;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    public static HebrewTime u0(net.time4j.calendar.astro.j jVar) {
        return new a(jVar).apply(w0.c());
    }

    public static HebrewTime v0() {
        return (HebrewTime) w0.g().f(f112752m);
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static HebrewTime x0(int i10, int i11) {
        return new HebrewTime(d.DAY, i10, i11);
    }

    public static HebrewTime y0(int i10, int i11) {
        if (i10 < 0 || i10 > 23) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("DIGITAL_HOUR out of range: ", i10));
        }
        if (i11 < 0 || i11 >= f112742c) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("PART_OF_HOUR out of range: ", i11));
        }
        return new HebrewTime(i10, i11);
    }

    public static HebrewTime z0(int i10, int i11) {
        return new HebrewTime(d.NIGHT, i10, i11);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public net.time4j.d0 A0(HebrewCalendar hebrewCalendar, net.time4j.calendar.astro.j jVar) {
        net.time4j.d0 d0VarApply;
        HebrewTime hebrewTime;
        net.time4j.d0 d0VarApply2;
        net.time4j.l0 l0Var = (net.time4j.l0) hebrewCalendar.j0(net.time4j.l0.class);
        if (s0()) {
            d0VarApply2 = jVar.L().apply(l0Var.d0(net.time4j.engine.i.f113477b));
            d0VarApply = jVar.J().apply(l0Var);
            hebrewTime = this;
        } else {
            HebrewTime hebrewTimeQ = Q(12L, i.HOURS);
            net.time4j.d0 d0VarApply3 = jVar.J().apply(l0Var);
            d0VarApply = jVar.L().apply(l0Var);
            hebrewTime = hebrewTimeQ;
            d0VarApply2 = d0VarApply3;
        }
        if (d0VarApply2 == null || d0VarApply == null) {
            return null;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        int iU = (int) d0VarApply2.U(d0VarApply, timeUnit);
        if (d0VarApply2.a() > d0VarApply.a()) {
            iU--;
        }
        return d0VarApply2.S((long) Math.floor(((double) (hebrewTime.j0() * iU)) / 12960.0d), timeUnit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public net.time4j.d0 B0(HebrewCalendar hebrewCalendar, net.time4j.tz.l lVar) {
        net.time4j.m0 m0Var = (net.time4j.m0) net.time4j.m0.f1(18).J(net.time4j.m0.L, new BigDecimal(this.f112754b).setScale(15, RoundingMode.UNNECESSARY).divide(new BigDecimal(f112742c), RoundingMode.FLOOR).add(new BigDecimal((this.f112753a + 18) % 24)));
        hebrewCalendar.getClass();
        return net.time4j.u.g(hebrewCalendar, m0Var).b(lVar, net.time4j.engine.g0.f113461b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<i, HebrewTime> z() {
        return f112752m;
    }

    @Override // net.time4j.engine.m0, java.lang.Comparable
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public int compareTo(HebrewTime hebrewTime) {
        return j0() - hebrewTime.j0();
    }

    @Override // net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HebrewTime) && j0() == ((HebrewTime) obj).j0();
    }

    public int f0() {
        int i10 = this.f112753a;
        if (r0()) {
            i10 -= 12;
        }
        if (i10 == 0) {
            return 12;
        }
        return i10;
    }

    protected HebrewTime g0() {
        return this;
    }

    public int h0() {
        return this.f112753a;
    }

    @Override // net.time4j.engine.m0
    public int hashCode() {
        return j0();
    }

    public int i0() {
        return this.f112754b;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public boolean n(HebrewTime hebrewTime) {
        return j0() > hebrewTime.j0();
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public boolean h(HebrewTime hebrewTime) {
        return j0() < hebrewTime.j0();
    }

    public boolean r0() {
        return this.f112753a >= 12;
    }

    public boolean s0() {
        return this.f112753a < 12;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public boolean r(HebrewTime hebrewTime) {
        return j0() == hebrewTime.j0();
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f112753a);
        sb2.append('H');
        return androidx.collection.j0.a(sb2, this.f112754b, 'P');
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112752m;
    }

    /* synthetic */ HebrewTime(d dVar, int i10, int i11, a aVar) {
        this(dVar, i10, i11);
    }

    private HebrewTime(d dVar, int i10, int i11) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("CLOCK_HOUR out of range: ", i10));
        }
        if (i11 >= 0 && i11 < f112742c) {
            i10 = i10 == 12 ? 0 : i10;
            this.f112753a = dVar.equals(d.NIGHT) ? i10 : i10 + 12;
            this.f112754b = i11;
            return;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("PART_OF_HOUR out of range: ", i11));
    }

    private HebrewTime(int i10, int i11) {
        this.f112753a = i10;
        this.f112754b = i11;
    }
}