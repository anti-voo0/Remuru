package net.time4j.scale;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: LeapSeconds.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements Iterable<b>, Comparator<b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f114268f = Boolean.getBoolean("net.time4j.scale.leapseconds.suppressed");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f114269g = Boolean.getBoolean("net.time4j.scale.leapseconds.final");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f114270h = System.getProperty("net.time4j.scale.leapseconds.path", "data/leapseconds.data");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final net.time4j.scale.a[] f114271i = new net.time4j.scale.a[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final d f114272j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f114273k = 63072000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f114274l = 40587;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f114275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<net.time4j.scale.a> f114276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final net.time4j.scale.a[] f114277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile net.time4j.scale.a[] f114278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f114279e;

    private d() {
        c cVar;
        int i10;
        boolean z10 = false;
        if (f114268f) {
            cVar = null;
            i10 = 0;
        } else {
            cVar = null;
            i10 = 0;
            for (c cVar2 : net.time4j.base.d.c().g(c.class)) {
                int size = cVar2.i().size();
                if (size > i10) {
                    cVar = cVar2;
                    i10 = size;
                }
            }
        }
        if (cVar == null || i10 == 0) {
            this.f114275a = null;
            this.f114276b = Collections.EMPTY_LIST;
            net.time4j.scale.a[] aVarArr = f114271i;
            this.f114277c = aVarArr;
            this.f114278d = aVarArr;
            this.f114279e = false;
            return;
        }
        TreeSet treeSet = new TreeSet(this);
        for (Map.Entry<net.time4j.base.a, Integer> entry : cVar.i().entrySet()) {
            net.time4j.base.a key = entry.getKey();
            treeSet.add(new a(key, Long.MIN_VALUE, (-62985601) + i1(key), entry.getValue().intValue()));
        }
        l0(treeSet);
        boolean z11 = f114269g;
        if (z11) {
            this.f114276b = Collections.unmodifiableList(new ArrayList(treeSet));
        } else {
            this.f114276b = new CopyOnWriteArrayList(treeSet);
        }
        net.time4j.scale.a[] aVarArrS0 = S0();
        this.f114277c = aVarArrS0;
        this.f114278d = aVarArrS0;
        this.f114275a = cVar;
        if (!z11) {
            this.f114279e = true;
            return;
        }
        boolean zB = cVar.b();
        if (zB) {
            Iterator<net.time4j.scale.a> it = this.f114276b.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().a() < 0) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            zB = z10;
        }
        this.f114279e = zB;
    }

    private net.time4j.scale.a[] S0() {
        ArrayList arrayList = new ArrayList(this.f114276b.size());
        arrayList.addAll(this.f114276b);
        Collections.reverse(arrayList);
        return (net.time4j.scale.a[]) arrayList.toArray(new net.time4j.scale.a[arrayList.size()]);
    }

    private static net.time4j.scale.a c0(net.time4j.base.a aVar, int i10, net.time4j.scale.a aVar2) {
        long jI1 = i1(aVar) - 62985601;
        return new a(aVar, jI1 + ((long) ((int) ((aVar2.c() - aVar2.b()) + ((long) i10)))), jI1, i10);
    }

    private void c1(int i10, int i11, int i12, boolean z10) {
        if (f114269g) {
            throw new IllegalStateException("Leap seconds are final, change requires edit of system property \"time4j.utc.leapseconds.final\" and reboot of JVM.");
        }
        if (f114268f) {
            throw new IllegalStateException("Leap seconds are not supported, change requires edit of system property \"time4j.utc.leapseconds.suppressed\" and reboot of JVM.");
        }
        synchronized (this) {
            try {
                net.time4j.base.b.a(i10, i11, i12);
                if (!U0()) {
                    throw new IllegalStateException("Leap seconds not activated.");
                }
                net.time4j.scale.a aVar = this.f114278d[0];
                net.time4j.base.a aVarD = aVar.d();
                if (i10 <= aVarD.l() && (i10 != aVarD.l() || (i11 <= aVarD.u() && (i11 != aVarD.u() || i12 <= aVarD.w())))) {
                    throw new IllegalArgumentException("New leap second must be after last leap second.");
                }
                this.f114276b.add(c0(this.f114275a.g(i10, i11, i12), z10 ? -1 : 1, aVar));
                this.f114278d = S0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static long i1(net.time4j.base.a aVar) {
        return net.time4j.base.c.i(net.time4j.base.c.m(net.time4j.base.b.k(aVar), f114274l), 86400L);
    }

    private static void l0(SortedSet<net.time4j.scale.a> sortedSet) {
        ArrayList arrayList = new ArrayList(sortedSet.size());
        int i10 = 0;
        for (net.time4j.scale.a aVar : sortedSet) {
            if (aVar.c() == Long.MIN_VALUE) {
                int iA = aVar.a() + i10;
                arrayList.add(new a(aVar, iA));
                i10 = iA;
            } else {
                arrayList.add(aVar);
            }
        }
        sortedSet.clear();
        sortedSet.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m0(net.time4j.base.a aVar) {
        return String.format("%1$04d-%2$02d-%3$02d", Integer.valueOf(aVar.l()), Integer.valueOf(aVar.u()), Integer.valueOf(aVar.w()));
    }

    private net.time4j.scale.a[] p0() {
        return (f114268f || f114269g) ? this.f114277c : this.f114278d;
    }

    public static d v0() {
        return f114272j;
    }

    public int M0(long j10) {
        if (j10 > 0) {
            for (net.time4j.scale.a aVar : p0()) {
                if (j10 > aVar.c()) {
                    break;
                }
                long jC = aVar.c() - ((long) aVar.a());
                if (j10 > jC) {
                    return (int) (j10 - jC);
                }
            }
        }
        return 0;
    }

    public int N0(net.time4j.base.a aVar) {
        int iL = aVar.l();
        if (iL >= 1972) {
            for (net.time4j.scale.a aVar2 : p0()) {
                net.time4j.base.a aVarD = aVar2.d();
                if (iL == aVarD.l() && aVar.u() == aVarD.u() && aVar.w() == aVarD.w()) {
                    return aVar2.a();
                }
            }
        }
        return 0;
    }

    public boolean U0() {
        return !this.f114276b.isEmpty();
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        net.time4j.base.a aVarD = bVar.d();
        net.time4j.base.a aVarD2 = bVar2.d();
        int iL = aVarD.l();
        int iL2 = aVarD2.l();
        if (iL < iL2) {
            return -1;
        }
        if (iL > iL2) {
            return 1;
        }
        int iU = aVarD.u();
        int iU2 = aVarD2.u();
        if (iU < iU2) {
            return -1;
        }
        if (iU > iU2) {
            return 1;
        }
        int iW = aVarD.w();
        int iW2 = aVarD2.w();
        if (iW < iW2) {
            return -1;
        }
        return iW == iW2 ? 0 : 1;
    }

    public boolean a1() {
        return !f114269g && U0();
    }

    public boolean b1(long j10) {
        if (j10 > 0) {
            net.time4j.scale.a[] aVarArrP0 = p0();
            int i10 = 0;
            while (true) {
                if (i10 >= aVarArrP0.length) {
                    break;
                }
                long jC = aVarArrP0[i10].c();
                if (jC == j10) {
                    if (aVarArrP0[i10].a() == 1) {
                        return true;
                    }
                } else {
                    if (jC < j10) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return false;
    }

    public void d1(int i10, int i11, int i12) {
        c1(i10, i11, i12, true);
    }

    public long e0(long j10) {
        long j11 = j10 - f114273k;
        if (j10 > 0) {
            for (net.time4j.scale.a aVar : p0()) {
                if (aVar.b() < j11) {
                    return net.time4j.base.c.f(j11, aVar.c() - aVar.b());
                }
            }
        }
        return j11;
    }

    public void e1(int i10, int i11, int i12) {
        c1(i10, i11, i12, false);
    }

    public long f1(long j10) {
        if (j10 <= 0) {
            return j10 + f114273k;
        }
        net.time4j.scale.a[] aVarArrP0 = p0();
        boolean z10 = this.f114279e;
        for (net.time4j.scale.a aVar : aVarArrP0) {
            if (aVar.c() - ((long) aVar.a()) < j10 || (z10 && aVar.a() < 0 && aVar.c() < j10)) {
                j10 = net.time4j.base.c.f(j10, aVar.b() - aVar.c());
                break;
            }
        }
        return j10 + f114273k;
    }

    public boolean g1() {
        return this.f114279e;
    }

    public int getCount() {
        return p0().length;
    }

    @Override // java.lang.Iterable
    public Iterator<b> iterator() {
        return Collections.unmodifiableList(Arrays.asList(p0())).iterator();
    }

    public int n0(net.time4j.base.f fVar) {
        long j10 = fVar.j();
        return net.time4j.base.c.g((e0(j10) + f114273k) - j10);
    }

    public net.time4j.base.a o0() {
        if (U0()) {
            return this.f114275a.c();
        }
        throw new IllegalStateException("Leap seconds not activated.");
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(2048, "[PROVIDER=");
        sbA.append(this.f114275a);
        if (this.f114275a != null) {
            sbA.append(",EXPIRES=");
            sbA.append(m0(o0()));
        }
        sbA.append(",EVENTS=[");
        if (U0()) {
            boolean z10 = true;
            for (net.time4j.scale.a aVar : this.f114276b) {
                if (z10) {
                    z10 = false;
                } else {
                    sbA.append('|');
                }
                sbA.append(aVar);
            }
        } else {
            sbA.append("NOT SUPPORTED");
        }
        sbA.append("]]");
        return sbA.toString();
    }

    public b w0(long j10) {
        net.time4j.scale.a[] aVarArrP0 = p0();
        net.time4j.scale.a aVar = null;
        int i10 = 0;
        while (i10 < aVarArrP0.length) {
            net.time4j.scale.a aVar2 = aVarArrP0[i10];
            if (j10 >= aVar2.c()) {
                break;
            }
            i10++;
            aVar = aVar2;
        }
        return aVar;
    }

    /* JADX INFO: compiled from: LeapSeconds.java */
    private static class a implements net.time4j.scale.a, Serializable {
        private static final long serialVersionUID = 5986185471610524587L;
        private final long _raw;
        private final long _utc;
        private final net.time4j.base.a date;
        private final int shift;

        a(net.time4j.base.a aVar, long j10, long j11, int i10) {
            this.date = aVar;
            this.shift = i10;
            this._utc = j10;
            this._raw = j11;
        }

        @Override // net.time4j.scale.b
        public int a() {
            return this.shift;
        }

        @Override // net.time4j.scale.a
        public long b() {
            return this._raw;
        }

        @Override // net.time4j.scale.a
        public long c() {
            return this._utc;
        }

        @Override // net.time4j.scale.b
        public net.time4j.base.a d() {
            return this.date;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append(b.class.getName());
            sb2.append('[');
            sb2.append(d.m0(this.date));
            sb2.append(": utc=");
            sb2.append(this._utc);
            sb2.append(", raw=");
            sb2.append(this._raw);
            sb2.append(" (shift=");
            return android.support.v4.media.b.a(sb2, this.shift, ")]");
        }

        a(net.time4j.scale.a aVar, int i10) {
            this.date = aVar.d();
            this.shift = aVar.a();
            this._utc = aVar.b() + ((long) i10);
            this._raw = aVar.b();
        }
    }
}