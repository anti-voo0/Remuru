package net.time4j.tz;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: SingleOffsetTimezone.java */
/* JADX INFO: loaded from: classes7.dex */
final class j extends l implements m {
    private static final long serialVersionUID = 7807230388259573234L;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final j f114302z = new j(p.f114398k);
    private final p offset;

    private j(p pVar) {
        if (pVar.l() == 0) {
            this.offset = pVar;
        } else {
            int iM = pVar.m();
            this.offset = p.t(pVar.l() < 0 ? iM - 1 : iM, 0);
        }
    }

    static j i0(p pVar) {
        return (pVar.m() == 0 && pVar.l() == 0) ? f114302z : new j(pVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.offset.l() != 0) {
            throw new InvalidObjectException("Fractional offset is invalid.");
        }
    }

    @Override // net.time4j.tz.l
    public p B(net.time4j.base.f fVar) {
        return p.f114398k;
    }

    @Override // net.time4j.tz.l
    public String D(d dVar, Locale locale) {
        return dVar.a() ? this.offset.toString() : this.offset.b();
    }

    @Override // net.time4j.tz.l
    public m F() {
        return this;
    }

    @Override // net.time4j.tz.l
    public k G() {
        return this.offset;
    }

    @Override // net.time4j.tz.l
    public p H(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return this.offset;
    }

    @Override // net.time4j.tz.l
    public p I(net.time4j.base.f fVar) {
        return this.offset;
    }

    @Override // net.time4j.tz.l
    public p N(net.time4j.base.f fVar) {
        return this.offset;
    }

    @Override // net.time4j.tz.l
    public o O() {
        return l.f114306d;
    }

    @Override // net.time4j.tz.l
    public boolean T(net.time4j.base.f fVar) {
        return false;
    }

    @Override // net.time4j.tz.l
    public boolean U() {
        return true;
    }

    @Override // net.time4j.tz.l
    public boolean V(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return false;
    }

    @Override // net.time4j.tz.m
    public List<q> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.time4j.tz.m
    public q b(net.time4j.base.f fVar) {
        return null;
    }

    @Override // net.time4j.tz.m
    public boolean c() {
        return false;
    }

    @Override // net.time4j.tz.m
    public q e(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return this.offset.equals(((j) obj).offset);
        }
        return false;
    }

    @Override // net.time4j.tz.m
    public List<q> f(net.time4j.base.f fVar, net.time4j.base.f fVar2) {
        return Collections.EMPTY_LIST;
    }

    @Override // net.time4j.tz.m
    public p g() {
        return this.offset;
    }

    @Override // net.time4j.tz.m
    public List<p> h(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return Collections.singletonList(this.offset);
    }

    @Override // net.time4j.tz.l
    public l h0(o oVar) {
        return this;
    }

    public int hashCode() {
        return this.offset.hashCode();
    }

    @Override // net.time4j.tz.m
    public q i(net.time4j.base.f fVar) {
        return null;
    }

    @Override // net.time4j.tz.m
    public boolean isEmpty() {
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append('[');
        sb2.append(j.class.getName());
        sb2.append(':');
        sb2.append(this.offset);
        sb2.append(']');
        return sb2.toString();
    }
}