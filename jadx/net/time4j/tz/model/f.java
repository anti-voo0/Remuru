package net.time4j.tz.model;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import net.time4j.e0;
import net.time4j.l0;

/* JADX INFO: compiled from: FixedDayPattern.java */
/* JADX INFO: loaded from: classes7.dex */
final class f extends g {
    private static final long serialVersionUID = 3957240859230862745L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient byte f114360f;

    f(e0 e0Var, int i10, int i11, i iVar, int i12) {
        super(e0Var, i11, iVar, i12);
        net.time4j.base.b.a(2000, e0Var.h(), i10);
        this.f114360f = (byte) i10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 120);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f114360f == fVar.f114360f && m(fVar);
    }

    @Override // net.time4j.tz.model.d
    int g() {
        return 120;
    }

    public int hashCode() {
        return (l() * 37) + this.f114360f;
    }

    @Override // net.time4j.tz.model.g
    protected l0 j(int i10) {
        return l0.x1(i10, l(), this.f114360f);
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "FixedDayPattern:[month=");
        sbA.append((int) l());
        sbA.append(",day-of-month=");
        sbA.append((int) this.f114360f);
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

    int v() {
        return this.f114360f;
    }
}