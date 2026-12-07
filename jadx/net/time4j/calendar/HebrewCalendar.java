package net.time4j.calendar;

import androidx.camera.camera2.internal.o3;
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
import net.time4j.calendar.u;
import net.time4j.engine.j0;
import net.time4j.g1;
import net.time4j.i1;
import net.time4j.w0;

/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("hebrew")
public final class HebrewCalendar extends net.time4j.engine.n<k, HebrewCalendar> implements net.time4j.format.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f112713d = ((Long) net.time4j.l0.x1(-3760, 9, 7).v(net.time4j.engine.b0.RATA_DIE)).longValue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f112714e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f112715f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f112716g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @net.time4j.engine.d0(format = "G")
    public static final net.time4j.engine.q<t> f112717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @net.time4j.engine.d0(format = "y")
    public static final o0<Integer, HebrewCalendar> f112718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final o0<u, HebrewCalendar> f112719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final o0<Integer, HebrewCalendar> f112720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @net.time4j.engine.d0(format = "D")
    public static final o0<Integer, HebrewCalendar> f112721l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @net.time4j.engine.d0(format = "E")
    public static final o0<g1, HebrewCalendar> f112722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final r0<HebrewCalendar> f112723n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @net.time4j.engine.d0(format = "F")
    public static final g0<HebrewCalendar> f112724o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final o<HebrewCalendar> f112725p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final net.time4j.engine.j0<k, HebrewCalendar> f112726q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final o0<g1, HebrewCalendar> f112727r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final o0<Integer, HebrewCalendar> f112728s;
    private static final long serialVersionUID = -4183006723190472312L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final o0<Integer, HebrewCalendar> f112729t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o0<Integer, HebrewCalendar> f112730u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o0<Integer, HebrewCalendar> f112731v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f112732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient u f112733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f112734c;

    private static class SPX implements Externalizable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f112735b = 12;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f112736a;

        public SPX() {
        }

        private HebrewCalendar a(ObjectInput objectInput) throws IOException {
            return HebrewCalendar.b1(objectInput.readInt(), u.h(objectInput.readByte()), objectInput.readByte());
        }

        private void b(ObjectOutput objectOutput) throws IOException {
            HebrewCalendar hebrewCalendar = (HebrewCalendar) this.f112736a;
            objectOutput.writeInt(hebrewCalendar.l());
            objectOutput.writeByte(hebrewCalendar.I0().e());
            objectOutput.writeByte(hebrewCalendar.w());
        }

        private Object readResolve() throws ObjectStreamException {
            return this.f112736a;
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput objectInput) throws IOException {
            if (objectInput.readByte() != 12) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f112736a = a(objectInput);
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput objectOutput) throws IOException {
            objectOutput.writeByte(12);
            b(objectOutput);
        }

        SPX(Object obj) {
            this.f112736a = obj;
        }
    }

    static class a extends net.time4j.calendar.service.i<u, HebrewCalendar> {
        a(String str, Class cls, Class cls2, char c10) {
            super(str, cls, cls2, c10);
        }

        @Override // net.time4j.calendar.service.i, net.time4j.format.l
        public boolean L0(net.time4j.engine.r<?> rVar, int i10) {
            if (i10 < 1 || i10 > 13) {
                return false;
            }
            rVar.H(i.INSTANCE, i10);
            return true;
        }

        @Override // net.time4j.calendar.service.i
        protected boolean W(net.time4j.engine.p pVar) {
            return HebrewCalendar.Q0(pVar.s(HebrewCalendar.f112718i));
        }

        @Override // net.time4j.calendar.service.i
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public int E(u uVar, net.time4j.engine.p pVar, net.time4j.engine.d dVar) {
            int i10 = c.f112737a[((u.a) dVar.b(u.f(), u.a.CIVIL)).ordinal()];
            return i10 != 1 ? i10 != 2 ? d0(uVar) : uVar.a(W(pVar)) : uVar.b(W(pVar));
        }
    }

    static class b implements net.time4j.engine.t<HebrewCalendar, net.time4j.engine.l<HebrewCalendar>> {
        b() {
        }

        public net.time4j.engine.l<HebrewCalendar> a(HebrewCalendar hebrewCalendar) {
            return HebrewCalendar.f112725p;
        }

        @Override // net.time4j.engine.t
        public net.time4j.engine.l<HebrewCalendar> apply(HebrewCalendar hebrewCalendar) {
            return HebrewCalendar.f112725p;
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f112738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f112739c;

        static {
            int[] iArr = new int[k.values().length];
            f112739c = iArr;
            try {
                iArr[k.YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112739c[k.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112739c[k.WEEKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f112739c[k.DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[u.values().length];
            f112738b = iArr2;
            try {
                iArr2[u.IYAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f112738b[u.TAMUZ.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f112738b[u.ELUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f112738b[u.TEVET.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f112738b[u.ADAR_II.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f112738b[u.HESHVAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f112738b[u.KISLEV.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr3 = new int[u.a.values().length];
            f112737a = iArr3;
            try {
                iArr3[u.a.CIVIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f112737a[u.a.BIBLICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private static class d implements net.time4j.engine.a0<HebrewCalendar, t> {
        private d() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HebrewCalendar hebrewCalendar) {
            return HebrewCalendar.f112718i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HebrewCalendar hebrewCalendar) {
            return HebrewCalendar.f112718i;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public t u(HebrewCalendar hebrewCalendar) {
            return t.ANNO_MUNDI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public t v(HebrewCalendar hebrewCalendar) {
            return t.ANNO_MUNDI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public t p(HebrewCalendar hebrewCalendar) {
            return t.ANNO_MUNDI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HebrewCalendar hebrewCalendar, t tVar) {
            return tVar != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HebrewCalendar o(HebrewCalendar hebrewCalendar, t tVar, boolean z10) {
            if (tVar != null) {
                return hebrewCalendar;
            }
            throw new IllegalArgumentException("Missing era value.");
        }

        d(a aVar) {
        }
    }

    private static class e implements net.time4j.engine.o0<HebrewCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f112740a;

        e(k kVar) {
            this.f112740a = kVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[PHI: r5
          0x0070: PHI (r5v3 int) = (r5v2 int), (r5v5 int) binds: [B:35:0x007f, B:27:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public HebrewCalendar b(HebrewCalendar hebrewCalendar, long j10) {
            int i10;
            int i11 = c.f112739c[this.f112740a.ordinal()];
            if (i11 == 1) {
                int iG = net.time4j.base.c.g(net.time4j.base.c.f(hebrewCalendar.f112732a, j10));
                if (iG < 1 || iG > 9999) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Resulting year out of bounds: ", iG));
                }
                u uVar = hebrewCalendar.f112733b;
                if (uVar == u.ADAR_I && !HebrewCalendar.Q0(iG)) {
                    uVar = u.SHEVAT;
                }
                return new HebrewCalendar(iG, uVar, Math.min(hebrewCalendar.f112734c, HebrewCalendar.W0(iG, uVar)), null);
            }
            if (i11 != 2) {
                if (i11 == 3) {
                    j10 = net.time4j.base.c.i(j10, 7L);
                } else if (i11 != 4) {
                    throw new UnsupportedOperationException(this.f112740a.name());
                }
                return (HebrewCalendar) HebrewCalendar.f112725p.f(net.time4j.base.c.f(HebrewCalendar.f112725p.a(hebrewCalendar), j10));
            }
            int i12 = hebrewCalendar.f112732a;
            int iE = hebrewCalendar.f112733b.e();
            for (long jAbs = Math.abs(j10); jAbs > 0; jAbs--) {
                if (j10 > 0) {
                    i10 = iE + 1;
                    if (i10 == 6 && !HebrewCalendar.Q0(i12)) {
                        iE += 2;
                    } else if (i10 == 14) {
                        i12++;
                        iE = 1;
                    } else {
                        iE = i10;
                    }
                } else {
                    i10 = iE - 1;
                    if (i10 == 6 && !HebrewCalendar.Q0(i12)) {
                        iE -= 2;
                    } else if (i10 == 0) {
                        i12--;
                        iE = 13;
                    }
                }
            }
            u uVarH = u.h(iE);
            return HebrewCalendar.b1(i12, uVarH, Math.min(hebrewCalendar.f112734c, HebrewCalendar.W0(i12, uVarH)));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(HebrewCalendar hebrewCalendar, HebrewCalendar hebrewCalendar2) {
            HebrewCalendar hebrewCalendar3;
            HebrewCalendar hebrewCalendar4;
            int i10 = c.f112739c[this.f112740a.ordinal()];
            if (i10 == 1) {
                int i11 = hebrewCalendar2.f112732a - hebrewCalendar.f112732a;
                if (i11 > 0) {
                    if (hebrewCalendar2.f112733b.e() < hebrewCalendar.f112733b.e() || (hebrewCalendar2.f112733b.e() == hebrewCalendar.f112733b.e() && hebrewCalendar2.f112734c < hebrewCalendar.f112734c)) {
                        i11--;
                    }
                } else if (i11 < 0 && (hebrewCalendar2.f112733b.e() > hebrewCalendar.f112733b.e() || (hebrewCalendar2.f112733b.e() == hebrewCalendar.f112733b.e() && hebrewCalendar2.f112734c > hebrewCalendar.f112734c))) {
                    i11++;
                }
                return i11;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return HebrewCalendar.f112725p.a(hebrewCalendar2) - HebrewCalendar.f112725p.a(hebrewCalendar);
                    }
                    throw new UnsupportedOperationException(this.f112740a.name());
                }
                k.DAYS.getClass();
                return ((int) hebrewCalendar.U(hebrewCalendar2, r0)) / 7;
            }
            boolean zN = hebrewCalendar.n(hebrewCalendar2);
            if (zN) {
                hebrewCalendar4 = hebrewCalendar;
                hebrewCalendar3 = hebrewCalendar2;
            } else {
                hebrewCalendar3 = hebrewCalendar;
                hebrewCalendar4 = hebrewCalendar2;
            }
            int i12 = hebrewCalendar3.f112732a;
            int iE = hebrewCalendar3.f112733b.e();
            int i13 = 0;
            while (true) {
                if (i12 >= hebrewCalendar4.f112732a && (i12 != hebrewCalendar4.f112732a || iE >= hebrewCalendar4.f112733b.e())) {
                    break;
                }
                int i14 = iE + 1;
                i13++;
                if (i14 == 6 && !HebrewCalendar.Q0(i12)) {
                    iE += 2;
                } else if (i14 == 14) {
                    i12++;
                    iE = 1;
                } else {
                    iE = i14;
                }
            }
            if (i13 > 0 && hebrewCalendar3.f112734c > hebrewCalendar4.f112734c) {
                i13--;
            }
            if (zN) {
                i13 = -i13;
            }
            return i13;
        }
    }

    private static class f implements net.time4j.engine.e0<HebrewCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f112741a;

        f(int i10) {
            this.f112741a = i10;
        }

        private int f(HebrewCalendar hebrewCalendar) {
            int i10 = this.f112741a;
            if (i10 == 0) {
                return 9999;
            }
            if (i10 == 2) {
                return HebrewCalendar.W0(hebrewCalendar.f112732a, hebrewCalendar.f112733b);
            }
            if (i10 == 3) {
                return HebrewCalendar.Y0(hebrewCalendar.f112732a);
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112741a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HebrewCalendar hebrewCalendar) {
            if (this.f112741a == 0) {
                return HebrewCalendar.f112719j;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HebrewCalendar hebrewCalendar) {
            if (this.f112741a == 0) {
                return HebrewCalendar.f112719j;
            }
            return null;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(HebrewCalendar hebrewCalendar) {
            int i10 = this.f112741a;
            if (i10 == 0) {
                return hebrewCalendar.f112732a;
            }
            if (i10 == 2) {
                return hebrewCalendar.f112734c;
            }
            if (i10 != 3) {
                throw new UnsupportedOperationException("Unknown element index: " + this.f112741a);
            }
            boolean zQ0 = HebrewCalendar.Q0(hebrewCalendar.f112732a);
            int iC = 0;
            for (int i11 = 1; i11 < hebrewCalendar.f112733b.e(); i11++) {
                if (zQ0 || i11 != 6) {
                    iC += HebrewCalendar.f112725p.c(t.ANNO_MUNDI, hebrewCalendar.f112732a, i11);
                }
            }
            return iC + hebrewCalendar.f112734c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(HebrewCalendar hebrewCalendar) {
            return Integer.valueOf(f(hebrewCalendar));
        }

        public Integer j(HebrewCalendar hebrewCalendar) {
            int i10 = this.f112741a;
            if (i10 == 0 || i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112741a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer p(HebrewCalendar hebrewCalendar) {
            return Integer.valueOf(getInt(hebrewCalendar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean k(HebrewCalendar hebrewCalendar, int i10) {
            return i10 <= f(hebrewCalendar) && 1 <= i10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean l(HebrewCalendar hebrewCalendar, Integer num) {
            if (num == null) {
                return false;
            }
            j(hebrewCalendar);
            Integer num2 = 1;
            return num2.compareTo(num) <= 0 && u(hebrewCalendar).compareTo(num) >= 0;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public HebrewCalendar d(HebrewCalendar hebrewCalendar, int i10, boolean z10) {
            if (!k(hebrewCalendar, i10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
            }
            int i11 = this.f112741a;
            if (i11 == 0) {
                return HebrewCalendar.b1(i10, hebrewCalendar.I0(), Math.min(hebrewCalendar.f112734c, HebrewCalendar.f112725p.c(t.ANNO_MUNDI, i10, hebrewCalendar.f112733b.e())));
            }
            if (i11 == 2) {
                return new HebrewCalendar(hebrewCalendar.f112732a, hebrewCalendar.f112733b, i10, null);
            }
            if (i11 == 3) {
                return hebrewCalendar.f0(net.time4j.engine.i.i(i10 - getInt(hebrewCalendar)));
            }
            throw new UnsupportedOperationException("Unknown element index: " + this.f112741a);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public HebrewCalendar o(HebrewCalendar hebrewCalendar, Integer num, boolean z10) {
            if (num != null) {
                return d(hebrewCalendar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing new value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            j((HebrewCalendar) obj);
            return 1;
        }
    }

    private static class g implements net.time4j.engine.u<HebrewCalendar> {
        private g() {
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HebrewCalendar k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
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
            return (HebrewCalendar) net.time4j.d0.B0(eVar.a()).i1(HebrewCalendar.f112726q, kVarG, (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p())).k();
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public HebrewCalendar d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            u uVarH;
            int iS = rVar.s(HebrewCalendar.f112718i);
            if (iS == Integer.MIN_VALUE) {
                rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Missing Hebrew year.");
                return null;
            }
            i iVar = i.INSTANCE;
            int i10 = 1;
            if (rVar.o(iVar)) {
                int iS2 = rVar.s(iVar);
                int i11 = c.f112737a[((u.a) dVar.b(u.f(), u.a.CIVIL)).ordinal()];
                uVarH = i11 != 1 ? i11 != 2 ? u.h(iS2) : u.i(iS2, HebrewCalendar.Q0(iS)) : u.j(iS2, HebrewCalendar.Q0(iS));
            } else {
                o0<u, HebrewCalendar> o0Var = HebrewCalendar.f112719j;
                uVarH = rVar.o(o0Var) ? (u) rVar.v(o0Var) : null;
            }
            if (uVarH != null) {
                int iS3 = rVar.s(HebrewCalendar.f112720k);
                if (iS3 != Integer.MIN_VALUE) {
                    if (HebrewCalendar.f112725p.d(t.ANNO_MUNDI, iS, uVarH.e(), iS3)) {
                        return HebrewCalendar.b1(iS, uVarH, iS3);
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Hebrew date.");
                    return null;
                }
            } else {
                int iS4 = rVar.s(HebrewCalendar.f112721l);
                if (iS4 != Integer.MIN_VALUE) {
                    if (iS4 > 0) {
                        boolean zQ0 = HebrewCalendar.Q0(iS);
                        int i12 = 0;
                        while (i10 <= 13) {
                            if (i10 != 6 || zQ0) {
                                int iW0 = HebrewCalendar.W0(iS, u.h(i10)) + i12;
                                if (iS4 <= iW0) {
                                    return HebrewCalendar.b1(iS, u.h(i10), iS4 - i12);
                                }
                                i10++;
                                i12 = iW0;
                            }
                        }
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Invalid Hebrew date.");
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(HebrewCalendar hebrewCalendar, net.time4j.engine.d dVar) {
            return hebrewCalendar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return HebrewCalendar.Z0().l() + 20;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113461b;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            return net.time4j.calendar.service.c.a("hebrew", zVar, locale);
        }

        g(a aVar) {
        }
    }

    private static class h implements net.time4j.engine.a0<HebrewCalendar, u> {
        private h() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(HebrewCalendar hebrewCalendar) {
            return HebrewCalendar.f112720k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(HebrewCalendar hebrewCalendar) {
            return HebrewCalendar.f112720k;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public u u(HebrewCalendar hebrewCalendar) {
            return u.ELUL;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public u v(HebrewCalendar hebrewCalendar) {
            return u.TISHRI;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public u p(HebrewCalendar hebrewCalendar) {
            return hebrewCalendar.f112733b;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(HebrewCalendar hebrewCalendar, u uVar) {
            if (uVar != null) {
                return uVar != u.ADAR_I || hebrewCalendar.P0();
            }
            return false;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public HebrewCalendar o(HebrewCalendar hebrewCalendar, u uVar, boolean z10) {
            if (uVar == null) {
                throw new IllegalArgumentException("Missing month.");
            }
            if (uVar != u.ADAR_I || hebrewCalendar.P0()) {
                return new HebrewCalendar(hebrewCalendar.f112732a, uVar, Math.min(hebrewCalendar.f112734c, HebrewCalendar.W0(hebrewCalendar.f112732a, uVar)), null);
            }
            throw new IllegalArgumentException("ADAR-I cannot be set in a standard year: " + hebrewCalendar);
        }

        h(a aVar) {
        }
    }

    private enum i implements net.time4j.engine.q<Integer> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: F0 */
        public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
            return ((Integer) pVar.v(this)).compareTo((Integer) pVar2.v(this));
        }

        @Override // net.time4j.engine.q
        public String S(Locale locale) {
            return name();
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Integer Y0() {
            return 1;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        public Integer a() {
            return 13;
        }

        public Integer d() {
            return 1;
        }

        @Override // net.time4j.engine.q
        public Class<Integer> getType() {
            return Integer.class;
        }

        @Override // net.time4j.engine.q
        public char l() {
            return (char) 0;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.q
        public boolean x() {
            return false;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Integer y0() {
            return 13;
        }
    }

    private static class j implements o<HebrewCalendar> {
        private j() {
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(t.ANNO_MUNDI);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            if (jVar != t.ANNO_MUNDI) {
                throw new IllegalArgumentException("Invalid era: " + jVar);
            }
            if (i10 >= 1 && i10 <= 9999 && i11 >= 1 && i11 <= 13) {
                return HebrewCalendar.W0(i10, u.h(i11));
            }
            StringBuilder sbA = o3.a("Out of bounds: year=", i10, ", month=");
            sbA.append(u.h(i11));
            throw new IllegalArgumentException(sbA.toString());
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            return jVar == t.ANNO_MUNDI && i10 >= 1 && i10 <= 9999 && i11 >= 1 && i11 <= 13 && i12 >= 1 && i12 <= c(jVar, i10, i11);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return a(new HebrewCalendar(9999, u.ELUL, 29, null));
        }

        @Override // net.time4j.engine.l
        public long g() {
            int i10 = 1;
            return a(new HebrewCalendar(i10, u.TISHRI, i10, null));
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            if (jVar != t.ANNO_MUNDI) {
                throw new IllegalArgumentException("Invalid era: " + jVar);
            }
            if (i10 < 1 || i10 > 9999) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: year=", i10));
            }
            return HebrewCalendar.Y0(i10);
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public long a(HebrewCalendar hebrewCalendar) {
            long jH = (net.time4j.engine.b0.UTC.h(HebrewCalendar.O0(hebrewCalendar.f112732a), net.time4j.engine.b0.RATA_DIE) + ((long) hebrewCalendar.f112734c)) - 1;
            boolean zQ0 = HebrewCalendar.Q0(hebrewCalendar.f112732a);
            int iE = hebrewCalendar.f112733b.e();
            for (int i10 = 1; i10 < iE; i10++) {
                if (zQ0 || i10 != 6) {
                    jH += (long) HebrewCalendar.W0(hebrewCalendar.f112732a, u.h(i10));
                }
            }
            return jH;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public HebrewCalendar f(long j10) {
            long jH = net.time4j.engine.b0.RATA_DIE.h(j10, net.time4j.engine.b0.UTC);
            int iB = (int) net.time4j.base.c.b((jH - HebrewCalendar.f112713d) * 98496, 35975351);
            int i10 = iB - 1;
            while (HebrewCalendar.O0(iB) <= jH) {
                i10 = iB;
                iB++;
            }
            long jO0 = jH - (HebrewCalendar.O0(i10) - 1);
            boolean zQ0 = HebrewCalendar.Q0(i10);
            int i11 = 1;
            for (int i12 = 1; i12 < 13; i12++) {
                if (i12 != 6 || zQ0) {
                    long jW0 = jO0 - ((long) HebrewCalendar.W0(i10, u.h(i12)));
                    if (jW0 <= 0) {
                        break;
                    }
                    i11 = i12 + 1;
                    jO0 = jW0;
                } else {
                    i11 = i12 + 1;
                }
            }
            return HebrewCalendar.b1(i10, u.h(i11), (int) jO0);
        }

        j(a aVar) {
        }
    }

    public enum k implements net.time4j.engine.w {
        YEARS(3.155732352E7d),
        MONTHS(2592000.0d),
        WEEKS(604800.0d),
        DAYS(86400.0d);

        private final transient double length;

        k(double d10) {
            this.length = d10;
        }

        public int a(HebrewCalendar hebrewCalendar, HebrewCalendar hebrewCalendar2) {
            return (int) hebrewCalendar.U(hebrewCalendar2, this);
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
        net.time4j.calendar.service.i iVar = new net.time4j.calendar.service.i("ERA", HebrewCalendar.class, t.class, 'G');
        f112717h = iVar;
        net.time4j.calendar.service.j jVar = new net.time4j.calendar.service.j("YEAR_OF_ERA", HebrewCalendar.class, 1, 9999, 'y', null, null);
        f112718i = jVar;
        a aVar = new a("MONTH_OF_YEAR", HebrewCalendar.class, u.class, 'M');
        f112719j = aVar;
        net.time4j.calendar.service.j jVar2 = new net.time4j.calendar.service.j("DAY_OF_MONTH", HebrewCalendar.class, 1, 30, 'd');
        f112720k = jVar2;
        net.time4j.calendar.service.j jVar3 = new net.time4j.calendar.service.j("DAY_OF_YEAR", HebrewCalendar.class, 1, 355, 'D');
        f112721l = jVar3;
        net.time4j.calendar.service.k kVar = new net.time4j.calendar.service.k(HebrewCalendar.class, G0());
        f112722m = kVar;
        r0<HebrewCalendar> r0Var = new r0<>(HebrewCalendar.class, jVar2, kVar);
        f112723n = r0Var;
        f112724o = r0Var;
        j jVar4 = new j();
        f112725p = jVar4;
        j0.c cVarM = j0.c.m(k.class, HebrewCalendar.class, new g(), jVar4);
        cVarM.f(iVar, new d());
        f fVar = new f(0);
        k kVar2 = k.YEARS;
        cVarM.g(jVar, fVar, kVar2);
        h hVar = new h();
        k kVar3 = k.MONTHS;
        cVarM.g(aVar, hVar, kVar3);
        f fVar2 = new f(2);
        k kVar4 = k.DAYS;
        cVarM.g(jVar2, fVar2, kVar4);
        cVarM.g(jVar3, new f(3), kVar4);
        cVarM.g(kVar, new s0(G0(), new b()), kVar4);
        cVarM.f(r0Var, new r0.a(r0Var));
        cVarM.f(net.time4j.calendar.d.f113148a, new l0(jVar4, jVar3));
        cVarM.j(kVar2, new e(kVar2), kVar2.getLength(), Collections.singleton(kVar3));
        cVarM.j(kVar3, new e(kVar3), kVar3.getLength(), Collections.singleton(kVar2));
        k kVar5 = k.WEEKS;
        cVarM.j(kVar5, new e(kVar5), kVar5.getLength(), Collections.singleton(kVar4));
        cVarM.j(kVar4, new e(kVar4), kVar4.getLength(), Collections.singleton(kVar5));
        cVarM.h(new d.h(HebrewCalendar.class, jVar2, jVar3, G0()));
        net.time4j.engine.j0<k, HebrewCalendar> j0VarC = cVarM.c();
        f112726q = j0VarC;
        f112727r = net.time4j.calendar.d.i(j0VarC, G0());
        f112728s = net.time4j.calendar.d.k(j0VarC, G0());
        f112729t = net.time4j.calendar.d.j(j0VarC, G0());
        f112730u = net.time4j.calendar.d.d(j0VarC, G0());
        f112731v = net.time4j.calendar.d.c(j0VarC, G0());
    }

    /* synthetic */ HebrewCalendar(int i10, u uVar, int i11, a aVar) {
        this(i10, uVar, i11);
    }

    public static net.time4j.engine.j0<k, HebrewCalendar> A0() {
        return f112726q;
    }

    public static i1 G0() {
        return i1.m(g1.SUNDAY, 1, g1.FRIDAY, g1.SATURDAY);
    }

    private static int J0(int i10) {
        int iFloor = (int) Math.floor((L0(i10, u.TISHRI) - f112713d) + 0.5d);
        int i11 = iFloor + 1;
        return (i11 * 3) % 7 < 3 ? i11 : iFloor;
    }

    private static int K0(int i10) {
        int iJ0 = J0(i10);
        if (J0(i10 + 1) - iJ0 == 356) {
            return 2;
        }
        return iJ0 - J0(i10 - 1) == 382 ? 1 : 0;
    }

    private static double L0(int i10, u uVar) {
        int iE = uVar.e();
        int i11 = iE + 6;
        if (i11 > 13) {
            i11 = iE - 7;
        }
        if (i11 < 7) {
            i10++;
        }
        return (((double) (net.time4j.base.c.a((i10 * 235) - 234, 19) + (i11 - 7))) * 29.53059413580247d) + (f112713d - 0.033796296296296297d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long O0(int i10) {
        return f112713d + ((long) J0(i10)) + ((long) K0(i10));
    }

    public static boolean Q0(int i10) {
        if (i10 >= 0) {
            return ((i10 * 7) + 1) % 19 < 7;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Hebrew year is not positive: ", i10));
    }

    public static boolean T0(int i10, u uVar, int i11) {
        return f112725p.d(t.ANNO_MUNDI, i10, uVar.e(), i11);
    }

    static int W0(int i10, u uVar) {
        switch (c.f112738b[uVar.ordinal()]) {
            case 6:
                int iY0 = Y0(i10);
                if (iY0 == 355 || iY0 == 385) {
                }
                break;
            case 7:
                int iY02 = Y0(i10);
                if (iY02 == 353 || iY02 == 383) {
                }
                break;
        }
        return 30;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int Y0(int i10) {
        return (int) (O0(i10 + 1) - O0(i10));
    }

    public static HebrewCalendar Z0() {
        return (HebrewCalendar) w0.g().f(f112726q);
    }

    public static HebrewCalendar a1(net.time4j.engine.g0 g0Var) {
        return (HebrewCalendar) w0.c().i1(f112726q, net.time4j.tz.l.e0().G(), g0Var).k();
    }

    public static HebrewCalendar b1(int i10, u uVar, int i11) {
        if (f112725p.d(t.ANNO_MUNDI, i10, uVar.e(), i11)) {
            return new HebrewCalendar(i10, uVar, i11);
        }
        throw new IllegalArgumentException("Invalid Hebrew date: year=" + i10 + ", month=" + uVar + ", day=" + i11);
    }

    public static HebrewCalendar c1(int i10, int i11, int i12) {
        return b1(i10, u.i(i11, Q0(i10)), i12);
    }

    public static HebrewCalendar d1(int i10, int i11, int i12) {
        return b1(i10, u.j(i11, Q0(i10)), i12);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this);
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public HebrewCalendar B0() {
        return (HebrewCalendar) y(s.BIRTHDAY.d(this.f112732a + 13));
    }

    public HebrewCalendar C0() {
        return (HebrewCalendar) y(s.BIRTHDAY.d(this.f112732a + 12));
    }

    protected HebrewCalendar D0() {
        return this;
    }

    public g1 E0() {
        return g1.k(net.time4j.base.c.d(f112725p.a(this) + 5, 7) + 1);
    }

    public int F0() {
        return s(f112721l);
    }

    public t H0() {
        return t.ANNO_MUNDI;
    }

    public u I0() {
        return this.f112733b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.m0
    /* JADX INFO: renamed from: M */
    public net.time4j.engine.j0<k, HebrewCalendar> z() {
        return f112726q;
    }

    public boolean P0() {
        return Q0(this.f112732a);
    }

    public boolean R0() {
        int i10 = this.f112734c;
        return (i10 == 1 && this.f112733b != u.TISHRI) || i10 == 30;
    }

    public boolean S0() {
        return this.f112732a % 7 == 0;
    }

    public int V0() {
        return W0(this.f112732a, this.f112733b);
    }

    public int X0() {
        return Y0(this.f112732a);
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HebrewCalendar) {
            HebrewCalendar hebrewCalendar = (HebrewCalendar) obj;
            if (this.f112734c == hebrewCalendar.f112734c && this.f112733b == hebrewCalendar.f112733b && this.f112732a == hebrewCalendar.f112732a) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n, net.time4j.engine.m0
    public int hashCode() {
        return (this.f112732a * 37) + (this.f112733b.e() * 31) + (this.f112734c * 17);
    }

    public int l() {
        return this.f112732a;
    }

    @Override // net.time4j.engine.m0
    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(32, "AM-");
        String strValueOf = String.valueOf(this.f112732a);
        for (int length = strValueOf.length(); length < 4; length++) {
            sbA.append('0');
        }
        sbA.append(strValueOf);
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        sbA.append(this.f112733b.name());
        sbA.append(org.objectweb.asm.signature.b.f117578c);
        if (this.f112734c < 10) {
            sbA.append('0');
        }
        sbA.append(this.f112734c);
        return sbA.toString();
    }

    public int w() {
        return this.f112734c;
    }

    public net.time4j.u<HebrewCalendar> y0(net.time4j.m0 m0Var) {
        return net.time4j.u.g(this, m0Var);
    }

    @Override // net.time4j.engine.m0, net.time4j.engine.r
    protected net.time4j.engine.x z() {
        return f112726q;
    }

    public net.time4j.u<HebrewCalendar> z0(int i10, int i11) {
        return net.time4j.u.g(this, net.time4j.m0.g1(i10, i11));
    }

    private HebrewCalendar(int i10, u uVar, int i11) {
        this.f112732a = i10;
        this.f112733b = uVar;
        this.f112734c = i11;
    }
}