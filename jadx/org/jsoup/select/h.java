package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import org.jsoup.nodes.b0;

/* JADX INFO: compiled from: Elements.java */
/* JADX INFO: loaded from: classes7.dex */
public class h extends q<org.jsoup.nodes.o> {
    public h() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h N0(String str, boolean z10, boolean z11) {
        h hVar = new h();
        k kVarC = str != null ? t.C(str) : null;
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            org.jsoup.nodes.o oVarP0 = (org.jsoup.nodes.o) t10;
            do {
                oVarP0 = z10 ? oVarP0.p0() : oVarP0.J0();
                if (oVarP0 != null) {
                    if (kVarC == null || oVarP0.X2(kVarC)) {
                        hVar.add(oVarP0);
                    }
                }
            } while (z11);
        }
        return hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T extends org.jsoup.nodes.v> List<T> O(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) t10;
            for (int i11 = 0; i11 < oVar.x(); i11++) {
                org.jsoup.nodes.v vVarW = oVar.w(i11);
                if (cls.isInstance(vVarW)) {
                    arrayList.add(cls.cast(vVarW));
                }
            }
        }
        return arrayList;
    }

    public h A0() {
        return N0(null, false, false);
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public h b(String str) {
        super.b(str);
        return this;
    }

    public h B0(String str) {
        return N0(str, false, false);
    }

    public h C0() {
        return N0(null, false, true);
    }

    public h D0(String str) {
        return N0(str, false, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h E(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).n1(str);
        }
        return this;
    }

    @Override // org.jsoup.select.q, java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public org.jsoup.nodes.o remove(int i10) {
        return (org.jsoup.nodes.o) super.remove(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String G(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) t10;
            if (oVar.e0(str)) {
                return oVar.l(str);
            }
        }
        return "";
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public h s() {
        super.s();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h H0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).N0(str);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h I0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).v3(str);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h J(String str, String str2) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).m(str, str2);
        }
        return this;
    }

    public h J0(String str) {
        return Selector.d(str, this);
    }

    public org.jsoup.nodes.o K0(String str) {
        return Selector.g(str, this);
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public org.jsoup.nodes.o t(int i10, org.jsoup.nodes.o oVar) {
        return (org.jsoup.nodes.o) super.t(i10, oVar);
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public h e(String str) {
        super.e(str);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h O0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).Y3(str);
        }
        return this;
    }

    public String P0() {
        return (String) stream().map(new g()).collect(org.jsoup.internal.w.t(" "));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h f() {
        h hVar = new h(size());
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            hVar.add(((org.jsoup.nodes.o) t10).clone());
        }
        return hVar;
    }

    public List<b0> Q0() {
        return O(b0.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h R0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).d4(str);
        }
        return this;
    }

    public List<org.jsoup.nodes.d> S() {
        return O(org.jsoup.nodes.d.class);
    }

    public h S0(o oVar) {
        n.d(oVar, this);
        return this;
    }

    public List<org.jsoup.nodes.e> T() {
        return O(org.jsoup.nodes.e.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h T0() {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).c1();
        }
        return this;
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public org.jsoup.nodes.o i(int i10) {
        return (org.jsoup.nodes.o) super.i(i10);
    }

    public String U0() {
        return size() > 0 ? m().g4() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h V0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).h4(str);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<String> X(String str) {
        ArrayList arrayList = new ArrayList(size());
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) t10;
            if (oVar.e0(str)) {
                arrayList.add(oVar.l(str));
            }
        }
        return arrayList;
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public h w(String str) {
        super.w(str);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<String> Y() {
        ArrayList arrayList = new ArrayList(size());
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) t10;
            if (oVar.M2()) {
                arrayList.add(oVar.a4());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h a0() {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).S();
        }
        return this;
    }

    @Override // org.jsoup.select.q
    public ArrayList<org.jsoup.nodes.o> c() {
        return new ArrayList<>(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h c0(int i10) {
        return size() > i10 ? new h((org.jsoup.nodes.o) get(i10)) : new h();
    }

    public org.jsoup.nodes.o e0(String str) {
        org.jsoup.nodes.o oVarG = Selector.g(str, this);
        org.jsoup.helper.k.e(oVarG, "No elements matched the query '%s' in the elements.", str);
        return oVarG;
    }

    public h f0(m mVar) {
        n.b(mVar, this);
        return this;
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public org.jsoup.nodes.o m() {
        return (org.jsoup.nodes.o) super.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<org.jsoup.nodes.t> i0() {
        ArrayList arrayList = new ArrayList();
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) t10;
            if (oVar instanceof org.jsoup.nodes.t) {
                arrayList.add((org.jsoup.nodes.t) oVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean j0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            if (((org.jsoup.nodes.o) t10).e0(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean l0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            if (((org.jsoup.nodes.o) t10).L2(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m0() {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            if (((org.jsoup.nodes.o) t10).M2()) {
                return true;
            }
        }
        return false;
    }

    public String n0() {
        return (String) stream().map(new f()).collect(org.jsoup.internal.w.t("\n"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h o0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).O2(str);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean p0(String str) {
        k kVarC = t.C(str);
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            if (((org.jsoup.nodes.o) t10).X2(kVarC)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jsoup.select.q
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public org.jsoup.nodes.o n() {
        return (org.jsoup.nodes.o) super.n();
    }

    public h r0() {
        return N0(null, true, false);
    }

    public h s0(String str) {
        return N0(str, true, false);
    }

    public h u0() {
        return N0(null, true, true);
    }

    public h v0(String str) {
        return N0(str, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h x(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).k1(str);
        }
        return this;
    }

    public h x0(String str) {
        return Selector.c(this, Selector.d(str, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h y0() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            linkedHashSet.addAll(((org.jsoup.nodes.o) t10).i3());
        }
        return new h(linkedHashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h z0(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            ((org.jsoup.nodes.o) t10).j3(str);
        }
        return this;
    }

    public h(int i10) {
        super(i10);
    }

    public h(Collection<org.jsoup.nodes.o> collection) {
        super(collection);
    }

    public h(List<org.jsoup.nodes.o> list) {
        super((Collection) list);
    }

    public h(org.jsoup.nodes.o... oVarArr) {
        super((Collection) Arrays.asList(oVarArr));
    }
}