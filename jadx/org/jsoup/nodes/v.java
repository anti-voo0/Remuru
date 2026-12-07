package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.jsoup.nodes.b;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class v implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ boolean f116969e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    o f116970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f116971b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f116968d = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final List<v> f116967c = Collections.EMPTY_LIST;

    protected v() {
    }

    private void L0(int i10) {
        int iX = x();
        if (iX == 0) {
            return;
        }
        List<v> listT = T();
        while (i10 < iX) {
            listT.get(i10).V0(i10);
            i10++;
        }
    }

    private static o c0(o oVar) {
        o oVarI2 = oVar.i2();
        while (true) {
            o oVar2 = oVarI2;
            o oVar3 = oVar;
            oVar = oVar2;
            if (oVar == null) {
                return oVar3;
            }
            oVarI2 = oVar.i2();
        }
    }

    private void f(int i10, String str) {
        org.jsoup.helper.k.q(str);
        org.jsoup.helper.k.q(this.f116970a);
        o oVar = this.f116970a;
        if (oVar == null) {
            oVar = null;
        }
        this.f116970a.c(i10, (v[]) x.b(this).n(str, oVar, q()).toArray(new v[0]));
    }

    abstract void A0(org.jsoup.internal.h hVar, f.a aVar);

    public List<v> B() {
        if (x() == 0) {
            return f116967c;
        }
        List<v> listT = T();
        ArrayList arrayList = new ArrayList(listT.size());
        arrayList.addAll(listT);
        return Collections.unmodifiableList(arrayList);
    }

    abstract void B0(org.jsoup.internal.h hVar, f.a aVar);

    public f C0() {
        v vVarS0 = S0();
        if (vVarS0 instanceof f) {
            return (f) vVarS0;
        }
        return null;
    }

    public v D0() {
        return this.f116970a;
    }

    protected v[] E() {
        return (v[]) T().toArray(new v[0]);
    }

    public o F0() {
        return this.f116970a;
    }

    public List<v> G() {
        List<v> listT = T();
        ArrayList arrayList = new ArrayList(listT.size());
        Iterator<v> it = listT.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().N1());
        }
        return arrayList;
    }

    public boolean G0(String str, String str2) {
        o oVar = this.f116970a;
        return (oVar == null || oVar == null || !this.f116970a.Z1(str, str2)) ? false : true;
    }

    public boolean H0(String str) {
        o oVar = this.f116970a;
        return oVar != null && oVar.w0().equals(str);
    }

    public final v I0() {
        return this.f116970a;
    }

    public v J() {
        if (f0()) {
            Iterator<a> it = n().iterator();
            while (true) {
                b.a aVar = (b.a) it;
                if (!aVar.hasNext()) {
                    break;
                }
                aVar.next();
                aVar.remove();
            }
        }
        return this;
    }

    public o J0() {
        v vVarK0 = this;
        do {
            vVarK0 = vVarK0.K0();
            if (vVarK0 == null) {
                return null;
            }
        } while (!(vVarK0 instanceof o));
        return (o) vVarK0;
    }

    public v K0() {
        o oVar = this.f116970a;
        if (oVar == null || this.f116971b <= 0) {
            return null;
        }
        return (v) ((ArrayList) oVar.T()).get(this.f116971b - 1);
    }

    @Override // 
    /* JADX INFO: renamed from: M */
    public v clone() {
        v vVarO = O(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(vVarO);
        while (!linkedList.isEmpty()) {
            v vVar = (v) linkedList.remove();
            int iX = vVar.x();
            for (int i10 = 0; i10 < iX; i10++) {
                List<v> listT = vVar.T();
                v vVarO2 = listT.get(i10).O(vVar);
                listT.set(i10, vVarO2);
                linkedList.add(vVarO2);
            }
        }
        return vVarO;
    }

    public void M0() {
        o oVar = this.f116970a;
        if (oVar != null) {
            oVar.O0(this);
        }
    }

    public v N0(String str) {
        org.jsoup.helper.k.q(str);
        if (f0()) {
            n().l0(str);
        }
        return this;
    }

    protected v O(v vVar) {
        f fVarC0;
        try {
            v vVar2 = (v) super.clone();
            vVar2.f116970a = (o) vVar;
            vVar2.f116971b = vVar == null ? 0 : this.f116971b;
            if (vVar == null && !(this instanceof f) && (fVarC0 = C0()) != null) {
                f fVarS3 = fVarC0.X0();
                vVar2.f116970a = fVarS3;
                ((ArrayList) fVarS3.T()).add(vVar2);
            }
            return vVar2;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    protected void O0(v vVar) {
        org.jsoup.helper.k.j(vVar.f116970a == this);
        int i10 = vVar.f116971b;
        T().remove(i10);
        L0(i10);
        vVar.f116970a = null;
    }

    protected void P0(v vVar) {
        vVar.U0(this);
    }

    protected abstract void Q(String str);

    protected void Q0(v vVar, v vVar2) {
        org.jsoup.helper.k.j(vVar.f116970a == this);
        org.jsoup.helper.k.q(vVar2);
        if (vVar == vVar2) {
            return;
        }
        o oVar = vVar2.f116970a;
        if (oVar != null) {
            oVar.O0(vVar2);
        }
        int i10 = vVar.f116971b;
        T().set(i10, vVar2);
        vVar2.f116970a = (o) this;
        vVar2.V0(i10);
        vVar.f116970a = null;
    }

    public void R0(v vVar) {
        org.jsoup.helper.k.q(vVar);
        if (this.f116970a == null) {
            this.f116970a = vVar.f116970a;
        }
        org.jsoup.helper.k.q(this.f116970a);
        this.f116970a.Q0(this, vVar);
    }

    public abstract v S();

    public v S0() {
        v vVar = this;
        while (true) {
            o oVar = vVar.f116970a;
            if (oVar == null) {
                return vVar;
            }
            vVar = oVar;
        }
    }

    protected abstract List<v> T();

    public void T0(String str) {
        org.jsoup.helper.k.q(str);
        Q(str);
    }

    public v U(org.jsoup.select.m mVar) {
        org.jsoup.helper.k.q(mVar);
        mVar.b(this);
        return this;
    }

    protected void U0(v vVar) {
        org.jsoup.helper.k.q(vVar);
        o oVar = this.f116970a;
        if (oVar != null) {
            oVar.O0(this);
        }
        this.f116970a = (o) vVar;
    }

    protected void V0(int i10) {
        this.f116971b = i10;
    }

    public v X() {
        if (x() == 0) {
            return null;
        }
        return T().get(0);
    }

    public v X0() {
        return O(null);
    }

    public v Y() {
        o oVar = this.f116970a;
        return oVar != null ? oVar.X() : this;
    }

    public int Y0() {
        return this.f116971b;
    }

    public List<v> Z0() {
        o oVar = this.f116970a;
        if (oVar == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = (ArrayList) oVar.T();
        ArrayList arrayList2 = new ArrayList(arrayList.size() - 1);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            v vVar = (v) obj;
            if (vVar != this) {
                arrayList2.add(vVar);
            }
        }
        return arrayList2;
    }

    public v a0(Consumer<? super v> consumer) {
        org.jsoup.helper.k.q(consumer);
        s0().forEach(consumer);
        return this;
    }

    public a0 a1() {
        return a0.f(this, true);
    }

    public String b(String str) {
        org.jsoup.helper.k.n(str);
        return (f0() && n().O(str)) ? org.jsoup.internal.w.z(q(), n().B(str)) : "";
    }

    public v b1(org.jsoup.select.o oVar) {
        org.jsoup.helper.k.q(oVar);
        oVar.b(this);
        return this;
    }

    protected void c(int i10, v... vVarArr) {
        org.jsoup.helper.k.q(vVarArr);
        if (vVarArr.length == 0) {
            return;
        }
        List<v> listT = T();
        v vVarD0 = vVarArr[0].D0();
        if (vVarD0 != null && vVarD0.x() == vVarArr.length) {
            List<v> listT2 = vVarD0.T();
            int length = vVarArr.length;
            while (true) {
                int i11 = length - 1;
                if (length <= 0) {
                    boolean z10 = x() == 0;
                    vVarD0.S();
                    listT.addAll(i10, Arrays.asList(vVarArr));
                    int length2 = vVarArr.length;
                    while (true) {
                        int i12 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        vVarArr[i12].f116970a = (o) this;
                        length2 = i12;
                    }
                    if (z10 && vVarArr[0].f116971b == 0) {
                        return;
                    }
                    L0(i10);
                    return;
                }
                if (vVarArr[i11] != listT2.get(i11)) {
                    break;
                } else {
                    length = i11;
                }
            }
        }
        org.jsoup.helper.k.m(vVarArr, "Array must not contain any null objects");
        for (v vVar : vVarArr) {
            P0(vVar);
        }
        listT.addAll(i10, Arrays.asList(vVarArr));
        L0(i10);
    }

    public v c1() {
        org.jsoup.helper.k.q(this.f116970a);
        v vVarX = X();
        this.f116970a.c(this.f116971b, E());
        M0();
        return vVarX;
    }

    public v d1(String str) {
        org.jsoup.helper.k.n(str);
        o oVar = this.f116970a;
        if (oVar == null) {
            oVar = this instanceof o ? (o) this : null;
        }
        List<v> listN = x.b(this).n(str, oVar, q());
        v vVar = listN.get(0);
        if (vVar instanceof o) {
            o oVar2 = (o) vVar;
            o oVarC0 = c0(oVar2);
            o oVar3 = this.f116970a;
            if (oVar3 != null) {
                oVar3.Q0(this, oVar2);
            }
            oVarC0.e(this);
            if (listN.size() > 0) {
                for (int i10 = 0; i10 < listN.size(); i10++) {
                    v vVar2 = listN.get(i10);
                    if (oVar2 != vVar2) {
                        o oVar4 = vVar2.f116970a;
                        if (oVar4 != null) {
                            oVar4.O0(vVar2);
                        }
                        oVar2.j(vVar2);
                    }
                }
            }
        }
        return this;
    }

    protected void e(v... vVarArr) {
        List<v> listT = T();
        for (v vVar : vVarArr) {
            P0(vVar);
            listT.add(vVar);
            vVar.V0(listT.size() - 1);
        }
    }

    public boolean e0(String str) {
        org.jsoup.helper.k.q(str);
        if (!f0()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (n().O(strSubstring) && !b(strSubstring).isEmpty()) {
                return true;
            }
        }
        return n().O(str);
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    protected abstract boolean f0();

    public boolean h0() {
        return this.f116970a != null;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public v i(String str) {
        f(this.f116971b + 1, str);
        return this;
    }

    public boolean i0(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return x0().equals(((v) obj).x0());
    }

    public v j(v vVar) {
        org.jsoup.helper.k.q(vVar);
        org.jsoup.helper.k.q(this.f116970a);
        if (vVar.f116970a == this.f116970a) {
            vVar.M0();
        }
        this.f116970a.c(this.f116971b + 1, vVar);
        return this;
    }

    public <T extends Appendable> T j0(T t10) {
        y0(t10);
        return t10;
    }

    public String l(String str) {
        org.jsoup.helper.k.q(str);
        if (!f0()) {
            return "";
        }
        String strB = n().B(str);
        return strB.length() > 0 ? strB : str.startsWith("abs:") ? b(str.substring(4)) : "";
    }

    @Deprecated
    protected void l0(Appendable appendable, int i10, f.a aVar) throws IOException {
        appendable.append('\n').append(org.jsoup.internal.w.w(aVar.g() * i10, aVar.i()));
    }

    public v m(String str, String str2) {
        f fVarC0 = C0();
        n().h0((fVarC0 != null ? fVarC0.J4().t() : org.jsoup.parser.q.f117132c).b(str), str2);
        return this;
    }

    public v m0() {
        int iX = x();
        if (iX == 0) {
            return null;
        }
        return T().get(iX - 1);
    }

    public abstract b n();

    public v n0() {
        o oVar = this.f116970a;
        return oVar != null ? oVar.m0() : this;
    }

    public int o() {
        if (f0()) {
            return n().size();
        }
        return 0;
    }

    public boolean o0(String str) {
        return w0().equals(str);
    }

    public o p0() {
        v vVarQ0 = this;
        do {
            vVarQ0 = vVarQ0.q0();
            if (vVarQ0 == null) {
                return null;
            }
        } while (!(vVarQ0 instanceof o));
        return (o) vVarQ0;
    }

    public abstract String q();

    public v q0() {
        o oVar = this.f116970a;
        if (oVar == null) {
            return null;
        }
        List<v> listT = oVar.T();
        int i10 = this.f116971b + 1;
        ArrayList arrayList = (ArrayList) listT;
        if (arrayList.size() > i10) {
            return (v) arrayList.get(i10);
        }
        return null;
    }

    public abstract String r0();

    public v s(String str) {
        f(this.f116971b, str);
        return this;
    }

    public Stream<v> s0() {
        return x.e(this, v.class);
    }

    public v t(v vVar) {
        org.jsoup.helper.k.q(vVar);
        org.jsoup.helper.k.q(this.f116970a);
        if (vVar.f116970a == this.f116970a) {
            vVar.M0();
        }
        this.f116970a.c(this.f116971b, vVar);
        return this;
    }

    public String toString() {
        return x0();
    }

    public <T extends v> Stream<T> u0(Class<T> cls) {
        return x.e(this, cls);
    }

    public String v0() {
        return "";
    }

    public v w(int i10) {
        return T().get(i10);
    }

    public String w0() {
        return r0();
    }

    public abstract int x();

    public String x0() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        z0(org.jsoup.internal.h.d(sbE));
        return org.jsoup.internal.w.x(sbE);
    }

    protected void y0(Appendable appendable) {
        z0(org.jsoup.internal.h.d(appendable));
    }

    protected void z0(org.jsoup.internal.h hVar) {
        y.i(this, hVar).b(this);
    }
}