package net.time4j.calendar;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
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
@net.time4j.format.c("indian")
public final class IndianCalendar extends net.time4j.engine.n<i, IndianCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112818d = 999999921;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112819e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112820f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112821g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<a0> f112822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, IndianCalendar> f112823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<b0, IndianCalendar> f112824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, IndianCalendar> f112825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, IndianCalendar> f112826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, IndianCalendar> f112827m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final r0<IndianCalendar> f112828n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<IndianCalendar> f112829o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final o<IndianCalendar> f112830p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final net.time4j.engine.j0<i, IndianCalendar> f112831q;
    private static final long serialVersionUID = 7482205842000661998L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112834c;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112835b = 10;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112836a;

        public SPX() {
        }

        private IndianCalendar a(ObjectInput objectInput) throws IOException {
            return IndianCalendar.J0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            IndianCalendar indianCalendar = (IndianCalendar) this.f112836a;
            objectOutput.writeInt(indianCalendar.l());
            objectOutput.writeByte(indianCalendar.D0().c());
            objectOutput.writeByte(indianCalendar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112836a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 10) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112836a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(10);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112836a = obj;
        }
    }

    static class a implements net.time4j.engine.t<IndianCalendar, net.time4j.engine.l<IndianCalendar>> {
        a() {
        }

        public net.time4j.engine.l<IndianCalendar> a(IndianCalendar indianCalendar) {
            return IndianCalendar.f112830p;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<IndianCalendar> apply(IndianCalendar indianCalendar) {
            return IndianCalendar.f112830p;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112837a;

        static {
            int[] iArr = new int[i.values().length];
            f112837a = iArr;
            try {
                iArr[i.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112837a[i.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112837a[i.WEEKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112837a[i.DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class c implements net.time4j.engine.a0<IndianCalendar, a0> {
        private c() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(IndianCalendar indianCalendar) {
            return IndianCalendar.f112823i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(IndianCalendar indianCalendar) {
            return IndianCalendar.f112823i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a0 u(IndianCalendar indianCalendar) {
            return a0.SAKA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a0 v(IndianCalendar indianCalendar) {
            return a0.SAKA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a0 p(IndianCalendar indianCalendar) {
            return a0.SAKA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(IndianCalendar indianCalendar, a0 a0Var) {
            return a0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public IndianCalendar o(IndianCalendar indianCalendar, a0 a0Var, boolean z10) {
            if (a0Var != null) {
                return indianCalendar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        c(a aVar) {
        }
    }

    private static class d implements net.time4j.engine.o0<IndianCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f112838a;

        d(i iVar) {
            this.f112838a = iVar;
        }

        private static int e(IndianCalendar indianCalendar) {
            return ((indianCalendar.f112832a * 12) + indianCalendar.f112833b) - 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public IndianCalendar b(IndianCalendar indianCalendar, long j10) {
            int i10 = b.f112837a[this.f112838a.ordinal()];
            if (i10 == 1) {
                j10 = net.time4j.base.c.i(j10, 12L);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    j10 = net.time4j.base.c.i(j10, 7L);
                } else if (i10 != 4) {
                    throw new UnsupportedOperationException(this.f112838a.name());
                }
                return (IndianCalendar) IndianCalendar.f112830p.f(net.time4j.base.c.f(IndianCalendar.f112830p.a(indianCalendar), j10));
            }
            long jF = net.time4j.base.c.f(e(indianCalendar), j10);
            int iG = net.time4j.base.c.g(net.time4j.base.c.b(jF, 12));
            int iD = net.time4j.base.c.d(jF, 12) + 1;
            return IndianCalendar.J0(iG, iD, Math.min(indianCalendar.f112834c, IndianCalendar.f112830p.c(a0.SAKA, iG, iD)));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(IndianCalendar indianCalendar, IndianCalendar indianCalendar2) {
            int i10 = b.f112837a[this.f112838a.ordinal()];
            if (i10 == 1) {
                i iVar = i.MONTHS;
                iVar.getClass();
                return indianCalendar.U(indianCalendar2, iVar) / 12;
            }
            if (i10 == 2) {
                long jE = e(indianCalendar2) - e(indianCalendar);
                return (jE <= 0 || indianCalendar2.f112834c >= indianCalendar.f112834c) ? (jE >= 0 || indianCalendar2.f112834c <= indianCalendar.f112834c) ? jE : jE + 1 : jE - 1;
            }
            if (i10 != 3) {
                if (i10 == 4) {
                    return IndianCalendar.f112830p.a(indianCalendar2) - IndianCalendar.f112830p.a(indianCalendar);
                }
                throw new UnsupportedOperationException(this.f112838a.name());
            }
            i iVar2 = i.DAYS;
            iVar2.getClass();
            return indianCalendar.U(indianCalendar2, iVar2) / 7;
        }
    }

    private static class e implements net.time4j.engine.e0<IndianCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112839a;

        e(int i10) {
            this.f112839a = i10;
        }

        private int f(IndianCalendar indianCalendar) {
            int i10 = this.f112839a;
            if (i10 == 0) {
                return IndianCalendar.f112818d;
            }
            if (i10 == 2) {
                return IndianCalendar.f112830p.c(a0.SAKA, indianCalendar.f112832a, indianCalendar.f112833b);
            }
            if (i10 == 3) {
                return IndianCalendar.f112830p.h(a0.SAKA, indianCalendar.f112832a);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112839a);
        }

        private int j() {
            int i10 = this.f112839a;
            if (i10 == 0 || i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112839a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(IndianCalendar indianCalendar) {
            if (this.f112839a == 0) {
                return IndianCalendar.f112824j;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(IndianCalendar indianCalendar) {
            if (this.f112839a == 0) {
                return IndianCalendar.f112824j;
            }
            return null;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(IndianCalendar indianCalendar) {
            int i10 = this.f112839a;
            if (i10 == 0) {
                return indianCalendar.f112832a;
            }
            if (i10 == 2) {
                return indianCalendar.f112834c;
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112839a);
            }
            int iC = 0;
            for (int i11 = 1; i11 < indianCalendar.f112833b; i11++) {
                iC += IndianCalendar.f112830p.c(a0.SAKA, indianCalendar.f112832a, i11);
            }
            return iC + indianCalendar.f112834c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(IndianCalendar indianCalendar) {
            return Integer.valueOf(f(indianCalendar));
        }

        public Integer l(IndianCalendar indianCalendar) {
            j();
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer p(IndianCalendar indianCalendar) {
            return Integer.valueOf(getInt(indianCalendar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean k(IndianCalendar indianCalendar, int i10) {
            j();
            return 1 <= i10 && f(indianCalendar) >= i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean l(IndianCalendar indianCalendar, Integer num) {
            return num != null && k(indianCalendar, num.intValue());
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public IndianCalendar d(IndianCalendar indianCalendar, int i10, boolean z10) {
            if (!k(indianCalendar, i10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
            }
            int i11 = this.f112839a;
            a aVar = null;
            if (i11 == 0) {
                return new IndianCalendar(i10, indianCalendar.f112833b, Math.min(indianCalendar.f112834c, IndianCalendar.f112830p.c(a0.SAKA, i10, indianCalendar.f112833b)), aVar);
            }
            if (i11 == 2) {
                return new IndianCalendar(indianCalendar.f112832a, indianCalendar.f112833b, i10, aVar);
            }
            if (i11 == 3) {
                return indianCalendar.f0(net.time4j.engine.i.i(i10 - p(indianCalendar).intValue()));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112839a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public IndianCalendar o(IndianCalendar indianCalendar, Integer num, boolean z10) {
            if (num != null) {
                return d(indianCalendar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing new value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            l((IndianCalendar) obj);
            return 1;
        }
    }

    private static class f implements net.time4j.engine.u<IndianCalendar> {
        private f() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IndianCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (IndianCalendar) net.time4j.d0.B0(eVar.a()).i1(IndianCalendar.f112831q, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public IndianCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            int iS = rVar.s(IndianCalendar.f112823i);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Indian year.");
                return null;
            }
            o0<b0, IndianCalendar> o0Var = IndianCalendar.f112824j;
            if (rVar.o(o0Var)) {
                int iC = ((b0) rVar.v(o0Var)).c();
                int iS2 = rVar.s(IndianCalendar.f112825k);
                if (iS2 != Integer.MIN_VALUE) {
                    if (IndianCalendar.f112830p.d(a0.SAKA, iS, iC, iS2)) {
                        return IndianCalendar.J0(iS, iC, iS2);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Indian date.");
                    return null;
                }
            } else {
                int iS3 = rVar.s(IndianCalendar.f112826l);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i10 = 1;
                        int i11 = 0;
                        while (i10 <= 12) {
                            int iC2 = IndianCalendar.f112830p.c(a0.SAKA, iS, i10) + i11;
                            if (iS3 <= iC2) {
                                return IndianCalendar.J0(iS, i10, iS3 - i11);
                            }
                            i10++;
                            i11 = iC2;
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Indian date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(IndianCalendar indianCalendar, net.time4j.engine.d dVar) {
            return indianCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g() - 78;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("indian", zVar, locale);
        }

        f(a aVar) {
        }
    }

    private static class g implements net.time4j.engine.a0<IndianCalendar, b0> {
        private g() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(IndianCalendar indianCalendar) {
            return IndianCalendar.f112825k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(IndianCalendar indianCalendar) {
            return IndianCalendar.f112825k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b0 u(IndianCalendar indianCalendar) {
            return b0.PHALGUNA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b0 v(IndianCalendar indianCalendar) {
            return b0.CHAITRA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b0 p(IndianCalendar indianCalendar) {
            return indianCalendar.D0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(IndianCalendar indianCalendar, b0 b0Var) {
            return b0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public IndianCalendar o(IndianCalendar indianCalendar, b0 b0Var, boolean z10) {
            if (b0Var == null) {
                throw new IllegalArgumentException("Missing month.");
            }
            int iC = b0Var.c();
            return new IndianCalendar(indianCalendar.f112832a, iC, Math.min(indianCalendar.f112834c, IndianCalendar.f112830p.c(a0.SAKA, indianCalendar.f112832a, iC)), null);
        }

        g(a aVar) {
        }
    }

    private static class h implements o<IndianCalendar> {
        private h() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(a0.SAKA);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            if (jVar != a0.SAKA) {
                throw new IllegalArgumentException("Invalid era: " + jVar);
            }
            if (i10 >= 1 && i10 <= IndianCalendar.f112818d && i11 >= 1) {
                if (i10 == IndianCalendar.f112818d && i11 == 10) {
                    return 10;
                }
                if (i11 == 1) {
                    return net.time4j.base.b.e(i10 + 78) ? 31 : 30;
                }
                if (i11 <= 6) {
                    return 31;
                }
                if (i11 <= 12) {
                    return 30;
                }
            }
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Out of bounds: year=", i10, ", month=", i11));
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            if (jVar != a0.SAKA || i10 < 1 || i10 > IndianCalendar.f112818d || i11 < 1) {
                return false;
            }
            return i11 <= (i10 == IndianCalendar.f112818d ? 10 : 12) && i12 >= 1 && i12 <= c(jVar, i10, i11);
        }

        @Override // net.time4j.engine.l
        public long e() {
            int i10 = 10;
            return a(new IndianCalendar(IndianCalendar.f112818d, i10, i10, null));
        }

        @Override // net.time4j.engine.l
        public long g() {
            int i10 = 1;
            return a(new IndianCalendar(i10, i10, i10, null));
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            if (jVar != a0.SAKA) {
                throw new IllegalArgumentException("Invalid era: " + jVar);
            }
            if (i10 >= 1 && i10 < IndianCalendar.f112818d) {
                return net.time4j.base.b.e(i10 + 78) ? 366 : 365;
            }
            if (i10 == IndianCalendar.f112818d) {
                return 285;
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: year=", i10));
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(IndianCalendar indianCalendar) {
            int i10 = indianCalendar.f112832a + 78;
            boolean zE = net.time4j.base.b.e(i10);
            long jLongValue = ((Long) net.time4j.l0.x1(i10, 3, zE ? 21 : 22).v(net.time4j.engine.b0.UTC)).longValue();
            int i11 = 0;
            for (int i12 = 1; i12 < indianCalendar.f112833b; i12++) {
                switch (i12) {
                    case 1:
                        i11 += zE ? 31 : 30;
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        i11 += 31;
                        break;
                    default:
                        i11 += 30;
                        break;
                }
            }
            return jLongValue + ((long) ((indianCalendar.f112834c - 1) + i11));
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[PHI: r12
          0x0047: PHI (r12v3 int) = (r12v0 int), (r12v1 int) binds: [B:20:0x0045, B:48:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public IndianCalendar f(long j10) {
            int i10;
            int i11;
            net.time4j.l0 l0VarC1 = net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC);
            int iL = l0VarC1.l();
            int iU = l0VarC1.u();
            int iW = l0VarC1.w();
            boolean zE = net.time4j.base.b.e(iL);
            int i12 = zE ? 21 : 22;
            int iL2 = l0VarC1.l();
            int i13 = iL2 - 78;
            if (iU != 12 || iW < 22) {
                if (iU == 12) {
                    i11 = iW + 9;
                } else {
                    if (iU != 11 || iW < 22) {
                        int i14 = 8;
                        if (iU != 11) {
                            if (iU != 10 || iW < 23) {
                                int i15 = 7;
                                if (iU == 10) {
                                    i11 = iW + 8;
                                } else if (iU != 9 || iW < 23) {
                                    if (iU == 9) {
                                        i11 = iW + 9;
                                    } else if (iU != 8 || iW < 23) {
                                        i10 = 5;
                                        if (iU == 8) {
                                            i11 = iW + 9;
                                        } else if (iU != 7 || iW < 23) {
                                            i14 = 4;
                                            if (iU == 7) {
                                                i11 = iW + 9;
                                            } else if (iU != 6 || iW < 22) {
                                                if (iU == 6) {
                                                    i11 = iW + 10;
                                                } else if (iU != 5 || iW < 22) {
                                                    if (iU == 5) {
                                                        i11 = iW + 10;
                                                    } else if (iU != 4 || iW < 21) {
                                                        i15 = 1;
                                                        if (iU == 4) {
                                                            i11 = iW + (zE ? 11 : 10);
                                                        } else if (iU != 3 || iW < i12) {
                                                            if (iU == 3) {
                                                                i13 = iL2 - 79;
                                                                i11 = iW + (zE ? 10 : 9);
                                                            } else if (iU != 2 || iW < 20) {
                                                                if (iU == 2) {
                                                                    i13 = iL2 - 79;
                                                                    i11 = iW + 11;
                                                                } else if (iU != 1 || iW < 21) {
                                                                    i13 = iL2 - 79;
                                                                    i11 = iW + 10;
                                                                } else {
                                                                    i13 = iL2 - 79;
                                                                    i11 = iW - 20;
                                                                }
                                                                i10 = 11;
                                                            } else {
                                                                i13 = iL2 - 79;
                                                                i11 = iW - 19;
                                                            }
                                                            i10 = 12;
                                                        } else {
                                                            i11 = (iW - i12) + 1;
                                                        }
                                                    } else {
                                                        i11 = iW - 20;
                                                    }
                                                    i10 = 2;
                                                } else {
                                                    i11 = iW - 21;
                                                }
                                                i10 = 3;
                                            } else {
                                                i11 = iW - 21;
                                            }
                                        } else {
                                            i11 = iW - 22;
                                        }
                                    } else {
                                        i11 = iW - 22;
                                    }
                                    i10 = 6;
                                } else {
                                    i11 = iW - 22;
                                }
                                i10 = i15;
                            } else {
                                i11 = iW - 22;
                            }
                            i10 = i14;
                        }
                        return IndianCalendar.J0(i13, i10, i11);
                    }
                    i11 = iW - 21;
                }
                i10 = 9;
                return IndianCalendar.J0(i13, i10, i11);
            }
            i11 = iW - 21;
            i10 = 10;
            return IndianCalendar.J0(i13, i10, i11);
        }

        h(a aVar) {
        }
    }

    public enum i implements net.time4j.engine.w {
        YEARS(3.1556952E7d),
        MONTHS(2629746.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        i(double d10) {
            this.length = d10;
        }

        public long a(IndianCalendar indianCalendar, IndianCalendar indianCalendar2) {
            return indianCalendar.U(indianCalendar2, this);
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
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", IndianCalendar.class, a0.class, 'G');
        f112822h = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", IndianCalendar.class, 1, f112818d, 'y', null, null);
        f112823i = jVar;
        net.time4j.calendar.service.i iVar2 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", IndianCalendar.class, b0.class, 'M');
        f112824j = iVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", IndianCalendar.class, 1, 31, 'd');
        f112825k = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", IndianCalendar.class, 1, 365, 'D');
        f112826l = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(IndianCalendar.class, B0());
        f112827m = kVar;
        r0<IndianCalendar> r0Var = new r0<>(IndianCalendar.class, jVar2, kVar);
        f112828n = r0Var;
        f112829o = r0Var;
        h hVar = new h();
        f112830p = hVar;
        j0.c cVarM = j0.c.m(i.class, IndianCalendar.class, new f(), hVar);
        cVarM.f(iVar, new c());
        e eVar = new e(0);
        i iVar3 = i.YEARS;
        cVarM.g(jVar, eVar, iVar3);
        g gVar = new g();
        i iVar4 = i.MONTHS;
        cVarM.g(iVar2, gVar, iVar4);
        e eVar2 = new e(2);
        i iVar5 = i.DAYS;
        cVarM.g(jVar2, eVar2, iVar5);
        cVarM.g(jVar3, new e(3), iVar5);
        cVarM.g(kVar, new s0(B0(), new a()), iVar5);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(hVar, jVar3));
        cVarM.j(iVar3, new d(iVar3), iVar3.getLength(), Collections.singleton(iVar4));
        cVarM.j(iVar4, new d(iVar4), iVar4.getLength(), Collections.singleton(iVar3));
        i iVar6 = i.WEEKS;
        cVarM.j(iVar6, new d(iVar6), iVar6.getLength(), Collections.singleton(iVar5));
        cVarM.j(iVar5, new d(iVar5), iVar5.getLength(), Collections.singleton(iVar6));
        cVarM.h(new d.h(IndianCalendar.class, jVar2, jVar3, B0()));
        f112831q = cVarM.c();
    }

    /* synthetic */ IndianCalendar(int i10, int i11, int i12, a aVar) {
        this(i10, i11, i12);
    }

    public static i1 B0() {
        g1 g1Var = g1.SUNDAY;
        return i1.m(g1Var, 1, g1Var, g1Var);
    }

    public static boolean F0(int i10, int i11, int i12) {
        return f112830p.d(a0.SAKA, i10, i11, i12);
    }

    public static IndianCalendar I0() {
        return (IndianCalendar) w0.g().f(f112831q);
    }

    public static IndianCalendar J0(int i10, int i11, int i12) {
        if (f112830p.d(a0.SAKA, i10, i11, i12)) {
            return new IndianCalendar(i10, i11, i12);
        }
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Invalid Indian date: year=", i10, ", month=", i11, ", day=");
        sbA.append(i12);
        throw new IllegalArgumentException(sbA.toString());
    }

    public static IndianCalendar K0(int i10, b0 b0Var, int i11) {
        return J0(i10, b0Var.c(), i11);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<i, IndianCalendar> x0() {
        return f112831q;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public int A0() {
        return ((Integer) v(f112826l)).intValue();
    }

    public a0 C0() {
        return a0.SAKA;
    }

    public b0 D0() {
        return b0.f(this.f112833b);
    }

    public boolean E0() {
        return net.time4j.base.b.e(this.f112832a + 78);
    }

    public int G0() {
        return f112830p.c(a0.SAKA, this.f112832a, this.f112833b);
    }

    public int H0() {
        return E0() ? 366 : 365;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<i, IndianCalendar> z() {
        return f112831q;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IndianCalendar) {
            IndianCalendar indianCalendar = (IndianCalendar) obj;
            if (this.f112834c == indianCalendar.f112834c && this.f112833b == indianCalendar.f112833b && this.f112832a == indianCalendar.f112832a) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f112832a * 37) + (this.f112833b * 31) + (this.f112834c * 17);
    }

    public int l() {
        return this.f112832a;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "Saka-");
        String strValueOf = String.valueOf(this.f112832a);
        for (int length = strValueOf.length(); length < 4; length++) {
            sbA.append('0');
        }
        sbA.append(strValueOf);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112833b < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112833b);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112834c < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112834c);
        return sbA.toString();
    }

    public net.time4j.u<IndianCalendar> u0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public net.time4j.u<IndianCalendar> v0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    public int w() {
        return this.f112834c;
    }

    protected IndianCalendar y0() {
        return this;
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112831q;
    }

    public g1 z0() {
        return g1.k(net.time4j.base.c.d(f112830p.a(this) + 5, 7) + 1);
    }

    private IndianCalendar(int i10, int i11, int i12) {
        this.f112832a = i10;
        this.f112833b = i11;
        this.f112834c = i12;
    }
}