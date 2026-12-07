package net.time4j.tz.model;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.time4j.d0;
import net.time4j.engine.b0;
import net.time4j.tz.m;
import net.time4j.tz.p;
import net.time4j.tz.q;

/* JADX INFO: compiled from: TransitionModel.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class l implements m, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f114370a = System.getProperty("line.separator");

    l() {
    }

    static void j(q qVar, Appendable appendable) throws IOException {
        appendable.append(">>> Transition at: ").append(d0.b1(qVar.e(), net.time4j.scale.f.POSIX).toString());
        appendable.append(" from ").append(k(qVar.f()));
        appendable.append(" to ").append(k(qVar.i()));
        appendable.append(", DST=");
        appendable.append(k(qVar.d()));
        appendable.append(f114370a);
    }

    private static String k(int i10) {
        return p.s(i10).toString();
    }

    static long l(int i10) {
        return (System.currentTimeMillis() / 1000) + ((long) (((double) i10) * 3.1556952E7d));
    }

    public static m m(List<q> list) {
        return new a(list, true, true);
    }

    public static m n(p pVar, List<d> list) {
        return list.isEmpty() ? new e(pVar) : new j(pVar, list, true);
    }

    public static m o(p pVar, List<q> list, List<d> list2) {
        return p(pVar, list, list2, true, true);
    }

    static m p(p pVar, List<q> list, List<d> list2, boolean z10, boolean z11) {
        List<q> list3;
        List<d> list4;
        if (z10) {
            ArrayList arrayList = new ArrayList(list);
            ArrayList arrayList2 = new ArrayList(list2);
            Collections.sort(arrayList);
            Collections.sort(arrayList2, k.INSTANCE);
            list4 = arrayList2;
            list3 = arrayList;
        } else {
            list3 = list;
            list4 = list2;
        }
        int size = list3.size();
        if (size == 0) {
            return list4.isEmpty() ? new e(pVar) : new j(pVar, list4, false);
        }
        p pVarS = p.s(list3.get(0).f());
        if (z11 && !pVar.equals(pVarS)) {
            throw new IllegalArgumentException("Initial offset " + pVar + " not equal to previous offset of first transition: " + pVarS);
        }
        if (list4.isEmpty()) {
            return new a(list3, false, z11);
        }
        q qVar = list3.get(size - 1);
        long jE = qVar.e() + 1;
        long jL = l(1);
        if (jE < jL) {
            List<d> list5 = list4;
            list4 = list5;
            list3.addAll(j.B(qVar, list5, jE, jL));
        }
        return new b(size, list3, list4, false, z11);
    }

    static List<p> q(int i10) {
        return Collections.singletonList(p.s(i10));
    }

    static List<p> r(int i10, int i11) {
        p pVarS = p.s(i10);
        p pVarT = p.t(i11, 0);
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(pVarS);
        arrayList.add(pVarT);
        return Collections.unmodifiableList(arrayList);
    }

    static long s(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return net.time4j.base.c.i(b0.UNIX.h(net.time4j.base.b.j(aVar.l(), aVar.u(), aVar.w()), b0.MODIFIED_JULIAN_DATE), 86400L) + ((long) (gVar.b() * 3600)) + ((long) (gVar.c() * 60)) + ((long) gVar.q());
    }

    @Override // net.time4j.tz.m
    public boolean c() {
        return false;
    }

    @Override // net.time4j.tz.m
    public boolean isEmpty() {
        return false;
    }
}