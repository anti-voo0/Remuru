package net.time4j;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: Weekcycle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f1 extends net.time4j.engine.f implements x, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f113519a = new f1();
    private static final long serialVersionUID = -4981215347844372171L;

    private f1() {
    }

    private Object readResolve() throws ObjectStreamException {
        return f113519a;
    }

    @Override // net.time4j.engine.f
    protected <T extends net.time4j.engine.r<T>> net.time4j.engine.o0<T> b(net.time4j.engine.x<T> xVar) {
        if (xVar.R(l0.f114065o)) {
            return j1.g0();
        }
        return null;
    }

    public long c(l0 l0Var, l0 l0Var2) {
        return a(l0Var).a(l0Var, l0Var2);
    }

    @Override // net.time4j.engine.w
    public double getLength() {
        return h.YEARS.getLength();
    }

    @Override // net.time4j.z
    public char l() {
        return 'Y';
    }

    @Override // net.time4j.engine.f, net.time4j.engine.w
    public boolean o() {
        return true;
    }

    public String toString() {
        return "WEEK_BASED_YEARS";
    }
}