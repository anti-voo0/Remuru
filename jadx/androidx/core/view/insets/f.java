package androidx.core.view.insets;

import android.graphics.RectF;
import androidx.core.graphics.m;
import androidx.core.view.insets.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ProtectionGroup.java */
/* JADX INFO: loaded from: classes2.dex */
class f implements i.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<e> f44086a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f44087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f44088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f44089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44091f;

    f(i iVar, List<e> list) {
        m mVar = m.f43019e;
        this.f44088c = mVar;
        this.f44089d = mVar;
        f(list, false);
        f(list, true);
        iVar.g(this);
        this.f44087b = iVar;
    }

    private void f(List<e> list, boolean z10) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = list.get(i10);
            if (eVar.o() == z10) {
                Object objK = eVar.k();
                if (objK != null) {
                    throw new IllegalStateException(eVar + " is already controlled by " + objK);
                }
                eVar.r(this);
                this.f44086a.add(eVar);
            }
        }
    }

    private void j() {
        m mVarB = m.f43019e;
        for (int size = this.f44086a.size() - 1; size >= 0; size--) {
            mVarB = m.b(mVarB, this.f44086a.get(size).h(this.f44088c, this.f44089d, mVarB));
        }
    }

    @Override // androidx.core.view.insets.i.c
    public void a() {
        int i10 = this.f44090e;
        boolean z10 = i10 > 0;
        int i11 = i10 - 1;
        this.f44090e = i11;
        if (z10 && i11 == 0) {
            j();
        }
    }

    @Override // androidx.core.view.insets.i.c
    public void b(int i10, m mVar, RectF rectF) {
        m mVar2 = this.f44089d;
        for (int size = this.f44086a.size() - 1; size >= 0; size--) {
            e eVar = this.f44086a.get(size);
            int iM = eVar.m();
            if ((iM & i10) != 0) {
                eVar.x(true);
                if (iM == 1) {
                    int i11 = mVar2.f43020a;
                    if (i11 > 0) {
                        eVar.w(mVar.f43020a / i11);
                    }
                    eVar.v(rectF.left);
                } else if (iM == 2) {
                    int i12 = mVar2.f43021b;
                    if (i12 > 0) {
                        eVar.w(mVar.f43021b / i12);
                    }
                    eVar.v(rectF.top);
                } else if (iM == 4) {
                    int i13 = mVar2.f43022c;
                    if (i13 > 0) {
                        eVar.w(mVar.f43022c / i13);
                    }
                    eVar.v(rectF.right);
                } else if (iM == 8) {
                    int i14 = mVar2.f43023d;
                    if (i14 > 0) {
                        eVar.w(mVar.f43023d / i14);
                    }
                    eVar.v(rectF.bottom);
                }
            }
        }
    }

    @Override // androidx.core.view.insets.i.c
    public void c(m mVar, m mVar2) {
        this.f44088c = mVar;
        this.f44089d = mVar2;
        j();
    }

    @Override // androidx.core.view.insets.i.c
    public void d() {
        this.f44090e++;
    }

    @Override // androidx.core.view.insets.i.c
    public void e(int i10) {
        for (int size = this.f44086a.size() - 1; size >= 0; size--) {
            this.f44086a.get(size).g(i10);
        }
    }

    void g() {
        if (this.f44091f) {
            return;
        }
        this.f44091f = true;
        this.f44087b.l(this);
        for (int size = this.f44086a.size() - 1; size >= 0; size--) {
            this.f44086a.get(size).r(null);
        }
        this.f44086a.clear();
    }

    e h(int i10) {
        return this.f44086a.get(i10);
    }

    int i() {
        return this.f44086a.size();
    }
}