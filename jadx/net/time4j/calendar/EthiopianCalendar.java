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
import net.time4j.calendar.p0;
import net.time4j.calendar.r0;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("ethiopic")
public final class EthiopianCalendar extends net.time4j.engine.n<k, EthiopianCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112666d = 5500;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f112667e = ((Long) net.time4j.history.d.f113900r.d(net.time4j.history.h.g(net.time4j.history.j.AD, 8, 8, 29)).v(net.time4j.engine.b0.UTC)).longValue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112668f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112669g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f112670h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<p> f112671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, EthiopianCalendar> f112672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<q, EthiopianCalendar> f112673k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, EthiopianCalendar> f112674l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, EthiopianCalendar> f112675m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, EthiopianCalendar> f112676n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final r0<EthiopianCalendar> f112677o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<EthiopianCalendar> f112678p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final net.time4j.engine.q<r> f112679q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final net.time4j.format.v<p0> f112680r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final o<EthiopianCalendar> f112681s;
    private static final long serialVersionUID = -1632000525062084751L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final net.time4j.engine.j0<k, EthiopianCalendar> f112682t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112685c;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112686b = 4;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112687a;

        public SPX() {
        }

        private EthiopianCalendar a(ObjectInput objectInput) throws IOException {
            return EthiopianCalendar.K0(p.values()[objectInput.readByte()], objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            EthiopianCalendar ethiopianCalendar = (EthiopianCalendar) this.f112687a;
            objectOutput.writeByte(ethiopianCalendar.C0().ordinal());
            objectOutput.writeInt(ethiopianCalendar.l());
            objectOutput.writeByte(ethiopianCalendar.D0().c());
            objectOutput.writeByte(ethiopianCalendar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112687a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 4) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112687a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(4);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112687a = obj;
        }
    }

    static class a implements net.time4j.engine.t<EthiopianCalendar, net.time4j.engine.l<EthiopianCalendar>> {
        a() {
        }

        public net.time4j.engine.l<EthiopianCalendar> a(EthiopianCalendar ethiopianCalendar) {
            return EthiopianCalendar.f112681s;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<EthiopianCalendar> apply(EthiopianCalendar ethiopianCalendar) {
            return EthiopianCalendar.f112681s;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112688a;

        static {
            int[] iArr = new int[k.values().length];
            f112688a = iArr;
            try {
                iArr[k.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112688a[k.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112688a[k.WEEKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112688a[k.DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class c implements net.time4j.engine.a0<EthiopianCalendar, p> {
        private c() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(EthiopianCalendar ethiopianCalendar) {
            return EthiopianCalendar.f112672j;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(EthiopianCalendar ethiopianCalendar) {
            return EthiopianCalendar.f112672j;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p u(EthiopianCalendar ethiopianCalendar) {
            return p.AMETE_MIHRET;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public p v(EthiopianCalendar ethiopianCalendar) {
            return p.AMETE_ALEM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public p p(EthiopianCalendar ethiopianCalendar) {
            return ethiopianCalendar.C0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianCalendar ethiopianCalendar, p pVar) {
            return pVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar o(EthiopianCalendar ethiopianCalendar, p pVar, boolean z10) {
            if (pVar != null) {
                return ethiopianCalendar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        c(a aVar) {
        }
    }

    private static class d implements net.time4j.engine.o0<EthiopianCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f112689a;

        d(k kVar) {
            this.f112689a = kVar;
        }

        private static int e(EthiopianCalendar ethiopianCalendar) {
            return ((ethiopianCalendar.f112683a * 13) + ethiopianCalendar.f112684b) - 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar b(EthiopianCalendar ethiopianCalendar, long j10) {
            int i10 = b.f112688a[this.f112689a.ordinal()];
            if (i10 == 1) {
                j10 = net.time4j.base.c.i(j10, 13L);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    j10 = net.time4j.base.c.i(j10, 7L);
                } else if (i10 != 4) {
                    throw new UnsupportedOperationException(this.f112689a.name());
                }
                return (EthiopianCalendar) EthiopianCalendar.f112681s.f(net.time4j.base.c.f(EthiopianCalendar.f112681s.a(ethiopianCalendar), j10));
            }
            p pVar = p.AMETE_MIHRET;
            long jF = net.time4j.base.c.f(e(ethiopianCalendar), j10);
            int iG = net.time4j.base.c.g(net.time4j.base.c.b(jF, 13));
            int iD = net.time4j.base.c.d(jF, 13) + 1;
            if (iG < 1) {
                pVar = p.AMETE_ALEM;
                iG += EthiopianCalendar.f112666d;
            }
            return EthiopianCalendar.K0(pVar, iG, iD, Math.min(ethiopianCalendar.f112685c, EthiopianCalendar.f112681s.c(pVar, iG, iD)));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(EthiopianCalendar ethiopianCalendar, EthiopianCalendar ethiopianCalendar2) {
            int iU;
            int i10 = b.f112688a[this.f112689a.ordinal()];
            if (i10 == 1) {
                k kVar = k.MONTHS;
                kVar.getClass();
                iU = ((int) ethiopianCalendar.U(ethiopianCalendar2, kVar)) / 13;
            } else {
                if (i10 == 2) {
                    long jE = e(ethiopianCalendar2) - e(ethiopianCalendar);
                    return (jE <= 0 || ethiopianCalendar2.f112685c >= ethiopianCalendar.f112685c) ? (jE >= 0 || ethiopianCalendar2.f112685c <= ethiopianCalendar.f112685c) ? jE : jE + 1 : jE - 1;
                }
                if (i10 != 3) {
                    if (i10 == 4) {
                        return EthiopianCalendar.f112681s.a(ethiopianCalendar2) - EthiopianCalendar.f112681s.a(ethiopianCalendar);
                    }
                    throw new UnsupportedOperationException(this.f112689a.name());
                }
                k kVar2 = k.DAYS;
                kVar2.getClass();
                iU = ((int) ethiopianCalendar.U(ethiopianCalendar2, kVar2)) / 7;
            }
            return iU;
        }
    }

    private static class e implements net.time4j.engine.a0<EthiopianCalendar, r> {
        private e() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        public net.time4j.engine.q<?> b(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        public net.time4j.engine.q<?> c(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public r u(EthiopianCalendar ethiopianCalendar) {
            return ethiopianCalendar.f112683a >= 9997 ? r.LUKE : r.JOHN;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public r v(EthiopianCalendar ethiopianCalendar) {
            return r.MATTHEW;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public r p(EthiopianCalendar ethiopianCalendar) {
            return r.values()[(ethiopianCalendar.l() + 3) % 4];
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianCalendar ethiopianCalendar, r rVar) {
            return rVar != null && rVar.compareTo(u(ethiopianCalendar)) <= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar o(EthiopianCalendar ethiopianCalendar, r rVar, boolean z10) {
            if (rVar != null) {
                return (EthiopianCalendar) ethiopianCalendar.S(rVar.ordinal() - p(ethiopianCalendar).ordinal(), k.YEARS);
            }
            throw new IllegalArgumentException("Missing evangelist.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        e(a aVar) {
        }
    }

    private static class f implements net.time4j.engine.a0<EthiopianCalendar, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112690a;

        f(int i10) {
            this.f112690a = i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(EthiopianCalendar ethiopianCalendar) {
            if (this.f112690a == 0) {
                return EthiopianCalendar.f112673k;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(EthiopianCalendar ethiopianCalendar) {
            if (this.f112690a == 0) {
                return EthiopianCalendar.f112673k;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer u(EthiopianCalendar ethiopianCalendar) {
            int i10 = this.f112690a;
            if (i10 == 0) {
                return Integer.valueOf(ethiopianCalendar.C0() == p.AMETE_ALEM ? 15499 : 9999);
            }
            if (i10 == 2) {
                return Integer.valueOf(EthiopianCalendar.f112681s.c(ethiopianCalendar.C0(), ethiopianCalendar.l(), ethiopianCalendar.f112684b));
            }
            if (i10 == 3) {
                return Integer.valueOf(EthiopianCalendar.f112681s.h(ethiopianCalendar.C0(), ethiopianCalendar.l()));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112690a);
        }

        public Integer f(EthiopianCalendar ethiopianCalendar) {
            int i10 = this.f112690a;
            if (i10 == 0 || i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112690a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(EthiopianCalendar ethiopianCalendar) {
            int i10 = this.f112690a;
            if (i10 == 0) {
                return Integer.valueOf(ethiopianCalendar.l());
            }
            if (i10 == 2) {
                return Integer.valueOf(ethiopianCalendar.f112685c);
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112690a);
            }
            int iC = 0;
            for (int i11 = 1; i11 < ethiopianCalendar.f112684b; i11++) {
                iC += EthiopianCalendar.f112681s.c(ethiopianCalendar.C0(), ethiopianCalendar.l(), i11);
            }
            return Integer.valueOf(iC + ethiopianCalendar.f112685c);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianCalendar ethiopianCalendar, Integer num) {
            if (num == null) {
                return false;
            }
            f(ethiopianCalendar);
            Integer num2 = 1;
            return num2.compareTo(num) <= 0 && u(ethiopianCalendar).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar o(EthiopianCalendar ethiopianCalendar, Integer num, boolean z10) {
            if (!l(ethiopianCalendar, num)) {
                throw new IllegalArgumentException("Out of range: " + num);
            }
            int i10 = this.f112690a;
            if (i10 == 0) {
                p pVarC0 = ethiopianCalendar.C0();
                int iIntValue = num.intValue();
                return EthiopianCalendar.K0(pVarC0, iIntValue, ethiopianCalendar.f112684b, Math.min(ethiopianCalendar.f112685c, EthiopianCalendar.f112681s.c(pVarC0, iIntValue, ethiopianCalendar.f112684b)));
            }
            if (i10 == 2) {
                return new EthiopianCalendar(ethiopianCalendar.f112683a, ethiopianCalendar.f112684b, num.intValue(), null);
            }
            if (i10 == 3) {
                return ethiopianCalendar.f0(net.time4j.engine.i.i(num.intValue() - p(ethiopianCalendar).intValue()));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112690a);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(EthiopianCalendar ethiopianCalendar) {
            f(ethiopianCalendar);
            return 1;
        }
    }

    private static class g implements net.time4j.engine.u<EthiopianCalendar> {
        private g() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (EthiopianCalendar) net.time4j.d0.B0(eVar.a()).i1(EthiopianCalendar.f112682t, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            int iS = rVar.s(EthiopianCalendar.f112672j);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Ethiopian year.");
                return null;
            }
            net.time4j.engine.q<?> qVar = EthiopianCalendar.f112671i;
            if (!rVar.o(qVar)) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Ethiopian era.");
            }
            p pVar = (p) rVar.v(qVar);
            o0<q, EthiopianCalendar> o0Var = EthiopianCalendar.f112673k;
            if (rVar.o(o0Var)) {
                int iC = ((q) rVar.v(o0Var)).c();
                int iS2 = rVar.s(EthiopianCalendar.f112674l);
                if (iS2 != Integer.MIN_VALUE) {
                    if (EthiopianCalendar.f112681s.d(pVar, iS, iC, iS2)) {
                        return EthiopianCalendar.K0(pVar, iS, iC, iS2);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Ethiopian date.");
                    return null;
                }
            } else {
                int iS3 = rVar.s(EthiopianCalendar.f112675m);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i10 = 1;
                        int i11 = 0;
                        while (i10 <= 13) {
                            int iC2 = EthiopianCalendar.f112681s.c(pVar, iS, i10) + i11;
                            if (iS3 <= iC2) {
                                return EthiopianCalendar.K0(pVar, iS, i10, iS3 - i11);
                            }
                            i10++;
                            i11 = iC2;
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Ethiopian date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(EthiopianCalendar ethiopianCalendar, net.time4j.engine.d dVar) {
            return ethiopianCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g() - 8;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113462c;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("ethiopic", zVar, locale);
        }

        g(a aVar) {
        }
    }

    private static class h implements net.time4j.engine.a0<EthiopianCalendar, q> {
        private h() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(EthiopianCalendar ethiopianCalendar) {
            return EthiopianCalendar.f112674l;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(EthiopianCalendar ethiopianCalendar) {
            return EthiopianCalendar.f112674l;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public q u(EthiopianCalendar ethiopianCalendar) {
            return q.PAGUMEN;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public q v(EthiopianCalendar ethiopianCalendar) {
            return q.MESKEREM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public q p(EthiopianCalendar ethiopianCalendar) {
            return ethiopianCalendar.D0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianCalendar ethiopianCalendar, q qVar) {
            return qVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar o(EthiopianCalendar ethiopianCalendar, q qVar, boolean z10) {
            if (qVar == null) {
                throw new IllegalArgumentException("Missing month.");
            }
            int iC = qVar.c();
            return new EthiopianCalendar(ethiopianCalendar.f112683a, iC, Math.min(ethiopianCalendar.f112685c, EthiopianCalendar.f112681s.c(ethiopianCalendar.C0(), ethiopianCalendar.l(), iC)), null);
        }

        h(a aVar) {
        }
    }

    private static class i implements net.time4j.engine.a0<EthiopianCalendar, p0> {
        private i() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        public net.time4j.engine.q<?> b(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        public net.time4j.engine.q<?> c(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p0 u(EthiopianCalendar ethiopianCalendar) {
            return p0.f(((Integer) ethiopianCalendar.p(EthiopianCalendar.f112674l)).intValue());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public p0 v(EthiopianCalendar ethiopianCalendar) {
            return p0.f(1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public p0 p(EthiopianCalendar ethiopianCalendar) {
            return p0.f(ethiopianCalendar.w());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianCalendar ethiopianCalendar, p0 p0Var) {
            return p0Var != null && p0Var.compareTo(u(ethiopianCalendar)) <= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar o(EthiopianCalendar ethiopianCalendar, p0 p0Var, boolean z10) {
            if (p0Var != null) {
                return (EthiopianCalendar) ethiopianCalendar.H(EthiopianCalendar.f112674l, p0Var.d());
            }
            throw new IllegalArgumentException("Missing tabot.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(EthiopianCalendar ethiopianCalendar) {
            return null;
        }

        i(a aVar) {
        }
    }

    private static class j implements o<EthiopianCalendar> {
        private j() {
        }

        private static void i(net.time4j.engine.j jVar) {
            if (jVar instanceof p) {
                return;
            }
            throw new IllegalArgumentException("Invalid era: " + jVar);
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Arrays.asList(p.AMETE_ALEM, p.AMETE_MIHRET);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            i(jVar);
            if (i10 >= 1) {
                if (i10 <= (p.AMETE_ALEM.equals(jVar) ? 15499 : 9999) && i11 >= 1 && i11 <= 13) {
                    if (i11 <= 12) {
                        return 30;
                    }
                    return i10 % 4 == 3 ? 6 : 5;
                }
            }
            throw new IllegalArgumentException("Out of bounds: era=" + jVar + ", year=" + i10 + ", month=" + i11);
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            if (!(jVar instanceof p) || i10 < 1) {
                return false;
            }
            return i10 <= (p.AMETE_ALEM.equals(jVar) ? 15499 : 9999) && i11 >= 1 && i11 <= 13 && i12 >= 1 && i12 <= c(jVar, i10, i11);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return a(new EthiopianCalendar(9999, 13, 6, null));
        }

        @Override // net.time4j.engine.l
        public long g() {
            int i10 = 1;
            return a(new EthiopianCalendar(-5499, i10, i10, null));
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            i(jVar);
            if (i10 >= 1) {
                if (i10 <= (p.AMETE_ALEM.equals(jVar) ? 15499 : 9999)) {
                    return i10 % 4 == 3 ? 366 : 365;
                }
            }
            throw new IllegalArgumentException("Out of bounds: era=" + jVar + ", year=" + i10);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public long a(EthiopianCalendar ethiopianCalendar) {
            return (EthiopianCalendar.f112667e - 1) + ((long) ((ethiopianCalendar.f112683a - 1) * 365)) + ((long) net.time4j.base.c.a(ethiopianCalendar.f112683a, 4)) + ((long) ((ethiopianCalendar.f112684b - 1) * 30)) + ((long) ethiopianCalendar.f112685c);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public EthiopianCalendar f(long j10) {
            try {
                int iG = net.time4j.base.c.g(net.time4j.base.c.b(net.time4j.base.c.f(net.time4j.base.c.i(4L, net.time4j.base.c.m(j10, EthiopianCalendar.f112667e)), 1463L), 1461));
                int i10 = 1;
                int iG2 = net.time4j.base.c.g(net.time4j.base.c.b(j10 - ((long) net.time4j.base.c.g(a(new EthiopianCalendar(iG, i10, i10, null)))), 30)) + 1;
                int iG3 = net.time4j.base.c.g(net.time4j.base.c.m(j10, net.time4j.base.c.g(a(new EthiopianCalendar(iG, iG2, i10, r2))))) + 1;
                p pVar = p.AMETE_MIHRET;
                if (iG < 1) {
                    iG += EthiopianCalendar.f112666d;
                    pVar = p.AMETE_ALEM;
                }
                return EthiopianCalendar.K0(pVar, iG, iG2, iG3);
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        j(a aVar) {
        }
    }

    public enum k implements net.time4j.engine.w {
        YEARS(3.15576E7d),
        MONTHS(2592000.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        k(double d10) {
            this.length = d10;
        }

        public int a(EthiopianCalendar ethiopianCalendar, EthiopianCalendar ethiopianCalendar2) {
            return (int) ethiopianCalendar.U(ethiopianCalendar2, this);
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
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", EthiopianCalendar.class, p.class, 'G');
        f112671i = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", EthiopianCalendar.class, 1, 9999, 'y', null, null);
        f112672j = jVar;
        net.time4j.calendar.service.i iVar2 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", EthiopianCalendar.class, q.class, 'M');
        f112673k = iVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", EthiopianCalendar.class, 1, 30, 'd');
        f112674l = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", EthiopianCalendar.class, 1, 365, 'D');
        f112675m = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(EthiopianCalendar.class, B0());
        f112676n = kVar;
        r0<EthiopianCalendar> r0Var = new r0<>(EthiopianCalendar.class, jVar2, kVar);
        f112677o = r0Var;
        f112678p = r0Var;
        net.time4j.calendar.service.i iVar3 = new net.time4j.calendar.service.i("EVANGELIST", EthiopianCalendar.class, r.class, (char) 0, "generic");
        f112679q = iVar3;
        p0.a aVar = p0.a.TABOT;
        f112680r = aVar;
        j jVar4 = new j();
        f112681s = jVar4;
        j0.c cVarM = j0.c.m(k.class, EthiopianCalendar.class, new g(), jVar4);
        cVarM.f(iVar, new c());
        f fVar = new f(0);
        k kVar2 = k.YEARS;
        cVarM.g(jVar, fVar, kVar2);
        h hVar = new h();
        k kVar3 = k.MONTHS;
        cVarM.g(iVar2, hVar, kVar3);
        f fVar2 = new f(2);
        k kVar4 = k.DAYS;
        cVarM.g(jVar2, fVar2, kVar4);
        cVarM.g(jVar3, new f(3), kVar4);
        cVarM.g(kVar, new s0(B0(), new a()), kVar4);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(jVar4, jVar3));
        cVarM.f(iVar3, new e());
        cVarM.f(aVar, new i());
        cVarM.j(kVar2, new d(kVar2), kVar2.getLength(), Collections.singleton(kVar3));
        cVarM.j(kVar3, new d(kVar3), kVar3.getLength(), Collections.singleton(kVar2));
        k kVar5 = k.WEEKS;
        cVarM.j(kVar5, new d(kVar5), kVar5.getLength(), Collections.singleton(kVar4));
        cVarM.j(kVar4, new d(kVar4), kVar4.getLength(), Collections.singleton(kVar5));
        cVarM.h(new net.time4j.calendar.service.b());
        cVarM.h(new d.h(EthiopianCalendar.class, jVar2, jVar3, B0()));
        f112682t = cVarM.c();
    }

    /* synthetic */ EthiopianCalendar(int i10, int i11, int i12, a aVar) {
        this(i10, i11, i12);
    }

    public static i1 B0() {
        return i1.l(g1.SUNDAY, 1);
    }

    public static boolean F0(p pVar, int i10, int i11, int i12) {
        return f112681s.d(pVar, i10, i11, i12);
    }

    private static int I0(net.time4j.engine.j jVar, int i10) {
        return p.AMETE_ALEM.equals(jVar) ? i10 - 5500 : i10;
    }

    public static EthiopianCalendar J0() {
        return (EthiopianCalendar) w0.g().f(f112682t);
    }

    public static EthiopianCalendar K0(p pVar, int i10, int i11, int i12) {
        if (f112681s.d(pVar, i10, i11, i12)) {
            return new EthiopianCalendar(I0(pVar, i10), i11, i12);
        }
        throw new IllegalArgumentException("Invalid Ethiopian date: era=" + pVar + ", year=" + i10 + ", month=" + i11 + ", day=" + i12);
    }

    public static EthiopianCalendar L0(p pVar, int i10, q qVar, int i11) {
        return K0(pVar, i10, qVar.c(), i11);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<k, EthiopianCalendar> x0() {
        return f112682t;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public int A0() {
        return ((Integer) v(f112675m)).intValue();
    }

    public p C0() {
        return this.f112683a < 1 ? p.AMETE_ALEM : p.AMETE_MIHRET;
    }

    public q D0() {
        return q.e(this.f112684b);
    }

    public boolean E0() {
        return l() % 4 == 3;
    }

    public int G0() {
        return f112681s.c(C0(), l(), this.f112684b);
    }

    public int H0() {
        return E0() ? 366 : 365;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<k, EthiopianCalendar> z() {
        return f112682t;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EthiopianCalendar) {
            EthiopianCalendar ethiopianCalendar = (EthiopianCalendar) obj;
            if (this.f112685c == ethiopianCalendar.f112685c && this.f112684b == ethiopianCalendar.f112684b && this.f112683a == ethiopianCalendar.f112683a) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f112683a * 37) + (this.f112684b * 31) + (this.f112685c * 17);
    }

    public int l() {
        int i10 = this.f112683a;
        return i10 < 1 ? i10 + f112666d : i10;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(C0());
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        String strValueOf = String.valueOf(l());
        for (int length = strValueOf.length(); length < 4; length++) {
            sb2.append('0');
        }
        sb2.append(strValueOf);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112684b < 10) {
            sb2.append('0');
        }
        sb2.append(this.f112684b);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112685c < 10) {
            sb2.append('0');
        }
        sb2.append(this.f112685c);
        return sb2.toString();
    }

    public net.time4j.u<EthiopianCalendar> v0(EthiopianTime ethiopianTime) {
        return net.time4j.u.g(this, ethiopianTime.A0());
    }

    public int w() {
        return this.f112685c;
    }

    protected EthiopianCalendar y0() {
        return this;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112682t;
    }

    public g1 z0() {
        return g1.k(net.time4j.base.c.d(f112681s.a(this) + 5, 7) + 1);
    }

    private EthiopianCalendar(int i10, int i11, int i12) {
        this.f112683a = i10;
        this.f112684b = i11;
        this.f112685c = i12;
    }
}