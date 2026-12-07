package net.time4j;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.time4j.engine.n0;

/* JADX INFO: compiled from: MachineTime.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0<U> implements net.time4j.engine.n0<U>, Comparable<b0<U>>, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112604d = 1000000000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b0<TimeUnit> f112605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b0<u0> f112606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final net.time4j.engine.l0<TimeUnit, b0<TimeUnit>> f112607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final net.time4j.engine.l0<TimeUnit, b0<u0>> f112608h;
    private static final long serialVersionUID = -4150291820807606229L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient long f112609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient net.time4j.scale.f f112611c;

    /* JADX INFO: compiled from: MachineTime.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f112613b;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f112613b = iArr;
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112613b[TimeUnit.HOURS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112613b[TimeUnit.MINUTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112613b[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[u0.values().length];
            f112612a = iArr2;
            try {
                iArr2[u0.SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f112612a[u0.NANOSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: MachineTime.java */
    public static final class b extends net.time4j.format.y<TimeUnit, b0<TimeUnit>> {
        private b(String str) {
            super(TimeUnit.class, str);
        }

        public static b t(String str) {
            return new b(str);
        }

        @Override // net.time4j.format.y
        public void p(net.time4j.engine.n0<? super TimeUnit> n0Var, Appendable appendable) throws IOException {
            String strI = i();
            int length = strI.length();
            StringBuilder sb2 = new StringBuilder(length);
            int i10 = 0;
            while (i10 < length) {
                char cCharAt = strI.charAt(i10);
                if (cCharAt == '\'') {
                    while (true) {
                        i10++;
                        if (i10 >= length) {
                            break;
                        }
                        if (strI.charAt(i10) == '\'') {
                            int i11 = i10 + 1;
                            if (i11 >= length || strI.charAt(i11) != '\'') {
                                break;
                            } else {
                                i10 = i11;
                            }
                        }
                    }
                } else {
                    sb2.append(cCharAt);
                }
                i10++;
            }
            String string = sb2.toString();
            EnumSet enumSetNoneOf = EnumSet.noneOf(TimeUnit.class);
            if (string.contains("D")) {
                enumSetNoneOf.add(TimeUnit.DAYS);
            }
            if (string.contains("h")) {
                enumSetNoneOf.add(TimeUnit.HOURS);
            }
            if (string.contains("m")) {
                enumSetNoneOf.add(TimeUnit.MINUTES);
            }
            if (string.contains("s")) {
                enumSetNoneOf.add(TimeUnit.SECONDS);
            }
            if (string.contains("f")) {
                enumSetNoneOf.add(TimeUnit.NANOSECONDS);
            }
            super.p(new d(n0Var, enumSetNoneOf), appendable);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // net.time4j.format.y
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b0<TimeUnit> f(Map<TimeUnit, Long> map, boolean z10) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            int iG = map.containsKey(timeUnit) ? net.time4j.base.c.g(map.get(timeUnit).longValue()) : 0;
            long jK = 0;
            for (Map.Entry<TimeUnit, Long> entry : map.entrySet()) {
                int i10 = a.f112613b[entry.getKey().ordinal()];
                int i11 = 1;
                if (i10 == 1) {
                    i11 = 86400;
                } else if (i10 == 2) {
                    i11 = 3600;
                } else if (i10 == 3) {
                    i11 = 60;
                } else if (i10 != 4) {
                }
                jK += net.time4j.base.c.i(entry.getValue().longValue(), i11);
            }
            if (z10) {
                jK = net.time4j.base.c.k(jK);
                iG = -iG;
            }
            return b0.A(jK, iG);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // net.time4j.format.y
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public TimeUnit k(char c10) {
            if (c10 == 'D') {
                return TimeUnit.DAYS;
            }
            if (c10 == 'f') {
                return TimeUnit.NANOSECONDS;
            }
            if (c10 == 'h') {
                return TimeUnit.HOURS;
            }
            if (c10 == 'm') {
                return TimeUnit.MINUTES;
            }
            if (c10 == 's') {
                return TimeUnit.SECONDS;
            }
            throw new IllegalArgumentException(androidx.compose.runtime.tooling.f0.a("Unsupported pattern symbol: ", c10));
        }
    }

    /* JADX INFO: compiled from: MachineTime.java */
    private static class c<U> implements net.time4j.engine.l0<TimeUnit, b0<U>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.scale.f f112614a;

        /* synthetic */ c(net.time4j.scale.f fVar, a aVar) {
            this(fVar);
        }

        @Override // net.time4j.engine.l0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <T extends net.time4j.engine.m0<? super TimeUnit, T>> b0<U> a(T t10, T t11) {
            long j10;
            int iA;
            int iA2;
            net.time4j.scale.f fVar = this.f112614a;
            net.time4j.scale.f fVar2 = net.time4j.scale.f.UTC;
            if (fVar == fVar2 && (t10 instanceof net.time4j.scale.g)) {
                net.time4j.scale.g gVar = (net.time4j.scale.g) t10;
                net.time4j.scale.g gVar2 = (net.time4j.scale.g) t11;
                long jE = gVar2.e(fVar2);
                long jE2 = gVar.e(fVar2);
                if (jE < 0 || jE2 < 0) {
                    throw new UnsupportedOperationException("Cannot calculate SI-duration before 1972-01-01.");
                }
                j10 = jE - jE2;
                iA = gVar2.m(fVar2);
                iA2 = gVar.m(fVar2);
            } else {
                if (!(t10 instanceof net.time4j.base.f)) {
                    throw new UnsupportedOperationException("Machine time requires objects of type 'UnixTime'.");
                }
                net.time4j.base.f fVar3 = (net.time4j.base.f) t10;
                net.time4j.base.f fVar4 = (net.time4j.base.f) t11;
                j10 = fVar4.j() - fVar3.j();
                iA = fVar4.a();
                iA2 = fVar3.a();
            }
            return new b0<>(j10, iA - iA2, this.f112614a, null);
        }

        @Override // net.time4j.engine.l0
        public net.time4j.engine.l0<TimeUnit, b0<U>> d() {
            return this;
        }

        private c(net.time4j.scale.f fVar) {
            this.f112614a = fVar;
        }
    }

    /* JADX INFO: compiled from: MachineTime.java */
    private static class d implements net.time4j.engine.n0<TimeUnit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final net.time4j.engine.n0<? super TimeUnit> f112615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<TimeUnit> f112616b;

        d(net.time4j.engine.n0<? super TimeUnit> n0Var, Set<TimeUnit> set) {
            n0Var.getClass();
            this.f112615a = n0Var;
            this.f112616b = set;
        }

        @Override // net.time4j.engine.n0
        public <T extends net.time4j.engine.m0<? super TimeUnit, T>> T a(T t10) {
            throw new AssertionError("Never called.");
        }

        @Override // net.time4j.engine.n0
        public <T extends net.time4j.engine.m0<? super TimeUnit, T>> T b(T t10) {
            throw new AssertionError("Never called.");
        }

        @Override // net.time4j.engine.n0
        public boolean c() {
            return this.f112615a.c();
        }

        @Override // net.time4j.engine.n0
        /* JADX INFO: renamed from: contains */
        public /* bridge */ /* synthetic */ boolean h(TimeUnit timeUnit) {
            return true;
        }

        @Override // net.time4j.engine.n0
        public boolean d() {
            return this.f112615a.d();
        }

        @Override // net.time4j.engine.n0
        public List<n0.a<TimeUnit>> f() {
            throw new AssertionError("Never called.");
        }

        public boolean g(TimeUnit timeUnit) {
            return true;
        }

        @Override // net.time4j.engine.n0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long j(TimeUnit timeUnit) {
            long j10;
            long j11;
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit == timeUnit2) {
                return this.f112615a.j(timeUnit2);
            }
            long jE = this.f112615a.j(TimeUnit.SECONDS);
            long j12 = 0;
            if (this.f112616b.contains(TimeUnit.DAYS)) {
                j10 = jE / 86400;
                jE -= 86400 * j10;
            } else {
                j10 = 0;
            }
            if (this.f112616b.contains(TimeUnit.HOURS)) {
                j11 = jE / 3600;
                jE -= 3600 * j11;
            } else {
                j11 = 0;
            }
            if (this.f112616b.contains(TimeUnit.MINUTES)) {
                long j13 = jE / 60;
                jE -= 60 * j13;
                j12 = j13;
            }
            int i10 = a.f112613b[timeUnit.ordinal()];
            if (i10 == 1) {
                return j10;
            }
            if (i10 == 2) {
                return j11;
            }
            if (i10 == 3) {
                return j12;
            }
            if (i10 == 4) {
                return jE;
            }
            throw new AssertionError("Never called.");
        }

        @Override // net.time4j.engine.n0
        public boolean isEmpty() {
            return this.f112615a.isEmpty();
        }
    }

    static {
        net.time4j.scale.f fVar = net.time4j.scale.f.POSIX;
        f112605e = new b0<>(0L, 0, fVar);
        net.time4j.scale.f fVar2 = net.time4j.scale.f.UTC;
        f112606f = new b0<>(0L, 0, fVar2);
        a aVar = null;
        f112607g = new c(fVar, aVar);
        f112608h = new c(fVar2, aVar);
    }

    /* synthetic */ b0(long j10, int i10, net.time4j.scale.f fVar, a aVar) {
        this(j10, i10, fVar);
    }

    public static b0<TimeUnit> A(long j10, int i10) {
        return (j10 == 0 && i10 == 0) ? f112605e : new b0<>(j10, i10, net.time4j.scale.f.POSIX);
    }

    public static b0<u0> B(double d10) {
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw new IllegalArgumentException(androidx.compose.ui.graphics.colorspace.k0.a("Invalid value: ", d10));
        }
        long jFloor = (long) Math.floor(d10);
        return D(jFloor, (int) ((d10 - jFloor) * 1.0E9d));
    }

    public static b0<u0> C(BigDecimal bigDecimal) {
        BigDecimal scale = bigDecimal.setScale(0, RoundingMode.FLOOR);
        return D(scale.longValueExact(), bigDecimal.subtract(scale).multiply(BigDecimal.valueOf(androidx.media3.common.z.f49248k)).setScale(0, RoundingMode.DOWN).intValueExact());
    }

    public static b0<u0> D(long j10, int i10) {
        return (j10 == 0 && i10 == 0) ? f112606f : new b0<>(j10, i10, net.time4j.scale.f.UTC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T h(Object obj) {
        return obj;
    }

    private void j(StringBuilder sb2) {
        if (d()) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
            sb2.append(Math.abs(this.f112609a));
        } else {
            sb2.append(this.f112609a);
        }
        if (this.f112610b != 0) {
            sb2.append(org.apache.commons.io.j.f116242a);
            String strValueOf = String.valueOf(Math.abs(this.f112610b));
            for (int length = 9 - strValueOf.length(); length > 0; length--) {
                sb2.append('0');
            }
            sb2.append(strValueOf);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private static long v(long j10) {
        if (j10 != Long.MIN_VALUE) {
            return -j10;
        }
        throw new ArithmeticException("Long overflow.");
    }

    public static b0<TimeUnit> w(long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        if (timeUnit.compareTo(timeUnit2) >= 0) {
            return A(net.time4j.base.c.i(j10, timeUnit2.convert(1L, timeUnit)), 0);
        }
        long jI = net.time4j.base.c.i(j10, TimeUnit.NANOSECONDS.convert(1L, timeUnit));
        return A(net.time4j.base.c.b(jI, 1000000000), net.time4j.base.c.d(jI, 1000000000));
    }

    private Object writeReplace() {
        return new SPX(this, 5);
    }

    public static b0<u0> x(long j10, u0 u0Var) {
        int i10 = a.f112612a[u0Var.ordinal()];
        if (i10 == 1) {
            return D(j10, 0);
        }
        if (i10 == 2) {
            return D(net.time4j.base.c.b(j10, 1000000000), net.time4j.base.c.d(j10, 1000000000));
        }
        throw new UnsupportedOperationException(u0Var.name());
    }

    public static b0<TimeUnit> y(double d10) {
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw new IllegalArgumentException(androidx.compose.ui.graphics.colorspace.k0.a("Invalid value: ", d10));
        }
        long jFloor = (long) Math.floor(d10);
        return A(jFloor, (int) ((d10 - jFloor) * 1.0E9d));
    }

    public static b0<TimeUnit> z(BigDecimal bigDecimal) {
        BigDecimal scale = bigDecimal.setScale(0, RoundingMode.FLOOR);
        return A(scale.longValueExact(), bigDecimal.subtract(scale).multiply(BigDecimal.valueOf(androidx.media3.common.z.f49248k)).setScale(0, RoundingMode.DOWN).intValueExact());
    }

    public b0<U> E(long j10, U u10) {
        long jF;
        long jF2;
        long j11 = this.f112609a;
        int iD = this.f112610b;
        if (this.f112611c == net.time4j.scale.f.POSIX) {
            TimeUnit timeUnit = (TimeUnit) TimeUnit.class.cast(u10);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            if (timeUnit.compareTo(timeUnit2) >= 0) {
                jF = net.time4j.base.c.f(j11, net.time4j.base.c.i(j10, timeUnit2.convert(1L, timeUnit)));
            } else {
                long jF3 = net.time4j.base.c.f(iD, net.time4j.base.c.i(j10, TimeUnit.NANOSECONDS.convert(1L, timeUnit)));
                jF2 = net.time4j.base.c.f(j11, net.time4j.base.c.b(jF3, 1000000000));
                iD = net.time4j.base.c.d(jF3, 1000000000);
                jF = jF2;
            }
        } else {
            int i10 = a.f112612a[((u0) u0.class.cast(u10)).ordinal()];
            if (i10 == 1) {
                jF = net.time4j.base.c.f(j11, j10);
            } else {
                if (i10 != 2) {
                    throw new UnsupportedOperationException(u10.toString());
                }
                long jF4 = net.time4j.base.c.f(iD, j10);
                jF2 = net.time4j.base.c.f(j11, net.time4j.base.c.b(jF4, 1000000000));
                iD = net.time4j.base.c.d(jF4, 1000000000);
                jF = jF2;
            }
        }
        return new b0<>(jF, iD, this.f112611c);
    }

    public b0<U> F(b0<U> b0Var) {
        return b0Var.isEmpty() ? this : isEmpty() ? b0Var : new b0<>(net.time4j.base.c.f(this.f112609a, b0Var.f112609a), this.f112610b + b0Var.f112610b, this.f112611c);
    }

    public BigDecimal G() {
        StringBuilder sb2 = new StringBuilder();
        j(sb2);
        return new BigDecimal(sb2.toString());
    }

    @Override // net.time4j.engine.n0
    public <T extends net.time4j.engine.m0<? super U, T>> T a(T t10) {
        Enum r02;
        Enum r12;
        if (this.f112611c == net.time4j.scale.f.POSIX) {
            r02 = TimeUnit.SECONDS;
            r12 = TimeUnit.NANOSECONDS;
        } else {
            r02 = u0.SECONDS;
            r12 = u0.NANOSECONDS;
        }
        return (T) t10.Q(this.f112609a, r02).Q(this.f112610b, r12);
    }

    @Override // net.time4j.engine.n0
    public <T extends net.time4j.engine.m0<? super U, T>> T b(T t10) {
        Enum r02;
        Enum r12;
        if (this.f112611c == net.time4j.scale.f.POSIX) {
            r02 = TimeUnit.SECONDS;
            r12 = TimeUnit.NANOSECONDS;
        } else {
            r02 = u0.SECONDS;
            r12 = u0.NANOSECONDS;
        }
        return (T) t10.S(this.f112609a, r02).S(this.f112610b, r12);
    }

    @Override // net.time4j.engine.n0
    public boolean c() {
        return this.f112609a > 0 || this.f112610b > 0;
    }

    @Override // net.time4j.engine.n0
    /* JADX INFO: renamed from: contains */
    public boolean h(Object obj) {
        net.time4j.scale.f fVar = this.f112611c;
        net.time4j.scale.f fVar2 = net.time4j.scale.f.POSIX;
        if (fVar != fVar2 || !TimeUnit.SECONDS.equals(obj)) {
            net.time4j.scale.f fVar3 = this.f112611c;
            net.time4j.scale.f fVar4 = net.time4j.scale.f.UTC;
            if (fVar3 != fVar4 || !u0.SECONDS.equals(obj)) {
                return ((this.f112611c == fVar2 && TimeUnit.NANOSECONDS.equals(obj)) || (this.f112611c == fVar4 && u0.NANOSECONDS.equals(obj))) && this.f112610b != 0;
            }
        }
        return this.f112609a != 0;
    }

    @Override // net.time4j.engine.n0
    public boolean d() {
        return this.f112609a < 0 || this.f112610b < 0;
    }

    @Override // net.time4j.engine.n0
    /* JADX INFO: renamed from: e */
    public long j(Object obj) {
        net.time4j.scale.f fVar = this.f112611c;
        net.time4j.scale.f fVar2 = net.time4j.scale.f.POSIX;
        if (fVar != fVar2 || !TimeUnit.SECONDS.equals(obj)) {
            net.time4j.scale.f fVar3 = this.f112611c;
            net.time4j.scale.f fVar4 = net.time4j.scale.f.UTC;
            if (fVar3 != fVar4 || !u0.SECONDS.equals(obj)) {
                if ((this.f112611c == fVar2 && TimeUnit.NANOSECONDS.equals(obj)) || (this.f112611c == fVar4 && u0.NANOSECONDS.equals(obj))) {
                    return Math.abs(this.f112610b);
                }
                return 0L;
            }
        }
        return Math.abs(this.f112609a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f112609a == b0Var.f112609a && this.f112610b == b0Var.f112610b && this.f112611c == b0Var.f112611c) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n0
    public List<n0.a<U>> f() {
        ArrayList arrayList = new ArrayList(2);
        long j10 = this.f112609a;
        if (j10 != 0) {
            arrayList.add(n0.a.c(Math.abs(j10), this.f112611c == net.time4j.scale.f.UTC ? u0.SECONDS : TimeUnit.SECONDS));
        }
        if (this.f112610b != 0) {
            arrayList.add(n0.a.c(Math.abs(r1), this.f112611c == net.time4j.scale.f.UTC ? u0.NANOSECONDS : TimeUnit.NANOSECONDS));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public b0<U> g() {
        return d() ? new b0<>(v(this.f112609a), -this.f112610b, this.f112611c) : this;
    }

    public int hashCode() {
        long j10 = this.f112609a;
        return this.f112611c.hashCode() + ((((org.objectweb.asm.w.V2 + ((int) (j10 ^ (j10 >>> 32)))) * 23) + this.f112610b) * 23);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(b0<U> b0Var) {
        if (this.f112611c != b0Var.f112611c) {
            throw new ClassCastException("Different time scales.");
        }
        long j10 = this.f112609a;
        long j11 = b0Var.f112609a;
        if (j10 < j11) {
            return -1;
        }
        if (j10 > j11) {
            return 1;
        }
        return this.f112610b - b0Var.f112610b;
    }

    @Override // net.time4j.engine.n0
    public boolean isEmpty() {
        return this.f112609a == 0 && this.f112610b == 0;
    }

    public b0<U> k(long j10, RoundingMode roundingMode) {
        if (j10 == 1) {
            return this;
        }
        BigDecimal bigDecimalDivide = G().setScale(9, RoundingMode.FLOOR).divide(new BigDecimal(j10), roundingMode);
        return this.f112611c == net.time4j.scale.f.POSIX ? (b0<U>) z(bigDecimalDivide) : (b0<U>) C(bigDecimalDivide);
    }

    public int l() {
        int i10 = this.f112610b;
        return i10 < 0 ? i10 + 1000000000 : i10;
    }

    public net.time4j.scale.f m() {
        return this.f112611c;
    }

    public long n() {
        long j10 = this.f112609a;
        return this.f112610b < 0 ? j10 - 1 : j10;
    }

    public b0<U> o() {
        return isEmpty() ? this : new b0<>(v(this.f112609a), -this.f112610b, this.f112611c);
    }

    public boolean p(b0<U> b0Var) {
        return g().compareTo(b0Var.g()) > 0;
    }

    public boolean q(b0<U> b0Var) {
        return g().compareTo(b0Var.g()) < 0;
    }

    public b0<U> r(long j10, U u10) {
        return E(v(j10), u10);
    }

    public b0<U> s(b0<U> b0Var) {
        return b0Var.isEmpty() ? this : isEmpty() ? b0Var.o() : new b0<>(net.time4j.base.c.m(this.f112609a, b0Var.f112609a), this.f112610b - b0Var.f112610b, this.f112611c);
    }

    public b0<U> t(double d10) {
        if (d10 == 1.0d) {
            return this;
        }
        if (d10 == 0.0d) {
            return this.f112611c == net.time4j.scale.f.POSIX ? (b0<U>) f112605e : (b0<U>) f112606f;
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw new IllegalArgumentException(androidx.compose.ui.graphics.colorspace.k0.a("Not finite: ", d10));
        }
        double dDoubleValue = G().doubleValue() * d10;
        return this.f112611c == net.time4j.scale.f.POSIX ? (b0<U>) y(dDoubleValue) : (b0<U>) B(dDoubleValue);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        j(sb2);
        sb2.append("s [");
        sb2.append(this.f112611c.name());
        sb2.append(']');
        return sb2.toString();
    }

    public b0<U> u(long j10) {
        if (j10 == 1) {
            return this;
        }
        if (j10 == 0) {
            return this.f112611c == net.time4j.scale.f.POSIX ? (b0<U>) f112605e : (b0<U>) f112606f;
        }
        BigDecimal bigDecimalMultiply = G().multiply(BigDecimal.valueOf(j10));
        return this.f112611c == net.time4j.scale.f.POSIX ? (b0<U>) z(bigDecimalMultiply) : (b0<U>) C(bigDecimalMultiply);
    }

    private b0(long j10, int i10, net.time4j.scale.f fVar) {
        while (i10 < 0) {
            i10 += 1000000000;
            j10 = net.time4j.base.c.m(j10, 1L);
        }
        while (i10 >= 1000000000) {
            i10 -= 1000000000;
            j10 = net.time4j.base.c.f(j10, 1L);
        }
        if (j10 < 0 && i10 > 0) {
            j10++;
            i10 -= 1000000000;
        }
        this.f112609a = j10;
        this.f112610b = i10;
        this.f112611c = fVar;
    }
}