package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: WidgetGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f39908g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static int f39909h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39911b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f39913d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<androidx.constraintlayout.core.widgets.e> f39910a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f39912c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<a> f39914e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f39915f = -1;

    /* JADX INFO: compiled from: WidgetGroup.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<androidx.constraintlayout.core.widgets.e> f39916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f39917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f39918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f39919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f39920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f39921f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f39922g;

        a(androidx.constraintlayout.core.widgets.e eVar, androidx.constraintlayout.core.e eVar2, int i10) {
            this.f39916a = new WeakReference<>(eVar);
            this.f39917b = eVar2.M(eVar.Q);
            this.f39918c = eVar2.M(eVar.R);
            this.f39919d = eVar2.M(eVar.S);
            this.f39920e = eVar2.M(eVar.T);
            this.f39921f = eVar2.M(eVar.U);
            this.f39922g = i10;
        }

        public void a() {
            androidx.constraintlayout.core.widgets.e eVar = this.f39916a.get();
            if (eVar != null) {
                eVar.q1(this.f39917b, this.f39918c, this.f39919d, this.f39920e, this.f39921f, this.f39922g);
            }
        }
    }

    public o(int i10) {
        int i11 = f39909h;
        f39909h = i11 + 1;
        this.f39911b = i11;
        this.f39913d = i10;
    }

    private boolean e(androidx.constraintlayout.core.widgets.e eVar) {
        return this.f39910a.contains(eVar);
    }

    private String h() {
        int i10 = this.f39913d;
        return i10 == 0 ? "Horizontal" : i10 == 1 ? "Vertical" : i10 == 2 ? "Both" : "Unknown";
    }

    private int k(int i10, androidx.constraintlayout.core.widgets.e eVar) {
        e.b bVarZ = eVar.z(i10);
        if (bVarZ == e.b.WRAP_CONTENT || bVarZ == e.b.MATCH_PARENT || bVarZ == e.b.FIXED) {
            return i10 == 0 ? eVar.m0() : eVar.D();
        }
        return -1;
    }

    private int q(androidx.constraintlayout.core.e eVar, ArrayList<androidx.constraintlayout.core.widgets.e> arrayList, int i10) {
        int iM;
        int iM2;
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) arrayList.get(0).U();
        eVar.W();
        fVar.g(eVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).g(eVar, false);
        }
        if (i10 == 0 && fVar.N1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(fVar, eVar, arrayList, 0);
        }
        if (i10 == 1 && fVar.O1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(fVar, eVar, arrayList, 1);
        }
        try {
            eVar.R();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f39914e = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f39914e.add(new a(arrayList.get(i12), eVar, i10));
        }
        if (i10 == 0) {
            iM = eVar.M(fVar.Q);
            iM2 = eVar.M(fVar.S);
            eVar.W();
        } else {
            iM = eVar.M(fVar.R);
            iM2 = eVar.M(fVar.T);
            eVar.W();
        }
        return iM2 - iM;
    }

    public boolean a(androidx.constraintlayout.core.widgets.e eVar) {
        if (this.f39910a.contains(eVar)) {
            return false;
        }
        this.f39910a.add(eVar);
        return true;
    }

    public void b() {
        if (this.f39914e != null && this.f39912c) {
            for (int i10 = 0; i10 < this.f39914e.size(); i10++) {
                this.f39914e.get(i10).a();
            }
        }
    }

    public void c(ArrayList<o> arrayList) {
        int size = this.f39910a.size();
        if (this.f39915f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                o oVar = arrayList.get(i10);
                if (this.f39915f == oVar.f39911b) {
                    m(this.f39913d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public void d() {
        this.f39910a.clear();
    }

    public int f() {
        return this.f39911b;
    }

    public int g() {
        return this.f39913d;
    }

    public boolean i(o oVar) {
        for (int i10 = 0; i10 < this.f39910a.size(); i10++) {
            if (oVar.f39910a.contains(this.f39910a.get(i10))) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f39912c;
    }

    public int l(androidx.constraintlayout.core.e eVar, int i10) {
        if (this.f39910a.size() == 0) {
            return 0;
        }
        return q(eVar, this.f39910a, i10);
    }

    public void m(int i10, o oVar) {
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = this.f39910a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayList.get(i11);
            i11++;
            androidx.constraintlayout.core.widgets.e eVar2 = eVar;
            oVar.a(eVar2);
            if (i10 == 0) {
                eVar2.S0 = oVar.f();
            } else {
                eVar2.T0 = oVar.f();
            }
        }
        this.f39915f = oVar.f39911b;
    }

    public void n(boolean z10) {
        this.f39912c = z10;
    }

    public void o(int i10) {
        this.f39913d = i10;
    }

    public int p() {
        return this.f39910a.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(h());
        sb2.append(" [");
        String strA = android.support.v4.media.b.a(sb2, this.f39911b, "] <");
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = this.f39910a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayList.get(i10);
            i10++;
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(strA, " ");
            sbA.append(eVar.y());
            strA = sbA.toString();
        }
        return androidx.camera.core.k.a(strA, " >");
    }
}