package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintAnchor.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final boolean f39958j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f39959k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f39963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f39964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f39965f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    androidx.constraintlayout.core.i f39968i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f39960a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f39966g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f39967h = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    public enum a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, a aVar) {
        this.f39963d = eVar;
        this.f39964e = aVar;
    }

    private boolean s(e eVar, HashSet<e> hashSet) {
        if (!hashSet.contains(eVar)) {
            hashSet.add(eVar);
            if (eVar == i()) {
                return true;
            }
            ArrayList<d> arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = arrayListS.get(i10);
                if (dVar.u(this) && dVar.p() && s(dVar.k().i(), hashSet)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void A(int i10) {
        this.f39961b = i10;
        this.f39962c = true;
    }

    public void B(int i10) {
        if (p()) {
            this.f39967h = i10;
        }
    }

    public void C(int i10) {
        if (p()) {
            this.f39966g = i10;
        }
    }

    public boolean a(d dVar, int i10) {
        return b(dVar, i10, Integer.MIN_VALUE, false);
    }

    public boolean b(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            x();
            return true;
        }
        if (!z10 && !v(dVar)) {
            return false;
        }
        this.f39965f = dVar;
        if (dVar.f39960a == null) {
            dVar.f39960a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f39965f.f39960a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f39966g = i10;
        this.f39967h = i11;
        return true;
    }

    public void c(d dVar, HashMap<e, e> map) {
        HashSet<d> hashSet;
        d dVar2 = this.f39965f;
        if (dVar2 != null && (hashSet = dVar2.f39960a) != null) {
            hashSet.remove(this);
        }
        d dVar3 = dVar.f39965f;
        if (dVar3 != null) {
            this.f39965f = map.get(dVar.f39965f.f39963d).r(dVar3.l());
        } else {
            this.f39965f = null;
        }
        d dVar4 = this.f39965f;
        if (dVar4 != null) {
            if (dVar4.f39960a == null) {
                dVar4.f39960a = new HashSet<>();
            }
            this.f39965f.f39960a.add(this);
        }
        this.f39966g = dVar.f39966g;
        this.f39967h = dVar.f39967h;
    }

    public void d(int i10, ArrayList<androidx.constraintlayout.core.widgets.analyzer.o> arrayList, androidx.constraintlayout.core.widgets.analyzer.o oVar) {
        HashSet<d> hashSet = this.f39960a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.i.a(it.next().f39963d, i10, arrayList, oVar);
            }
        }
    }

    public HashSet<d> e() {
        return this.f39960a;
    }

    public int f() {
        if (this.f39962c) {
            return this.f39961b;
        }
        return 0;
    }

    public int g() {
        d dVar;
        if (this.f39963d.l0() == 8) {
            return 0;
        }
        return (this.f39967h == Integer.MIN_VALUE || (dVar = this.f39965f) == null || dVar.f39963d.l0() != 8) ? this.f39966g : this.f39967h;
    }

    public final d h() {
        switch (this.f39964e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f39963d.S;
            case TOP:
                return this.f39963d.T;
            case RIGHT:
                return this.f39963d.Q;
            case BOTTOM:
                return this.f39963d.R;
            default:
                throw new AssertionError(this.f39964e.name());
        }
    }

    public e i() {
        return this.f39963d;
    }

    public androidx.constraintlayout.core.i j() {
        return this.f39968i;
    }

    public d k() {
        return this.f39965f;
    }

    public a l() {
        return this.f39964e;
    }

    public boolean m() {
        HashSet<d> hashSet = this.f39960a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().h().p()) {
                return true;
            }
        }
        return false;
    }

    public boolean n() {
        HashSet<d> hashSet = this.f39960a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean o() {
        return this.f39962c;
    }

    public boolean p() {
        return this.f39965f != null;
    }

    public boolean q(e eVar) {
        if (s(eVar, new HashSet<>())) {
            return false;
        }
        e eVarU = i().U();
        return eVarU == eVar || eVar.U() == eVarU;
    }

    public boolean r(e eVar, d dVar) {
        return q(eVar);
    }

    public boolean t() {
        switch (this.f39964e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case TOP:
            case RIGHT:
            case BOTTOM:
                return true;
            default:
                throw new AssertionError(this.f39964e.name());
        }
    }

    public String toString() {
        return this.f39963d.y() + ":" + this.f39964e.toString();
    }

    public boolean u(d dVar) {
        a aVarL = dVar.l();
        a aVar = this.f39964e;
        if (aVarL == aVar) {
            return true;
        }
        switch (aVar) {
            case NONE:
                return false;
            case LEFT:
            case RIGHT:
            case CENTER_X:
                return aVarL == a.LEFT || aVarL == a.RIGHT || aVarL == a.CENTER_X;
            case TOP:
            case BOTTOM:
            case BASELINE:
            case CENTER_Y:
                return aVarL == a.TOP || aVarL == a.BOTTOM || aVarL == a.CENTER_Y || aVarL == a.BASELINE;
            case CENTER:
                return aVarL != a.BASELINE;
            default:
                throw new AssertionError(this.f39964e.name());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0087 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean v(d dVar) {
        if (dVar != null) {
            a aVarL = dVar.l();
            a aVar = this.f39964e;
            if (aVarL != aVar) {
                switch (aVar) {
                    case NONE:
                    case CENTER_X:
                    case CENTER_Y:
                        break;
                    case LEFT:
                    case RIGHT:
                        boolean z10 = aVarL == a.LEFT || aVarL == a.RIGHT;
                        if (!(dVar.i() instanceof h)) {
                            return z10;
                        }
                        if (z10 || aVarL == a.CENTER_X) {
                        }
                        break;
                    case TOP:
                    case BOTTOM:
                        boolean z11 = aVarL == a.TOP || aVarL == a.BOTTOM;
                        if (!(dVar.i() instanceof h)) {
                            return z11;
                        }
                        if (z11 || aVarL == a.CENTER_Y) {
                        }
                        break;
                    case BASELINE:
                        if (aVarL == a.LEFT || aVarL == a.RIGHT) {
                        }
                        break;
                    case CENTER:
                        if (aVarL == a.BASELINE || aVarL == a.CENTER_X || aVarL == a.CENTER_Y) {
                        }
                        break;
                    default:
                        throw new AssertionError(this.f39964e.name());
                }
            } else if (aVar != a.BASELINE || (dVar.i().q0() && i().q0())) {
                return true;
            }
        }
        return false;
    }

    public boolean w() {
        switch (this.f39964e) {
            case NONE:
            case TOP:
            case BOTTOM:
            case BASELINE:
            case CENTER_Y:
                return true;
            case LEFT:
            case RIGHT:
            case CENTER:
            case CENTER_X:
                return false;
            default:
                throw new AssertionError(this.f39964e.name());
        }
    }

    public void x() {
        HashSet<d> hashSet;
        d dVar = this.f39965f;
        if (dVar != null && (hashSet = dVar.f39960a) != null) {
            hashSet.remove(this);
            if (this.f39965f.f39960a.size() == 0) {
                this.f39965f.f39960a = null;
            }
        }
        this.f39960a = null;
        this.f39965f = null;
        this.f39966g = 0;
        this.f39967h = Integer.MIN_VALUE;
        this.f39962c = false;
        this.f39961b = 0;
    }

    public void y() {
        this.f39962c = false;
        this.f39961b = 0;
    }

    public void z(androidx.constraintlayout.core.c cVar) {
        androidx.constraintlayout.core.i iVar = this.f39968i;
        if (iVar == null) {
            this.f39968i = new androidx.constraintlayout.core.i(i.a.UNRESTRICTED, (String) null);
        } else {
            iVar.h();
        }
    }
}