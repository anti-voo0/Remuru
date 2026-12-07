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
import net.time4j.engine.ChronoException;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("persian")
public final class PersianCalendar extends net.time4j.engine.n<j, PersianCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f112945d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112946e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112947f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<i0> f112948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, PersianCalendar> f112949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<j0, PersianCalendar> f112950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, PersianCalendar> f112951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, PersianCalendar> f112952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, PersianCalendar> f112953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final r0<PersianCalendar> f112954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<PersianCalendar> f112955n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final h0 f112956o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final o<PersianCalendar> f112957p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final net.time4j.engine.j0<j, PersianCalendar> f112958q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final o0<g1, PersianCalendar> f112959r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final o0<Integer, PersianCalendar> f112960s;
    private static final long serialVersionUID = -411339992208638290L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final o0<Integer, PersianCalendar> f112961t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o0<Integer, PersianCalendar> f112962u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o0<Integer, PersianCalendar> f112963v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f112965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112966c;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112967b = 2;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112968a;

        public SPX() {
        }

        private PersianCalendar a(ObjectInput objectInput) throws IOException {
            return PersianCalendar.O0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            PersianCalendar persianCalendar = (PersianCalendar) this.f112968a;
            objectOutput.writeInt(persianCalendar.l());
            objectOutput.writeByte(persianCalendar.G0().c());
            objectOutput.writeByte(persianCalendar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112968a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 2) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112968a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(2);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112968a = obj;
        }
    }

    static class a implements net.time4j.engine.t<PersianCalendar, net.time4j.engine.l<PersianCalendar>> {
        a() {
        }

        public net.time4j.engine.l<PersianCalendar> a(PersianCalendar persianCalendar) {
            return PersianCalendar.f112957p;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<PersianCalendar> apply(PersianCalendar persianCalendar) {
            return PersianCalendar.f112957p;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112969a;

        static {
            int[] iArr = new int[j.values().length];
            f112969a = iArr;
            try {
                iArr[j.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112969a[j.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112969a[j.WEEKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112969a[j.DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class c implements net.time4j.engine.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PersianCalendar f112970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h0 f112971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final net.time4j.tz.p f112972c;

        /* synthetic */ c(PersianCalendar persianCalendar, h0 h0Var, net.time4j.tz.p pVar, a aVar) {
            this(persianCalendar, h0Var, pVar);
        }

        @Override // net.time4j.engine.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.tz.p x() {
            if (f()) {
                return this.f112972c;
            }
            throw new ChronoException("Timezone offset not defined.");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            h0 h0Var = this.f112971b;
            if (h0Var != cVar.f112971b) {
                return false;
            }
            if (h0Var != h0.ASTRONOMICAL || this.f112972c.equals(cVar.f112972c)) {
                return this.f112970a.equals(cVar.f112970a);
            }
            return false;
        }

        @Override // net.time4j.engine.p
        public boolean f() {
            return this.f112971b == h0.ASTRONOMICAL;
        }

        public int hashCode() {
            return (this.f112971b.hashCode() * 31) + (this.f112970a.hashCode() * 7);
        }

        @Override // net.time4j.engine.p
        public <V> V i(net.time4j.engine.q<V> qVar) {
            if (PersianCalendar.f112958q.R(qVar)) {
                return (V) this.f112970a.i(qVar);
            }
            throw new ChronoException("Persian dates only support registered elements.");
        }

        @Override // net.time4j.engine.p
        public boolean o(net.time4j.engine.q<?> qVar) {
            return PersianCalendar.f112958q.R(qVar);
        }

        @Override // net.time4j.engine.p
        public <V> V p(net.time4j.engine.q<V> qVar) {
            o0<Integer, PersianCalendar> o0Var = PersianCalendar.f112951j;
            if (qVar == o0Var) {
                int i10 = this.f112970a.f112965b;
                return qVar.getType().cast(Integer.valueOf(i10 <= 6 ? 31 : (i10 > 11 && !this.f112971b.h(this.f112970a.f112964a, this.f112972c)) ? 29 : 30));
            }
            if (qVar == PersianCalendar.f112952k) {
                return qVar.getType().cast(Integer.valueOf(this.f112971b.h(this.f112970a.f112964a, this.f112972c) ? 366 : 365));
            }
            if (qVar != PersianCalendar.f112955n) {
                if (PersianCalendar.f112958q.R(qVar)) {
                    return (V) this.f112970a.p(qVar);
                }
                throw new ChronoException("Persian dates only support registered elements.");
            }
            int i11 = this.f112970a.f112966c;
            while (true) {
                int i12 = i11 + 7;
                if (i12 > ((Integer) p(o0Var)).intValue()) {
                    return qVar.getType().cast(Integer.valueOf(net.time4j.base.c.a(i11 - 1, 7) + 1));
                }
                i11 = i12;
            }
        }

        @Override // net.time4j.engine.p
        public int s(net.time4j.engine.q<Integer> qVar) {
            if (qVar == PersianCalendar.f112951j) {
                return this.f112970a.f112966c;
            }
            if (qVar == PersianCalendar.f112949h) {
                return this.f112970a.f112964a;
            }
            int i10 = 1;
            if (qVar == PersianCalendar.f112952k) {
                int i11 = 0;
                while (i10 < this.f112970a.f112965b) {
                    i11 = i10 <= 6 ? i11 + 31 : i11 + 30;
                    i10++;
                }
                return i11 + this.f112970a.f112966c;
            }
            if (qVar == PersianCalendar.f112955n) {
                return net.time4j.base.c.a(this.f112970a.f112966c - 1, 7) + 1;
            }
            if (qVar == net.time4j.calendar.d.f113148a) {
                return this.f112970a.l() + 621;
            }
            if (PersianCalendar.f112958q.R(qVar)) {
                return this.f112970a.s(qVar);
            }
            return Integer.MIN_VALUE;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f112970a);
            sb2.append('[');
            sb2.append(this.f112971b);
            if (this.f112971b == h0.ASTRONOMICAL) {
                sb2.append(this.f112972c.toString());
            }
            sb2.append(']');
            return sb2.toString();
        }

        @Override // net.time4j.engine.p
        public <V> V v(net.time4j.engine.q<V> qVar) {
            int i10 = 1;
            if (qVar == PersianCalendar.f112953l) {
                return qVar.getType().cast(g1.k(net.time4j.base.c.d(this.f112971b.j(this.f112970a, this.f112972c) + 5, 7) + 1));
            }
            if (qVar == PersianCalendar.f112952k) {
                int i11 = 0;
                while (i10 < this.f112970a.f112965b) {
                    i11 = i10 <= 6 ? i11 + 31 : i11 + 30;
                    i10++;
                }
                return qVar.getType().cast(Integer.valueOf(i11 + this.f112970a.f112966c));
            }
            if (qVar == PersianCalendar.f112955n) {
                return qVar.getType().cast(Integer.valueOf(net.time4j.base.c.a(this.f112970a.f112966c - 1, 7) + 1));
            }
            if (qVar == net.time4j.calendar.d.f113148a) {
                return qVar.getType().cast(Integer.valueOf(this.f112970a.l() + 621));
            }
            if (!(qVar instanceof net.time4j.engine.b0)) {
                if (PersianCalendar.f112958q.R(qVar)) {
                    return (V) this.f112970a.v(qVar);
                }
                throw new ChronoException("Persian dates only support registered elements.");
            }
            net.time4j.engine.b0 b0Var = (net.time4j.engine.b0) net.time4j.engine.b0.class.cast(qVar);
            long j10 = this.f112971b.j(this.f112970a, this.f112972c);
            ((net.time4j.engine.b0) qVar).getClass();
            return (V) Long.class.cast(Long.valueOf(b0Var.h(j10, net.time4j.engine.b0.UTC)));
        }

        private c(PersianCalendar persianCalendar, h0 h0Var, net.time4j.tz.p pVar) {
            this.f112970a = persianCalendar;
            this.f112971b = h0Var;
            this.f112972c = pVar;
        }
    }

    private static class d implements net.time4j.engine.a0<PersianCalendar, i0> {
        private d() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(PersianCalendar persianCalendar) {
            return PersianCalendar.f112949h;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(PersianCalendar persianCalendar) {
            return PersianCalendar.f112949h;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public i0 u(PersianCalendar persianCalendar) {
            return i0.ANNO_PERSICO;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public i0 v(PersianCalendar persianCalendar) {
            return i0.ANNO_PERSICO;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public i0 p(PersianCalendar persianCalendar) {
            return i0.ANNO_PERSICO;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(PersianCalendar persianCalendar, i0 i0Var) {
            return i0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public PersianCalendar o(PersianCalendar persianCalendar, i0 i0Var, boolean z10) {
            if (i0Var != null) {
                return persianCalendar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        d(a aVar) {
        }
    }

    private static class e implements net.time4j.engine.a0<PersianCalendar, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112973a;

        e(int i10) {
            this.f112973a = i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(PersianCalendar persianCalendar) {
            if (this.f112973a == 0) {
                return PersianCalendar.f112950i;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(PersianCalendar persianCalendar) {
            if (this.f112973a == 0) {
                return PersianCalendar.f112950i;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer u(PersianCalendar persianCalendar) {
            int i10 = this.f112973a;
            if (i10 == 0) {
                return 3000;
            }
            if (i10 == 2) {
                return Integer.valueOf(PersianCalendar.f112957p.c(i0.ANNO_PERSICO, persianCalendar.f112964a, persianCalendar.f112965b));
            }
            if (i10 == 3) {
                return Integer.valueOf(PersianCalendar.f112957p.h(i0.ANNO_PERSICO, persianCalendar.f112964a));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112973a);
        }

        public Integer f(PersianCalendar persianCalendar) {
            int i10 = this.f112973a;
            if (i10 == 0 || i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112973a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer p(PersianCalendar persianCalendar) {
            int i10 = this.f112973a;
            if (i10 == 0) {
                return Integer.valueOf(persianCalendar.f112964a);
            }
            if (i10 == 2) {
                return Integer.valueOf(persianCalendar.f112966c);
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112973a);
            }
            int iC = 0;
            for (int i11 = 1; i11 < persianCalendar.f112965b; i11++) {
                iC += PersianCalendar.f112957p.c(i0.ANNO_PERSICO, persianCalendar.f112964a, i11);
            }
            return Integer.valueOf(iC + persianCalendar.f112966c);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(PersianCalendar persianCalendar, Integer num) {
            if (num == null) {
                return false;
            }
            f(persianCalendar);
            Integer num2 = 1;
            return num2.compareTo(num) <= 0 && u(persianCalendar).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public PersianCalendar o(PersianCalendar persianCalendar, Integer num, boolean z10) {
            if (!l(persianCalendar, num)) {
                throw new IllegalArgumentException("Out of range: " + num);
            }
            int i10 = this.f112973a;
            if (i10 == 0) {
                int iIntValue = num.intValue();
                return PersianCalendar.O0(iIntValue, persianCalendar.f112965b, Math.min(persianCalendar.f112966c, PersianCalendar.f112957p.c(i0.ANNO_PERSICO, iIntValue, persianCalendar.f112965b)));
            }
            if (i10 == 2) {
                return new PersianCalendar(persianCalendar.f112964a, persianCalendar.f112965b, num.intValue());
            }
            if (i10 == 3) {
                return persianCalendar.f0(net.time4j.engine.i.i(num.intValue() - p(persianCalendar).intValue()));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112973a);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(PersianCalendar persianCalendar) {
            f(persianCalendar);
            return 1;
        }
    }

    private static class f implements net.time4j.engine.u<PersianCalendar> {
        private f() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersianCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (PersianCalendar) net.time4j.d0.B0(eVar.a()).i1(PersianCalendar.f112958q, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public PersianCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            net.time4j.tz.p pVar;
            int iS = rVar.s(PersianCalendar.f112949h);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Persian year.");
                return null;
            }
            h0 h0Var = (h0) dVar.b(h0.c(), PersianCalendar.f112956o);
            net.time4j.tz.p pVar2 = h0.STD_OFFSET;
            if (h0Var == h0.ASTRONOMICAL) {
                net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
                if (dVar.c(cVar)) {
                    net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.a(cVar);
                    pVar = kVar instanceof net.time4j.tz.p ? (net.time4j.tz.p) kVar : pVar2;
                }
            }
            o0<j0, PersianCalendar> o0Var = PersianCalendar.f112950i;
            if (rVar.o(o0Var)) {
                int iC = ((j0) rVar.v(o0Var)).c();
                int iS2 = rVar.s(PersianCalendar.f112951j);
                if (iS2 != Integer.MIN_VALUE) {
                    if (!h0Var.i(iS, iC, iS2, pVar)) {
                        rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Persian date.");
                        return null;
                    }
                    PersianCalendar persianCalendar = new PersianCalendar(iS, iC, iS2);
                    if (h0Var != PersianCalendar.f112956o) {
                        return PersianCalendar.f112956o.k(h0Var.j(persianCalendar, pVar), pVar2);
                    }
                    return persianCalendar;
                }
            } else {
                int iS3 = rVar.s(PersianCalendar.f112952k);
                if (iS3 != Integer.MIN_VALUE) {
                    if (iS3 > 0) {
                        int i10 = 1;
                        int i11 = 0;
                        while (true) {
                            if (i10 > 12) {
                                break;
                            }
                            int i12 = (i10 <= 6 ? 31 : (i10 > 11 && !h0Var.h(iS, pVar)) ? 29 : 30) + i11;
                            if (iS3 > i12) {
                                i10++;
                                i11 = i12;
                            } else {
                                int i13 = iS3 - i11;
                                if (h0Var.i(iS, i10, i13, pVar)) {
                                    PersianCalendar persianCalendar2 = new PersianCalendar(iS, i10, i13);
                                    if (h0Var != PersianCalendar.f112956o) {
                                        return PersianCalendar.f112956o.k(h0Var.j(persianCalendar2, pVar), h0.STD_OFFSET);
                                    }
                                    return persianCalendar2;
                                }
                            }
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Persian date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(PersianCalendar persianCalendar, net.time4j.engine.d dVar) {
            h0 h0Var = (h0) dVar.b(h0.c(), PersianCalendar.f112956o);
            if (h0Var == PersianCalendar.f112956o) {
                return persianCalendar;
            }
            if (h0Var == h0.ASTRONOMICAL) {
                net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
                if (dVar.c(cVar)) {
                    net.time4j.tz.p pVar = h0.STD_OFFSET;
                    net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.a(cVar);
                    if (kVar instanceof net.time4j.tz.p) {
                        pVar = (net.time4j.tz.p) kVar;
                    }
                    return persianCalendar.B0(pVar);
                }
            }
            return persianCalendar.A0(h0Var);
        }

        @Override // net.time4j.engine.u
        public int g() {
            return net.time4j.l0.Y0().g() - 621;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("persian", zVar, locale);
        }

        f(a aVar) {
        }
    }

    private static class g implements net.time4j.engine.a0<PersianCalendar, j0> {
        private g() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(PersianCalendar persianCalendar) {
            return PersianCalendar.f112951j;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(PersianCalendar persianCalendar) {
            return PersianCalendar.f112951j;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public j0 u(PersianCalendar persianCalendar) {
            return j0.ESFAND;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public j0 v(PersianCalendar persianCalendar) {
            return j0.FARVARDIN;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public j0 p(PersianCalendar persianCalendar) {
            return persianCalendar.G0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(PersianCalendar persianCalendar, j0 j0Var) {
            return j0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public PersianCalendar o(PersianCalendar persianCalendar, j0 j0Var, boolean z10) {
            if (j0Var == null) {
                throw new IllegalArgumentException("Missing month.");
            }
            int iC = j0Var.c();
            return new PersianCalendar(persianCalendar.f112964a, iC, Math.min(persianCalendar.f112966c, PersianCalendar.f112957p.c(i0.ANNO_PERSICO, persianCalendar.f112964a, iC)));
        }

        g(a aVar) {
        }
    }

    private static class h implements net.time4j.engine.o0<PersianCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f112974a;

        h(j jVar) {
            this.f112974a = jVar;
        }

        private static int e(PersianCalendar persianCalendar) {
            return ((persianCalendar.f112964a * 12) + persianCalendar.f112965b) - 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public PersianCalendar b(PersianCalendar persianCalendar, long j10) {
            int i10 = b.f112969a[this.f112974a.ordinal()];
            if (i10 == 1) {
                j10 = net.time4j.base.c.i(j10, 12L);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    j10 = net.time4j.base.c.i(j10, 7L);
                } else if (i10 != 4) {
                    throw new UnsupportedOperationException(this.f112974a.name());
                }
                return (PersianCalendar) PersianCalendar.f112957p.f(net.time4j.base.c.f(PersianCalendar.f112957p.a(persianCalendar), j10));
            }
            long jF = net.time4j.base.c.f(e(persianCalendar), j10);
            int iG = net.time4j.base.c.g(net.time4j.base.c.b(jF, 12));
            int iD = net.time4j.base.c.d(jF, 12) + 1;
            return PersianCalendar.O0(iG, iD, Math.min(persianCalendar.f112966c, PersianCalendar.f112957p.c(i0.ANNO_PERSICO, iG, iD)));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(PersianCalendar persianCalendar, PersianCalendar persianCalendar2) {
            int iU;
            int i10 = b.f112969a[this.f112974a.ordinal()];
            if (i10 == 1) {
                j jVar = j.MONTHS;
                jVar.getClass();
                iU = ((int) persianCalendar.U(persianCalendar2, jVar)) / 12;
            } else {
                if (i10 == 2) {
                    long jE = e(persianCalendar2) - e(persianCalendar);
                    return (jE <= 0 || persianCalendar2.f112966c >= persianCalendar.f112966c) ? (jE >= 0 || persianCalendar2.f112966c <= persianCalendar.f112966c) ? jE : jE + 1 : jE - 1;
                }
                if (i10 != 3) {
                    if (i10 == 4) {
                        return PersianCalendar.f112957p.a(persianCalendar2) - PersianCalendar.f112957p.a(persianCalendar);
                    }
                    throw new UnsupportedOperationException(this.f112974a.name());
                }
                j jVar2 = j.DAYS;
                jVar2.getClass();
                iU = ((int) persianCalendar.U(persianCalendar2, jVar2)) / 7;
            }
            return iU;
        }
    }

    private static class i implements o<PersianCalendar> {
        private i() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(i0.ANNO_PERSICO);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            i0 i0Var = i0.ANNO_PERSICO;
            if (jVar != i0Var) {
                throw new IllegalArgumentException("Invalid era: " + jVar);
            }
            if (jVar != i0Var || i10 < 1 || i10 > 3000 || i11 < 1 || i11 > 12) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Out of bounds: year=", i10, ", month=", i11));
            }
            if (i11 <= 6) {
                return 31;
            }
            return (i11 > 11 && h(jVar, i10) == 365) ? 29 : 30;
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            return jVar == i0.ANNO_PERSICO && i10 >= 1 && i10 <= 3000 && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= c(jVar, i10, i11);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return a(new PersianCalendar(3001, 1, 1)) - 1;
        }

        @Override // net.time4j.engine.l
        public long g() {
            return a(new PersianCalendar(1, 1, 1));
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            if (jVar == i0.ANNO_PERSICO) {
                return PersianCalendar.f112956o.g(i10) ? 366 : 365;
            }
            throw new IllegalArgumentException("Invalid era: " + jVar);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(PersianCalendar persianCalendar) {
            return PersianCalendar.f112956o.j(persianCalendar, h0.STD_OFFSET);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public PersianCalendar f(long j10) {
            return PersianCalendar.f112956o.k(j10, h0.STD_OFFSET);
        }

        i(a aVar) {
        }
    }

    public enum j implements net.time4j.engine.w {
        YEARS(3.155694336E7d),
        MONTHS(2629745.28d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        j(double d10) {
            this.length = d10;
        }

        public int a(PersianCalendar persianCalendar, PersianCalendar persianCalendar2) {
            return (int) persianCalendar.U(persianCalendar2, this);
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
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", PersianCalendar.class, i0.class, 'G');
        f112948g = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", PersianCalendar.class, 1, 3000, 'y', null, null);
        f112949h = jVar;
        net.time4j.calendar.service.i iVar2 = new net.time4j.calendar.service.i("MONTH_OF_YEAR", PersianCalendar.class, j0.class, 'M');
        f112950i = iVar2;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", PersianCalendar.class, 1, 31, 'd');
        f112951j = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", PersianCalendar.class, 1, 365, 'D');
        f112952k = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(PersianCalendar.class, E0());
        f112953l = kVar;
        r0<PersianCalendar> r0Var = new r0<>(PersianCalendar.class, jVar2, kVar);
        f112954m = r0Var;
        f112955n = r0Var;
        f112956o = h0.BORKOWSKI;
        i iVar3 = new i();
        f112957p = iVar3;
        j0.c cVarM = j0.c.m(j.class, PersianCalendar.class, new f(), iVar3);
        cVarM.f(iVar, new d());
        e eVar = new e(0);
        j jVar4 = j.YEARS;
        cVarM.g(jVar, eVar, jVar4);
        g gVar = new g();
        j jVar5 = j.MONTHS;
        cVarM.g(iVar2, gVar, jVar5);
        e eVar2 = new e(2);
        j jVar6 = j.DAYS;
        cVarM.g(jVar2, eVar2, jVar6);
        cVarM.g(jVar3, new e(3), jVar6);
        cVarM.g(kVar, new s0(E0(), new a()), jVar6);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(iVar3, jVar3));
        cVarM.j(jVar4, new h(jVar4), jVar4.getLength(), Collections.singleton(jVar5));
        cVarM.j(jVar5, new h(jVar5), jVar5.getLength(), Collections.singleton(jVar4));
        j jVar7 = j.WEEKS;
        cVarM.j(jVar7, new h(jVar7), jVar7.getLength(), Collections.singleton(jVar6));
        cVarM.j(jVar6, new h(jVar6), jVar6.getLength(), Collections.singleton(jVar7));
        cVarM.h(new d.h(PersianCalendar.class, jVar2, jVar3, E0()));
        net.time4j.engine.j0<j, PersianCalendar> j0VarC = cVarM.c();
        f112958q = j0VarC;
        f112959r = net.time4j.calendar.d.i(j0VarC, E0());
        f112960s = net.time4j.calendar.d.k(j0VarC, E0());
        f112961t = net.time4j.calendar.d.j(j0VarC, E0());
        f112962u = net.time4j.calendar.d.d(j0VarC, E0());
        f112963v = net.time4j.calendar.d.c(j0VarC, E0());
    }

    PersianCalendar(int i10, int i11, int i12) {
        this.f112964a = i10;
        this.f112965b = i11;
        this.f112966c = i12;
    }

    public static i1 E0() {
        g1 g1Var = g1.SATURDAY;
        g1 g1Var2 = g1.FRIDAY;
        return i1.m(g1Var, 1, g1Var2, g1Var2);
    }

    public static boolean I0(int i10, int i11, int i12) {
        return f112957p.d(i0.ANNO_PERSICO, i10, i11, i12);
    }

    public static PersianCalendar L0() {
        return (PersianCalendar) w0.g().f(f112958q);
    }

    public static PersianCalendar O0(int i10, int i11, int i12) {
        if (f112957p.d(i0.ANNO_PERSICO, i10, i11, i12)) {
            return new PersianCalendar(i10, i11, i12);
        }
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Invalid Persian date: year=", i10, ", month=", i11, ", day=");
        sbA.append(i12);
        throw new IllegalArgumentException(sbA.toString());
    }

    public static PersianCalendar P0(int i10, j0 j0Var, int i11) {
        return O0(i10, j0Var.c(), i11);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    public static net.time4j.engine.j0<j, PersianCalendar> y0() {
        return f112958q;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public c A0(h0 h0Var) {
        net.time4j.tz.p pVar = h0.STD_OFFSET;
        h0 h0Var2 = f112956o;
        a aVar = null;
        return h0Var == h0Var2 ? new c(this, h0Var2, pVar, aVar) : new c(h0Var.k(h0Var2.j(this, pVar), pVar), h0Var, pVar, aVar);
    }

    public c B0(net.time4j.tz.p pVar) {
        if (pVar == null) {
            throw new NullPointerException("Missing timezone offset.");
        }
        h0 h0Var = h0.ASTRONOMICAL;
        return new c(h0Var.k(f112956o.j(this, h0.STD_OFFSET), pVar), h0Var, pVar, null);
    }

    public g1 C0() {
        return g1.k(net.time4j.base.c.d(f112957p.a(this) + 5, 7) + 1);
    }

    public int D0() {
        return ((Integer) v(f112952k)).intValue();
    }

    public i0 F0() {
        return i0.ANNO_PERSICO;
    }

    public j0 G0() {
        return j0.e(this.f112965b);
    }

    public boolean H0() {
        return K0() > 365;
    }

    public int J0() {
        return f112957p.c(i0.ANNO_PERSICO, this.f112964a, this.f112965b);
    }

    public int K0() {
        return f112957p.h(i0.ANNO_PERSICO, this.f112964a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<j, PersianCalendar> z() {
        return f112958q;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PersianCalendar) {
            PersianCalendar persianCalendar = (PersianCalendar) obj;
            if (this.f112966c == persianCalendar.f112966c && this.f112965b == persianCalendar.f112965b && this.f112964a == persianCalendar.f112964a) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f112964a * 37) + (this.f112965b * 31) + (this.f112966c * 17);
    }

    public int l() {
        return this.f112964a;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "AP-");
        String strValueOf = String.valueOf(this.f112964a);
        for (int length = strValueOf.length(); length < 4; length++) {
            sbA.append('0');
        }
        sbA.append(strValueOf);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112965b < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112965b);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112966c < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112966c);
        return sbA.toString();
    }

    public net.time4j.u<PersianCalendar> v0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    public int w() {
        return this.f112966c;
    }

    public net.time4j.u<PersianCalendar> x0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112958q;
    }

    protected PersianCalendar z0() {
        return this;
    }
}