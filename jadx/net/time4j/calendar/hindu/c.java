package net.time4j.calendar.hindu;

import androidx.compose.runtime.snapshots.p0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.time4j.engine.l;

/* JADX INFO: compiled from: HinduCS.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class c implements l<d> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f113240b = -1132959;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f113241a;

    c(j jVar) {
        jVar.getClass();
        this.f113241a = jVar;
    }

    static double n(double d10, double d11) {
        return d10 - (Math.floor(d10 / d11) * d11);
    }

    @Override // net.time4j.engine.l
    public long a(d dVar) {
        return dVar.d();
    }

    @Override // net.time4j.engine.l
    public List<net.time4j.engine.j> b() {
        return Collections.unmodifiableList(new ArrayList(Arrays.asList(f.values())));
    }

    abstract d i(int i10, g gVar, e eVar);

    abstract d j(long j10);

    final boolean k(int i10, g gVar) {
        return !j(i(i10, gVar, e.e(15)).d()).E0().h().equals(gVar.h());
    }

    final boolean l(int i10, g gVar, e eVar) {
        d dVarJ = j(i(i10, gVar, eVar).d());
        return (dVarJ.D0() == i10 && dVarJ.E0().equals(gVar) && dVarJ.z0().equals(eVar)) ? false : true;
    }

    abstract boolean m(int i10, g gVar, e eVar);

    public final long o(d dVar) {
        return dVar.d();
    }

    @Override // net.time4j.engine.l
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final d f(long j10) {
        long jG = g();
        long jE = e();
        if (j10 >= jG && j10 <= jE) {
            return j(j10);
        }
        StringBuilder sbA = p0.a("Out of range: ", jG, " <= ");
        sbA.append(j10);
        sbA.append(" <= ");
        sbA.append(jE);
        throw new IllegalArgumentException(sbA.toString());
    }
}