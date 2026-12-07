package net.time4j.tz.model;

import androidx.camera.core.impl.r3;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import net.time4j.e0;
import net.time4j.g1;
import net.time4j.l0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: DayOfWeekInMonthPattern.java */
/* JADX INFO: loaded from: classes7.dex */
final class c extends g {
    private static final long serialVersionUID = -7354650946442523175L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient byte f114353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient byte f114354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient boolean f114355h;

    c(e0 e0Var, int i10, g1 g1Var, int i11, i iVar, int i12, boolean z10) {
        super(e0Var, i11, iVar, i12);
        net.time4j.base.b.a(2000, e0Var.h(), i10);
        this.f114353f = (byte) i10;
        this.f114354g = (byte) g1Var.d();
        this.f114355h = z10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, w.f117675h2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f114353f == cVar.f114353f && this.f114354g == cVar.f114354g && this.f114355h == cVar.f114355h && m(cVar);
    }

    @Override // net.time4j.tz.model.d
    int g() {
        return w.f117675h2;
    }

    public int hashCode() {
        return (((l() * 37) + this.f114354g) * 17) + this.f114353f + (this.f114355h ? 1 : 0);
    }

    @Override // net.time4j.tz.model.g
    protected l0 j(int i10) {
        int i11;
        byte bL = l();
        int iC = net.time4j.base.b.c(i10, bL, this.f114353f);
        l0 l0VarX1 = l0.x1(i10, bL, this.f114353f);
        byte b10 = this.f114354g;
        if (iC == b10) {
            return l0VarX1;
        }
        int i12 = iC - b10;
        if (this.f114355h) {
            i12 = -i12;
            i11 = 1;
        } else {
            i11 = -1;
        }
        if (i12 < 0) {
            i12 += 7;
        }
        return (l0) l0VarX1.S(i12 * i11, net.time4j.h.DAYS);
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "DayOfWeekInMonthPattern:[month=");
        sbA.append((int) l());
        sbA.append(",dayOfMonth=");
        sbA.append((int) this.f114353f);
        sbA.append(",dayOfWeek=");
        sbA.append(g1.k(this.f114354g));
        sbA.append(",day-overflow=");
        sbA.append(c());
        sbA.append(",time-of-day=");
        sbA.append(f());
        sbA.append(",offset-indicator=");
        sbA.append(d());
        sbA.append(",dst-offset=");
        sbA.append(e());
        sbA.append(",after=");
        return r3.a(sbA, this.f114355h, ']');
    }

    int v() {
        return this.f114353f;
    }

    byte w() {
        return this.f114354g;
    }

    boolean x() {
        return this.f114355h;
    }
}