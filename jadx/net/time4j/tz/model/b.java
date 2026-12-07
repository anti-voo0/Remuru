package net.time4j.tz.model;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.time4j.tz.p;
import net.time4j.tz.q;

/* JADX INFO: compiled from: CompositeTransitionModel.java */
/* JADX INFO: loaded from: classes7.dex */
final class b extends l {
    private static final long serialVersionUID = 1749643877954103721L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f114348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient a f114349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient j f114350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient q f114351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f114352f = 0;

    b(int i10, List<q> list, List<d> list2, boolean z10, boolean z11) {
        this.f114348b = i10;
        a aVar = new a(list, z10, z11);
        this.f114349c = aVar;
        q qVarX = aVar.x();
        this.f114351e = qVarX;
        this.f114350d = new j(qVarX, list2, z10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 127);
    }

    @Override // net.time4j.tz.m
    public List<q> a() {
        return this.f114349c.a();
    }

    @Override // net.time4j.tz.m
    public q b(net.time4j.base.f fVar) {
        if (fVar.j() < this.f114351e.e()) {
            return this.f114349c.b(fVar);
        }
        q qVarB = this.f114350d.b(fVar);
        return qVarB == null ? this.f114351e : qVarB;
    }

    @Override // net.time4j.tz.model.l, net.time4j.tz.m
    public boolean c() {
        return this.f114350d.c() || this.f114349c.c();
    }

    @Override // net.time4j.tz.m
    public void d(Appendable appendable) throws IOException {
        this.f114349c.u(this.f114348b, appendable);
        this.f114350d.d(appendable);
    }

    @Override // net.time4j.tz.m
    public q e(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return this.f114349c.w(aVar, gVar, this.f114350d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f114349c.v(bVar.f114349c, this.f114348b, bVar.f114348b) && this.f114350d.w().equals(bVar.f114350d.w())) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.tz.m
    public List<q> f(net.time4j.base.f fVar, net.time4j.base.f fVar2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f114349c.f(fVar, fVar2));
        arrayList.addAll(this.f114350d.f(fVar, fVar2));
        return Collections.unmodifiableList(arrayList);
    }

    @Override // net.time4j.tz.m
    public p g() {
        return this.f114349c.g();
    }

    @Override // net.time4j.tz.m
    public List<p> h(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return this.f114349c.z(aVar, gVar, this.f114350d);
    }

    public int hashCode() {
        int i10 = this.f114352f;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (this.f114350d.w().hashCode() * 37) + this.f114349c.A(this.f114348b);
        this.f114352f = iHashCode;
        return iHashCode;
    }

    @Override // net.time4j.tz.m
    public q i(net.time4j.base.f fVar) {
        q qVarI = this.f114349c.i(fVar);
        return qVarI == null ? this.f114350d.i(fVar) : qVarI;
    }

    List<d> t() {
        return this.f114350d.w();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        m2.a(b.class, sb2, "[transition-count=");
        sb2.append(this.f114348b);
        sb2.append(",hash=");
        sb2.append(hashCode());
        sb2.append(",last-rules=");
        sb2.append(this.f114350d.w());
        sb2.append(']');
        return sb2.toString();
    }

    void u(ObjectOutput objectOutput) throws IOException {
        this.f114349c.D(this.f114348b, objectOutput);
    }
}