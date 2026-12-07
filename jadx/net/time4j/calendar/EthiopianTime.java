package net.time4j.calendar;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import net.time4j.c1;
import net.time4j.engine.j0;
import net.time4j.m1;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("ethiopic")
public final class EthiopianTime extends net.time4j.engine.m0<i, EthiopianTime> implements net.time4j.engine.i0<EthiopianTime>, net.time4j.format.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112691d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112692e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112693f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112694g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final net.time4j.engine.q<net.time4j.m0> f112695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "a")
    public static final net.time4j.engine.q<net.time4j.c0> f112696i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(format = "h")
    public static final net.time4j.engine.q<Integer> f112697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "H")
    public static final net.time4j.engine.q<Integer> f112698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "m")
    public static final net.time4j.engine.q<Integer> f112699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "s")
    public static final net.time4j.engine.q<Integer> f112700m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final EthiopianTime f112701n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final EthiopianTime f112702o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final net.time4j.engine.j0<i, EthiopianTime> f112703p;
    private static final long serialVersionUID = 3576122091324773241L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112706c;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112707b = 5;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112708a;

        public SPX() {
        }

        private EthiopianTime a(ObjectInput objectInput) throws IOException {
            int i10 = objectInput.readInt();
            int i11 = i10 % 60;
            int i12 = i10 / 60;
            return EthiopianTime.d0(net.time4j.m0.h1(i12 / 60, i12 % 60, i11));
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            EthiopianTime ethiopianTime = (EthiopianTime) this.f112708a;
            objectOutput.writeInt(ethiopianTime.q() + (ethiopianTime.c() * 60) + (((Integer) ethiopianTime.v(EthiopianTime.f112698k)).intValue() * 3600));
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112708a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 5) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112708a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(5);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112708a = obj;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112709a;

        static {
            int[] iArr = new int[i.values().length];
            f112709a = iArr;
            try {
                iArr[i.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112709a[i.MINUTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112709a[i.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class b implements net.time4j.engine.o0<EthiopianTime> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f112710a;

        /* synthetic */ b(i iVar, a aVar) {
            this(iVar);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public EthiopianTime b(EthiopianTime ethiopianTime, long j10) {
            long jF;
            if (j10 == 0) {
                return ethiopianTime;
            }
            int iD = ethiopianTime.f112705b;
            int iD2 = ethiopianTime.f112706c;
            int i10 = a.f112709a[this.f112710a.ordinal()];
            if (i10 == 1) {
                jF = net.time4j.base.c.f(ethiopianTime.f112704a, j10);
            } else if (i10 == 2) {
                long jF2 = net.time4j.base.c.f(ethiopianTime.f112705b, j10);
                jF = net.time4j.base.c.f(ethiopianTime.f112704a, net.time4j.base.c.b(jF2, 60));
                iD = net.time4j.base.c.d(jF2, 60);
            } else {
                if (i10 != 3) {
                    throw new UnsupportedOperationException(this.f112710a.name());
                }
                long jF3 = net.time4j.base.c.f(ethiopianTime.f112706c, j10);
                long jF4 = net.time4j.base.c.f(ethiopianTime.f112705b, net.time4j.base.c.b(jF3, 60));
                jF = net.time4j.base.c.f(ethiopianTime.f112704a, net.time4j.base.c.b(jF4, 60));
                iD = net.time4j.base.c.d(jF4, 60);
                iD2 = net.time4j.base.c.d(jF3, 60);
            }
            return new EthiopianTime(net.time4j.base.c.d(jF, 24), iD, iD2, null);
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(EthiopianTime ethiopianTime, EthiopianTime ethiopianTime2) {
            long j10;
            long jG0 = ethiopianTime2.g0() - ethiopianTime.g0();
            int i10 = a.f112709a[this.f112710a.ordinal()];
            if (i10 == 1) {
                j10 = 3600;
            } else if (i10 == 2) {
                j10 = 60;
            } else {
                if (i10 != 3) {
                    throw new UnsupportedOperationException(this.f112710a.name());
                }
                j10 = 1;
            }
            return jG0 / j10;
        }

        private b(i iVar) {
            this.f112710a = iVar;
        }
    }

    private static class c extends net.time4j.format.d<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final c f112711b = new c();
        private static final long serialVersionUID = -2095959121446847268L;

        private c() {
            super("ETHIOPIAN_HOUR");
        }

        private Object readResolve() {
            return f112711b;
        }

        @Override // net.time4j.engine.e
        protected net.time4j.engine.q<?> C() {
            return net.time4j.m0.f114114u;
        }

        @Override // net.time4j.engine.e
        protected boolean K() {
            return true;
        }

        public Integer L() {
            return 12;
        }

        public Integer N() {
            return 1;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Object Y0() {
            return 1;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return true;
        }

        @Override // net.time4j.engine.q
        public Class<Integer> getType() {
            return Integer.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'h';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return false;
        }

        @Override // net.time4j.engine.e
        protected <T extends net.time4j.engine.r<T>> net.time4j.engine.a0<T, Integer> y(net.time4j.engine.x<T> xVar) {
            if (net.time4j.m0.B0().equals(xVar)) {
                return new d();
            }
            return null;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Object y0() {
            return 12;
        }
    }

    private static class d<T extends net.time4j.engine.r<T>> implements net.time4j.engine.a0<T, Integer> {
        private d() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(Object obj) {
            return null;
        }

        public net.time4j.engine.q<?> b(T t10) {
            return null;
        }

        public net.time4j.engine.q<?> c(T t10) {
            return null;
        }

        public Integer e(T t10) {
            return 12;
        }

        public Integer f(T t10) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(T t10) {
            return Integer.valueOf(EthiopianTime.d0((net.time4j.m0) t10.v(net.time4j.m0.f114112s)).b());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(T t10, Integer num) {
            return EthiopianTime.d0((net.time4j.m0) t10.v(net.time4j.m0.f114112s)).F(EthiopianTime.f112697j, num);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public T o(T t10, Integer num, boolean z10) {
            c1 c1Var = net.time4j.m0.f114112s;
            return (T) t10.J(c1Var, ((EthiopianTime) EthiopianTime.d0((net.time4j.m0) t10.v(c1Var)).J(EthiopianTime.f112697j, num)).A0());
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(Object obj) {
            return null;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer u(Object obj) {
            return 12;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            return 1;
        }

        d(a aVar) {
        }
    }

    private static class e implements net.time4j.engine.a0<EthiopianTime, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112712a;

        e(int i10) {
            this.f112712a = i10;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(EthiopianTime ethiopianTime) {
            return null;
        }

        public net.time4j.engine.q<?> b(EthiopianTime ethiopianTime) {
            return null;
        }

        public net.time4j.engine.q<?> c(EthiopianTime ethiopianTime) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer u(EthiopianTime ethiopianTime) {
            int i10 = this.f112712a;
            if (i10 == 0) {
                return 12;
            }
            if (i10 == 1) {
                return 23;
            }
            if (i10 == 2 || i10 == 3) {
                return 59;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112712a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer v(EthiopianTime ethiopianTime) {
            int i10 = this.f112712a;
            if (i10 == 0) {
                return 1;
            }
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return 0;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112712a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(EthiopianTime ethiopianTime) {
            int i10 = this.f112712a;
            if (i10 == 0) {
                return Integer.valueOf(ethiopianTime.b());
            }
            if (i10 == 1) {
                return Integer.valueOf(ethiopianTime.f112704a);
            }
            if (i10 == 2) {
                return Integer.valueOf(ethiopianTime.f112705b);
            }
            if (i10 == 3) {
                return Integer.valueOf(ethiopianTime.f112706c);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112712a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianTime ethiopianTime, Integer num) {
            return num != null && v(ethiopianTime).compareTo(num) <= 0 && u(ethiopianTime).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianTime o(EthiopianTime ethiopianTime, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            int iIntValue = num.intValue();
            int i10 = this.f112712a;
            if (i10 == 0) {
                return ethiopianTime.j0() ? EthiopianTime.u0(iIntValue, ethiopianTime.f112705b, ethiopianTime.f112706c) : EthiopianTime.x0(iIntValue, ethiopianTime.f112705b, ethiopianTime.f112706c);
            }
            a aVar = null;
            if (i10 == 1) {
                return new EthiopianTime(iIntValue, ethiopianTime.f112705b, ethiopianTime.f112706c, aVar);
            }
            if (i10 == 2) {
                return new EthiopianTime(ethiopianTime.f112704a, iIntValue, ethiopianTime.f112706c, aVar);
            }
            if (i10 == 3) {
                return new EthiopianTime(ethiopianTime.f112704a, ethiopianTime.f112705b, iIntValue, aVar);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112712a);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(EthiopianTime ethiopianTime) {
            return null;
        }
    }

    private static class f implements net.time4j.engine.u<EthiopianTime> {
        private f() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EthiopianTime k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            return EthiopianTime.d0(net.time4j.m0.B0().k(eVar, dVar));
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public EthiopianTime d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            net.time4j.m0 m0Var = (net.time4j.m0) net.time4j.m0.B0().d(rVar, dVar, z10, false);
            if (m0Var != null) {
                return EthiopianTime.d0(m0Var);
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(EthiopianTime ethiopianTime, net.time4j.engine.d dVar) {
            return ethiopianTime;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return 100;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113462c;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return zVar.a() == 3 ? "h:mm a" : "h:mm:ss a";
        }

        f(a aVar) {
        }
    }

    private static class g implements net.time4j.engine.a0<EthiopianTime, net.time4j.c0> {
        private g() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(EthiopianTime ethiopianTime) {
            return null;
        }

        public net.time4j.engine.q<?> b(EthiopianTime ethiopianTime) {
            return null;
        }

        public net.time4j.engine.q<?> c(EthiopianTime ethiopianTime) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.c0 u(EthiopianTime ethiopianTime) {
            return net.time4j.c0.PM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.c0 v(EthiopianTime ethiopianTime) {
            return net.time4j.c0.AM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.c0 p(EthiopianTime ethiopianTime) {
            return ethiopianTime.f112704a < 12 ? net.time4j.c0.AM : net.time4j.c0.PM;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianTime ethiopianTime, net.time4j.c0 c0Var) {
            return c0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianTime o(EthiopianTime ethiopianTime, net.time4j.c0 c0Var, boolean z10) {
            int i10 = ethiopianTime.f112704a;
            if (c0Var == null) {
                throw new IllegalArgumentException("Missing am/pm-value.");
            }
            if (c0Var == net.time4j.c0.AM) {
                if (i10 >= 12) {
                    i10 -= 12;
                }
            } else if (c0Var == net.time4j.c0.PM && i10 < 12) {
                i10 += 12;
            }
            return new EthiopianTime(i10, ethiopianTime.f112705b, ethiopianTime.f112706c, null);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(EthiopianTime ethiopianTime) {
            return null;
        }

        g(a aVar) {
        }
    }

    private static class h implements net.time4j.engine.a0<EthiopianTime, net.time4j.m0> {
        private h() {
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(EthiopianTime ethiopianTime) {
            return null;
        }

        public net.time4j.engine.q<?> b(EthiopianTime ethiopianTime) {
            return null;
        }

        public net.time4j.engine.q<?> c(EthiopianTime ethiopianTime) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.m0 u(EthiopianTime ethiopianTime) {
            return net.time4j.m0.h1(23, 59, 59);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.m0 v(EthiopianTime ethiopianTime) {
            return net.time4j.m0.d1();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public net.time4j.m0 p(EthiopianTime ethiopianTime) {
            return ethiopianTime.A0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(EthiopianTime ethiopianTime, net.time4j.m0 m0Var) {
            return m0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public EthiopianTime o(EthiopianTime ethiopianTime, net.time4j.m0 m0Var, boolean z10) {
            if (m0Var != null) {
                return EthiopianTime.d0(m0Var);
            }
            throw new IllegalArgumentException("Missing time value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(EthiopianTime ethiopianTime) {
            return null;
        }

        h(a aVar) {
        }
    }

    public enum i implements net.time4j.engine.w {
        HOURS(3600.0d),
        MINUTES(60.0d),
        SECONDS(1.0d);

        private final transient double length;

        i(double d10) {
            this.length = d10;
        }

        public int a(EthiopianTime ethiopianTime, EthiopianTime ethiopianTime2) {
            return (int) ethiopianTime.U(ethiopianTime2, this);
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

    static {
        c1 c1Var = net.time4j.m0.f114112s;
        f112695h = c1Var;
        m1<net.time4j.c0> m1Var = net.time4j.m0.f114113t;
        f112696i = m1Var;
        c cVar = c.f112711b;
        f112697j = cVar;
        net.time4j.q0<Integer, net.time4j.m0> q0Var = net.time4j.m0.f114117x;
        f112698k = q0Var;
        net.time4j.q0<Integer, net.time4j.m0> q0Var2 = net.time4j.m0.f114119z;
        f112699l = q0Var2;
        net.time4j.q0<Integer, net.time4j.m0> q0Var3 = net.time4j.m0.B;
        f112700m = q0Var3;
        EthiopianTime ethiopianTime = new EthiopianTime(6, 0, 0);
        f112701n = ethiopianTime;
        EthiopianTime ethiopianTime2 = new EthiopianTime(5, 59, 59);
        f112702o = ethiopianTime2;
        j0.c cVarN = j0.c.n(i.class, EthiopianTime.class, new f(), ethiopianTime, ethiopianTime2);
        cVarN.f(m1Var, new g());
        cVarN.f(c1Var, new h());
        e eVar = new e(0);
        i iVar = i.HOURS;
        cVarN.g(cVar, eVar, iVar);
        cVarN.g(q0Var, new e(1), iVar);
        cVarN.g(q0Var2, new e(2), i.MINUTES);
        cVarN.g(q0Var3, new e(3), i.SECONDS);
        z0(cVarN);
        y0(cVarN);
        f112703p = cVarN.c();
    }

    /* synthetic */ EthiopianTime(int i10, int i11, int i12, a aVar) {
        this(i10, i11, i12);
    }

    public static net.time4j.engine.j0<i, EthiopianTime> b0() {
        return f112703p;
    }

    public static EthiopianTime d0(net.time4j.m0 m0Var) {
        int iB = m0Var.b();
        if (iB == 24) {
            iB = 0;
        }
        return new EthiopianTime(iB, m0Var.c(), m0Var.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int g0() {
        int i10 = (this.f112705b * 60) + this.f112706c;
        int i11 = this.f112704a;
        if (i11 < 6) {
            i11 += 24;
        }
        return (i11 * 3600) + i10;
    }

    public static EthiopianTime r0() {
        return d0(net.time4j.m0.e1());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private static EthiopianTime s0(boolean z10, int i10, int i11, int i12) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Hour out of range 1-12: ", i10));
        }
        if (i10 == 12) {
            i10 = 0;
        }
        int i13 = i10 + 6;
        if (z10 && (i13 = i10 + 18) >= 24) {
            i13 = i10 - 6;
        }
        return new EthiopianTime(i13, i11, i12);
    }

    public static EthiopianTime t0(int i10, int i11) {
        return s0(false, i10, i11, 0);
    }

    public static EthiopianTime u0(int i10, int i11, int i12) {
        return s0(false, i10, i11, i12);
    }

    public static EthiopianTime v0(int i10, int i11) {
        return s0(true, i10, i11, 0);
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static EthiopianTime x0(int i10, int i11, int i12) {
        return s0(true, i10, i11, i12);
    }

    private static void y0(j0.c<i, EthiopianTime> cVar) {
        cVar.h(new net.time4j.calendar.service.b());
        for (net.time4j.engine.s sVar : net.time4j.m0.B0().K()) {
            Set<net.time4j.engine.q<?>> setB = sVar.b(Locale.ROOT, net.time4j.format.a.f());
            if (setB.size() == 2) {
                Iterator<net.time4j.engine.q<?>> it = setB.iterator();
                while (it.hasNext()) {
                    if (it.next().name().endsWith("_DAY_PERIOD")) {
                        cVar.h(sVar);
                        return;
                    }
                }
            }
        }
    }

    private static void z0(j0.c<i, EthiopianTime> cVar) {
        EnumSet enumSetAllOf = EnumSet.allOf(i.class);
        for (i iVar : i.values()) {
            cVar.j(iVar, new b(iVar, null), iVar.getLength(), enumSetAllOf);
        }
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public net.time4j.m0 A0() {
        return net.time4j.m0.h1(this.f112704a, this.f112705b, this.f112706c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<i, EthiopianTime> z() {
        return f112703p;
    }

    public int b() {
        int i10 = this.f112704a;
        int i11 = i10 - 6;
        if (i11 < 0) {
            i11 = i10 + 6;
        } else if (i11 >= 12) {
            i11 = i10 - 18;
        }
        if (i11 == 0) {
            return 12;
        }
        return i11;
    }

    public int c() {
        return this.f112705b;
    }

    @Override // net.time4j.engine.m0, java.lang.Comparable
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public int compareTo(EthiopianTime ethiopianTime) {
        return g0() - ethiopianTime.g0();
    }

    @Override // net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EthiopianTime) && g0() == ((EthiopianTime) obj).g0();
    }

    protected EthiopianTime f0() {
        return this;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public boolean n(EthiopianTime ethiopianTime) {
        return g0() > ethiopianTime.g0();
    }

    @Override // net.time4j.engine.m0
    public int hashCode() {
        return g0();
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public boolean h(EthiopianTime ethiopianTime) {
        return g0() < ethiopianTime.g0();
    }

    public boolean j0() {
        int i10 = this.f112704a;
        return i10 >= 6 && i10 < 18;
    }

    public boolean k0() {
        return !j0();
    }

    public int q() {
        return this.f112706c;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public boolean r(EthiopianTime ethiopianTime) {
        return g0() == ethiopianTime.g0();
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ethiopic-");
        sb2.append(j0() ? "day-" : "night-");
        sb2.append(b());
        sb2.append(':');
        if (this.f112705b < 10) {
            sb2.append('0');
        }
        sb2.append(this.f112705b);
        sb2.append(':');
        if (this.f112706c < 10) {
            sb2.append('0');
        }
        sb2.append(this.f112706c);
        return sb2.toString();
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112703p;
    }

    private EthiopianTime(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > 23) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("HOUR_OF_DAY out of range: ", i10));
        }
        if (i11 < 0 || i11 > 59) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("MINUTE_OF_HOUR out of range: ", i11));
        }
        if (i12 < 0 || i12 > 59) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("SECOND_OF_MINUTE out of range: ", i12));
        }
        this.f112704a = i10;
        this.f112705b = i11;
        this.f112706c = i12;
    }
}