package androidx.constraintlayout.core.parser;

import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: CLContainer.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<e> f39550h;

    public c(char[] cArr) {
        super(cArr);
        this.f39550h = new ArrayList<>();
    }

    public static e S(char[] cArr) {
        return new c(cArr);
    }

    public void A0(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList<e> arrayList2 = this.f39550h;
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            e eVar = arrayList2.get(i11);
            i11++;
            e eVar2 = eVar;
            if (((f) eVar2).e().equals(str)) {
                arrayList.add(eVar2);
            }
        }
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj = arrayList.get(i10);
            i10++;
            this.f39550h.remove((e) obj);
        }
    }

    public void Q(e eVar) {
        this.f39550h.add(eVar);
        if (i.f39562d) {
            System.out.println("added element " + eVar + " to " + this);
        }
    }

    @Override // androidx.constraintlayout.core.parser.e
    @o0
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = (c) super.clone();
        ArrayList<e> arrayList = new ArrayList<>(this.f39550h.size());
        ArrayList<e> arrayList2 = this.f39550h;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList2.get(i10);
            i10++;
            e eVarClone = eVar.clone();
            eVarClone.B(cVar);
            arrayList.add(eVarClone);
        }
        cVar.f39550h = arrayList;
        return cVar;
    }

    public e U(int i10) throws CLParsingException {
        if (i10 < 0 || i10 >= this.f39550h.size()) {
            throw new CLParsingException(android.support.v4.media.a.a("no element at index ", i10), this);
        }
        return this.f39550h.get(i10);
    }

    public e X(String str) throws CLParsingException {
        ArrayList<e> arrayList = this.f39550h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            f fVar = (f) eVar;
            if (fVar.e().equals(str)) {
                return fVar.D0();
            }
        }
        throw new CLParsingException(android.support.v4.media.d.a("no element for key <", str, ">"), this);
    }

    public a Y(int i10) throws CLParsingException {
        e eVarU = U(i10);
        if (eVarU instanceof a) {
            return (a) eVarU;
        }
        throw new CLParsingException(android.support.v4.media.a.a("no array at index ", i10), this);
    }

    public a a0(String str) throws CLParsingException {
        e eVarX = X(str);
        if (eVarX instanceof a) {
            return (a) eVarX;
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("no array found for key <", str, ">, found [");
        sbA.append(eVarX.q());
        sbA.append("] : ");
        sbA.append(eVarX);
        throw new CLParsingException(sbA.toString(), this);
    }

    public a c0(String str) {
        a aVarE0 = e0(str);
        if (aVarE0 != null) {
            return aVarE0;
        }
        a aVar = new a(new char[0]);
        x0(str, aVar);
        return aVar;
    }

    public void clear() {
        this.f39550h.clear();
    }

    public a e0(String str) {
        e eVarP0 = p0(str);
        if (eVarP0 instanceof a) {
            return (a) eVarP0;
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.parser.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f39550h.equals(((c) obj).f39550h);
        }
        return false;
    }

    public boolean f0(String str) throws CLParsingException {
        e eVarX = X(str);
        if (eVarX instanceof k) {
            return ((k) eVarX).S();
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("no boolean found for key <", str, ">, found [");
        sbA.append(eVarX.q());
        sbA.append("] : ");
        sbA.append(eVarX);
        throw new CLParsingException(sbA.toString(), this);
    }

    public boolean getBoolean(int i10) throws CLParsingException {
        e eVarU = U(i10);
        if (eVarU instanceof k) {
            return ((k) eVarU).S();
        }
        throw new CLParsingException(android.support.v4.media.a.a("no boolean at index ", i10), this);
    }

    public float getFloat(int i10) throws CLParsingException {
        e eVarU = U(i10);
        if (eVarU != null) {
            return eVarU.l();
        }
        throw new CLParsingException(android.support.v4.media.a.a("no float at index ", i10), this);
    }

    public int getInt(int i10) throws CLParsingException {
        e eVarU = U(i10);
        if (eVarU != null) {
            return eVarU.m();
        }
        throw new CLParsingException(android.support.v4.media.a.a("no int at index ", i10), this);
    }

    public float h0(String str) throws CLParsingException {
        e eVarX = X(str);
        if (eVarX != null) {
            return eVarX.l();
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("no float found for key <", str, ">, found [");
        sbA.append(eVarX.q());
        sbA.append("] : ");
        sbA.append(eVarX);
        throw new CLParsingException(sbA.toString(), this);
    }

    @Override // androidx.constraintlayout.core.parser.e
    public int hashCode() {
        return Objects.hash(this.f39550h, Integer.valueOf(super.hashCode()));
    }

    public float i0(String str) {
        e eVarP0 = p0(str);
        if (eVarP0 instanceof g) {
            return eVarP0.l();
        }
        return Float.NaN;
    }

    public int j0(String str) throws CLParsingException {
        e eVarX = X(str);
        if (eVarX != null) {
            return eVarX.m();
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("no int found for key <", str, ">, found [");
        sbA.append(eVarX.q());
        sbA.append("] : ");
        sbA.append(eVarX);
        throw new CLParsingException(sbA.toString(), this);
    }

    public h l0(int i10) throws CLParsingException {
        e eVarU = U(i10);
        if (eVarU instanceof h) {
            return (h) eVarU;
        }
        throw new CLParsingException(android.support.v4.media.a.a("no object at index ", i10), this);
    }

    public h m0(String str) throws CLParsingException {
        e eVarX = X(str);
        if (eVarX instanceof h) {
            return (h) eVarX;
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("no object found for key <", str, ">, found [");
        sbA.append(eVarX.q());
        sbA.append("] : ");
        sbA.append(eVarX);
        throw new CLParsingException(sbA.toString(), this);
    }

    public h n0(String str) {
        e eVarP0 = p0(str);
        if (eVarP0 instanceof h) {
            return (h) eVarP0;
        }
        return null;
    }

    public e o0(int i10) {
        if (i10 < 0 || i10 >= this.f39550h.size()) {
            return null;
        }
        return this.f39550h.get(i10);
    }

    public e p0(String str) {
        ArrayList<e> arrayList = this.f39550h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            f fVar = (f) eVar;
            if (fVar.e().equals(str)) {
                return fVar.D0();
            }
        }
        return null;
    }

    public String q0(int i10) throws CLParsingException {
        e eVarU = U(i10);
        if (eVarU instanceof j) {
            return eVarU.e();
        }
        throw new CLParsingException(android.support.v4.media.a.a("no string at index ", i10), this);
    }

    public String r0(String str) throws CLParsingException {
        e eVarX = X(str);
        if (eVarX instanceof j) {
            return eVarX.e();
        }
        StringBuilder sbA = b.a("no string found for key <", str, ">, found [", eVarX != null ? eVarX.q() : null, "] : ");
        sbA.append(eVarX);
        throw new CLParsingException(sbA.toString(), this);
    }

    public String s0(int i10) {
        e eVarO0 = o0(i10);
        if (eVarO0 instanceof j) {
            return eVarO0.e();
        }
        return null;
    }

    public int size() {
        return this.f39550h.size();
    }

    @Override // androidx.constraintlayout.core.parser.e
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<e> arrayList = this.f39550h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            e eVar2 = eVar;
            if (sb2.length() > 0) {
                sb2.append("; ");
            }
            sb2.append(eVar2);
        }
        return super.toString() + " = <" + ((Object) sb2) + " >";
    }

    public String u0(String str) {
        e eVarP0 = p0(str);
        if (eVarP0 instanceof j) {
            return eVarP0.e();
        }
        return null;
    }

    public boolean v0(String str) {
        ArrayList<e> arrayList = this.f39550h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            e eVar2 = eVar;
            if ((eVar2 instanceof f) && ((f) eVar2).e().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> w0() {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<e> arrayList2 = this.f39550h;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList2.get(i10);
            i10++;
            e eVar2 = eVar;
            if (eVar2 instanceof f) {
                arrayList.add(((f) eVar2).e());
            }
        }
        return arrayList;
    }

    public void x0(String str, e eVar) {
        ArrayList<e> arrayList = this.f39550h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar2 = arrayList.get(i10);
            i10++;
            f fVar = (f) eVar2;
            if (fVar.e().equals(str)) {
                fVar.F0(eVar);
                return;
            }
        }
        this.f39550h.add((f) f.B0(str, eVar));
    }

    public void y0(String str, float f10) {
        x0(str, new g(f10));
    }

    public void z0(String str, String str2) {
        j jVar = new j(str2.toCharArray());
        jVar.f39554b = 0L;
        jVar.E(str2.length() - 1);
        x0(str, jVar);
    }
}