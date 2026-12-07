package net.time4j.tz.model;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import net.time4j.e0;
import net.time4j.g1;
import net.time4j.l0;

/* JADX INFO: compiled from: LastWeekdayPattern.java */
/* JADX INFO: loaded from: classes7.dex */
final class h extends g {
    private static final long serialVersionUID = -946839310332554772L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient byte f114362f;

    h(e0 e0Var, g1 g1Var, int i10, i iVar, int i11) {
        super(e0Var, i10, iVar, i11);
        this.f114362f = (byte) g1Var.d();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 122);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f114362f == hVar.f114362f && m(hVar);
    }

    @Override // net.time4j.tz.model.d
    int g() {
        return 122;
    }

    public int hashCode() {
        return (l() * 37) + (this.f114362f * 17);
    }

    @Override // net.time4j.tz.model.g
    protected l0 j(int i10) {
        byte bL = l();
        int iD = net.time4j.base.b.d(i10, bL);
        int iC = net.time4j.base.b.c(i10, bL, iD) - this.f114362f;
        if (iC < 0) {
            iC += 7;
        }
        return l0.x1(i10, bL, iD - iC);
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "LastDayOfWeekPattern:[month=");
        sbA.append((int) l());
        sbA.append(",day-of-week=");
        sbA.append(g1.k(this.f114362f));
        sbA.append(",day-overflow=");
        sbA.append(c());
        sbA.append(",time-of-day=");
        sbA.append(f());
        sbA.append(",offset-indicator=");
        sbA.append(d());
        sbA.append(",dst-offset=");
        sbA.append(e());
        sbA.append(']');
        return sbA.toString();
    }

    byte v() {
        return this.f114362f;
    }
}