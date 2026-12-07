package net.time4j.tz.model;

import androidx.collection.j0;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.time4j.d0;
import net.time4j.tz.p;
import net.time4j.tz.q;

/* JADX INFO: compiled from: ArrayTransitionModel.java */
/* JADX INFO: loaded from: classes7.dex */
final class a extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ boolean f114343f = false;
    private static final long serialVersionUID = -5264909488983076587L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient q[] f114344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient boolean f114345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient List<q> f114346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f114347e;

    a(List<q> list, boolean z10, boolean z11) {
        this.f114347e = 0;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Missing timezone transitions.");
        }
        q[] qVarArr = (q[]) list.toArray(new q[list.size()]);
        boolean z12 = false;
        for (q qVar : qVarArr) {
            z12 = z12 || qVar.d() < 0;
        }
        this.f114345c = z12;
        if (z10) {
            Arrays.sort(qVarArr);
        }
        if (z11) {
            t(qVarArr, list);
        }
        this.f114344b = qVarArr;
        this.f114346d = y(qVarArr, 0L, l.l(1));
    }

    private static int B(long j10, q[] qVarArr) {
        int length = qVarArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) / 2;
            if (qVarArr[i11].e() <= j10) {
                i10 = i11 + 1;
            } else {
                length = i11 - 1;
            }
        }
        return i10;
    }

    private static int C(long j10, q[] qVarArr) {
        int length = qVarArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) / 2;
            q qVar = qVarArr[i11];
            if (qVar.e() + ((long) Math.max(qVar.i(), qVar.f())) <= j10) {
                i10 = i11 + 1;
            } else {
                length = i11 - 1;
            }
        }
        return i10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private static void t(q[] qVarArr, List<q> list) {
        int i10 = qVarArr[0].i();
        for (int i11 = 1; i11 < qVarArr.length; i11++) {
            if (i10 != qVarArr[i11].f()) {
                throw new IllegalArgumentException("Model inconsistency detected at: " + d0.b1(qVarArr[i11].e(), net.time4j.scale.f.POSIX) + " (" + qVarArr[i11].e() + ")  in transitions: " + list);
            }
            i10 = qVarArr[i11].i();
        }
    }

    private Object writeReplace() {
        return new SPX(this, 126);
    }

    private static List<q> y(q[] qVarArr, long j10, long j11) {
        if (j10 > j11) {
            throw new IllegalArgumentException("Start after end.");
        }
        int iB = B(j10, qVarArr);
        int iB2 = B(j11, qVarArr);
        if (iB2 == 0) {
            return Collections.EMPTY_LIST;
        }
        if (iB > 0 && qVarArr[iB - 1].e() == j10) {
            iB--;
        }
        int i10 = iB2 - 1;
        if (qVarArr[i10].e() == j11) {
            i10 = iB2 - 2;
        }
        if (iB > i10) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList((i10 - iB) + 1);
        while (iB <= i10) {
            arrayList.add(qVarArr[iB]);
            iB++;
        }
        return Collections.unmodifiableList(arrayList);
    }

    int A(int i10) {
        int iMin = Math.min(i10, this.f114344b.length);
        q[] qVarArr = new q[iMin];
        System.arraycopy(this.f114344b, 0, qVarArr, 0, iMin);
        return Arrays.hashCode(qVarArr);
    }

    void D(int i10, ObjectOutput objectOutput) throws IOException {
        SPX.z(this.f114344b, i10, objectOutput);
    }

    void E(ObjectOutput objectOutput) throws IOException {
        D(this.f114344b.length, objectOutput);
    }

    @Override // net.time4j.tz.m
    public List<q> a() {
        return this.f114346d;
    }

    @Override // net.time4j.tz.m
    public q b(net.time4j.base.f fVar) {
        int iB = B(fVar.j(), this.f114344b);
        if (iB == 0) {
            return null;
        }
        return this.f114344b[iB - 1];
    }

    @Override // net.time4j.tz.model.l, net.time4j.tz.m
    public boolean c() {
        return this.f114345c;
    }

    @Override // net.time4j.tz.m
    public void d(Appendable appendable) throws IOException {
        u(this.f114344b.length, appendable);
    }

    @Override // net.time4j.tz.m
    public q e(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return w(aVar, gVar, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return Arrays.equals(this.f114344b, ((a) obj).f114344b);
        }
        return false;
    }

    @Override // net.time4j.tz.m
    public List<q> f(net.time4j.base.f fVar, net.time4j.base.f fVar2) {
        return y(this.f114344b, fVar.j(), fVar2.j());
    }

    @Override // net.time4j.tz.m
    public p g() {
        return p.s(this.f114344b[0].f());
    }

    @Override // net.time4j.tz.m
    public List<p> h(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return z(aVar, gVar, null);
    }

    public int hashCode() {
        int i10 = this.f114347e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f114344b);
        this.f114347e = iHashCode;
        return iHashCode;
    }

    @Override // net.time4j.tz.m
    public q i(net.time4j.base.f fVar) {
        int iB = B(fVar.j(), this.f114344b);
        q[] qVarArr = this.f114344b;
        if (iB == qVarArr.length) {
            return null;
        }
        return qVarArr[iB];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        m2.a(a.class, sb2, "[transition-count=");
        sb2.append(this.f114344b.length);
        sb2.append(",hash=");
        return j0.a(sb2, hashCode(), ']');
    }

    void u(int i10, Appendable appendable) throws IOException {
        for (int i11 = 0; i11 < i10; i11++) {
            l.j(this.f114344b[i11], appendable);
        }
    }

    boolean v(a aVar, int i10, int i11) {
        int iMin = Math.min(i10, this.f114344b.length);
        if (iMin != Math.min(i11, aVar.f114344b.length)) {
            return false;
        }
        for (int i12 = 0; i12 < iMin; i12++) {
            if (!this.f114344b[i12].equals(aVar.f114344b[i12])) {
                return false;
            }
        }
        return true;
    }

    q w(net.time4j.base.a aVar, net.time4j.base.g gVar, j jVar) {
        long jS = l.s(aVar, gVar);
        int iC = C(jS, this.f114344b);
        q[] qVarArr = this.f114344b;
        if (iC == qVarArr.length) {
            if (jVar == null) {
                return null;
            }
            return jVar.t(aVar, jS);
        }
        q qVar = qVarArr[iC];
        if (!qVar.j() ? !(!qVar.k() || qVar.e() + ((long) qVar.i()) > jS) : qVar.e() + ((long) qVar.f()) <= jS) {
            return null;
        }
        return qVar;
    }

    q x() {
        return this.f114344b[r0.length - 1];
    }

    List<p> z(net.time4j.base.a aVar, net.time4j.base.g gVar, j jVar) {
        long jS = l.s(aVar, gVar);
        int iC = C(jS, this.f114344b);
        q[] qVarArr = this.f114344b;
        if (iC == qVarArr.length) {
            return jVar == null ? l.q(qVarArr[qVarArr.length - 1].i()) : jVar.C(aVar, jS);
        }
        q qVar = qVarArr[iC];
        if (qVar.j()) {
            if (qVar.e() + ((long) qVar.f()) <= jS) {
                return Collections.EMPTY_LIST;
            }
        } else if (qVar.k() && qVar.e() + ((long) qVar.i()) <= jS) {
            return l.r(qVar.i(), qVar.f());
        }
        return l.q(qVar.f());
    }

    a(List<q> list) {
        this(list, true, true);
    }
}