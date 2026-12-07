package net.time4j.calendar.hindu;

import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.q2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.math.BigDecimal;
import java.text.ParsePosition;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.time4j.calendar.IndianCalendar;
import net.time4j.calendar.b0;
import net.time4j.calendar.o0;
import net.time4j.calendar.service.k;
import net.time4j.engine.ChronoException;
import net.time4j.engine.a0;
import net.time4j.engine.d0;
import net.time4j.engine.e0;
import net.time4j.engine.g0;
import net.time4j.engine.k;
import net.time4j.engine.l;
import net.time4j.engine.m;
import net.time4j.engine.p;
import net.time4j.engine.p0;
import net.time4j.engine.q;
import net.time4j.engine.q0;
import net.time4j.engine.r;
import net.time4j.engine.u;
import net.time4j.engine.v;
import net.time4j.engine.x;
import net.time4j.engine.z;
import net.time4j.g1;
import net.time4j.m0;
import net.time4j.w0;

/* JADX INFO: compiled from: HinduCalendar.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("hindu")
public final class d extends m<d> implements net.time4j.format.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f113242f = 1200;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f113243g = 5999;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f113244h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f113245i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @d0(format = "G")
    public static final q<net.time4j.calendar.hindu.f> f113246j = new net.time4j.calendar.service.i("ERA", d.class, net.time4j.calendar.hindu.f.class, 'G');

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @d0(format = "y")
    public static final o0<Integer, d> f113247k = new net.time4j.calendar.service.j("YEAR_OF_ERA", d.class, 0, 6000, 'y');

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @d0(format = "M")
    public static final net.time4j.calendar.hindu.a<net.time4j.calendar.hindu.g> f113248l = f.f113263b;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @d0(format = "d")
    public static final net.time4j.calendar.hindu.a<net.time4j.calendar.hindu.e> f113249m = b.f113259b;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @d0(format = "D")
    public static final o0<Integer, d> f113250n = new net.time4j.calendar.service.j("DAY_OF_YEAR", d.class, 1, 365, 'D');

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @d0(format = "E")
    public static final o0<g1, d> f113251o = new k(d.class, IndianCalendar.B0());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<String, net.time4j.calendar.hindu.c> f113252p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final net.time4j.engine.k<d> f113253q;
    private static final long serialVersionUID = 4078031838043675524L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient j f113254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f113255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient net.time4j.calendar.hindu.g f113256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient net.time4j.calendar.hindu.e f113257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient long f113258e;

    /* JADX INFO: compiled from: HinduCalendar.java */
    static class a implements net.time4j.calendar.service.e<d, l<d>> {
        a() {
        }

        public l<d> a(d dVar) {
            return dVar.M();
        }

        @Override // net.time4j.calendar.service.e
        public l<d> apply(d dVar) {
            return dVar.M();
        }
    }

    /* JADX INFO: compiled from: HinduCalendar.java */
    private static class b extends net.time4j.format.d<net.time4j.calendar.hindu.e> implements net.time4j.calendar.hindu.a<net.time4j.calendar.hindu.e>, a0<d, net.time4j.calendar.hindu.e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final b f113259b = new b();
        private static final long serialVersionUID = 992340906349614332L;

        /* JADX INFO: compiled from: HinduCalendar.java */
        class a implements v<d> {
            a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // net.time4j.engine.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d apply(d dVar) {
                b bVar = b.this;
                return (d) dVar.J(bVar, dVar.i(bVar));
            }
        }

        /* JADX INFO: renamed from: net.time4j.calendar.hindu.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HinduCalendar.java */
        class C1228b implements v<d> {
            C1228b() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // net.time4j.engine.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d apply(d dVar) {
                b bVar = b.this;
                return (d) dVar.J(bVar, dVar.p(bVar));
            }
        }

        private b() {
            super("DAY_OF_MONTH");
        }

        @Override // net.time4j.format.v
        public void J0(p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            char cCharValue;
            CharSequence charSequence;
            boolean zBooleanValue;
            j jVarF0 = d.F0(pVar, dVar);
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            int iIntValue = ((Integer) dVar.b(ec.a.W1, 0)).intValue();
            net.time4j.calendar.hindu.e eVar = (net.time4j.calendar.hindu.e) pVar.v(d.f113249m);
            if (eVar.a()) {
                Map<String, String> mapO = net.time4j.format.b.d("generic", locale).o();
                zBooleanValue = ((Boolean) dVar.b(h.f113268b, Boolean.valueOf("R".equals(mapO.get("leap-alignment"))))).booleanValue();
                cCharValue = ((Character) dVar.b(h.f113267a, Character.valueOf(mapO.get("leap-indicator").charAt(0)))).charValue();
                charSequence = (String) net.time4j.format.b.d("hindu", locale).o().get("adhika");
            } else {
                cCharValue = '*';
                charSequence = "";
                zBooleanValue = false;
            }
            if (eVar.a() && !zBooleanValue) {
                if (iIntValue >= 2) {
                    appendable.append(charSequence);
                    appendable.append(' ');
                } else {
                    appendable.append(cCharValue);
                }
            }
            net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            char cCharValue2 = ((Character) dVar.b(net.time4j.format.a.f113531m, Character.valueOf(jVar.j().charAt(0)))).charValue();
            String strA = ec.b.a(jVar, cCharValue2, eVar.c());
            if (jVarF0.o() && jVar.l()) {
                for (int length = iIntValue - strA.length(); length > 0; length--) {
                    appendable.append(cCharValue2);
                }
            }
            appendable.append(strA);
            if (zBooleanValue) {
                if (iIntValue < 2) {
                    appendable.append(cCharValue);
                } else {
                    appendable.append(' ');
                    appendable.append(charSequence);
                }
            }
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        public q<?> L(d dVar) {
            return null;
        }

        public q<?> N(d dVar) {
            return null;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.e y0() {
            return net.time4j.calendar.hindu.e.e(32);
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.e Y0() {
            return net.time4j.calendar.hindu.e.e(1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.e u(d dVar) {
            return dVar.f113254a.f().j(dVar.d1(1).c1().f113258e - 1).f113257d;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.e v(d dVar) {
            return dVar.c1().f113257d;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.e p(d dVar) {
            return dVar.f113257d;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public boolean l(d dVar, net.time4j.calendar.hindu.e eVar) {
            boolean z10 = false;
            if (eVar == null || (eVar.a() && dVar.f113254a.o())) {
                return false;
            }
            if (dVar.f113254a.n() && dVar.G0() && dVar.e1().f113256c.equals(dVar.f113256c)) {
                z10 = true;
            }
            return dVar.f113254a.f().m(dVar.v0(z10, eVar), dVar.f113256c, eVar);
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(d dVar) {
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public net.time4j.calendar.hindu.e z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            CharSequence charSequence2;
            char cCharValue;
            String str;
            int iV0;
            boolean zBooleanValue;
            boolean z10;
            int i10;
            int iX0;
            boolean z11;
            int index = parsePosition.getIndex();
            int length = charSequence.length();
            if (index >= length) {
                parsePosition.setErrorIndex(index);
                return null;
            }
            j jVarF0 = d.F0(null, dVar);
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            boolean zBooleanValue2 = ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
            boolean zO = jVarF0.o();
            if (zO) {
                charSequence2 = charSequence;
                cCharValue = '*';
                str = "";
                iV0 = index;
                zBooleanValue = false;
                z10 = false;
            } else {
                Map<String, String> mapO = net.time4j.format.b.d("generic", locale).o();
                zBooleanValue = ((Boolean) dVar.b(h.f113268b, Boolean.valueOf("R".equals(mapO.get("leap-alignment"))))).booleanValue();
                cCharValue = ((Character) dVar.b(h.f113267a, Character.valueOf(mapO.get("leap-indicator").charAt(0)))).charValue();
                str = net.time4j.format.b.d("hindu", locale).o().get("adhika");
                charSequence2 = charSequence;
                if (zBooleanValue || (iV0 = d.V0(charSequence2, index, length, zBooleanValue2, str, cCharValue, locale)) == -1) {
                    iV0 = index;
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            if (iV0 >= length) {
                parsePosition.setErrorIndex(index);
                return null;
            }
            net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
            char cCharValue2 = ((Character) dVar.b(net.time4j.format.a.f113531m, Character.valueOf(jVar.j().charAt(0)))).charValue();
            if (zO && jVar.l()) {
                while (iV0 < length && charSequence2.charAt(iV0) == cCharValue2) {
                    iV0++;
                }
            }
            int i11 = zO ? 32 : 30;
            int i12 = 0;
            while (i11 >= 1 && i12 == 0) {
                String strA = ec.b.a(jVar, cCharValue2, i11);
                int length2 = strA.length();
                boolean z12 = zBooleanValue2;
                String str2 = str;
                int i13 = 0;
                while (true) {
                    int i14 = iV0 + i13;
                    if (length <= i14 || charSequence2.charAt(i14) == strA.charAt(i13)) {
                        i13++;
                        if (i13 == length2) {
                            iV0 += length2;
                            i12 = i11;
                            break;
                        }
                        charSequence2 = charSequence;
                    }
                }
                i11--;
                charSequence2 = charSequence;
                zBooleanValue2 = z12;
                str = str2;
            }
            boolean z13 = zBooleanValue2;
            String str3 = str;
            if (i12 == 0) {
                parsePosition.setErrorIndex(index);
                return null;
            }
            net.time4j.calendar.hindu.e eVarE = net.time4j.calendar.hindu.e.e(i12);
            if (zBooleanValue) {
                i10 = iV0;
                iX0 = d.X0(charSequence, i10, length, z13, str3, cCharValue, locale);
                if (iX0 != -1) {
                    z11 = true;
                }
                if (z11) {
                    eVarE = eVarE.f();
                }
                parsePosition.setIndex(iX0);
                return eVarE;
            }
            i10 = iV0;
            iX0 = i10;
            z11 = z10;
            if (z11) {
            }
            parsePosition.setIndex(iX0);
            return eVarE;
        }

        @Override // net.time4j.calendar.hindu.a
        public v<d> b() {
            return new a();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public d o(d dVar, net.time4j.calendar.hindu.e eVar, boolean z10) {
            if (eVar != null && (!eVar.a() || !dVar.f113254a.o())) {
                int iV0 = dVar.v0(dVar.f113254a.n() && dVar.G0() && dVar.e1().f113256c.equals(dVar.f113256c), eVar);
                net.time4j.calendar.hindu.c cVarF = dVar.f113254a.f();
                if (cVarF.m(iV0, dVar.f113256c, eVar)) {
                    return cVarF.i(iV0, dVar.f113256c, eVar);
                }
            }
            throw new IllegalArgumentException("Invalid day of month: " + eVar);
        }

        @Override // net.time4j.calendar.hindu.a
        public v<d> c() {
            return new C1228b();
        }

        @Override // net.time4j.engine.q
        public Class<net.time4j.calendar.hindu.e> getType() {
            return net.time4j.calendar.hindu.e.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'd';
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(d dVar) {
            return null;
        }

        protected Object readResolve() throws ObjectStreamException {
            return f113259b;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }
    }

    /* JADX INFO: compiled from: HinduCalendar.java */
    private static class c implements a0<d, net.time4j.calendar.hindu.f> {
        private c() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(d dVar) {
            return d.f113247k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(d dVar) {
            return d.f113247k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.f u(d dVar) {
            if (!dVar.f113254a.m()) {
                net.time4j.calendar.hindu.f[] fVarArrValues = net.time4j.calendar.hindu.f.values();
                for (int length = fVarArrValues.length - 1; length >= 1; length--) {
                    net.time4j.calendar.hindu.f fVar = fVarArrValues[length];
                    if (fVar.c(net.time4j.calendar.hindu.f.KALI_YUGA, dVar.f113255b) >= 0) {
                        return fVar;
                    }
                }
            }
            return net.time4j.calendar.hindu.f.KALI_YUGA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.f v(d dVar) {
            return net.time4j.calendar.hindu.f.KALI_YUGA;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.f p(d dVar) {
            return dVar.C0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(d dVar, net.time4j.calendar.hindu.f fVar) {
            return dVar.f113254a.m() ? fVar == net.time4j.calendar.hindu.f.KALI_YUGA : fVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public d o(d dVar, net.time4j.calendar.hindu.f fVar, boolean z10) {
            if (l(dVar, fVar)) {
                j jVarV = dVar.f113254a.v(fVar);
                return jVarV == dVar.f113254a ? dVar : new d(jVarV, dVar.f113255b, dVar.f113256c, dVar.f113257d, dVar.f113258e);
            }
            throw new IllegalArgumentException("Invalid Hindu era: " + fVar);
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: renamed from: net.time4j.calendar.hindu.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HinduCalendar.java */
    private static class C1229d implements e0<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113262a;

        C1229d(int i10) {
            this.f113262a = i10;
        }

        private int f(d dVar) {
            int i10 = this.f113262a;
            if (i10 == 0) {
                return dVar.C0().c(net.time4j.calendar.hindu.f.KALI_YUGA, dVar.f113254a.p() ? d.f113243g : 6000);
            }
            if (i10 == 1) {
                d dVarE1 = dVar.e1();
                return (int) (dVar.f113254a.f().j(dVarE1.f113258e + 400).e1().f113258e - dVarE1.f113258e);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113262a);
        }

        private int j(d dVar) {
            int i10 = this.f113262a;
            if (i10 == 0) {
                int i11 = dVar.f113254a.m() ? 0 : 1200;
                return dVar.f113254a.p() ? i11 : i11 + 1;
            }
            if (i10 == 1) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113262a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q<?> r(d dVar) {
            if (this.f113262a == 0) {
                return d.f113248l;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q<?> a(d dVar) {
            if (this.f113262a == 0) {
                return d.f113248l;
            }
            return null;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(d dVar) {
            int i10 = this.f113262a;
            if (i10 == 0) {
                return dVar.l();
            }
            if (i10 == 1) {
                return dVar.B0();
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f113262a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(d dVar) {
            return Integer.valueOf(f(dVar));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer v(d dVar) {
            return Integer.valueOf(j(dVar));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer p(d dVar) {
            return Integer.valueOf(getInt(dVar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean k(d dVar, int i10) {
            return j(dVar) <= i10 && f(dVar) >= i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean l(d dVar, Integer num) {
            return num != null && k(dVar, num.intValue());
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public d d(d dVar, int i10, boolean z10) {
            if (!k(dVar, i10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
            }
            int i11 = this.f113262a;
            if (i11 != 0) {
                if (i11 == 1) {
                    return dVar.S(net.time4j.engine.i.i(i10 - getInt(dVar)));
                }
                throw new UnsupportedOperationException("Unknown element index: " + this.f113262a);
            }
            int iC = net.time4j.calendar.hindu.f.KALI_YUGA.c(dVar.C0(), i10);
            if (!dVar.f113254a.p()) {
                iC--;
            }
            if (iC == dVar.f113255b) {
                return dVar;
            }
            int i12 = dVar.f113254a.n() ? dVar.f113257d.c() >= 16 ? 29 : 2 : 15;
            net.time4j.calendar.hindu.c cVarF = dVar.f113254a.f();
            net.time4j.calendar.hindu.g gVarI = dVar.f113256c;
            boolean zK = cVarF.k(iC, gVarI);
            if (zK) {
                gVarI = net.time4j.calendar.hindu.g.i(dVar.f113256c.h().d(iC > dVar.f113255b ? -1 : 1));
                if (iC < dVar.f113255b) {
                    net.time4j.calendar.hindu.g gVar = cVarF.j(cVarF.i(iC, gVarI, net.time4j.calendar.hindu.e.e(i12)).d() - 30).f113256c;
                    if (gVar.equals(gVarI.m())) {
                        gVarI = gVar;
                    }
                }
            }
            d dVarI = cVarF.i(iC, gVarI, net.time4j.calendar.hindu.e.e(i12));
            if (!zK && gVarI.a()) {
                dVarI = cVarF.f(dVarI.f113258e);
                if (dVarI.f113256c.h().c() > gVarI.h().c()) {
                    dVarI = cVarF.j(dVarI.f113258e - 30);
                }
            }
            return dVarI.b1(dVar.f113257d);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public d o(d dVar, Integer num, boolean z10) {
            if (num != null) {
                return d(dVar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing new value.");
        }
    }

    /* JADX INFO: compiled from: HinduCalendar.java */
    private static class e implements u<d> {
        private e() {
        }

        @Override // net.time4j.engine.u
        public x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            String str = (String) dVar.b(net.time4j.format.a.f113538t, "");
            if (str.isEmpty()) {
                return null;
            }
            j jVarE = j.e(str);
            net.time4j.calendar.astro.d dVarI = jVarE.i();
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            return (d) net.time4j.d0.B0(eVar.a()).h1(d.f113253q, str, dVar.c(cVar) ? (net.time4j.tz.k) dVar.a(cVar) : net.time4j.tz.p.e(BigDecimal.valueOf(jVarE.i().getLongitude())), (g0) dVar.b(net.time4j.format.a.f113539u, g0.a(net.time4j.calendar.astro.j.D(dVarI.getLatitude(), dVarI.getLongitude(), dVarI.a(), net.time4j.calendar.astro.k.CC).J()))).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d d(r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            String str = (String) dVar.b(net.time4j.format.a.f113538t, "");
            if (str.isEmpty()) {
                rVar.J(p0.ERROR_MESSAGE, "Missing Hindu calendar variant.");
                return null;
            }
            try {
                j jVarE = j.e(str);
                net.time4j.calendar.hindu.c cVarF = jVarE.f();
                net.time4j.calendar.hindu.f fVarG = jVarE.g();
                q<?> qVar = d.f113246j;
                if (rVar.o(qVar)) {
                    fVarG = (net.time4j.calendar.hindu.f) rVar.v(qVar);
                }
                int iS = rVar.s(d.f113247k);
                if (iS == Integer.MIN_VALUE) {
                    rVar.J(p0.ERROR_MESSAGE, "Missing Hindu year.");
                    return null;
                }
                int iC = net.time4j.calendar.hindu.f.KALI_YUGA.c(fVarG, iS);
                if (!jVarE.p()) {
                    iC--;
                }
                net.time4j.calendar.hindu.a<net.time4j.calendar.hindu.g> aVar = d.f113248l;
                if (rVar.o(aVar)) {
                    net.time4j.calendar.hindu.a<net.time4j.calendar.hindu.e> aVar2 = d.f113249m;
                    if (rVar.o(aVar2)) {
                        net.time4j.calendar.hindu.g gVar = (net.time4j.calendar.hindu.g) rVar.v(aVar);
                        net.time4j.calendar.hindu.e eVar = (net.time4j.calendar.hindu.e) rVar.v(aVar2);
                        if (cVarF.m(iC, gVar, eVar)) {
                            return cVarF.i(iC, gVar, eVar);
                        }
                        rVar.J(p0.ERROR_MESSAGE, "Invalid Hindu date.");
                        return null;
                    }
                }
                int iS2 = rVar.s(d.f113250n);
                if (iS2 != Integer.MIN_VALUE) {
                    if (iS2 >= 1) {
                        long j10 = (cVarF.j(cVarF.i(iC, net.time4j.calendar.hindu.g.i(b0.AGRAHAYANA), net.time4j.calendar.hindu.e.e(1)).f113258e).e1().f113258e + ((long) iS2)) - 1;
                        d dVarJ = cVarF.j(j10);
                        if (cVarF.g() <= j10 && cVarF.e() >= j10 && (z10 || dVarJ.f113255b == iC)) {
                            return dVarJ;
                        }
                    }
                    rVar.J(p0.ERROR_MESSAGE, "Invalid Hindu date.");
                }
                return null;
            } catch (IllegalArgumentException unused) {
                rVar.J(p0.ERROR_MESSAGE, "Invalid Hindu calendar variant.");
                return null;
            }
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p h(d dVar, net.time4j.engine.d dVar2) {
            return dVar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return 100;
        }

        @Override // net.time4j.engine.u
        public g0 p() {
            net.time4j.calendar.astro.d dVar = j.f113269f;
            return g0.a(net.time4j.calendar.astro.j.B(dVar.getLatitude(), dVar.getLongitude()).J());
        }

        @Override // net.time4j.engine.u
        public String r(z zVar, Locale locale) {
            return IndianCalendar.x0().r(zVar, locale);
        }

        e(a aVar) {
        }
    }

    /* JADX INFO: compiled from: HinduCalendar.java */
    private static class f extends net.time4j.format.d<net.time4j.calendar.hindu.g> implements net.time4j.calendar.hindu.a<net.time4j.calendar.hindu.g>, a0<d, net.time4j.calendar.hindu.g> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f113263b = new f();
        private static final long serialVersionUID = 7462717336727909653L;

        /* JADX INFO: compiled from: HinduCalendar.java */
        class a implements v<d> {
            a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // net.time4j.engine.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d apply(d dVar) {
                f fVar = f.this;
                return (d) dVar.J(fVar, dVar.i(fVar));
            }
        }

        /* JADX INFO: compiled from: HinduCalendar.java */
        class b implements v<d> {
            b() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // net.time4j.engine.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d apply(d dVar) {
                f fVar = f.this;
                return (d) dVar.J(fVar, dVar.p(fVar));
            }
        }

        private f() {
            super("MONTH_OF_YEAR");
        }

        @Override // net.time4j.format.v
        public void J0(p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            char cCharValue;
            CharSequence charSequence;
            boolean zBooleanValue;
            j jVarF0 = d.F0(pVar, dVar);
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            int iIntValue = ((Integer) dVar.b(ec.a.W1, 0)).intValue();
            net.time4j.calendar.hindu.g gVarI = (net.time4j.calendar.hindu.g) pVar.v(d.f113248l);
            if (gVarI.a()) {
                Map<String, String> mapO = net.time4j.format.b.d("generic", locale).o();
                zBooleanValue = ((Boolean) dVar.b(h.f113268b, Boolean.valueOf("R".equals(mapO.get("leap-alignment"))))).booleanValue();
                cCharValue = ((Character) dVar.b(h.f113267a, Character.valueOf(mapO.get("leap-indicator").charAt(0)))).charValue();
                charSequence = (String) net.time4j.format.b.d("hindu", locale).o().get("adhika");
            } else {
                cCharValue = '*';
                charSequence = "";
                zBooleanValue = false;
            }
            if (iIntValue != 0) {
                if (gVarI.a() && !zBooleanValue) {
                    appendable.append(cCharValue);
                }
                int iF = jVarF0.o() ? gVarI.f() : gVarI.h().c();
                net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
                char cCharValue2 = ((Character) dVar.b(net.time4j.format.a.f113531m, Character.valueOf(jVar.j().charAt(0)))).charValue();
                String strA = ec.b.a(jVar, cCharValue2, iF);
                if (jVarF0.o() && jVar.l()) {
                    for (int length = iIntValue - strA.length(); length > 0; length--) {
                        appendable.append(cCharValue2);
                    }
                }
                appendable.append(strA);
                if (zBooleanValue) {
                    appendable.append(cCharValue);
                    return;
                }
                return;
            }
            if (jVarF0.o() && ((Boolean) dVar.b(net.time4j.calendar.hindu.g.f113266c, Boolean.valueOf(jVarF0.q()))).booleanValue()) {
                appendable.append(gVarI.g(locale));
                return;
            }
            net.time4j.engine.c<net.time4j.format.x> cVar = net.time4j.format.a.f113525g;
            net.time4j.format.x xVar = net.time4j.format.x.WIDE;
            net.time4j.format.x xVar2 = (net.time4j.format.x) dVar.b(cVar, xVar);
            net.time4j.format.m mVar = (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT);
            if (gVarI.a() && !zBooleanValue) {
                if (xVar2 == xVar) {
                    appendable.append(charSequence);
                    appendable.append(' ');
                } else {
                    appendable.append(cCharValue);
                }
                gVarI = net.time4j.calendar.hindu.g.i(gVarI.h());
            }
            appendable.append(gVarI.e(locale, xVar2, mVar));
            if (zBooleanValue) {
                if (xVar2 != xVar) {
                    appendable.append(cCharValue);
                } else {
                    appendable.append(' ');
                    appendable.append(charSequence);
                }
            }
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public q<?> r(d dVar) {
            return d.f113249m;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public q<?> a(d dVar) {
            return d.f113249m;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.g y0() {
            return net.time4j.calendar.hindu.g.j(12);
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.g Y0() {
            return net.time4j.calendar.hindu.g.j(1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.g u(d dVar) {
            return dVar.f113254a.o() ? net.time4j.calendar.hindu.g.k(12) : dVar.f113254a.f().j(dVar.e1().f113258e - 20).f113256c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.g v(d dVar) {
            return dVar.e1().f113256c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.g p(d dVar) {
            return dVar.f113256c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public boolean l(d dVar, net.time4j.calendar.hindu.g gVar) {
            if (gVar != null && (!gVar.a() || !dVar.f113254a.o())) {
                if (gVar.a()) {
                    int i10 = 0;
                    for (d dVarE1 = dVar.e1(); !dVarE1.f113256c.equals(gVar); dVarE1 = dVarE1.L0()) {
                        if (dVarE1.f113256c.a() || (i10 = i10 + 1) < 12) {
                        }
                    }
                }
                if (!dVar.f113254a.l() || dVar.f113254a.m()) {
                    return true;
                }
                return !dVar.f113254a.f().k(dVar.f113255b, gVar);
            }
            return false;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01d0  */
        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public net.time4j.calendar.hindu.g z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            CharSequence charSequence2;
            net.time4j.calendar.hindu.g gVar;
            String str;
            char c10;
            boolean z10;
            boolean z11;
            String str2;
            int i10;
            boolean z12;
            net.time4j.calendar.hindu.g gVarK;
            int index;
            boolean z13;
            int iV0;
            int index2 = parsePosition.getIndex();
            int length = charSequence.length();
            if (index2 >= length) {
                parsePosition.setErrorIndex(index2);
                return null;
            }
            j jVarF0 = d.F0(null, dVar);
            Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
            int iIntValue = ((Integer) dVar.b(ec.a.W1, 0)).intValue();
            boolean zBooleanValue = ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
            boolean zO = jVarF0.o();
            if (zO) {
                charSequence2 = charSequence;
                gVar = null;
                str = "";
                c10 = '*';
                z10 = false;
                z11 = false;
            } else {
                Map<String, String> mapO = net.time4j.format.b.d("generic", locale).o();
                boolean zBooleanValue2 = ((Boolean) dVar.b(h.f113268b, Boolean.valueOf("R".equals(mapO.get("leap-alignment"))))).booleanValue();
                char cCharValue = ((Character) dVar.b(h.f113267a, Character.valueOf(mapO.get("leap-indicator").charAt(0)))).charValue();
                str = net.time4j.format.b.d("hindu", locale).o().get("adhika");
                charSequence2 = charSequence;
                gVar = null;
                if (!zBooleanValue2 && (iV0 = d.V0(charSequence2, index2, length, zBooleanValue, str, cCharValue, locale)) != -1) {
                    z11 = zBooleanValue2;
                    c10 = cCharValue;
                    str2 = str;
                    i10 = iV0;
                    z10 = true;
                    if (i10 < length) {
                        parsePosition.setErrorIndex(index2);
                        return gVar;
                    }
                    if (iIntValue == 0) {
                        parsePosition.setIndex(i10);
                        b0 b0VarH = (b0) net.time4j.format.b.d("indian", locale).n((net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE), (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT)).d(charSequence2, parsePosition, b0.class, dVar);
                        if (b0VarH == null && zO) {
                            parsePosition.setIndex(i10);
                            parsePosition.setErrorIndex(-1);
                            b0VarH = net.time4j.calendar.hindu.g.k(((b0) net.time4j.format.b.d("hindu", locale).p("R", b0.class, new String[0]).d(charSequence2, parsePosition, b0.class, dVar)).c()).h();
                        }
                        if (b0VarH == null) {
                            parsePosition.setErrorIndex(index2);
                            return gVar;
                        }
                        gVarK = net.time4j.calendar.hindu.g.i(b0VarH);
                        z12 = zBooleanValue;
                        index = parsePosition.getIndex();
                    } else {
                        net.time4j.format.j jVar = (net.time4j.format.j) dVar.b(net.time4j.format.a.f113530l, net.time4j.format.j.ARABIC);
                        char cCharValue2 = ((Character) dVar.b(net.time4j.format.a.f113531m, Character.valueOf(jVar.j().charAt(0)))).charValue();
                        if (zO && jVar.l()) {
                            while (i10 < length && charSequence2.charAt(i10) == cCharValue2) {
                                i10++;
                            }
                        }
                        int i11 = 12;
                        int i12 = 0;
                        while (i11 >= 1 && i12 == 0) {
                            String strA = ec.b.a(jVar, cCharValue2, i11);
                            int length2 = strA.length();
                            boolean z14 = zBooleanValue;
                            int i13 = i10;
                            int i14 = 0;
                            while (true) {
                                int i15 = i13 + i14;
                                if (length > i15 && charSequence2.charAt(i15) != strA.charAt(i14)) {
                                    i10 = i13;
                                    break;
                                }
                                i14++;
                                if (i14 == length2) {
                                    i10 = i13 + length2;
                                    i12 = i11;
                                    break;
                                }
                                charSequence2 = charSequence;
                            }
                            i11--;
                            charSequence2 = charSequence;
                            zBooleanValue = z14;
                        }
                        z12 = zBooleanValue;
                        int i16 = i10;
                        if (i12 == 0) {
                            parsePosition.setErrorIndex(index2);
                            return gVar;
                        }
                        gVarK = zO ? net.time4j.calendar.hindu.g.k(i12) : net.time4j.calendar.hindu.g.j(i12);
                        index = i16;
                    }
                    if (z11) {
                        int iX0 = d.X0(charSequence, index, length, z12, str2, c10, locale);
                        if (iX0 != -1) {
                            index = iX0;
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                    }
                    if (z13) {
                        gVarK = gVarK.m();
                    }
                    parsePosition.setIndex(index);
                    return gVarK;
                }
                z10 = false;
                z11 = zBooleanValue2;
                c10 = cCharValue;
            }
            str2 = str;
            i10 = index2;
            if (i10 < length) {
            }
        }

        @Override // net.time4j.calendar.hindu.a
        public v<d> b() {
            return new a();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public d o(d dVar, net.time4j.calendar.hindu.g gVar, boolean z10) {
            if (gVar == null || (gVar.a() && dVar.f113254a.o())) {
                throw new IllegalArgumentException("Invalid month: " + gVar);
            }
            d dVarE1 = dVar.e1();
            int i10 = 0;
            while (!dVarE1.f113256c.equals(gVar)) {
                if (!dVarE1.f113256c.a() && (i10 = i10 + 1) >= 12) {
                    throw new IllegalArgumentException("Invalid month: " + gVar);
                }
                dVarE1 = dVarE1.L0();
            }
            return dVarE1.b1(dVar.f113257d);
        }

        @Override // net.time4j.calendar.hindu.a
        public v<d> c() {
            return new b();
        }

        @Override // net.time4j.engine.q
        public Class<net.time4j.calendar.hindu.g> getType() {
            return net.time4j.calendar.hindu.g.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'M';
        }

        protected Object readResolve() throws ObjectStreamException {
            return f113263b;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }
    }

    /* JADX INFO: compiled from: HinduCalendar.java */
    private static class g extends ConcurrentHashMap<String, net.time4j.calendar.hindu.c> {
        private g() {
        }

        void a(j jVar) {
            put(jVar.t(), jVar.f());
        }

        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.calendar.hindu.c get(Object obj) {
            net.time4j.calendar.hindu.c cVarF = (net.time4j.calendar.hindu.c) super.get(obj);
            if (cVarF == null) {
                String string = obj.toString();
                cVarF = j.e(string).f();
                net.time4j.calendar.hindu.c cVarPutIfAbsent = putIfAbsent(string, cVarF);
                if (cVarPutIfAbsent != null) {
                    return cVarPutIfAbsent;
                }
            }
            return cVarF;
        }

        g(a aVar) {
        }
    }

    static {
        g gVar = new g();
        for (i iVar : i.values()) {
            gVar.a(iVar.b());
        }
        gVar.a(j.f113274k);
        gVar.a(j.f113275l);
        f113252p = gVar;
        k.b bVarI = k.b.i(d.class, new e(), gVar);
        q qVar = net.time4j.calendar.d.f113148a;
        o0<Integer, d> o0Var = f113250n;
        bVarI.f(qVar, new net.time4j.calendar.service.g(gVar, o0Var));
        bVarI.f(f113246j, new c());
        bVarI.f(f113247k, new C1229d(0));
        bVarI.f(f113248l, f.f113263b);
        bVarI.f(f113249m, b.f113259b);
        bVarI.f(o0Var, new C1229d(1));
        bVarI.f(f113251o, new net.time4j.calendar.service.l(IndianCalendar.B0(), new a()));
        f113253q = bVarI.c();
    }

    d(j jVar, int i10, net.time4j.calendar.hindu.g gVar, net.time4j.calendar.hindu.e eVar, long j10) {
        if (jVar == null) {
            throw new NullPointerException("Missing variant.");
        }
        if (gVar == null) {
            throw new NullPointerException("Missing month.");
        }
        if (eVar == null) {
            throw new NullPointerException("Missing day of month.");
        }
        this.f113254a = jVar;
        this.f113255b = i10;
        this.f113256c = gVar;
        this.f113257d = eVar;
        this.f113258e = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j F0(p pVar, net.time4j.engine.d dVar) {
        if (pVar instanceof q0) {
            return j.e(((q0) pVar).t());
        }
        net.time4j.engine.c<String> cVar = net.time4j.format.a.f113538t;
        if (dVar.c(cVar)) {
            return j.e((String) dVar.a(cVar));
        }
        throw new IllegalArgumentException(q2.a("Cannot infer Hindu calendar variant: ", pVar == null ? "<attributes>" : pVar.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G0() {
        return this.f113256c.h().equals(b0.CHAITRA);
    }

    public static boolean H0(j jVar, net.time4j.calendar.hindu.f fVar, int i10, net.time4j.calendar.hindu.g gVar, net.time4j.calendar.hindu.e eVar) {
        net.time4j.calendar.hindu.c cVarF = jVar.v(fVar).f();
        int iC = net.time4j.calendar.hindu.f.KALI_YUGA.c(fVar, i10);
        if (!jVar.p()) {
            iC--;
        }
        if (iC < 0) {
            return false;
        }
        if (jVar.m() || iC >= 1200) {
            return cVarF.m(iC, gVar, eVar);
        }
        return false;
    }

    public static d P0(j jVar) {
        return Q0(jVar, f113253q.p());
    }

    public static d Q0(j jVar, g0 g0Var) {
        return (d) w0.g().d(f113253q, jVar, g0Var).k();
    }

    public static d R0(j jVar, net.time4j.calendar.hindu.f fVar, int i10, net.time4j.calendar.hindu.g gVar, net.time4j.calendar.hindu.e eVar) {
        net.time4j.calendar.hindu.c cVarF = jVar.v(fVar).f();
        int iC = net.time4j.calendar.hindu.f.KALI_YUGA.c(fVar, i10);
        if (!jVar.p()) {
            iC--;
        }
        if (iC < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Kali yuga year must not be smaller than 0: ", iC));
        }
        if (!jVar.m() && iC < 1200) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Year out of range in modern Hindu calendar: ", iC));
        }
        if (cVarF.m(iC, gVar, eVar)) {
            return cVarF.i(iC, gVar, eVar);
        }
        throw new IllegalArgumentException("Invalid values: " + jVar + "[" + fVar + "/" + i10 + "/" + gVar + "/" + eVar + "]");
    }

    public static d S0(int i10, net.time4j.calendar.hindu.g gVar, int i11) {
        if (i11 > 30) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Day-of-month out of range: ", i11));
        }
        return R0(j.f113275l, net.time4j.calendar.hindu.f.KALI_YUGA, i10, gVar, net.time4j.calendar.hindu.e.e(i11));
    }

    public static d T0(int i10, int i11, int i12) {
        if (i12 > 31) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Day-of-month out of range: ", i12));
        }
        return R0(j.f113274k, net.time4j.calendar.hindu.f.KALI_YUGA, i10, net.time4j.calendar.hindu.g.k(i11), net.time4j.calendar.hindu.e.e(i12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int V0(CharSequence charSequence, int i10, int i11, boolean z10, String str, char c10, Locale locale) {
        boolean z11;
        int length = str.length() + i10;
        if (length < i11) {
            String string = charSequence.subSequence(i10, length).toString();
            if (z10) {
                str = str.toUpperCase(locale);
                string = string.toUpperCase(locale);
            }
            if (str.equals(string)) {
                z11 = true;
                if (length < i11 && charSequence.charAt(length) == ' ') {
                    length++;
                }
            } else {
                z11 = false;
                length = i10;
            }
        }
        return !z11 ? W0(charSequence, i10, z10, c10) : length;
    }

    private static int W0(CharSequence charSequence, int i10, boolean z10, char c10) {
        char cCharAt = charSequence.charAt(i10);
        if (z10) {
            cCharAt = Character.toUpperCase(cCharAt);
            c10 = Character.toUpperCase(c10);
        }
        if (cCharAt == c10) {
            return i10 + 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int X0(CharSequence charSequence, int i10, int i11, boolean z10, String str, char c10, Locale locale) {
        int i12;
        boolean z11;
        int length = str.length() + i10;
        if (length >= i11 || charSequence.charAt(i10) != ' ') {
            i12 = i10;
        } else {
            i12 = i10 + 1;
            length++;
        }
        if (length < i11) {
            String string = charSequence.subSequence(i12, length).toString();
            if (z10) {
                str = str.toUpperCase(locale);
                string = string.toUpperCase(locale);
            }
            if (str.equals(string)) {
                z11 = true;
            } else {
                z11 = false;
                length = i12;
            }
        }
        return !z11 ? W0(charSequence, i10, z10, c10) : length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d b1(net.time4j.calendar.hindu.e eVar) {
        net.time4j.calendar.hindu.c cVarF = this.f113254a.f();
        boolean zN = this.f113254a.n();
        boolean z10 = zN && G0() && e1().f113256c.equals(this.f113256c);
        int i10 = 5;
        net.time4j.calendar.hindu.e eVarE = eVar;
        while (true) {
            int iV0 = v0(z10, eVarE);
            if (!cVarF.l(iV0, this.f113256c, eVarE)) {
                return cVarF.i(iV0, this.f113256c, eVarE);
            }
            if (eVarE.c() == (zN ? 16 : 1) && !eVarE.a()) {
                return c1();
            }
            if (i10 == 0) {
                if (cVarF.k(iV0, this.f113256c)) {
                    StringBuilder sbA = o3.a("Kshaia (lost) month is never valid: kali-yuga-year=", iV0, ", month=");
                    sbA.append(this.f113256c);
                    throw new IllegalArgumentException(sbA.toString());
                }
                throw new IllegalArgumentException("No valid day found for: " + this + " => (desired day=" + eVar + ")");
            }
            if (eVarE.a()) {
                eVarE = net.time4j.calendar.hindu.e.e(eVarE.c());
            } else {
                int iC = eVarE.c() - 1;
                if (zN && iC == 0) {
                    iC = 30;
                }
                eVarE = net.time4j.calendar.hindu.e.e(iC);
                if (this.f113254a.l()) {
                    eVarE = eVarE.f();
                }
            }
            i10--;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d d1(int i10) {
        int iC = this.f113257d.c();
        if (this.f113254a.n()) {
            iC = iC >= 16 ? iC - 15 : iC + 15;
        }
        return this.f113254a.f().j(((Math.round(((double) i10) * (this.f113254a.o() ? 30.4d : 29.5d)) + this.f113258e) + 15) - ((long) iC));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d f1(int i10) {
        return (d) H(f113247k, l() + i10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v0(boolean z10, net.time4j.calendar.hindu.e eVar) {
        if (z10) {
            if (this.f113257d.c() >= 16 && eVar.c() < 16) {
                return this.f113255b + 1;
            }
            if (this.f113257d.c() < 16 && eVar.c() >= 16) {
                return this.f113255b - 1;
            }
        }
        return this.f113255b;
    }

    private Object writeReplace() {
        return new SPX(this, 20);
    }

    public static net.time4j.engine.k<d> x0() {
        return f113253q;
    }

    @Override // net.time4j.engine.r
    protected r A() {
        return this;
    }

    public g1 A0() {
        return g1.k(net.time4j.base.c.d(this.f113258e + 5, 7) + 1);
    }

    public int B0() {
        return (int) ((this.f113258e - e1().f113258e) + 1);
    }

    public net.time4j.calendar.hindu.f C0() {
        net.time4j.calendar.hindu.f fVarG = this.f113254a.g();
        net.time4j.calendar.hindu.f fVar = net.time4j.calendar.hindu.f.KALI_YUGA;
        return fVarG.c(fVar, this.f113255b) < 0 ? fVar : fVarG;
    }

    int D0() {
        return this.f113255b;
    }

    public net.time4j.calendar.hindu.g E0() {
        return this.f113256c;
    }

    public int I0() {
        return (int) (d1(1).c1().f113258e - c1().f113258e);
    }

    public int J0() {
        return ((Integer) p(f113250n)).intValue();
    }

    public d K0() {
        return this.f113254a.f().f(this.f113258e + 1);
    }

    public d L0() {
        d dVarB1 = d1(1).b1(this.f113257d);
        if (dVarB1.f113258e <= this.f113254a.f().e()) {
            return dVarB1;
        }
        throw new IllegalArgumentException("Hindu date out of range");
    }

    @Override // net.time4j.engine.m
    protected l<d> M() {
        return this.f113254a.f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m
    /* JADX INFO: renamed from: N */
    public net.time4j.engine.k<d> z() {
        return f113253q;
    }

    public d O0() {
        return f1(1);
    }

    public d Y0() {
        return this.f113254a.f().f(this.f113258e - 1);
    }

    public d Z0() {
        d dVarB1 = d1(-1).b1(this.f113257d);
        if (dVarB1.f113258e >= this.f113254a.f().g()) {
            return dVarB1;
        }
        throw new IllegalArgumentException("Hindu date out of range");
    }

    public d a1() {
        return f1(-1);
    }

    d c1() {
        net.time4j.calendar.hindu.e eVarE = net.time4j.calendar.hindu.e.e(1);
        net.time4j.calendar.hindu.c cVarF = this.f113254a.f();
        int i10 = this.f113255b;
        if (this.f113254a.l()) {
            int i11 = 3;
            if (this.f113254a.n()) {
                net.time4j.calendar.hindu.e eVarE2 = net.time4j.calendar.hindu.e.e(16);
                if (G0() && this.f113257d.c() < 16) {
                    if (this.f113256c.equals(e1().f113256c)) {
                        i10--;
                    }
                }
                eVarE = eVarE2;
            }
            while (cVarF.l(i10, this.f113256c, eVarE)) {
                if (i11 == 0) {
                    throw new IllegalArgumentException("Cannot determine first day of month: " + this);
                }
                eVarE = eVarE.a() ? net.time4j.calendar.hindu.e.e(eVarE.c() + 1) : eVarE.f();
                i11--;
            }
        }
        return cVarF.i(i10, this.f113256c, eVarE);
    }

    @Override // net.time4j.engine.m, net.time4j.engine.h
    public long d() {
        return this.f113258e;
    }

    d e1() {
        if (this.f113254a.n()) {
            return this.f113254a.f().j(this.f113254a.r().i(this.f113255b, net.time4j.calendar.hindu.g.j(1), net.time4j.calendar.hindu.e.e(15)).e1().f113258e);
        }
        net.time4j.calendar.hindu.g gVarK = this.f113254a.o() ? net.time4j.calendar.hindu.g.k(1) : net.time4j.calendar.hindu.g.j(this.f113254a.h());
        net.time4j.calendar.hindu.c cVarF = this.f113254a.f();
        d dVarI = cVarF.i(this.f113255b, gVarK, net.time4j.calendar.hindu.e.e(15));
        if (this.f113254a.l()) {
            d dVarJ = cVarF.j(dVarI.f113258e - 30);
            if (dVarJ.f113256c.a() && dVarJ.f113255b == this.f113255b) {
                dVarI = dVarJ;
            }
        }
        return dVarI.c1();
    }

    @Override // net.time4j.engine.m
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f113254a.equals(dVar.f113254a) && this.f113255b == dVar.f113255b && this.f113256c.equals(dVar.f113256c) && this.f113257d.equals(dVar.f113257d) && this.f113258e == dVar.f113258e) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.m
    public int hashCode() {
        return (this.f113257d.hashCode() * 37) + (this.f113256c.hashCode() * 31) + (this.f113255b * 17) + (this.f113254a.hashCode() * 7);
    }

    public int l() {
        int iC = C0().c(net.time4j.calendar.hindu.f.KALI_YUGA, this.f113255b);
        return !this.f113254a.p() ? iC + 1 : iC;
    }

    @Override // net.time4j.engine.q0
    public String t() {
        return this.f113254a.t();
    }

    public net.time4j.u<d> t0(m0 m0Var) {
        return net.time4j.u.e(this, m0Var);
    }

    @Override // net.time4j.engine.m
    public String toString() {
        return "[" + this.f113254a + ",era=" + C0() + ",year-of-era=" + l() + ",month=" + this.f113256c + ",day-of-month=" + this.f113257d + ']';
    }

    public net.time4j.u<d> u0(int i10, int i11) {
        return net.time4j.u.e(this, m0.g1(i10, i11));
    }

    protected d y0() {
        return this;
    }

    @Override // net.time4j.engine.m, net.time4j.engine.r
    protected x z() {
        return f113253q;
    }

    public net.time4j.calendar.hindu.e z0() {
        return this.f113257d;
    }
}