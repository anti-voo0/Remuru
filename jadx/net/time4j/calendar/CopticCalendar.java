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
@net.time4j.format.c("coptic")
public final class CopticCalendar extends net.time4j.engine.n<i, CopticCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f112644d = ((Long) net.time4j.history.d.f113900r.d(net.time4j.history.h.g(net.time4j.history.j.AD, 284, 8, 29)).v(net.time4j.engine.b0.UTC)).longValue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112645e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112646f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112647g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<net.time4j.calendar.e> f112648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, CopticCalendar> f112649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<net.time4j.calendar.f, CopticCalendar> f112650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, CopticCalendar> f112651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, CopticCalendar> f112652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, CopticCalendar> f112653m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final r0<CopticCalendar> f112654n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<CopticCalendar> f112655o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final o<CopticCalendar> f112656p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final net.time4j.engine.j0<i, CopticCalendar> f112657q;
    private static final long serialVersionUID = -8248846000788617742L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112660c;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112661b = 3;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112662a;

        public SPX() {
        }

        private CopticCalendar a(ObjectInput objectInput) throws IOException {
            return CopticCalendar.K0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            CopticCalendar copticCalendar = (CopticCalendar) this.f112662a;
            objectOutput.writeInt(copticCalendar.l());
            objectOutput.writeByte(copticCalendar.E0().c());
            objectOutput.writeByte(copticCalendar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112662a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 3) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112662a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(3);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112662a = obj;
        }
    }

    static class a implements net.time4j.engine.t<CopticCalendar, net.time4j.engine.l<CopticCalendar>> {
        a() {
        }

        public net.time4j.engine.l<CopticCalendar> a(CopticCalendar copticCalendar) {
            return CopticCalendar.f112656p;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<CopticCalendar> apply(CopticCalendar copticCalendar) {
            return CopticCalendar.f112656p;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112663a;

        static {
            int[] iArr = new int[i.values().length];
            f112663a = iArr;
            try {
                iArr[i.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112663a[i.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112663a[i.WEEKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112663a[i.DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class c implements net.time4j.engine.o0<CopticCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f112664a;

        c(i iVar) {
            this.f112664a = iVar;
        }

        private static int e(CopticCalendar copticCalendar) {
            return ((copticCalendar.f112658a * 13) + copticCalendar.f112659b) - 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CopticCalendar b(CopticCalendar copticCalendar, long j10) {
            int i10 = b.f112663a[this.f112664a.ordinal()];
            if (i10 == 1) {
                j10 = net.time4j.base.c.i(j10, 13L);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    j10 = net.time4j.base.c.i(j10, 7L);
                } else if (i10 != 4) {
                    throw new UnsupportedOperationException(this.f112664a.name());
                }
                return (CopticCalendar) CopticCalendar.f112656p.f(net.time4j.base.c.f(CopticCalendar.f112656p.a(copticCalendar), j10));
            }
            long jF = net.time4j.base.c.f(e(copticCalendar), j10);
            int iG = net.time4j.base.c.g(net.time4j.base.c.b(jF, 13));
            int iD = net.time4j.base.c.d(jF, 13) + 1;
            return CopticCalendar.K0(iG, iD, Math.min(copticCalendar.f112660c, CopticCalendar.f112656p.c(net.time4j.calendar.e.ANNO_MARTYRUM, iG, iD)));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(CopticCalendar copticCalendar, CopticCalendar copticCalendar2) {
            int iU;
            int i10 = b.f112663a[this.f112664a.ordinal()];
            if (i10 == 1) {
                i iVar = i.MONTHS;
                iVar.getClass();
                iU = ((int) copticCalendar.U(copticCalendar2, iVar)) / 13;
            } else {
                if (i10 == 2) {
                    long jE = e(copticCalendar2) - e(copticCalendar);
                    return (jE <= 0 || copticCalendar2.f112660c >= copticCalendar.f112660c) ? (jE >= 0 || copticCalendar2.f112660c <= copticCalendar.f112660c) ? jE : jE + 1 : jE - 1;
                }
                if (i10 != 3) {
                    if (i10 == 4) {
                        return CopticCalendar.f112656p.a(copticCalendar2) - CopticCalendar.f112656p.a(copticCalendar);
                    }
                    throw new UnsupportedOperationException(this.f112664a.name());
                }
                i iVar2 = i.DAYS;
                iVar2.getClass();
                iU = ((int) copticCalendar.U(copticCalendar2, iVar2)) / 7;
            }
            return iU;
        }
    }

    private static class d implements net.time4j.engine.a0<CopticCalendar, net.time4j.calendar.e> {
        private d() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(CopticCalendar copticCalendar) {
            return CopticCalendar.f112649i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(CopticCalendar copticCalendar) {
            return CopticCalendar.f112649i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.e u(CopticCalendar copticCalendar) {
            return net.time4j.calendar.e.ANNO_MARTYRUM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.e v(CopticCalendar copticCalendar) {
            return net.time4j.calendar.e.ANNO_MARTYRUM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.e p(CopticCalendar copticCalendar) {
            return net.time4j.calendar.e.ANNO_MARTYRUM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(CopticCalendar copticCalendar, net.time4j.calendar.e eVar) {
            return eVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public CopticCalendar o(CopticCalendar copticCalendar, net.time4j.calendar.e eVar, boolean z10) {
            if (eVar != null) {
                return copticCalendar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        d(a aVar) {
        }
    }

    private static class e implements net.time4j.engine.a0<CopticCalendar, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112665a;

        e(int i10) {
            this.f112665a = i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(CopticCalendar copticCalendar) {
            if (this.f112665a == 0) {
                return CopticCalendar.f112650j;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(CopticCalendar copticCalendar) {
            if (this.f112665a == 0) {
                return CopticCalendar.f112650j;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer u(CopticCalendar copticCalendar) {
            int i10 = this.f112665a;
            if (i10 == 0) {
                return 9999;
            }
            if (i10 == 2) {
                return Integer.valueOf(CopticCalendar.f112656p.c(net.time4j.calendar.e.ANNO_MARTYRUM, copticCalendar.f112658a, copticCalendar.f112659b));
            }
            if (i10 == 3) {
                return Integer.valueOf(CopticCalendar.f112656p.h(net.time4j.calendar.e.ANNO_MARTYRUM, copticCalendar.f112658a));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112665a);
        }

        public Integer f(CopticCalendar copticCalendar) {
            int i10 = this.f112665a;
            if (i10 == 0 || i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112665a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(CopticCalendar copticCalendar) {
            int i10 = this.f112665a;
            if (i10 == 0) {
                return Integer.valueOf(copticCalendar.f112658a);
            }
            if (i10 == 2) {
                return Integer.valueOf(copticCalendar.f112660c);
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112665a);
            }
            int iC = 0;
            for (int i11 = 1; i11 < copticCalendar.f112659b; i11++) {
                iC += CopticCalendar.f112656p.c(net.time4j.calendar.e.ANNO_MARTYRUM, copticCalendar.f112658a, i11);
            }
            return Integer.valueOf(iC + copticCalendar.f112660c);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(CopticCalendar copticCalendar, Integer num) {
            if (num == null) {
                return false;
            }
            f(copticCalendar);
            Integer num2 = 1;
            return num2.compareTo(num) <= 0 && u(copticCalendar).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public CopticCalendar o(CopticCalendar copticCalendar, Integer num, boolean z10) {
            if (!l(copticCalendar, num)) {
                throw new IllegalArgumentException("Out of range: " + num);
            }
            int i10 = this.f112665a;
            if (i10 == 0) {
                int iIntValue = num.intValue();
                return CopticCalendar.K0(iIntValue, copticCalendar.f112659b, Math.min(copticCalendar.f112660c, CopticCalendar.f112656p.c(net.time4j.calendar.e.ANNO_MARTYRUM, iIntValue, copticCalendar.f112659b)));
            }
            if (i10 == 2) {
                return new CopticCalendar(copticCalendar.f112658a, copticCalendar.f112659b, num.intValue(), null);
            }
            if (i10 == 3) {
                return copticCalendar.f0(net.time4j.engine.i.i(num.intValue() - p(copticCalendar).intValue()));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112665a);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(CopticCalendar copticCalendar) {
            f(copticCalendar);
            return 1;
        }
    }

    private static class f implements net.time4j.engine.u<CopticCalendar> {
        private f() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CopticCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (CopticCalendar) net.time4j.d0.B0(eVar.a()).i1(CopticCalendar.f112657q, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CopticCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            int iS = rVar.s(CopticCalendar.f112649i);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Coptic year.");
                return null;
            }
            o0<net.time4j.calendar.f, CopticCalendar> o0Var = CopticCalendar.f112650j;
            if (rVar.o(o0Var)) {
                int iC = ((net.time4j.calendar.f) rVar.v(o0Var)).c();
                int iS2 = rVar.s(CopticCalendar.f112651k);
                if (iS2 != Integer.MIN_VALUE) {
                    if (CopticCalendar.f112656p.d(net.time4j.calendar.e.ANNO_MARTYRUM, iS, iC, iS2)) {
                        return CopticCalendar.K0(iS, iC, iS2);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Coptic date.");
                    return null;
                }
            } else {
                int iS3 = rVar.s(CopticCalendar.f112652l);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i10 = 1;
                        int i11 = 0;
                        while (i10 <= 13) {
                            int iC2 = CopticCalendar.f112656p.c(net.time4j.calendar.e.ANNO_MARTYRUM, iS, i10) + i11;
                            if (iS3 <= iC2) {
                                return CopticCalendar.K0(iS, i10, iS3 - i11);
                            }
                            i10++;
                            i11 = iC2;
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Coptic date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(CopticCalendar copticCalendar, net.time4j.engine.d dVar) {
            return copticCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g() - 284;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113461b;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("coptic", zVar, locale);
        }

        f(a aVar) {
        }
    }

    private static class g implements net.time4j.engine.a0<CopticCalendar, net.time4j.calendar.f> {
        private g() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(CopticCalendar copticCalendar) {
            return CopticCalendar.f112651k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(CopticCalendar copticCalendar) {
            return CopticCalendar.f112651k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.f u(CopticCalendar copticCalendar) {
            return net.time4j.calendar.f.NASIE;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.f v(CopticCalendar copticCalendar) {
            return net.time4j.calendar.f.TOUT;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.f p(CopticCalendar copticCalendar) {
            return copticCalendar.E0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(CopticCalendar copticCalendar, net.time4j.calendar.f fVar) {
            return fVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public CopticCalendar o(CopticCalendar copticCalendar, net.time4j.calendar.f fVar, boolean z10) {
            if (fVar == null) {
                throw new IllegalArgumentException("Missing month.");
            }
            int iC = fVar.c();
            return new CopticCalendar(copticCalendar.f112658a, iC, Math.min(copticCalendar.f112660c, CopticCalendar.f112656p.c(net.time4j.calendar.e.ANNO_MARTYRUM, copticCalendar.f112658a, iC)), null);
        }

        g(a aVar) {
        }
    }

    private static class h implements o<CopticCalendar> {
        private h() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(net.time4j.calendar.e.ANNO_MARTYRUM);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            if (jVar != net.time4j.calendar.e.ANNO_MARTYRUM) {
                throw new IllegalArgumentException("Invalid era: " + jVar);
            }
            if (i10 < 1 || i10 > 9999 || i11 < 1 || i11 > 13) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Out of bounds: year=", i10, ", month=", i11));
            }
            if (i11 <= 12) {
                return 30;
            }
            return i10 % 4 == 3 ? 6 : 5;
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            return jVar == net.time4j.calendar.e.ANNO_MARTYRUM && i10 >= 1 && i10 <= 9999 && i11 >= 1 && i11 <= 13 && i12 >= 1 && i12 <= c(jVar, i10, i11);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return a(new CopticCalendar(9999, 13, 6, null));
        }

        @Override // net.time4j.engine.l
        public long g() {
            int i10 = 1;
            return a(new CopticCalendar(i10, i10, i10, null));
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            if (jVar != net.time4j.calendar.e.ANNO_MARTYRUM) {
                throw new IllegalArgumentException("Invalid era: " + jVar);
            }
            if (i10 < 1 || i10 > 9999) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: year=", i10));
            }
            return i10 % 4 == 3 ? 366 : 365;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(CopticCalendar copticCalendar) {
            return (CopticCalendar.f112644d - 1) + ((long) ((copticCalendar.f112658a - 1) * 365)) + ((long) net.time4j.base.c.a(copticCalendar.f112658a, 4)) + ((long) ((copticCalendar.f112659b - 1) * 30)) + ((long) copticCalendar.f112660c);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public CopticCalendar f(long j10) {
            try {
                int iG = net.time4j.base.c.g(net.time4j.base.c.b(net.time4j.base.c.f(net.time4j.base.c.i(4L, net.time4j.base.c.m(j10, CopticCalendar.f112644d)), 1463L), 1461));
                int i10 = 1;
                return CopticCalendar.K0(iG, net.time4j.base.c.g(net.time4j.base.c.b(j10 - ((long) net.time4j.base.c.g(a(new CopticCalendar(iG, i10, i10, null)))), 30)) + 1, net.time4j.base.c.g(net.time4j.base.c.m(j10, net.time4j.base.c.g(a(new CopticCalendar(iG, r1, i10, r2))))) + 1);
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        h(a aVar) {
        }
    }

    public enum i implements net.time4j.engine.w {
        YEARS(3.15576E7d),
        MONTHS(2592000.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        i(double d10) {
            this.length = d10;
        }

        public int a(CopticCalendar copticCalendar, CopticCalendar copticCalendar2) {
            return (int) copticCalendar.U(copticCalendar2, this);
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
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", CopticCalendar.class, net.time4j.calendar.e.class, 'G');
        f112648h = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", CopticCalendar.class, 1, 9999, 'y', null, null);
        f112649i = jVar;
        net.time4j.calendar.service.i iVar2 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", CopticCalendar.class, net.time4j.calendar.f.class, 'M');
        f112650j = iVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", CopticCalendar.class, 1, 30, 'd');
        f112651k = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", CopticCalendar.class, 1, 365, 'D');
        f112652l = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(CopticCalendar.class, C0());
        f112653m = kVar;
        r0<CopticCalendar> r0Var = new r0<>(CopticCalendar.class, jVar2, kVar);
        f112654n = r0Var;
        f112655o = r0Var;
        h hVar = new h();
        f112656p = hVar;
        j0.c cVarM = j0.c.m(i.class, CopticCalendar.class, new f(), hVar);
        cVarM.f(iVar, new d());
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
        cVarM.g(kVar, new s0(C0(), new a()), iVar5);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(hVar, jVar3));
        cVarM.j(iVar3, new c(iVar3), iVar3.getLength(), Collections.singleton(iVar4));
        cVarM.j(iVar4, new c(iVar4), iVar4.getLength(), Collections.singleton(iVar3));
        i iVar6 = i.WEEKS;
        cVarM.j(iVar6, new c(iVar6), iVar6.getLength(), Collections.singleton(iVar5));
        cVarM.j(iVar5, new c(iVar5), iVar5.getLength(), Collections.singleton(iVar6));
        cVarM.h(new d.h(CopticCalendar.class, jVar2, jVar3, C0()));
        f112657q = cVarM.c();
    }

    /* synthetic */ CopticCalendar(int i10, int i11, int i12, a aVar) {
        this(i10, i11, i12);
    }

    public static i1 C0() {
        g1 g1Var = g1.SATURDAY;
        return i1.m(g1Var, 1, g1.FRIDAY, g1Var);
    }

    public static boolean G0(int i10, int i11, int i12) {
        return f112656p.d(net.time4j.calendar.e.ANNO_MARTYRUM, i10, i11, i12);
    }

    public static CopticCalendar J0() {
        return (CopticCalendar) w0.g().f(f112657q);
    }

    public static CopticCalendar K0(int i10, int i11, int i12) {
        if (f112656p.d(net.time4j.calendar.e.ANNO_MARTYRUM, i10, i11, i12)) {
            return new CopticCalendar(i10, i11, i12);
        }
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Invalid Coptic date: year=", i10, ", month=", i11, ", day=");
        sbA.append(i12);
        throw new IllegalArgumentException(sbA.toString());
    }

    public static CopticCalendar L0(int i10, net.time4j.calendar.f fVar, int i11) {
        return K0(i10, fVar.c(), i11);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<i, CopticCalendar> y0() {
        return f112657q;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public g1 A0() {
        return g1.k(net.time4j.base.c.d(f112656p.a(this) + 5, 7) + 1);
    }

    public int B0() {
        return ((Integer) v(f112652l)).intValue();
    }

    public net.time4j.calendar.e D0() {
        return net.time4j.calendar.e.ANNO_MARTYRUM;
    }

    public net.time4j.calendar.f E0() {
        return net.time4j.calendar.f.e(this.f112659b);
    }

    public boolean F0() {
        return this.f112658a % 4 == 3;
    }

    public int H0() {
        return f112656p.c(net.time4j.calendar.e.ANNO_MARTYRUM, this.f112658a, this.f112659b);
    }

    public int I0() {
        return F0() ? 366 : 365;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<i, CopticCalendar> z() {
        return f112657q;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CopticCalendar) {
            CopticCalendar copticCalendar = (CopticCalendar) obj;
            if (this.f112660c == copticCalendar.f112660c && this.f112659b == copticCalendar.f112659b && this.f112658a == copticCalendar.f112658a) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f112658a * 37) + (this.f112659b * 31) + (this.f112660c * 17);
    }

    public int l() {
        return this.f112658a;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "A.M.-");
        String strValueOf = String.valueOf(this.f112658a);
        for (int length = strValueOf.length(); length < 4; length++) {
            sbA.append('0');
        }
        sbA.append(strValueOf);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112659b < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112659b);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112660c < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112660c);
        return sbA.toString();
    }

    public net.time4j.u<CopticCalendar> v0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public int w() {
        return this.f112660c;
    }

    public net.time4j.u<CopticCalendar> x0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112657q;
    }

    protected CopticCalendar z0() {
        return this;
    }

    private CopticCalendar(int i10, int i11, int i12) {
        this.f112658a = i10;
        this.f112659b = i11;
        this.f112660c = i12;
    }
}