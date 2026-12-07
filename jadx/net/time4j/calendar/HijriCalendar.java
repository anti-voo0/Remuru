package net.time4j.calendar;

import androidx.camera.camera2.internal.i1;
import androidx.camera.camera2.internal.q2;
import androidx.compose.foundation.layout.bc;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.time4j.calendar.d;
import net.time4j.calendar.r0;
import net.time4j.calendar.z;
import net.time4j.engine.ChronoException;
import net.time4j.engine.k;
import net.time4j.g1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("islamic")
public final class HijriCalendar extends net.time4j.engine.m<HijriCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112764e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112765f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112766g = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, HijriCalendar> f112770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, HijriCalendar> f112771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, HijriCalendar> f112772m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final r0<HijriCalendar> f112773n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<HijriCalendar> f112774o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Map<String, o<HijriCalendar>> f112778s;
    private static final long serialVersionUID = 4666707700222367373L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final net.time4j.engine.k<HijriCalendar> f112779t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o0<g1, HijriCalendar> f112780u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o0<Integer, HijriCalendar> f112781v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final o0<Integer, HijriCalendar> f112782w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final o0<Integer, HijriCalendar> f112783x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final o0<Integer, HijriCalendar> f112784y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient String f112788d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f112775p = "islamic-umalqura";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    public static final String f112776q = "islamic-icu4j";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f112777r = "islamic-diyanet";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<y> f112767h = new net.time4j.calendar.service.i("ERA", HijriCalendar.class, y.class, 'G');

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, HijriCalendar> f112768i = new net.time4j.calendar.service.j("YEAR_OF_ERA", HijriCalendar.class, Integer.MIN_VALUE, Integer.MAX_VALUE, 'y', new z.a(-12), new z.a(12));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<z, HijriCalendar> f112769j = new net.time4j.calendar.service.i("MONTH_OF_YEAR", HijriCalendar.class, z.class, 'M', new z.a(-1), new z.a(1));

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112789b = 1;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112790a;

        public SPX() {
        }

        private HijriCalendar a(ObjectInput objectInput) throws IOException {
            String utf = objectInput.readUTF();
            String utf2 = objectInput.readUTF();
            if (HijriCalendar.x0(utf).equals(utf2)) {
                return HijriCalendar.H0(utf, objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            }
            throw new InvalidObjectException(androidx.camera.core.impl.utils.m.a("Hijri calendar object with different data version not supported: ", utf, "/", utf2));
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            HijriCalendar hijriCalendar = (HijriCalendar) this.f112790a;
            objectOutput.writeUTF(hijriCalendar.t());
            objectOutput.writeUTF(HijriCalendar.x0(hijriCalendar.t()));
            objectOutput.writeInt(hijriCalendar.l());
            objectOutput.writeByte(hijriCalendar.v0().c());
            objectOutput.writeByte(hijriCalendar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112790a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 1) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112790a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(1);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112790a = obj;
        }
    }

    static class a implements net.time4j.engine.t<HijriCalendar, net.time4j.engine.l<HijriCalendar>> {
        a() {
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.l<HijriCalendar> apply(HijriCalendar hijriCalendar) {
            return hijriCalendar.z().A(hijriCalendar.t());
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112791a;

        static {
            int[] iArr = new int[g.values().length];
            f112791a = iArr;
            try {
                iArr[g.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112791a[g.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112791a[g.WEEKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112791a[g.DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class c implements net.time4j.engine.a0<HijriCalendar, y> {
        private c() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HijriCalendar hijriCalendar) {
            return HijriCalendar.f112768i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HijriCalendar hijriCalendar) {
            return HijriCalendar.f112768i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public y u(HijriCalendar hijriCalendar) {
            return y.ANNO_HEGIRAE;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public y v(HijriCalendar hijriCalendar) {
            return y.ANNO_HEGIRAE;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public y p(HijriCalendar hijriCalendar) {
            return y.ANNO_HEGIRAE;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HijriCalendar hijriCalendar, y yVar) {
            return yVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HijriCalendar o(HijriCalendar hijriCalendar, y yVar, boolean z10) {
            if (yVar != null) {
                return hijriCalendar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        c(a aVar) {
        }
    }

    private static class d implements net.time4j.engine.a0<HijriCalendar, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112792a;

        d(int i10) {
            this.f112792a = i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HijriCalendar hijriCalendar) {
            if (this.f112792a == 0) {
                return HijriCalendar.f112769j;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HijriCalendar hijriCalendar) {
            if (this.f112792a == 0) {
                return HijriCalendar.f112769j;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer u(HijriCalendar hijriCalendar) {
            o<HijriCalendar> oVarJ0 = hijriCalendar.j0();
            int i10 = this.f112792a;
            if (i10 == 0) {
                return Integer.valueOf(oVarJ0.f(oVarJ0.e()).f112785a);
            }
            if (i10 == 2) {
                return Integer.valueOf(oVarJ0.c(y.ANNO_HEGIRAE, hijriCalendar.f112785a, hijriCalendar.f112786b));
            }
            if (i10 == 3) {
                return Integer.valueOf(oVarJ0.h(y.ANNO_HEGIRAE, hijriCalendar.f112785a));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112792a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer v(HijriCalendar hijriCalendar) {
            int i10 = this.f112792a;
            if (i10 == 0) {
                o<HijriCalendar> oVarJ0 = hijriCalendar.j0();
                return Integer.valueOf(oVarJ0.f(oVarJ0.g()).f112785a);
            }
            if (i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112792a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(HijriCalendar hijriCalendar) {
            int i10 = this.f112792a;
            if (i10 == 0) {
                return Integer.valueOf(hijriCalendar.f112785a);
            }
            if (i10 == 2) {
                return Integer.valueOf(hijriCalendar.f112787c);
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112792a);
            }
            o<HijriCalendar> oVarJ0 = hijriCalendar.j0();
            int iC = 0;
            for (int i11 = 1; i11 < hijriCalendar.f112786b; i11++) {
                iC += oVarJ0.c(y.ANNO_HEGIRAE, hijriCalendar.f112785a, i11);
            }
            return Integer.valueOf(iC + hijriCalendar.f112787c);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HijriCalendar hijriCalendar, Integer num) {
            if (num == null) {
                return false;
            }
            return v(hijriCalendar).compareTo(num) <= 0 && u(hijriCalendar).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HijriCalendar o(HijriCalendar hijriCalendar, Integer num, boolean z10) {
            if (!l(hijriCalendar, num)) {
                throw new IllegalArgumentException("Out of range: " + num);
            }
            int i10 = this.f112792a;
            if (i10 == 0) {
                o<HijriCalendar> oVarJ0 = hijriCalendar.j0();
                int iIntValue = num.intValue();
                return HijriCalendar.H0(hijriCalendar.t(), iIntValue, hijriCalendar.f112786b, Math.min(hijriCalendar.f112787c, oVarJ0.c(y.ANNO_HEGIRAE, iIntValue, hijriCalendar.f112786b)));
            }
            if (i10 == 2) {
                return new HijriCalendar(hijriCalendar.f112785a, hijriCalendar.f112786b, num.intValue(), hijriCalendar.t(), null);
            }
            if (i10 == 3) {
                return hijriCalendar.S(net.time4j.engine.i.i(num.intValue() - p(hijriCalendar).intValue()));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112792a);
        }
    }

    private static class e implements net.time4j.engine.u<HijriCalendar> {
        private e() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HijriCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.k kVarG;
            String str = (String) dVar.b(net.time4j.format.a.f113538t, "");
            if (str.isEmpty()) {
                return null;
            }
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                kVarG = (net.time4j.tz.k) dVar.a(cVar);
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                kVarG = net.time4j.tz.l.e0().G();
            }
            return (HijriCalendar) net.time4j.d0.B0(eVar.a()).h1(HijriCalendar.f112779t, str, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public HijriCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            String str = (String) dVar.b(net.time4j.format.a.f113538t, "");
            if (str.isEmpty()) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Hijri calendar variant.");
                return null;
            }
            o oVar = (o) HijriCalendar.f112778s.get(str);
            if (oVar == null) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Unknown Hijri calendar variant: ".concat(str));
                return null;
            }
            int iS = rVar.s(HijriCalendar.f112768i);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing islamic year.");
                return null;
            }
            o0<z, HijriCalendar> o0Var = HijriCalendar.f112769j;
            if (rVar.o(o0Var)) {
                int iC = ((z) rVar.v(o0Var)).c();
                int iS2 = rVar.s(HijriCalendar.f112770k);
                if (iS2 != Integer.MIN_VALUE) {
                    if (oVar.d(y.ANNO_HEGIRAE, iS, iC, iS2)) {
                        return HijriCalendar.H0(str, iS, iC, iS2);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Hijri date.");
                    return null;
                }
            } else {
                int iS3 = rVar.s(HijriCalendar.f112771l);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i10 = 1;
                        int i11 = 0;
                        while (i10 <= 12) {
                            int iC2 = oVar.c(y.ANNO_HEGIRAE, iS, i10) + i11;
                            if (iS3 <= iC2) {
                                return HijriCalendar.H0(str, iS, i10, iS3 - i11);
                            }
                            i10++;
                            i11 = iC2;
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Hijri date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(HijriCalendar hijriCalendar, net.time4j.engine.d dVar) {
            return hijriCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return HijriCalendar.G0(w.WEST_ISLAMIC_CIVIL, net.time4j.engine.g0.f113460a).l() + 20;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113461b;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("islamic", zVar, locale);
        }

        e(a aVar) {
        }
    }

    private static class f implements net.time4j.engine.a0<HijriCalendar, z> {
        private f() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HijriCalendar hijriCalendar) {
            return HijriCalendar.f112770k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HijriCalendar hijriCalendar) {
            return HijriCalendar.f112770k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public z u(HijriCalendar hijriCalendar) {
            return z.DHU_AL_HIJJAH;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public z v(HijriCalendar hijriCalendar) {
            return z.MUHARRAM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public z p(HijriCalendar hijriCalendar) {
            return hijriCalendar.v0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HijriCalendar hijriCalendar, z zVar) {
            return zVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HijriCalendar o(HijriCalendar hijriCalendar, z zVar, boolean z10) {
            if (zVar == null) {
                throw new IllegalArgumentException("Missing month.");
            }
            int iC = zVar.c();
            return new HijriCalendar(hijriCalendar.f112785a, iC, Math.min(hijriCalendar.f112787c, hijriCalendar.j0().c(y.ANNO_HEGIRAE, hijriCalendar.f112785a, iC)), hijriCalendar.t(), null);
        }

        f(a aVar) {
        }
    }

    public enum g implements net.time4j.engine.w {
        YEARS(3.061728E7d),
        MONTHS(2551440.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        g(double d10) {
            this.length = d10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        HijriCalendar a(HijriCalendar hijriCalendar, int i10) {
            int i11 = b.f112791a[ordinal()];
            if (i11 == 1) {
                return (HijriCalendar) hijriCalendar.H(HijriCalendar.f112768i, net.time4j.base.c.e(hijriCalendar.l(), i10));
            }
            if (i11 != 2) {
                if (i11 == 3) {
                    return DAYS.a(hijriCalendar, net.time4j.base.c.h(i10, 7));
                }
                if (i11 == 4) {
                    return hijriCalendar.S(net.time4j.engine.i.i(i10));
                }
                throw new UnsupportedOperationException(name());
            }
            int iE = net.time4j.base.c.e((hijriCalendar.f112786b - 1) + (hijriCalendar.f112785a * 12), i10);
            int iA = net.time4j.base.c.a(iE, 12);
            int iC = net.time4j.base.c.c(iE, 12) + 1;
            return HijriCalendar.H0(hijriCalendar.t(), iA, iC, Math.min(hijriCalendar.f112787c, hijriCalendar.j0().c(y.ANNO_HEGIRAE, iA, iC)));
        }

        public int b(HijriCalendar hijriCalendar, HijriCalendar hijriCalendar2, String str) {
            int i10 = b.f112791a[ordinal()];
            if (i10 == 1) {
                return MONTHS.b(hijriCalendar, hijriCalendar2, str) / 12;
            }
            if (i10 == 2) {
                HijriCalendar hijriCalendarX = hijriCalendar.X(str);
                HijriCalendar hijriCalendarX2 = hijriCalendar2.X(str);
                int i11 = (((hijriCalendarX2.f112786b - 1) + (hijriCalendarX2.f112785a * 12)) - (hijriCalendarX.f112785a * 12)) - (hijriCalendarX.f112786b - 1);
                return (i11 <= 0 || hijriCalendarX2.f112787c >= hijriCalendarX.f112787c) ? (i11 >= 0 || hijriCalendarX2.f112787c <= hijriCalendarX.f112787c) ? i11 : i11 + 1 : i11 - 1;
            }
            if (i10 == 3) {
                return DAYS.b(hijriCalendar, hijriCalendar2, str) / 7;
            }
            if (i10 == 4) {
                return (int) net.time4j.engine.i.b(hijriCalendar, hijriCalendar2).d();
            }
            throw new UnsupportedOperationException(name());
        }

        public int c(HijriCalendar hijriCalendar, HijriCalendar hijriCalendar2, net.time4j.engine.q0 q0Var) {
            return b(hijriCalendar, hijriCalendar2, q0Var.t());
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

    private static class h extends ConcurrentHashMap<String, o<HijriCalendar>> {
        private h() {
        }

        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o<HijriCalendar> get(Object obj) {
            o<HijriCalendar> oVar;
            o<HijriCalendar> bVar = (o) super.get(obj);
            if (bVar != null) {
                return bVar;
            }
            String string = obj.toString();
            if (obj.equals("islamic-umalqura")) {
                oVar = net.time4j.calendar.b.f113099j;
            } else {
                v vVarA = v.a(string);
                String strB = vVarA.b();
                w[] wVarArrValues = w.values();
                int length = wVarArrValues.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    w wVar = wVarArrValues[i10];
                    if (wVar.t().equals(strB)) {
                        bVar = wVar.g(vVarA.c());
                        break;
                    }
                    i10++;
                }
                if (bVar == null) {
                    try {
                        bVar = new net.time4j.calendar.b(string);
                    } catch (IOException | ChronoException unused) {
                        return null;
                    }
                }
                oVar = bVar;
            }
            o<HijriCalendar> oVarPutIfAbsent = putIfAbsent(string, oVar);
            return oVarPutIfAbsent != null ? oVarPutIfAbsent : oVar;
        }

        h(a aVar) {
        }
    }

    static {
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("DAY_OF_MONTH", HijriCalendar.class, 1, 30, 'd');
        f112770k = jVar;
        f112771l = new net.time4j.calendar.service.j("DAY_OF_YEAR", HijriCalendar.class, 1, 355, 'D');
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(HijriCalendar.class, t0());
        f112772m = kVar;
        r0<HijriCalendar> r0Var = new r0<>(HijriCalendar.class, jVar, kVar);
        f112773n = r0Var;
        f112774o = r0Var;
        h hVar = new h();
        hVar.put("islamic-umalqura", net.time4j.calendar.b.f113099j);
        for (w wVar : w.values()) {
            hVar.put(wVar.t(), wVar.g(0));
        }
        f112778s = hVar;
        k.b bVarI = k.b.i(HijriCalendar.class, new e(), hVar);
        bVarI.f(f112767h, new c());
        bVarI.f(f112768i, new d(0));
        bVarI.f(f112769j, new f());
        net.time4j.engine.q<Integer> qVar = net.time4j.calendar.d.f113148a;
        o0<Integer, HijriCalendar> o0Var = f112771l;
        bVarI.f(qVar, new l0(hVar, o0Var));
        o0<Integer, HijriCalendar> o0Var2 = f112770k;
        bVarI.f(o0Var2, new d(2));
        bVarI.f(o0Var, new d(3));
        bVarI.f(f112772m, new s0(t0(), new a()));
        r0<HijriCalendar> r0Var2 = f112773n;
        bVarI.f(r0Var2, new r0.a(r0Var2));
        bVarI.g(new d.h(HijriCalendar.class, o0Var2, o0Var, t0()));
        net.time4j.engine.k<HijriCalendar> kVarC = bVarI.c();
        f112779t = kVarC;
        f112780u = net.time4j.calendar.d.i(kVarC, t0());
        f112781v = net.time4j.calendar.d.k(kVarC, t0());
        f112782w = net.time4j.calendar.d.j(kVarC, t0());
        f112783x = net.time4j.calendar.d.d(kVarC, t0());
        f112784y = net.time4j.calendar.d.c(kVarC, t0());
    }

    /* synthetic */ HijriCalendar(int i10, int i11, int i12, String str, a aVar) {
        this(i10, i11, i12, str);
    }

    public static HijriCalendar F0(String str, net.time4j.engine.g0 g0Var) {
        return (HijriCalendar) w0.g().c(f112779t, str, g0Var).k();
    }

    public static HijriCalendar G0(net.time4j.engine.q0 q0Var, net.time4j.engine.g0 g0Var) {
        return (HijriCalendar) w0.g().d(f112779t, q0Var, g0Var).k();
    }

    public static HijriCalendar H0(String str, int i10, int i11, int i12) {
        if (k0(str).d(y.ANNO_HEGIRAE, i10, i11, i12)) {
            return new HijriCalendar(i10, i11, i12, str);
        }
        StringBuilder sbA = i1.a("Invalid hijri date: year=", i10, ", month=", i11, ", day=");
        sbA.append(i12);
        throw new IllegalArgumentException(sbA.toString());
    }

    public static HijriCalendar I0(String str, int i10, z zVar, int i11) {
        return H0(str, i10, zVar.c(), i11);
    }

    public static HijriCalendar J0(net.time4j.engine.q0 q0Var, int i10, int i11, int i12) {
        return H0(q0Var.t(), i10, i11, i12);
    }

    public static HijriCalendar K0(net.time4j.engine.q0 q0Var, int i10, z zVar, int i11) {
        return H0(q0Var.t(), i10, zVar.c(), i11);
    }

    public static HijriCalendar L0(int i10, int i11, int i12) {
        return H0("islamic-umalqura", i10, i11, i12);
    }

    public static HijriCalendar O0(int i10, z zVar, int i11) {
        return H0("islamic-umalqura", i10, zVar.c(), i11);
    }

    public static void Q0(x xVar) {
        String str = "islamic-" + xVar.name();
        xVar.prepare();
        try {
            f112778s.put(str, new net.time4j.calendar.b(xVar));
        } catch (RuntimeException e10) {
            throw new IllegalArgumentException("Invalid Hijri data.", e10);
        }
    }

    public static net.time4j.engine.k<HijriCalendar> i0() {
        return f112779t;
    }

    private static o<HijriCalendar> k0(String str) {
        o<HijriCalendar> oVar = f112778s.get(str);
        if (oVar != null) {
            return oVar;
        }
        throw new ChronoException(q2.a("Unsupported calendar variant: ", str));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    public static net.time4j.i1 t0() {
        return net.time4j.i1.m(g1.SUNDAY, 1, g1.FRIDAY, g1.SATURDAY);
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static String x0(String str) {
        o<HijriCalendar> oVarK0 = k0(str);
        return oVarK0 instanceof net.time4j.calendar.b ? ((net.time4j.calendar.b) net.time4j.calendar.b.class.cast(oVarK0)).i() : "";
    }

    public static boolean y0(String str, int i10, int i11, int i12) {
        o<HijriCalendar> oVar = f112778s.get(str);
        return oVar != null && oVar.d(y.ANNO_HEGIRAE, i10, i11, i12);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public int A0() {
        try {
            return k0(this.f112788d).h(y.ANNO_HEGIRAE, this.f112785a);
        } catch (IllegalArgumentException e10) {
            throw new ChronoException(e10.getMessage(), (Throwable) e10);
        }
    }

    public HijriCalendar B0(int i10, g gVar) {
        return P0(net.time4j.base.c.j(i10), gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HijriCalendar C0() {
        return (HijriCalendar) K(f112770k.m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HijriCalendar D0() {
        return (HijriCalendar) K(f112769j.m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HijriCalendar E0() {
        return (HijriCalendar) K(f112768i.m());
    }

    @Override // net.time4j.engine.m
    protected net.time4j.engine.l M() {
        return k0(this.f112788d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m
    /* JADX INFO: renamed from: N */
    public net.time4j.engine.k<HijriCalendar> z() {
        return f112779t;
    }

    public HijriCalendar P0(int i10, g gVar) {
        try {
            return gVar.a(this, i10);
        } catch (IllegalArgumentException e10) {
            ArithmeticException arithmeticException = new ArithmeticException(e10.getMessage());
            arithmeticException.initCause(e10);
            throw arithmeticException;
        }
    }

    @Override // net.time4j.engine.m
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HijriCalendar) {
            HijriCalendar hijriCalendar = (HijriCalendar) obj;
            if (this.f112787c == hijriCalendar.f112787c && this.f112786b == hijriCalendar.f112786b && this.f112785a == hijriCalendar.f112785a && this.f112788d.equals(hijriCalendar.f112788d)) {
                return true;
            }
        }
        return false;
    }

    public net.time4j.u<HijriCalendar> g0(net.time4j.m0 m0Var) {
        return net.time4j.u.e(this, m0Var);
    }

    public net.time4j.u<HijriCalendar> h0(int i10, int i11) {
        return net.time4j.u.e(this, net.time4j.m0.g1(i10, i11));
    }

    @Override // net.time4j.engine.m
    public int hashCode() {
        return ((this.f112785a * 37) + ((this.f112786b * 31) + (this.f112787c * 17))) ^ this.f112788d.hashCode();
    }

    protected o<HijriCalendar> j0() {
        return k0(this.f112788d);
    }

    public int l() {
        return this.f112785a;
    }

    protected HijriCalendar q0() {
        return this;
    }

    public g1 r0() {
        return g1.k(net.time4j.base.c.d(k0(this.f112788d).a(this) + 5, 7) + 1);
    }

    public int s0() {
        return ((Integer) v(f112771l)).intValue();
    }

    @Override // net.time4j.engine.q0
    public String t() {
        return this.f112788d;
    }

    @Override // net.time4j.engine.m
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "AH-");
        String strValueOf = String.valueOf(this.f112785a);
        for (int length = strValueOf.length(); length < 4; length++) {
            sbA.append('0');
        }
        sbA.append(strValueOf);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112786b < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112786b);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112787c < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112787c);
        sbA.append('[');
        return bc.a(sbA, this.f112788d, ']');
    }

    public y u0() {
        return y.ANNO_HEGIRAE;
    }

    public z v0() {
        return z.e(this.f112786b);
    }

    public int w() {
        return this.f112787c;
    }

    @Override // net.time4j.engine.m, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112779t;
    }

    public int z0() {
        return k0(this.f112788d).c(y.ANNO_HEGIRAE, this.f112785a, this.f112786b);
    }

    private HijriCalendar(int i10, int i11, int i12, String str) {
        this.f112785a = i10;
        this.f112786b = i11;
        this.f112787c = i12;
        this.f112788d = str;
    }
}