package net.time4j.tz;

import androidx.datastore.preferences.protobuf.m2;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: TransitionResolver.java */
/* JADX INFO: loaded from: classes7.dex */
final class n implements o, Serializable {
    private static final long serialVersionUID = 1790434289322009750L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient b f114373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient g f114374b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f114372d = "Timezone provider does not expose its transition history.";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Integer, n> f114371c = new HashMap();

    /* JADX INFO: compiled from: TransitionResolver.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114375a;

        static {
            int[] iArr = new int[b.values().length];
            f114375a = iArr;
            try {
                iArr[b.PUSH_FORWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114375a[b.NEXT_VALID_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114375a[b.ABORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        for (b bVar : b.values()) {
            for (g gVar : g.values()) {
                f114371c.put(Integer.valueOf(gVar.ordinal() + (bVar.ordinal() * 2)), new n(bVar, gVar));
            }
        }
    }

    private n(b bVar, g gVar) {
        this.f114373a = bVar;
        this.f114374b = gVar;
    }

    static n e(b bVar, g gVar) {
        return f114371c.get(Integer.valueOf(gVar.ordinal() + (bVar.ordinal() * 2)));
    }

    private static void f(net.time4j.base.a aVar, net.time4j.base.g gVar, l lVar) {
        throw new IllegalArgumentException("Invalid local timestamp due to timezone transition: local-date=" + aVar + ", local-time=" + gVar + " [" + lVar.G().b() + "]");
    }

    private static long g(int i10, int i11, int i12, int i13, int i14, int i15) {
        return net.time4j.base.c.i(net.time4j.base.c.m(net.time4j.base.b.j(i10, i11, i12), 40587L), 86400L) + ((long) androidx.compose.runtime.composer.gapbuffer.b.a(i14, 60, i13 * 3600, i15));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 13);
    }

    @Override // net.time4j.tz.o
    public p a(net.time4j.base.a aVar, net.time4j.base.g gVar, l lVar) {
        b bVar;
        m mVarF = lVar.F();
        if (mVarF == null && this.f114374b == g.LATER_OFFSET && ((bVar = this.f114373a) == b.PUSH_FORWARD || bVar == b.ABORT)) {
            if (bVar != b.ABORT || !lVar.V(aVar, gVar)) {
                return lVar.H(aVar, gVar);
            }
            f(aVar, gVar, lVar);
            throw null;
        }
        if (mVarF == null) {
            throw new UnsupportedOperationException("Timezone provider does not expose its transition history.");
        }
        q qVarE = mVarF.e(aVar, gVar);
        if (qVarE != null) {
            int i10 = qVarE.i();
            if (qVarE.j()) {
                if (this.f114373a != b.ABORT) {
                    return p.s(i10);
                }
                f(aVar, gVar, lVar);
                throw null;
            }
            if (qVarE.k()) {
                if (this.f114374b == g.EARLIER_OFFSET) {
                    i10 = qVarE.f();
                }
                return p.s(i10);
            }
        }
        return mVarF.h(aVar, gVar).get(0);
    }

    @Override // net.time4j.tz.o
    public long b(net.time4j.base.a aVar, net.time4j.base.g gVar, l lVar) {
        int i10;
        int i11;
        long jG;
        int iM;
        long jG2;
        int i12;
        b bVar;
        int iL = aVar.l();
        int iU = aVar.u();
        int iW = aVar.w();
        int iB = gVar.b();
        int iC = gVar.c();
        int iQ = gVar.q();
        m mVarF = lVar.F();
        if (mVarF == null && this.f114374b == g.LATER_OFFSET && ((bVar = this.f114373a) == b.PUSH_FORWARD || bVar == b.ABORT)) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone(lVar.G().b()));
            gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(iL, iU - 1, iW, iB, iC, iQ);
            int i13 = gregorianCalendar.get(1);
            int i14 = gregorianCalendar.get(2) + 1;
            int i15 = gregorianCalendar.get(5);
            int i16 = gregorianCalendar.get(11);
            int i17 = gregorianCalendar.get(12);
            int i18 = gregorianCalendar.get(13);
            if (this.f114373a == b.ABORT && (iL != i13 || iU != i14 || iW != i15 || iB != i16 || iC != i17 || iQ != i18)) {
                f(aVar, gVar, lVar);
                throw null;
            }
            jG = g(i13, i14, i15, i16, i17, i18);
            iM = lVar.H(aVar, gVar).m();
        } else {
            if (mVarF == null) {
                throw new UnsupportedOperationException("Timezone provider does not expose its transition history.");
            }
            q qVarE = mVarF.e(aVar, gVar);
            if (qVarE != null) {
                if (qVarE.j()) {
                    int i19 = a.f114375a[this.f114373a.ordinal()];
                    if (i19 != 1) {
                        if (i19 == 2) {
                            return qVarE.e();
                        }
                        if (i19 != 3) {
                            throw new UnsupportedOperationException(this.f114373a.name());
                        }
                        f(aVar, gVar, lVar);
                        throw null;
                    }
                    jG2 = g(iL, iU, iW, iB, iC, iQ) + ((long) qVarE.g());
                    i12 = qVarE.i();
                } else {
                    i10 = iB;
                    i11 = iU;
                    if (qVarE.k()) {
                        jG2 = g(iL, i11, iW, i10, iC, iQ);
                        i12 = qVarE.i();
                        if (this.f114374b == g.EARLIER_OFFSET) {
                            i12 = qVarE.f();
                        }
                    }
                }
                return jG2 - ((long) i12);
            }
            i10 = iB;
            i11 = iU;
            jG = g(iL, i11, iW, i10, iC, iQ);
            iM = mVarF.h(aVar, gVar).get(0).m();
        }
        return jG - ((long) iM);
    }

    @Override // net.time4j.tz.o
    public o c(g gVar) {
        if (gVar == this.f114374b) {
            return this;
        }
        b bVar = this.f114373a;
        bVar.getClass();
        return e(bVar, gVar);
    }

    int d() {
        return this.f114374b.ordinal() + (this.f114373a.ordinal() * 2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        m2.a(n.class, sb2, ":[gap=");
        sb2.append(this.f114373a);
        sb2.append(",overlap=");
        sb2.append(this.f114374b);
        sb2.append(']');
        return sb2.toString();
    }
}