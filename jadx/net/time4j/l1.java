package net.time4j;

import androidx.camera.camera2.internal.q2;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.text.ParseException;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: ZonalDateTime.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l1 implements net.time4j.engine.p, net.time4j.scale.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f114093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.tz.l f114094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient n0 f114095c;

    private l1(d0 d0Var, net.time4j.tz.l lVar) {
        this.f114094b = lVar;
        net.time4j.tz.p pVarI = lVar.I(d0Var);
        if (!d0Var.k() || (pVarI.l() == 0 && pVarI.k() % 60 == 0)) {
            this.f114093a = d0Var;
            this.f114095c = n0.h0(d0Var, pVarI);
        } else {
            throw new IllegalArgumentException("Leap second can only be represented  with timezone-offset in full minutes: " + pVarI);
        }
    }

    static l1 h(d0 d0Var, net.time4j.tz.l lVar) {
        return new l1(d0Var, lVar);
    }

    static l1 l(n0 n0Var, net.time4j.tz.p pVar) {
        return new l1(n0Var, pVar);
    }

    public static l1 n(String str, net.time4j.format.t<d0> tVar) {
        net.time4j.tz.l lVarW;
        try {
            net.time4j.format.r rVar = new net.time4j.format.r();
            d0 d0VarD = tVar.d(str, rVar);
            if (rVar.b().f()) {
                lVarW = w(rVar.b().x(), str);
            } else {
                net.time4j.engine.d dVarC = tVar.c();
                net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
                if (!dVarC.c(cVar)) {
                    throw new ChronoException("Missing timezone: " + str);
                }
                lVarW = w((net.time4j.tz.k) tVar.c().a(cVar), str);
            }
            return new l1(d0VarD, lVarW);
        } catch (ParseException e10) {
            throw new ChronoException(e10.getMessage(), (Throwable) e10);
        }
    }

    public static l1 r(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        return new l1((d0) objectInput.readObject(), (net.time4j.tz.l) objectInput.readObject());
    }

    private static net.time4j.tz.l w(net.time4j.tz.k kVar, String str) {
        try {
            return net.time4j.tz.l.c0(kVar);
        } catch (IllegalArgumentException e10) {
            throw new ChronoException(q2.a("Timezone error: ", str), (Throwable) e10);
        }
    }

    @Override // net.time4j.base.f
    public int a() {
        return this.f114093a.a();
    }

    public int b(l1 l1Var) {
        int iCompareTo = this.f114095c.compareTo(l1Var.f114095c);
        return iCompareTo == 0 ? this.f114093a.compareTo(l1Var.f114093a) : iCompareTo;
    }

    public int c(l1 l1Var) {
        int iL = this.f114093a.compareTo(l1Var.f114093a);
        return iL == 0 ? this.f114095c.compareTo(l1Var.f114095c) : iL;
    }

    public net.time4j.tz.p d() {
        return this.f114094b.I(this.f114093a);
    }

    @Override // net.time4j.scale.g
    public long e(net.time4j.scale.f fVar) {
        return this.f114093a.e(fVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l1) {
            l1 l1Var = (l1) obj;
            if (this.f114093a.equals(l1Var.f114093a) && this.f114094b.equals(l1Var.f114094b)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.p
    public boolean f() {
        return true;
    }

    net.time4j.tz.l g() {
        return this.f114094b;
    }

    public int hashCode() {
        return this.f114093a.hashCode() ^ this.f114094b.hashCode();
    }

    @Override // net.time4j.engine.p
    public <V> V i(net.time4j.engine.q<V> qVar) {
        return this.f114095c.o(qVar) ? (V) this.f114095c.i(qVar) : (V) this.f114093a.i(qVar);
    }

    @Override // net.time4j.base.f
    public long j() {
        return this.f114093a.j();
    }

    @Override // net.time4j.scale.g
    public boolean k() {
        return this.f114093a.k();
    }

    @Override // net.time4j.scale.g
    public int m(net.time4j.scale.f fVar) {
        return this.f114093a.m(fVar);
    }

    @Override // net.time4j.engine.p
    public boolean o(net.time4j.engine.q<?> qVar) {
        return this.f114095c.o(qVar) || this.f114093a.o(qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // net.time4j.engine.p
    public <V> V p(net.time4j.engine.q<V> qVar) {
        V v10 = this.f114095c.o(qVar) ? (V) this.f114095c.p(qVar) : (V) this.f114093a.p(qVar);
        if (qVar == m0.B && this.f114095c.l() >= 1972) {
            n0 n0Var = (n0) this.f114095c.J(qVar, v10);
            if (!this.f114094b.V(n0Var, n0Var) && n0Var.q0(this.f114094b).d1(1L, u0.SECONDS).k()) {
                return qVar.getType().cast(60);
            }
        }
        return v10;
    }

    public String q(net.time4j.format.t<d0> tVar) {
        return tVar.f(this.f114094b.G()).b(this.f114093a);
    }

    @Override // net.time4j.engine.p
    public int s(net.time4j.engine.q<Integer> qVar) {
        if (this.f114093a.k() && qVar == m0.B) {
            return 60;
        }
        int iS = this.f114095c.s(qVar);
        return iS == Integer.MIN_VALUE ? this.f114093a.s(qVar) : iS;
    }

    public d0 t() {
        return this.f114093a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append(this.f114095c.i0());
        sb2.append('T');
        int iB = this.f114095c.b();
        if (iB < 10) {
            sb2.append('0');
        }
        sb2.append(iB);
        sb2.append(':');
        int iC = this.f114095c.c();
        if (iC < 10) {
            sb2.append('0');
        }
        sb2.append(iC);
        sb2.append(':');
        if (this.f114093a.k()) {
            sb2.append("60");
        } else {
            int iQ = this.f114095c.q();
            if (iQ < 10) {
                sb2.append('0');
            }
            sb2.append(iQ);
        }
        int iA = this.f114095c.a();
        if (iA != 0) {
            m0.n1(sb2, iA);
        }
        sb2.append(d());
        net.time4j.tz.k kVarG = this.f114094b.G();
        if (!(kVarG instanceof net.time4j.tz.p)) {
            sb2.append('[');
            sb2.append(kVarG.b());
            sb2.append(']');
        }
        return sb2.toString();
    }

    public n0 u() {
        return this.f114095c;
    }

    @Override // net.time4j.engine.p
    public <V> V v(net.time4j.engine.q<V> qVar) {
        return (this.f114093a.k() && qVar == m0.B) ? qVar.getType().cast(60) : this.f114095c.o(qVar) ? (V) this.f114095c.v(qVar) : (V) this.f114093a.v(qVar);
    }

    @Override // net.time4j.engine.p
    public net.time4j.tz.k x() {
        return this.f114094b.G();
    }

    public void y(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.f114093a);
        objectOutput.writeObject(this.f114094b);
    }

    private l1(n0 n0Var, net.time4j.tz.p pVar) {
        this.f114093a = n0Var.b0(pVar);
        this.f114094b = net.time4j.tz.l.c0(pVar);
        this.f114095c = n0Var;
    }
}