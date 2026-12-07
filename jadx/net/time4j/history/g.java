package net.time4j.history;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import net.time4j.engine.b0;
import net.time4j.l0;

/* JADX INFO: compiled from: EraPreference.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f113933g = 127;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f113935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0 f113936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f113937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final g f113930d = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h f113931e = h.g(j.AD, 1, 1, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h f113932f = h.g(j.BC, 38, 1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l0 f113934h = l0.w1(2000, 1);

    private g() {
        this.f113935a = null;
        this.f113936b = (l0) l0.Y0().n0();
        this.f113937c = (l0) l0.Y0().m0();
    }

    public static g a() {
        return c((l0) l0.Y0().m0());
    }

    public static g b(l0 l0Var, l0 l0Var2) {
        return new g(j.AB_URBE_CONDITA, l0Var, l0Var2);
    }

    public static g c(l0 l0Var) {
        return b((l0) l0.Y0().n0(), l0Var);
    }

    public static g d(l0 l0Var, l0 l0Var2) {
        return new g(j.BYZANTINE, l0Var, l0Var2);
    }

    public static g e(l0 l0Var) {
        return d((l0) l0.Y0().n0(), l0Var);
    }

    public static g g(l0 l0Var, l0 l0Var2) {
        return new g(j.HISPANIC, l0Var, l0Var2);
    }

    public static g h(l0 l0Var) {
        return g((l0) l0.Y0().n0(), l0Var);
    }

    static g i(DataInput dataInput) throws IOException {
        if (dataInput.readByte() != 127) {
            return f113930d;
        }
        j jVarValueOf = j.valueOf(dataInput.readUTF());
        long j10 = dataInput.readLong();
        long j11 = dataInput.readLong();
        l0 l0Var = f113934h;
        b0 b0Var = b0.MODIFIED_JULIAN_DATE;
        return new g(jVarValueOf, (l0) l0Var.I(b0Var, j10), (l0) l0Var.I(b0Var, j11));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            g gVar2 = f113930d;
            if (this == gVar2) {
                return gVar == gVar2;
            }
            if (this.f113935a == gVar.f113935a && this.f113936b.equals(gVar.f113936b) && this.f113937c.equals(gVar.f113937c)) {
                return true;
            }
        }
        return false;
    }

    j f(h hVar, l0 l0Var) {
        return (this.f113935a == null || l0Var.h(this.f113936b) || l0Var.n(this.f113937c)) ? hVar.compareTo(f113931e) < 0 ? j.BC : j.AD : (this.f113935a != j.HISPANIC || hVar.compareTo(f113932f) >= 0) ? this.f113935a : j.BC;
    }

    public int hashCode() {
        return (this.f113937c.hashCode() * 37) + (this.f113936b.hashCode() * 31) + (this.f113935a.hashCode() * 17);
    }

    void j(DataOutput dataOutput) throws IOException {
        if (this == f113930d) {
            dataOutput.writeByte(0);
            return;
        }
        dataOutput.writeByte(127);
        dataOutput.writeUTF(this.f113935a.name());
        l0 l0Var = this.f113936b;
        b0 b0Var = b0.MODIFIED_JULIAN_DATE;
        dataOutput.writeLong(((Long) l0Var.v(b0Var)).longValue());
        dataOutput.writeLong(((Long) this.f113937c.v(b0Var)).longValue());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        if (this == f113930d) {
            sb2.append("default");
        } else {
            sb2.append("era->");
            sb2.append(this.f113935a);
            sb2.append(",start->");
            sb2.append(this.f113936b);
            sb2.append(",end->");
            sb2.append(this.f113937c);
        }
        sb2.append(']');
        return sb2.toString();
    }

    private g(j jVar, l0 l0Var, l0 l0Var2) {
        if (jVar.compareTo(j.AD) > 0) {
            if (!l0Var2.h(l0Var)) {
                this.f113935a = jVar;
                this.f113936b = l0Var;
                this.f113937c = l0Var2;
                return;
            } else {
                throw new IllegalArgumentException("End before start: " + l0Var + "/" + l0Var2);
            }
        }
        throw new UnsupportedOperationException(jVar.name());
    }
}