package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.core.os.f;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class e extends a1 {

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class a extends Transition.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f63571a;

        a(Rect rect) {
            this.f63571a = rect;
        }

        @Override // androidx.transition.Transition.f
        public Rect a(Transition transition) {
            return this.f63571a;
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class b implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f63573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f63574b;

        b(View view, ArrayList arrayList) {
            this.f63573a = view;
            this.f63574b = arrayList;
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
            transition.u0(this);
            transition.c(this);
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
            transition.u0(this);
            this.f63573a.setVisibility(8);
            int size = this.f63574b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f63574b.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class c extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f63576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f63577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f63578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f63579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f63580e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f63581f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f63576a = obj;
            this.f63577b = arrayList;
            this.f63578c = obj2;
            this.f63579d = arrayList2;
            this.f63580e = obj3;
            this.f63581f = arrayList3;
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void k(Transition transition) {
            Object obj = this.f63576a;
            if (obj != null) {
                e.this.s(obj, this.f63577b, null);
            }
            Object obj2 = this.f63578c;
            if (obj2 != null) {
                e.this.s(obj2, this.f63579d, null);
            }
            Object obj3 = this.f63580e;
            if (obj3 != null) {
                e.this.s(obj3, this.f63581f, null);
            }
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void p(Transition transition) {
            transition.u0(this);
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class d implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f63583a;

        d(Runnable runnable) {
            this.f63583a = runnable;
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
            this.f63583a.run();
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class C0616e extends Transition.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f63585a;

        C0616e(Rect rect) {
            this.f63585a = rect;
        }

        @Override // androidx.transition.Transition.f
        public Rect a(Transition transition) {
            Rect rect = this.f63585a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f63585a;
        }
    }

    public static /* synthetic */ void E(Runnable runnable, Transition transition, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            transition.cancel();
            runnable2.run();
        }
    }

    private static boolean F(Transition transition) {
        return (a1.l(transition.W()) && a1.l(transition.X()) && a1.l(transition.Y())) ? false : true;
    }

    @Override // androidx.fragment.app.a1
    public void B(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> listZ = transitionSet.Z();
        listZ.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a1.f(listZ, arrayList.get(i10));
        }
        listZ.add(view);
        arrayList.add(view);
        b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.a1
    public void C(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.Z().clear();
            transitionSet.Z().addAll(arrayList2);
            s(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.a1
    public Object D(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.T0((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.a1
    public void a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).e(view);
        }
    }

    @Override // androidx.fragment.app.a1
    public void b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int iY0 = transitionSet.Y0();
            while (i10 < iY0) {
                b(transitionSet.X0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (F(transition) || !a1.l(transition.Z())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            transition.e(arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.a1
    public void c(Object obj) {
        ((e0) obj).g();
    }

    @Override // androidx.fragment.app.a1
    public void d(Object obj, Runnable runnable) {
        ((e0) obj).q(runnable);
    }

    @Override // androidx.fragment.app.a1
    public void e(ViewGroup viewGroup, Object obj) {
        c0.b(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.a1
    public boolean g(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.a1
    public Object h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.a1
    public Object j(ViewGroup viewGroup, Object obj) {
        return c0.d(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.a1
    public boolean m() {
        return true;
    }

    @Override // androidx.fragment.app.a1
    public boolean n(Object obj) {
        boolean zE0 = ((Transition) obj).e0();
        if (!zE0) {
            Objects.toString(obj);
        }
        return zE0;
    }

    @Override // androidx.fragment.app.a1
    public Object o(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.T0(transition);
            transitionSet.T0(transition2);
            transitionSet.k1(1);
            transition = transitionSet;
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet2 = new TransitionSet();
        if (transition != null) {
            transitionSet2.T0(transition);
        }
        transitionSet2.T0(transition3);
        return transitionSet2;
    }

    @Override // androidx.fragment.app.a1
    public Object p(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.T0((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.T0((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.T0((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.a1
    public void r(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).w0(view);
        }
    }

    @Override // androidx.fragment.app.a1
    public void s(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int iY0 = transitionSet.Y0();
            while (i10 < iY0) {
                s(transitionSet.X0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (F(transition)) {
            return;
        }
        List<View> listZ = transition.Z();
        if (listZ.size() == arrayList.size() && listZ.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                transition.e(arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.w0(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.a1
    public void t(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.a1
    public void u(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.a1
    public void v(Object obj, float f10) {
        e0 e0Var = (e0) obj;
        if (e0Var.isReady()) {
            long jA = (long) (f10 * e0Var.a());
            if (jA == 0) {
                jA = 1;
            }
            if (jA == e0Var.a()) {
                jA = e0Var.a() - 1;
            }
            e0Var.m(jA);
        }
    }

    @Override // androidx.fragment.app.a1
    public void w(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).G0(new C0616e(rect));
        }
    }

    @Override // androidx.fragment.app.a1
    public void x(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((Transition) obj).G0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.a1
    public void y(Fragment fragment, Object obj, androidx.core.os.f fVar, Runnable runnable) {
        z(fragment, obj, fVar, null, runnable);
    }

    @Override // androidx.fragment.app.a1
    public void z(Fragment fragment, Object obj, androidx.core.os.f fVar, final Runnable runnable, final Runnable runnable2) {
        final Transition transition = (Transition) obj;
        fVar.d(new f.a() { // from class: androidx.transition.d
            @Override // androidx.core.os.f.a
            public final void onCancel() {
                e.E(runnable, transition, runnable2);
            }
        });
        transition.c(new d(runnable2));
    }
}