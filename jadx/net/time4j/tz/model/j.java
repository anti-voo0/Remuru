package net.time4j.tz.model;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.time4j.d0;
import net.time4j.engine.b0;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.n0;
import net.time4j.tz.p;
import net.time4j.tz.q;

/* JADX INFO: compiled from: RuleBasedTransitionModel.java */
/* JADX INFO: loaded from: classes7.dex */
final class j extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f114363g = (int) (net.time4j.base.b.l(b0.MODIFIED_JULIAN_DATE.h(l.l(100), b0.UNIX)) >> 32);
    private static final long serialVersionUID = 2456700806862862287L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient q f114364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient List<d> f114365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient ConcurrentMap<Integer, List<q>> f114366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient List<q> f114367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient boolean f114368f;

    /* JADX INFO: compiled from: RuleBasedTransitionModel.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114369a;

        static {
            int[] iArr = new int[i.values().length];
            f114369a = iArr;
            try {
                iArr[i.UTC_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114369a[i.STANDARD_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114369a[i.WALL_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    j(q qVar, List<d> list, boolean z10) {
        q qVar2;
        this.f114366d = new ConcurrentHashMap();
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Missing daylight saving rules.");
        }
        if (list.size() >= 128) {
            throw new IllegalArgumentException("Too many daylight saving rules: " + list);
        }
        list = z10 ? new ArrayList(list) : list;
        Collections.sort(list, k.INSTANCE);
        String strA = null;
        if (list.size() > 1) {
            for (d dVar : list) {
                if (strA == null) {
                    strA = dVar.a();
                } else if (!strA.equals(dVar.a())) {
                    throw new IllegalArgumentException("Rules with different calendar systems not permitted.");
                }
            }
        }
        this.f114368f = "iso8601".equals(strA);
        if (qVar.e() != Long.MIN_VALUE) {
            if (qVar.i() != v(qVar.e(), qVar, list).f()) {
                throw new IllegalArgumentException("Inconsistent model: " + qVar + " / " + list);
            }
            qVar2 = qVar;
        } else {
            if (qVar.d() != 0) {
                throw new IllegalArgumentException("Initial transition must not have any dst-offset: " + qVar);
            }
            qVar2 = new q(((d0) d0.t0().n0()).j(), qVar.h(), qVar.h(), 0);
        }
        this.f114364b = qVar2;
        List<d> listUnmodifiableList = Collections.unmodifiableList(list);
        this.f114365c = listUnmodifiableList;
        this.f114367e = B(qVar2, listUnmodifiableList, 0L, l.l(1));
    }

    private List<q> A(net.time4j.base.a aVar) {
        return z(this.f114365c.get(0).i(aVar));
    }

    static List<q> B(q qVar, List<d> list, long j10, long j11) {
        List<d> list2 = list;
        long j12 = j10;
        long jE = qVar.e();
        if (j12 > j11) {
            throw new IllegalArgumentException("Start after end.");
        }
        if (j11 <= jE || j12 == j11) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int iH = qVar.h();
        int iD = Integer.MIN_VALUE;
        int i10 = 0;
        while (true) {
            int i11 = i10 % size;
            d dVar = list2.get(i11);
            d dVar2 = list2.get(((i10 - 1) + size) % size);
            int iX = x(dVar, iH, dVar2.e());
            if (i10 == 0) {
                iD = D(dVar, Math.max(j12, jE) + ((long) iX));
            } else if (i11 == 0) {
                iD++;
            }
            long jY = y(dVar, iD, iX);
            i10++;
            if (jY >= j11) {
                return Collections.unmodifiableList(arrayList);
            }
            if (jY >= j10 && jY > jE) {
                arrayList.add(new q(jY, dVar2.e() + iH, dVar.e() + iH, dVar.e()));
            }
            list2 = list;
            j12 = j10;
        }
    }

    private static int D(d dVar, long j10) {
        return dVar.h(b0.MODIFIED_JULIAN_DATE.h(net.time4j.base.c.b(j10, 86400), b0.UNIX));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private static q v(long j10, q qVar, List<d> list) {
        long jMax = Math.max(j10, qVar.e());
        int iH = qVar.h();
        int size = list.size();
        int iD = Integer.MIN_VALUE;
        q qVar2 = null;
        int i10 = 0;
        while (qVar2 == null) {
            int i11 = i10 % size;
            d dVar = list.get(i11);
            d dVar2 = list.get(((i10 - 1) + size) % size);
            int iX = x(dVar, iH, dVar2.e());
            if (i10 == 0) {
                iD = D(dVar, ((long) iX) + jMax);
            } else if (i11 == 0) {
                iD++;
            }
            long jY = y(dVar, iD, iX);
            if (jY > jMax) {
                qVar2 = new q(jY, dVar2.e() + iH, dVar.e() + iH, dVar.e());
            }
            i10++;
        }
        return qVar2;
    }

    private Object writeReplace() {
        return new SPX(this, 125);
    }

    private static int x(d dVar, int i10, int i11) {
        i iVarD = dVar.d();
        int i12 = a.f114369a[iVarD.ordinal()];
        if (i12 == 1) {
            return 0;
        }
        if (i12 == 2) {
            return i10;
        }
        if (i12 == 3) {
            return i10 + i11;
        }
        throw new UnsupportedOperationException(iVarD.name());
    }

    private static long y(d dVar, int i10, int i11) {
        l0 l0VarB = dVar.b(i10);
        m0 m0VarF = dVar.f();
        l0VarB.getClass();
        return n0.E0(l0VarB, m0VarF).b0(p.s(i11)).j();
    }

    private List<q> z(int i10) {
        List<q> listPutIfAbsent;
        Integer numValueOf = Integer.valueOf(i10);
        List<q> listUnmodifiableList = this.f114366d.get(numValueOf);
        if (listUnmodifiableList == null) {
            ArrayList arrayList = new ArrayList();
            int iH = this.f114364b.h();
            int size = this.f114365c.size();
            for (int i11 = 0; i11 < size; i11++) {
                d dVar = this.f114365c.get(i11);
                d dVar2 = this.f114365c.get(((i11 - 1) + size) % size);
                arrayList.add(new q(y(dVar, i10, x(dVar, iH, dVar2.e())), dVar2.e() + iH, dVar.e() + iH, dVar.e()));
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            if (i10 <= f114363g && this.f114368f && (listPutIfAbsent = this.f114366d.putIfAbsent(numValueOf, listUnmodifiableList)) != null) {
                return listPutIfAbsent;
            }
        }
        return listUnmodifiableList;
    }

    List<p> C(net.time4j.base.a aVar, long j10) {
        long jE = this.f114364b.e();
        int i10 = this.f114364b.i();
        if (j10 <= jE + ((long) Math.max(this.f114364b.f(), i10))) {
            return l.q(i10);
        }
        for (q qVar : A(aVar)) {
            long jE2 = qVar.e();
            int i11 = qVar.i();
            if (qVar.j()) {
                if (j10 < ((long) qVar.f()) + jE2) {
                    return l.q(qVar.f());
                }
                if (j10 < jE2 + ((long) i11)) {
                    return Collections.EMPTY_LIST;
                }
            } else if (!qVar.k()) {
                continue;
            } else {
                if (j10 < ((long) i11) + jE2) {
                    return l.q(qVar.f());
                }
                if (j10 < jE2 + ((long) qVar.f())) {
                    return l.r(i11, qVar.f());
                }
            }
            i10 = i11;
        }
        return l.q(i10);
    }

    @Override // net.time4j.tz.m
    public List<q> a() {
        return this.f114367e;
    }

    @Override // net.time4j.tz.m
    public q b(net.time4j.base.f fVar) {
        long jE = this.f114364b.e();
        q qVar = null;
        if (fVar.j() <= jE) {
            return null;
        }
        int iH = this.f114364b.h();
        int size = this.f114365c.size();
        int i10 = 0;
        d dVar = this.f114365c.get(0);
        int i11 = size - 1;
        int iD = D(dVar, fVar.j() + ((long) x(dVar, iH, this.f114365c.get(i11).e())));
        List<q> listZ = z(iD);
        while (true) {
            if (i10 >= size) {
                break;
            }
            q qVar2 = listZ.get(i10);
            long jE2 = qVar2.e();
            if (fVar.j() >= jE2) {
                if (jE2 > jE) {
                    qVar = qVar2;
                }
                i10++;
            } else if (qVar == null) {
                q qVar3 = i10 == 0 ? z(iD - 1).get(i11) : listZ.get(i10 - 1);
                if (qVar3.e() > jE) {
                    return qVar3;
                }
            }
        }
        return qVar;
    }

    @Override // net.time4j.tz.model.l, net.time4j.tz.m
    public boolean c() {
        Iterator<d> it = this.f114365c.iterator();
        while (it.hasNext()) {
            if (it.next().e() < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.tz.m
    public void d(Appendable appendable) throws IOException {
        appendable.append("*** Last rules:").append(l.f114370a);
        Iterator<d> it = this.f114365c.iterator();
        while (it.hasNext()) {
            appendable.append(">>> ").append(it.next().toString()).append(l.f114370a);
        }
    }

    @Override // net.time4j.tz.m
    public q e(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return t(aVar, l.s(aVar, gVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f114364b.equals(jVar.f114364b) && this.f114365c.equals(jVar.f114365c)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.tz.m
    public List<q> f(net.time4j.base.f fVar, net.time4j.base.f fVar2) {
        return B(this.f114364b, this.f114365c, fVar.j(), fVar2.j());
    }

    @Override // net.time4j.tz.m
    public p g() {
        return p.s(this.f114364b.i());
    }

    @Override // net.time4j.tz.m
    public List<p> h(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return C(aVar, l.s(aVar, gVar));
    }

    public int hashCode() {
        return (this.f114365c.hashCode() * 37) + (this.f114364b.hashCode() * 17);
    }

    @Override // net.time4j.tz.m
    public q i(net.time4j.base.f fVar) {
        return v(fVar.j(), this.f114364b, this.f114365c);
    }

    q t(net.time4j.base.a aVar, long j10) {
        if (j10 <= this.f114364b.e() + ((long) Math.max(this.f114364b.f(), this.f114364b.i()))) {
            return null;
        }
        for (q qVar : A(aVar)) {
            long jE = qVar.e();
            if (qVar.j()) {
                if (j10 < ((long) qVar.f()) + jE) {
                    return null;
                }
                if (j10 < jE + ((long) qVar.i())) {
                    return qVar;
                }
            } else if (!qVar.k()) {
                continue;
            } else {
                if (j10 < ((long) qVar.i()) + jE) {
                    return null;
                }
                if (j10 < jE + ((long) qVar.f())) {
                    return qVar;
                }
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(256);
        m2.a(j.class, sb2, "[initial=");
        sb2.append(this.f114364b);
        sb2.append(",rules=");
        sb2.append(this.f114365c);
        sb2.append(']');
        return sb2.toString();
    }

    q u() {
        return this.f114364b;
    }

    List<d> w() {
        return this.f114365c;
    }

    j(p pVar, List<d> list) {
        this(pVar, list, true);
    }

    j(p pVar, List<d> list, boolean z10) {
        this(new q(Long.MIN_VALUE, pVar.m(), pVar.m(), 0), list, z10);
    }
}