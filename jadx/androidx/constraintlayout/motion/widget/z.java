package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.y;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.i;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: ViewTransitionController.java */
/* JADX INFO: loaded from: classes2.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f40760a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashSet<View> f40762c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<y.b> f40764e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<y> f40761b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40763d = "ViewTransitionController";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<y.b> f40765f = new ArrayList<>();

    /* JADX INFO: compiled from: ViewTransitionController.java */
    class a implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y f40766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f40768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f40769d;

        a(y yVar, int i10, boolean z10, int i11) {
            this.f40766a = yVar;
            this.f40767b = i10;
            this.f40768c = z10;
            this.f40769d = i11;
        }

        @Override // androidx.constraintlayout.widget.i.a
        public void a(int i10, int i11, int i12) {
            int iH = this.f40766a.h();
            this.f40766a.q(i11);
            if (this.f40767b != i10 || iH == i11) {
                return;
            }
            int i13 = 0;
            if (this.f40768c) {
                if (this.f40769d == i11) {
                    int childCount = z.this.f40760a.getChildCount();
                    while (i13 < childCount) {
                        View childAt = z.this.f40760a.getChildAt(i13);
                        if (this.f40766a.l(childAt)) {
                            int iX0 = z.this.f40760a.X0();
                            androidx.constraintlayout.widget.e eVarU0 = z.this.f40760a.U0(iX0);
                            y yVar = this.f40766a;
                            z zVar = z.this;
                            yVar.c(zVar, zVar.f40760a, iX0, eVarU0, childAt);
                        }
                        i13++;
                    }
                    return;
                }
                return;
            }
            if (this.f40769d != i11) {
                int childCount2 = z.this.f40760a.getChildCount();
                while (i13 < childCount2) {
                    View childAt2 = z.this.f40760a.getChildAt(i13);
                    if (this.f40766a.l(childAt2)) {
                        int iX02 = z.this.f40760a.X0();
                        androidx.constraintlayout.widget.e eVarU02 = z.this.f40760a.U0(iX02);
                        y yVar2 = this.f40766a;
                        z zVar2 = z.this;
                        yVar2.c(zVar2, zVar2.f40760a, iX02, eVarU02, childAt2);
                    }
                    i13++;
                }
            }
        }
    }

    public z(MotionLayout motionLayout) {
        this.f40760a = motionLayout;
    }

    private void i(y yVar, boolean z10) {
        ConstraintLayout.C().a(yVar.i(), new a(yVar, yVar.i(), z10, yVar.g()));
    }

    private void n(y yVar, View... viewArr) {
        int iX0 = this.f40760a.X0();
        if (yVar.f40725f == 2) {
            yVar.c(this, this.f40760a, iX0, null, viewArr);
            return;
        }
        if (iX0 == -1) {
            this.f40760a.toString();
            return;
        }
        androidx.constraintlayout.widget.e eVarU0 = this.f40760a.U0(iX0);
        if (eVarU0 == null) {
            return;
        }
        yVar.c(this, this.f40760a, iX0, eVarU0, viewArr);
    }

    public void b(y yVar) {
        this.f40761b.add(yVar);
        this.f40762c = null;
        if (yVar.j() == 4) {
            i(yVar, true);
        } else if (yVar.j() == 5) {
            i(yVar, false);
        }
    }

    void c(y.b bVar) {
        if (this.f40764e == null) {
            this.f40764e = new ArrayList<>();
        }
        this.f40764e.add(bVar);
    }

    void d() {
        ArrayList<y.b> arrayList = this.f40764e;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            y.b bVar = arrayList.get(i10);
            i10++;
            bVar.a();
        }
        this.f40764e.removeAll(this.f40765f);
        this.f40765f.clear();
        if (this.f40764e.isEmpty()) {
            this.f40764e = null;
        }
    }

    boolean e(int i10, o oVar) {
        ArrayList<y> arrayList = this.f40761b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            y yVar = arrayList.get(i11);
            i11++;
            y yVar2 = yVar;
            if (yVar2.e() == i10) {
                yVar2.f40726g.a(oVar);
                return true;
            }
        }
        return false;
    }

    void f(int i10, boolean z10) {
        ArrayList<y> arrayList = this.f40761b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            y yVar = arrayList.get(i11);
            i11++;
            y yVar2 = yVar;
            if (yVar2.e() == i10) {
                yVar2.n(z10);
                return;
            }
        }
    }

    void g() {
        this.f40760a.invalidate();
    }

    boolean h(int i10) {
        ArrayList<y> arrayList = this.f40761b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            y yVar = arrayList.get(i11);
            i11++;
            y yVar2 = yVar;
            if (yVar2.e() == i10) {
                return yVar2.k();
            }
        }
        return false;
    }

    void j(int i10) {
        y yVar;
        ArrayList<y> arrayList = this.f40761b;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                yVar = null;
                break;
            }
            y yVar2 = arrayList.get(i11);
            i11++;
            yVar = yVar2;
            if (yVar.e() == i10) {
                break;
            }
        }
        if (yVar != null) {
            this.f40762c = null;
            this.f40761b.remove(yVar);
        }
    }

    void k(y.b bVar) {
        this.f40765f.add(bVar);
    }

    void l(MotionEvent motionEvent) {
        int iX0 = this.f40760a.X0();
        if (iX0 == -1) {
            return;
        }
        int i10 = 0;
        if (this.f40762c == null) {
            this.f40762c = new HashSet<>();
            ArrayList<y> arrayList = this.f40761b;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                y yVar = arrayList.get(i11);
                i11++;
                y yVar2 = yVar;
                int childCount = this.f40760a.getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = this.f40760a.getChildAt(i12);
                    if (yVar2.l(childAt)) {
                        childAt.getId();
                        this.f40762c.add(childAt);
                    }
                }
            }
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<y.b> arrayList2 = this.f40764e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList<y.b> arrayList3 = this.f40764e;
            int size2 = arrayList3.size();
            int i13 = 0;
            while (i13 < size2) {
                y.b bVar = arrayList3.get(i13);
                i13++;
                bVar.d(action, x10, y10);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.e eVarU0 = this.f40760a.U0(iX0);
            ArrayList<y> arrayList4 = this.f40761b;
            int size3 = arrayList4.size();
            while (i10 < size3) {
                int i14 = i10 + 1;
                y yVar3 = arrayList4.get(i10);
                if (yVar3.t(action)) {
                    for (View view : this.f40762c) {
                        if (yVar3.l(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x10, (int) y10)) {
                                yVar3.c(this, this.f40760a, iX0, eVarU0, view);
                            }
                        }
                    }
                }
                i10 = i14;
            }
        }
    }

    void m(int i10, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList<y> arrayList2 = this.f40761b;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            y yVar = arrayList2.get(i11);
            i11++;
            y yVar2 = yVar;
            if (yVar2.e() == i10) {
                for (View view : viewArr) {
                    if (yVar2.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    n(yVar2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
            }
        }
    }
}