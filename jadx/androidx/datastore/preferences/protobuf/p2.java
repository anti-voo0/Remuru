package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.c1;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.s1;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes2.dex */
final class p2<T> implements n3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2 f45028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m4<?, ?> f45029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t0<?> f45031d;

    private p2(m4<?, ?> m4Var, t0<?> t0Var, i2 i2Var) {
        this.f45029b = m4Var;
        this.f45030c = t0Var.e(i2Var);
        this.f45031d = t0Var;
        this.f45028a = i2Var;
    }

    private <UT, UB> int i(m4<UT, UB> m4Var, T t10) {
        return m4Var.i(m4Var.g(t10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends c1.c<ET>> void j(m4<UT, UB> m4Var, t0<ET> t0Var, T t10, l3 l3Var, s0 s0Var) throws Throwable {
        m4<UT, UB> m4Var2;
        UB ubF = m4Var.f(t10);
        Object objD = t0Var.d(t10);
        while (l3Var.m() != Integer.MAX_VALUE) {
            try {
                m4Var2 = m4Var;
                t0<ET> t0Var2 = t0Var;
                l3 l3Var2 = l3Var;
                s0 s0Var2 = s0Var;
                try {
                    if (!l(l3Var2, s0Var2, t0Var2, objD, m4Var2, ubF)) {
                        m4Var2.o(t10, ubF);
                        return;
                    }
                    l3Var = l3Var2;
                    s0Var = s0Var2;
                    t0Var = t0Var2;
                    m4Var = m4Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    m4Var2.o(t10, ubF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                m4Var2 = m4Var;
            }
        }
        m4Var.o(t10, ubF);
    }

    static <T> p2<T> k(m4<?, ?> m4Var, t0<?> t0Var, i2 i2Var) {
        return new p2<>(m4Var, t0Var, i2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends c1.c<ET>> boolean l(l3 l3Var, s0 s0Var, t0<ET> t0Var, c1<ET> c1Var, m4<UT, UB> m4Var, UB ub2) throws IOException {
        int tag = l3Var.getTag();
        if (tag != u4.f45164q) {
            if ((tag & 7) != 2) {
                return l3Var.q();
            }
            Object objB = t0Var.b(s0Var, this.f45028a, tag >>> 3);
            if (objB == null) {
                return m4Var.m(ub2, l3Var);
            }
            t0Var.h(l3Var, objB, s0Var, c1Var);
            return true;
        }
        Object objB2 = null;
        int iC = 0;
        w wVarG = null;
        while (l3Var.m() != Integer.MAX_VALUE) {
            int tag2 = l3Var.getTag();
            if (tag2 == u4.f45166s) {
                iC = l3Var.c();
                objB2 = t0Var.b(s0Var, this.f45028a, iC);
            } else if (tag2 == u4.f45167t) {
                if (objB2 != null) {
                    t0Var.h(l3Var, objB2, s0Var, c1Var);
                } else {
                    wVarG = l3Var.g();
                }
            } else if (!l3Var.q()) {
                break;
            }
        }
        if (l3Var.getTag() != u4.f45165r) {
            throw InvalidProtocolBufferException.b();
        }
        if (wVarG != null) {
            if (objB2 != null) {
                t0Var.i(wVarG, objB2, s0Var, c1Var);
                return true;
            }
            m4Var.d(ub2, iC, wVarG);
        }
        return true;
    }

    private <UT, UB> void m(m4<UT, UB> m4Var, T t10, w4 w4Var) throws IOException {
        m4Var.s(m4Var.g(t10), w4Var);
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void a(T t10, T t11) {
        p3.J(this.f45029b, t10, t11);
        if (this.f45030c) {
            p3.H(this.f45031d, t10, t11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public final boolean b(T t10) {
        return this.f45031d.c(t10).E();
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void c(T t10) {
        this.f45029b.j(t10);
        this.f45031d.f(t10);
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public int d(T t10) {
        int i10 = i(this.f45029b, t10);
        return this.f45030c ? i10 + this.f45031d.c(t10).v() : i10;
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public T e() {
        return (T) this.f45028a.N1().J1();
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public boolean equals(T t10, T t11) {
        if (!this.f45029b.g(t10).equals(this.f45029b.g(t11))) {
            return false;
        }
        if (this.f45030c) {
            return this.f45031d.c(t10).equals(this.f45031d.c(t11));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void f(T t10, w4 w4Var) throws IOException {
        Iterator itH = this.f45031d.c(t10).H();
        while (itH.hasNext()) {
            Map.Entry entry = (Map.Entry) itH.next();
            c1.c cVar = (c1.c) entry.getKey();
            if (cVar.n0() != u4.c.MESSAGE || cVar.o0() || cVar.p0()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof s1.b) {
                w4Var.b(cVar.getNumber(), ((s1.b) entry).a().n());
            } else {
                w4Var.b(cVar.getNumber(), entry.getValue());
            }
        }
        m(this.f45029b, t10, w4Var);
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void g(T t10, l3 l3Var, s0 s0Var) throws Throwable {
        j(this.f45029b, this.f45031d, t10, l3Var, s0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7 A[EDGE_INSN: B:62:0x00c7->B:34:0x00c7 BREAK  A[LOOP:1: B:17:0x006b->B:65:0x006b], SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.n3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(T t10, byte[] bArr, int i10, int i11, l.b bVar) throws IOException {
        int I;
        i1 i1Var = (i1) t10;
        n4 n4VarP = i1Var.unknownFields;
        if (n4VarP == n4.e()) {
            n4VarP = n4.p();
            i1Var.unknownFields = n4VarP;
        }
        n4 n4Var = n4VarP;
        c1<i1.g> c1VarC2 = ((i1.e) t10).C2();
        i1.h hVar = null;
        while (i10 < i11) {
            int I2 = l.I(bArr, i10, bVar);
            int i12 = bVar.f44904a;
            if (i12 == u4.f45164q) {
                int i13 = i11;
                l.b bVar2 = bVar;
                int i14 = 0;
                w wVar = null;
                while (true) {
                    if (I2 >= i13) {
                        I = I2;
                        break;
                    }
                    I = l.I(bArr, I2, bVar2);
                    int i15 = bVar2.f44904a;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != 2) {
                        if (i16 == 3) {
                            if (hVar != null) {
                                I2 = l.p(g3.a().i(hVar.c().getClass()), bArr, I, i13, bVar2);
                                c1VarC2.O(hVar.f44887d, bVar2.f44906c);
                            } else if (i17 == 2) {
                                I2 = l.b(bArr, I, bVar2);
                                wVar = (w) bVar2.f44906c;
                            }
                        }
                        if (i15 != u4.f45165r) {
                            break;
                        } else {
                            I2 = l.N(i15, bArr, I, i13, bVar2);
                        }
                    } else if (i17 == 0) {
                        I2 = l.I(bArr, I, bVar2);
                        i14 = bVar2.f44904a;
                        hVar = (i1.h) this.f45031d.b(bVar2.f44907d, this.f45028a, i14);
                    } else if (i15 != u4.f45165r) {
                    }
                }
                if (wVar != null) {
                    n4Var.r((i14 << 3) | 2, wVar);
                }
                i10 = I;
                i11 = i13;
                bVar = bVar2;
            } else if ((i12 & 7) == 2) {
                hVar = (i1.h) this.f45031d.b(bVar.f44907d, this.f45028a, i12 >>> 3);
                if (hVar != null) {
                    i10 = l.p(g3.a().i(hVar.c().getClass()), bArr, I2, i11, bVar);
                    c1VarC2.O(hVar.f44887d, bVar.f44906c);
                } else {
                    i10 = l.G(i12, bArr, I2, i11, n4Var, bVar);
                }
            } else {
                i10 = l.N(i12, bArr, I2, i11, bVar);
            }
        }
        if (i10 != i11) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public int hashCode(T t10) {
        int iHashCode = this.f45029b.g(t10).hashCode();
        return this.f45030c ? (iHashCode * 53) + this.f45031d.c(t10).hashCode() : iHashCode;
    }
}