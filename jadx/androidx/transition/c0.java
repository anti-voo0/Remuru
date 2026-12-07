package androidx.transition;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.m1;
import androidx.transition.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f63558c = "TransitionManager";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Transition f63559d = new AutoTransition();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ThreadLocal<WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>>> f63560e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static ArrayList<ViewGroup> f63561f = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.collection.a<r, Transition> f63562a = new androidx.collection.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.collection.a<r, androidx.collection.a<r, Transition>> f63563b = new androidx.collection.a<>();

    /* JADX INFO: compiled from: TransitionManager.java */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Transition f63564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f63565b;

        /* JADX INFO: renamed from: androidx.transition.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        class C0615a extends b0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.collection.a f63566a;

            C0615a(androidx.collection.a aVar) {
                this.f63566a = aVar;
            }

            @Override // androidx.transition.b0, androidx.transition.Transition.j
            public void p(Transition transition) {
                ((ArrayList) this.f63566a.get(a.this.f63565b)).remove(transition);
                transition.u0(this);
            }
        }

        a(Transition transition, ViewGroup viewGroup) {
            this.f63564a = transition;
            this.f63565b = viewGroup;
        }

        private void a() {
            this.f63565b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f63565b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!c0.f63561f.remove(this.f63565b)) {
                return true;
            }
            androidx.collection.a<ViewGroup, ArrayList<Transition>> aVarG = c0.g();
            ArrayList arrayList = (ArrayList) aVarG.get(this.f63565b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVarG.put(this.f63565b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f63564a);
            this.f63564a.c(new C0615a(aVarG));
            int i10 = 0;
            this.f63564a.p(this.f63565b, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    ((Transition) obj).z0(this.f63565b);
                }
            }
            this.f63564a.s0(this.f63565b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            c0.f63561f.remove(this.f63565b);
            ArrayList arrayList = (ArrayList) c0.g().get(this.f63565b);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((Transition) obj).z0(this.f63565b);
                }
            }
            this.f63564a.q(true);
        }
    }

    public static void a(ViewGroup viewGroup) {
        b(viewGroup, null);
    }

    public static void b(ViewGroup viewGroup, Transition transition) {
        if (f63561f.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f63561f.add(viewGroup);
        if (transition == null) {
            transition = f63559d;
        }
        Transition transitionClone = transition.clone();
        l(viewGroup, transitionClone);
        viewGroup.setTag(p.a.f63661g, null);
        k(viewGroup, transitionClone);
    }

    private static void c(r rVar, Transition transition) {
        ViewGroup viewGroupE = rVar.e();
        if (f63561f.contains(viewGroupE)) {
            return;
        }
        r rVarC = r.c(viewGroupE);
        if (transition == null) {
            if (rVarC != null) {
                rVarC.b();
            }
            rVar.a();
            return;
        }
        f63561f.add(viewGroupE);
        Transition transitionClone = transition.clone();
        if (rVarC != null && rVarC.f()) {
            transitionClone.C0(true);
        }
        l(viewGroupE, transitionClone);
        rVar.a();
        k(viewGroupE, transitionClone);
    }

    public static e0 d(ViewGroup viewGroup, Transition transition) {
        if (f63561f.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!transition.e0()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        f63561f.add(viewGroup);
        Transition transitionClone = transition.clone();
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.T0(transitionClone);
        l(viewGroup, transitionSet);
        viewGroup.setTag(p.a.f63661g, null);
        k(viewGroup, transitionSet);
        viewGroup.invalidate();
        return transitionSet.u();
    }

    public static e0 e(r rVar, Transition transition) {
        ViewGroup viewGroupE = rVar.e();
        if (!transition.e0()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        if (f63561f.contains(viewGroupE)) {
            return null;
        }
        r rVarC = r.c(viewGroupE);
        if (!viewGroupE.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            if (rVarC != null) {
                rVarC.b();
            }
            rVar.a();
            return null;
        }
        f63561f.add(viewGroupE);
        Transition transitionClone = transition.clone();
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.T0(transitionClone);
        if (rVarC != null && rVarC.f()) {
            transitionSet.C0(true);
        }
        l(viewGroupE, transitionSet);
        rVar.a();
        k(viewGroupE, transitionSet);
        return transitionSet.u();
    }

    public static void f(ViewGroup viewGroup) {
        f63561f.remove(viewGroup);
        ArrayList arrayList = (ArrayList) g().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((Transition) arrayList2.get(size)).K(viewGroup);
        }
    }

    @m1
    static androidx.collection.a<ViewGroup, ArrayList<Transition>> g() {
        androidx.collection.a<ViewGroup, ArrayList<Transition>> aVar;
        WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>> weakReference = f63560e.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a<ViewGroup, ArrayList<Transition>> aVar2 = new androidx.collection.a<>();
        f63560e.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private Transition h(r rVar) {
        androidx.collection.a aVar;
        Transition transition;
        r rVarC = r.c(rVar.e());
        if (rVarC != null && (aVar = (androidx.collection.a) this.f63563b.get(rVar)) != null && (transition = (Transition) aVar.get(rVarC)) != null) {
            return transition;
        }
        Transition transition2 = (Transition) this.f63562a.get(rVar);
        return transition2 != null ? transition2 : f63559d;
    }

    public static void i(r rVar) {
        c(rVar, f63559d);
    }

    public static void j(r rVar, Transition transition) {
        c(rVar, transition);
    }

    private static void k(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        a aVar = new a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void l(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) g().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((Transition) obj).r0(viewGroup);
            }
        }
        if (transition != null) {
            transition.p(viewGroup, true);
        }
        r rVarC = r.c(viewGroup);
        if (rVarC != null) {
            rVarC.b();
        }
    }

    public void m(r rVar, r rVar2, Transition transition) {
        androidx.collection.a aVar = (androidx.collection.a) this.f63563b.get(rVar2);
        if (aVar == null) {
            aVar = new androidx.collection.a();
            this.f63563b.put(rVar2, aVar);
        }
        aVar.put(rVar, transition);
    }

    public void n(r rVar, Transition transition) {
        this.f63562a.put(rVar, transition);
    }

    public void o(r rVar) {
        c(rVar, h(rVar));
    }
}