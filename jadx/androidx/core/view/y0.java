package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: NestedScrollingChildHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewParent f44318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewParent f44319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f44320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f44321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f44322e;

    public y0(View view) {
        this.f44320c = view;
    }

    private boolean h(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentI;
        int i15;
        int i16;
        int[] iArr3;
        if (m() && (viewParentI = i(i14)) != null) {
            if (i10 != 0 || i11 != 0 || i12 != 0 || i13 != 0) {
                if (iArr != null) {
                    this.f44320c.getLocationInWindow(iArr);
                    i15 = iArr[0];
                    i16 = iArr[1];
                } else {
                    i15 = 0;
                    i16 = 0;
                }
                if (iArr2 == null) {
                    int[] iArrJ = j();
                    iArrJ[0] = 0;
                    iArrJ[1] = 0;
                    iArr3 = iArrJ;
                } else {
                    iArr3 = iArr2;
                }
                j2.i(viewParentI, this.f44320c, i10, i11, i12, i13, i14, iArr3);
                if (iArr != null) {
                    this.f44320c.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i15;
                    iArr[1] = iArr[1] - i16;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    private ViewParent i(int i10) {
        if (i10 == 0) {
            return this.f44318a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f44319b;
    }

    private int[] j() {
        if (this.f44322e == null) {
            this.f44322e = new int[2];
        }
        return this.f44322e;
    }

    private void q(int i10, ViewParent viewParent) {
        if (i10 == 0) {
            this.f44318a = viewParent;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f44319b = viewParent;
        }
    }

    public boolean a(float f10, float f11, boolean z10) {
        ViewParent viewParentI;
        if (!m() || (viewParentI = i(0)) == null) {
            return false;
        }
        return j2.c(viewParentI, this.f44320c, f10, f11, z10);
    }

    public boolean b(float f10, float f11) {
        ViewParent viewParentI;
        if (!m() || (viewParentI = i(0)) == null) {
            return false;
        }
        return j2.d(viewParentI, this.f44320c, f10, f11);
    }

    public boolean c(int i10, int i11, int[] iArr, int[] iArr2) {
        return d(i10, i11, iArr, iArr2, 0);
    }

    public boolean d(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent viewParentI;
        int i13;
        int i14;
        if (m() && (viewParentI = i(i12)) != null) {
            if (i10 != 0 || i11 != 0) {
                if (iArr2 != null) {
                    this.f44320c.getLocationInWindow(iArr2);
                    i13 = iArr2[0];
                    i14 = iArr2[1];
                } else {
                    i13 = 0;
                    i14 = 0;
                }
                if (iArr == null) {
                    iArr = j();
                }
                int[] iArr3 = iArr;
                iArr3[0] = 0;
                iArr3[1] = 0;
                j2.f(viewParentI, this.f44320c, i10, i11, iArr3, i12);
                if (iArr2 != null) {
                    this.f44320c.getLocationInWindow(iArr2);
                    iArr2[0] = iArr2[0] - i13;
                    iArr2[1] = iArr2[1] - i14;
                }
                if (iArr3[0] != 0 || iArr3[1] != 0) {
                    return true;
                }
            } else if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                return false;
            }
        }
        return false;
    }

    public void e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        h(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public boolean f(int i10, int i11, int i12, int i13, int[] iArr) {
        return h(i10, i11, i12, i13, iArr, 0, null);
    }

    public boolean g(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return h(i10, i11, i12, i13, iArr, i14, null);
    }

    public boolean k() {
        return l(0);
    }

    public boolean l(int i10) {
        return i(i10) != null;
    }

    public boolean m() {
        return this.f44321d;
    }

    public void n() {
        y1.Q2(this.f44320c);
    }

    public void o(View view) {
        y1.Q2(this.f44320c);
    }

    public void p(boolean z10) {
        if (this.f44321d) {
            y1.Q2(this.f44320c);
        }
        this.f44321d = z10;
    }

    public boolean r(int i10) {
        return s(i10, 0);
    }

    public boolean s(int i10, int i11) {
        if (l(i11)) {
            return true;
        }
        if (!m()) {
            return false;
        }
        View view = this.f44320c;
        for (ViewParent parent = this.f44320c.getParent(); parent != null; parent = parent.getParent()) {
            if (j2.m(parent, view, this.f44320c, i10, i11)) {
                q(i11, parent);
                j2.k(parent, view, this.f44320c, i10, i11);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void t() {
        u(0);
    }

    public void u(int i10) {
        ViewParent viewParentI = i(i10);
        if (viewParentI != null) {
            j2.o(viewParentI, this.f44320c, i10);
            q(i10, null);
        }
    }
}