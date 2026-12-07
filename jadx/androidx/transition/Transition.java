package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.c1;
import androidx.collection.i1;
import androidx.core.view.y1;
import androidx.dynamicanimation.animation.h;
import androidx.transition.Transition;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Transition implements Cloneable {
    public static final int Q1 = 2;
    static final boolean Z = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f63468p0 = 1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f63469p1 = 1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f63470p2 = 3;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f63471w2 = 4;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final int f63472x2 = 4;
    d0 F;
    private f G;
    private androidx.collection.a<String, String> H;
    long L;
    i M;
    long Q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<g0> f63494t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<g0> f63495u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private j[] f63496v;
    private static final String B2 = "itemId";
    private static final String A2 = "id";
    private static final String X = "Transition";

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final String f63474z2 = "name";

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final String f63473y2 = "instance";
    private static final Animator[] Y = new Animator[0];
    private static final int[] C2 = {2, 1, 3, 4};
    private static final PathMotion D2 = new a();
    private static ThreadLocal<androidx.collection.a<Animator, d>> E2 = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f63475a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f63476b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f63477c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f63478d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<Integer> f63479e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<View> f63480f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<String> f63481g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<Class<?>> f63482h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Integer> f63483i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<View> f63484j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<Class<?>> f63485k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<String> f63486l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<Integer> f63487m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<View> f63488n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList<Class<?>> f63489o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h0 f63490p = new h0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h0 f63491q = new h0();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TransitionSet f63492r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f63493s = C2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f63497w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    ArrayList<Animator> f63498x = new ArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Animator[] f63499y = Y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f63500z = 0;
    private boolean A = false;
    boolean B = false;
    private Transition C = null;
    private ArrayList<j> D = null;
    ArrayList<Animator> E = new ArrayList<>();
    private PathMotion I = D2;

    class a extends PathMotion {
        a() {
        }

        @Override // androidx.transition.PathMotion
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.collection.a f63501a;

        b(androidx.collection.a aVar) {
            this.f63501a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f63501a.remove(animator);
            Transition.this.f63498x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.f63498x.add(animator);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.v();
            animator.removeListener(this);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f63504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f63505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g0 f63506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WindowId f63507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Transition f63508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Animator f63509f;

        d(View view, String str, Transition transition, WindowId windowId, g0 g0Var, Animator animator) {
            this.f63504a = view;
            this.f63505b = str;
            this.f63506c = g0Var;
            this.f63507d = windowId;
            this.f63508e = transition;
            this.f63509f = animator;
        }
    }

    private static class e {
        private e() {
        }

        static <T> ArrayList<T> a(ArrayList<T> arrayList, T t10) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t10)) {
                arrayList.add(t10);
            }
            return arrayList;
        }

        static <T> ArrayList<T> b(ArrayList<T> arrayList, T t10) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t10);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    public static abstract class f {
        public abstract Rect a(Transition transition);
    }

    @androidx.annotation.x0(26)
    private static class g {
        private g() {
        }

        static long a(Animator animator) {
            return animator.getTotalDuration();
        }

        static void b(Animator animator, long j10) {
            ((AnimatorSet) animator).setCurrentPlayTime(j10);
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @androidx.annotation.x0(34)
    class i extends b0 implements e0, h.r {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f63510l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f63511m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f63512n = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f63516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f63517e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private androidx.dynamicanimation.animation.n f63519g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f63522j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f63513a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<androidx.core.util.e<e0>> f63514b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<androidx.core.util.e<e0>> f63515c = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f63518f = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private androidx.core.util.e<e0>[] f63520h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final j0 f63521i = new j0();

        i() {
        }

        public static /* synthetic */ void t(i iVar, androidx.dynamicanimation.animation.h hVar, boolean z10, float f10, float f11) {
            if (z10) {
                iVar.getClass();
                return;
            }
            if (f10 >= 1.0f) {
                Transition.this.p0(k.f63525b, false);
                return;
            }
            long jA = iVar.a();
            Transition transitionX0 = ((TransitionSet) Transition.this).X0(0);
            Transition transition = transitionX0.C;
            transitionX0.C = null;
            Transition.this.D0(-1L, iVar.f63513a);
            Transition.this.D0(jA, -1L);
            iVar.f63513a = jA;
            Runnable runnable = iVar.f63522j;
            if (runnable != null) {
                runnable.run();
            }
            Transition.this.E.clear();
            if (transition != null) {
                transition.p0(k.f63525b, true);
            }
        }

        private void u() {
            ArrayList<androidx.core.util.e<e0>> arrayList = this.f63515c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.f63515c.size();
            if (this.f63520h == null) {
                this.f63520h = new androidx.core.util.e[size];
            }
            androidx.core.util.e<e0>[] eVarArr = (androidx.core.util.e[]) this.f63515c.toArray(this.f63520h);
            this.f63520h = null;
            for (int i10 = 0; i10 < size; i10++) {
                eVarArr[i10].accept(this);
                eVarArr[i10] = null;
            }
            this.f63520h = eVarArr;
        }

        private void v() {
            if (this.f63519g != null) {
                return;
            }
            this.f63521i.a(AnimationUtils.currentAnimationTimeMillis(), this.f63513a);
            this.f63519g = new androidx.dynamicanimation.animation.n(new androidx.dynamicanimation.animation.k());
            androidx.dynamicanimation.animation.o oVar = new androidx.dynamicanimation.animation.o();
            oVar.g(1.0f);
            oVar.i(200.0f);
            this.f63519g.G(oVar);
            this.f63519g.w(this.f63513a);
            this.f63519g.c(this);
            this.f63519g.x(this.f63521i.b());
            this.f63519g.r(a() + 1);
            this.f63519g.s(-1.0f);
            this.f63519g.t(4.0f);
            this.f63519g.b(new h.q() { // from class: androidx.transition.u
                @Override // androidx.dynamicanimation.animation.h.q
                public final void a(androidx.dynamicanimation.animation.h hVar, boolean z10, float f10, float f11) {
                    Transition.i.t(this.f63716a, hVar, z10, f10, f11);
                }
            });
        }

        @Override // androidx.transition.e0
        public long a() {
            return Transition.this.L;
        }

        @Override // androidx.transition.e0
        public void c(float f10) {
            if (this.f63519g != null) {
                throw new IllegalStateException("setCurrentFraction() called after animation has been started");
            }
            m((long) (f10 * a()));
        }

        @Override // androidx.transition.e0
        public void d(androidx.core.util.e<e0> eVar) {
            ArrayList<androidx.core.util.e<e0>> arrayList = this.f63515c;
            if (arrayList != null) {
                arrayList.remove(eVar);
            }
        }

        @Override // androidx.transition.e0
        public float e() {
            return f() / a();
        }

        @Override // androidx.transition.e0
        public long f() {
            return Math.min(a(), Math.max(0L, this.f63513a));
        }

        @Override // androidx.transition.e0
        public void g() {
            if (this.f63516d) {
                v();
                this.f63519g.C(a() + 1);
            } else {
                this.f63518f = 1;
                this.f63522j = null;
            }
        }

        @Override // androidx.dynamicanimation.animation.h.r
        public void h(androidx.dynamicanimation.animation.h hVar, float f10, float f11) {
            long jMax = Math.max(-1L, Math.min(a() + 1, Math.round(f10)));
            Transition.this.D0(jMax, this.f63513a);
            this.f63513a = jMax;
            u();
        }

        @Override // androidx.transition.e0
        public void i(androidx.core.util.e<e0> eVar) {
            if (isReady()) {
                eVar.accept(this);
                return;
            }
            if (this.f63514b == null) {
                this.f63514b = new ArrayList<>();
            }
            this.f63514b.add(eVar);
        }

        @Override // androidx.transition.e0
        public boolean isReady() {
            return this.f63516d;
        }

        @Override // androidx.transition.e0
        public void j(androidx.core.util.e<e0> eVar) {
            ArrayList<androidx.core.util.e<e0>> arrayList = this.f63514b;
            if (arrayList != null) {
                arrayList.remove(eVar);
                if (this.f63514b.isEmpty()) {
                    this.f63514b = null;
                }
            }
        }

        @Override // androidx.transition.e0
        public void m(long j10) {
            if (this.f63519g != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j10 == this.f63513a || !isReady()) {
                return;
            }
            if (!this.f63517e) {
                if (j10 != 0 || this.f63513a <= 0) {
                    long jA = a();
                    if (j10 == jA && this.f63513a < jA) {
                        j10 = 1 + jA;
                    }
                } else {
                    j10 = -1;
                }
                long j11 = this.f63513a;
                if (j10 != j11) {
                    Transition.this.D0(j10, j11);
                    this.f63513a = j10;
                }
            }
            u();
            this.f63521i.a(AnimationUtils.currentAnimationTimeMillis(), j10);
        }

        @Override // androidx.transition.e0
        public void o(androidx.core.util.e<e0> eVar) {
            if (this.f63515c == null) {
                this.f63515c = new ArrayList<>();
            }
            this.f63515c.add(eVar);
        }

        @Override // androidx.transition.e0
        public void q(Runnable runnable) {
            this.f63522j = runnable;
            if (!this.f63516d) {
                this.f63518f = 2;
            } else {
                v();
                this.f63519g.C(0.0f);
            }
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void r(Transition transition) {
            this.f63517e = true;
        }

        void w() {
            long j10 = a() == 0 ? 1L : 0L;
            Transition.this.D0(j10, this.f63513a);
            this.f63513a = j10;
        }

        public void x() {
            this.f63516d = true;
            ArrayList<androidx.core.util.e<e0>> arrayList = this.f63514b;
            if (arrayList != null) {
                this.f63514b = null;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(this);
                }
            }
            u();
            int i11 = this.f63518f;
            if (i11 == 1) {
                this.f63518f = 0;
                g();
            } else if (i11 == 2) {
                this.f63518f = 0;
                q(this.f63522j);
            }
        }
    }

    public interface j {
        void b(Transition transition);

        void k(Transition transition);

        void l(Transition transition);

        default void n(Transition transition, boolean z10) {
            p(transition);
        }

        void p(Transition transition);

        void r(Transition transition);

        default void s(Transition transition, boolean z10) {
            k(transition);
        }
    }

    interface k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f63524a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f63525b = new w();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final k f63526c = new x();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final k f63527d = new y();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final k f63528e = new z();

        void d(j jVar, Transition transition, boolean z10);
    }

    public Transition() {
    }

    private ArrayList<Integer> A(ArrayList<Integer> arrayList, int i10, boolean z10) {
        return i10 > 0 ? z10 ? e.a(arrayList, Integer.valueOf(i10)) : e.b(arrayList, Integer.valueOf(i10)) : arrayList;
    }

    private void A0(Animator animator, androidx.collection.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            k(animator);
        }
    }

    private static <T> ArrayList<T> B(ArrayList<T> arrayList, T t10, boolean z10) {
        return t10 != null ? z10 ? e.a(arrayList, t10) : e.b(arrayList, t10) : arrayList;
    }

    private ArrayList<Class<?>> H(ArrayList<Class<?>> arrayList, Class<?> cls, boolean z10) {
        return cls != null ? z10 ? e.a(arrayList, cls) : e.b(arrayList, cls) : arrayList;
    }

    private ArrayList<View> J(ArrayList<View> arrayList, View view, boolean z10) {
        return view != null ? z10 ? e.a(arrayList, view) : e.b(arrayList, view) : arrayList;
    }

    private static androidx.collection.a<Animator, d> U() {
        androidx.collection.a<Animator, d> aVar = E2.get();
        if (aVar != null) {
            return aVar;
        }
        androidx.collection.a<Animator, d> aVar2 = new androidx.collection.a<>();
        E2.set(aVar2);
        return aVar2;
    }

    private static boolean g0(int i10) {
        return i10 >= 1 && i10 <= 4;
    }

    private void h(androidx.collection.a<View, g0> aVar, androidx.collection.a<View, g0> aVar2) {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            g0 g0Var = (g0) aVar.l(i10);
            if (h0(g0Var.f63595b)) {
                this.f63494t.add(g0Var);
                this.f63495u.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.size(); i11++) {
            g0 g0Var2 = (g0) aVar2.l(i11);
            if (h0(g0Var2.f63595b)) {
                this.f63495u.add(g0Var2);
                this.f63494t.add(null);
            }
        }
    }

    private static void i(h0 h0Var, View view, g0 g0Var) {
        h0Var.f63605a.put(view, g0Var);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (h0Var.f63606b.indexOfKey(id2) >= 0) {
                h0Var.f63606b.put(id2, null);
            } else {
                h0Var.f63606b.put(id2, view);
            }
        }
        String strC0 = y1.C0(view);
        if (strC0 != null) {
            if (h0Var.f63608d.containsKey(strC0)) {
                h0Var.f63608d.put(strC0, null);
            } else {
                h0Var.f63608d.put(strC0, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (h0Var.f63607c.i(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    h0Var.f63607c.m(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) h0Var.f63607c.g(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    h0Var.f63607c.m(itemIdAtPosition, null);
                }
            }
        }
    }

    private static boolean i0(g0 g0Var, g0 g0Var2, String str) {
        Object obj = g0Var.f63594a.get(str);
        Object obj2 = g0Var2.f63594a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private static boolean j(int[] iArr, int i10) {
        int i11 = iArr[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            if (iArr[i12] == i11) {
                return true;
            }
        }
        return false;
    }

    private void j0(androidx.collection.a<View, g0> aVar, androidx.collection.a<View, g0> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View viewValueAt = sparseArray.valueAt(i10);
            if (viewValueAt != null && h0(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && h0(view)) {
                g0 g0Var = (g0) aVar.get(viewValueAt);
                g0 g0Var2 = (g0) aVar2.get(view);
                if (g0Var != null && g0Var2 != null) {
                    this.f63494t.add(g0Var);
                    this.f63495u.add(g0Var2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void k0(androidx.collection.a<View, g0> aVar, androidx.collection.a<View, g0> aVar2) {
        g0 g0Var;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.h(size);
            if (view != null && h0(view) && (g0Var = (g0) aVar2.remove(view)) != null && h0(g0Var.f63595b)) {
                this.f63494t.add((g0) aVar.j(size));
                this.f63495u.add(g0Var);
            }
        }
    }

    private void l0(androidx.collection.a<View, g0> aVar, androidx.collection.a<View, g0> aVar2, i1<View> i1Var, i1<View> i1Var2) {
        View view;
        int iV = i1Var.v();
        for (int i10 = 0; i10 < iV; i10++) {
            View view2 = (View) i1Var.w(i10);
            if (view2 != null && h0(view2) && (view = (View) i1Var2.g(i1Var.l(i10))) != null && h0(view)) {
                g0 g0Var = (g0) aVar.get(view2);
                g0 g0Var2 = (g0) aVar2.get(view);
                if (g0Var != null && g0Var2 != null) {
                    this.f63494t.add(g0Var);
                    this.f63495u.add(g0Var2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void m(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f63483i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList<View> arrayList2 = this.f63484j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f63485k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f63485k.get(i10).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    g0 g0Var = new g0(view);
                    if (z10) {
                        o(g0Var);
                    } else {
                        l(g0Var);
                    }
                    g0Var.f63596c.add(this);
                    n(g0Var);
                    if (z10) {
                        i(this.f63490p, view, g0Var);
                    } else {
                        i(this.f63491q, view, g0Var);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f63487m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList<View> arrayList5 = this.f63488n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f63489o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (this.f63489o.get(i11).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                m(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    private void m0(androidx.collection.a<View, g0> aVar, androidx.collection.a<View, g0> aVar2, androidx.collection.a<String, View> aVar3, androidx.collection.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) aVar3.l(i10);
            if (view2 != null && h0(view2) && (view = (View) aVar4.get((String) aVar3.h(i10))) != null && h0(view)) {
                g0 g0Var = (g0) aVar.get(view2);
                g0 g0Var2 = (g0) aVar2.get(view);
                if (g0Var != null && g0Var2 != null) {
                    this.f63494t.add(g0Var);
                    this.f63495u.add(g0Var2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void n0(h0 h0Var, h0 h0Var2) {
        androidx.collection.a<View, g0> aVar = new androidx.collection.a<>(h0Var.f63605a);
        androidx.collection.a<View, g0> aVar2 = new androidx.collection.a<>(h0Var2.f63605a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f63493s;
            if (i10 >= iArr.length) {
                h(aVar, aVar2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                k0(aVar, aVar2);
            } else if (i11 == 2) {
                m0(aVar, aVar2, h0Var.f63608d, h0Var2.f63608d);
            } else if (i11 == 3) {
                j0(aVar, aVar2, h0Var.f63606b, h0Var2.f63606b);
            } else if (i11 == 4) {
                l0(aVar, aVar2, h0Var.f63607c, h0Var2.f63607c);
            }
            i10++;
        }
    }

    private void o0(Transition transition, k kVar, boolean z10) {
        Transition transition2 = this.C;
        if (transition2 != null) {
            transition2.o0(transition, kVar, z10);
        }
        ArrayList<j> arrayList = this.D;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.D.size();
        j[] jVarArr = this.f63496v;
        if (jVarArr == null) {
            jVarArr = new j[size];
        }
        this.f63496v = null;
        j[] jVarArr2 = (j[]) this.D.toArray(jVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            kVar.d(jVarArr2[i10], transition, z10);
            jVarArr2[i10] = null;
        }
        this.f63496v = jVarArr2;
    }

    private static int[] q0(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 3;
            } else if ("instance".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 1;
            } else if ("name".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 2;
            } else if ("itemId".equalsIgnoreCase(strTrim)) {
                iArr[i10] = 4;
            } else {
                if (!strTrim.isEmpty()) {
                    throw new InflateException(android.support.v4.media.d.a("Unknown match type in matchOrder: '", strTrim, "'"));
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i10);
                i10--;
                iArr = iArr2;
            }
            i10++;
        }
        return iArr;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected void B0() {
        M0();
        androidx.collection.a<Animator, d> aVarU = U();
        ArrayList<Animator> arrayList = this.E;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Animator animator = arrayList.get(i10);
            i10++;
            Animator animator2 = animator;
            if (aVarU.containsKey(animator2)) {
                M0();
                A0(animator2, aVarU);
            }
        }
        this.E.clear();
        v();
    }

    public Transition C(@androidx.annotation.d0 int i10, boolean z10) {
        this.f63483i = A(this.f63483i, i10, z10);
        return this;
    }

    void C0(boolean z10) {
        this.f63497w = z10;
    }

    public Transition D(View view, boolean z10) {
        this.f63484j = J(this.f63484j, view, z10);
        return this;
    }

    @androidx.annotation.x0(34)
    void D0(long j10, long j11) {
        long j12 = this.L;
        boolean z10 = j10 < j11;
        if ((j11 < 0 && j10 >= 0) || (j11 > j12 && j10 <= j12)) {
            this.B = false;
            p0(k.f63524a, z10);
        }
        int size = this.f63498x.size();
        Animator[] animatorArr = (Animator[]) this.f63498x.toArray(this.f63499y);
        this.f63499y = Y;
        for (int i10 = 0; i10 < size; i10++) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            g.b(animator, Math.min(Math.max(0L, j10), animator.getTotalDuration()));
        }
        this.f63499y = animatorArr;
        if ((j10 <= j12 || j11 > j12) && (j10 >= 0 || j11 < 0)) {
            return;
        }
        if (j10 > j12) {
            this.B = true;
        }
        p0(k.f63525b, z10);
    }

    public Transition E(Class<?> cls, boolean z10) {
        this.f63485k = H(this.f63485k, cls, z10);
        return this;
    }

    public Transition F0(long j10) {
        this.f63477c = j10;
        return this;
    }

    public Transition G(String str, boolean z10) {
        this.f63486l = B(this.f63486l, str, z10);
        return this;
    }

    public void G0(f fVar) {
        this.G = fVar;
    }

    public Transition H0(TimeInterpolator timeInterpolator) {
        this.f63478d = timeInterpolator;
        return this;
    }

    public void I0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f63493s = C2;
            return;
        }
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (!g0(iArr[i10])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (j(iArr, i10)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f63493s = (int[]) iArr.clone();
    }

    public void J0(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.I = D2;
        } else {
            this.I = pathMotion;
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    void K(ViewGroup viewGroup) {
        androidx.collection.a<Animator, d> aVarU = U();
        int size = aVarU.size();
        if (viewGroup == null || size == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        androidx.collection.a aVar = new androidx.collection.a(aVarU);
        aVarU.clear();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            d dVar = (d) aVar.l(i10);
            if (dVar.f63504a != null && windowId.equals(dVar.f63507d)) {
                ((Animator) aVar.h(i10)).end();
            }
        }
    }

    public void K0(d0 d0Var) {
        this.F = d0Var;
    }

    public long L() {
        return this.f63477c;
    }

    public Transition L0(long j10) {
        this.f63476b = j10;
        return this;
    }

    public Rect M() {
        f fVar = this.G;
        if (fVar == null) {
            return null;
        }
        return fVar.a(this);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected void M0() {
        if (this.f63500z == 0) {
            p0(k.f63524a, false);
            this.B = false;
        }
        this.f63500z++;
    }

    public f N() {
        return this.G;
    }

    String N0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f63477c != -1) {
            sb2.append("dur(");
            sb2.append(this.f63477c);
            sb2.append(") ");
        }
        if (this.f63476b != -1) {
            sb2.append("dly(");
            sb2.append(this.f63476b);
            sb2.append(") ");
        }
        if (this.f63478d != null) {
            sb2.append("interp(");
            sb2.append(this.f63478d);
            sb2.append(") ");
        }
        if (this.f63479e.size() > 0 || this.f63480f.size() > 0) {
            sb2.append("tgts(");
            if (this.f63479e.size() > 0) {
                for (int i10 = 0; i10 < this.f63479e.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f63479e.get(i10));
                }
            }
            if (this.f63480f.size() > 0) {
                for (int i11 = 0; i11 < this.f63480f.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f63480f.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public TimeInterpolator O() {
        return this.f63478d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.f63495u;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.f63494t;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    g0 P(View view, boolean z10) {
        TransitionSet transitionSet = this.f63492r;
        if (transitionSet != null) {
            return transitionSet.P(view, z10);
        }
        ArrayList<g0> arrayList = z10 ? this.f63494t : this.f63495u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            g0 g0Var = arrayList.get(i10);
            if (g0Var == null) {
                return null;
            }
            if (g0Var.f63595b == view) {
                break;
            }
            i10++;
        }
    }

    public String Q() {
        return this.f63475a;
    }

    public PathMotion R() {
        return this.I;
    }

    public d0 S() {
        return this.F;
    }

    public final Transition T() {
        TransitionSet transitionSet = this.f63492r;
        return transitionSet != null ? transitionSet.T() : this;
    }

    public long V() {
        return this.f63476b;
    }

    public List<Integer> W() {
        return this.f63479e;
    }

    public List<String> X() {
        return this.f63481g;
    }

    public List<Class<?>> Y() {
        return this.f63482h;
    }

    public List<View> Z() {
        return this.f63480f;
    }

    final long a0() {
        return this.L;
    }

    public String[] b0() {
        return null;
    }

    public Transition c(j jVar) {
        if (this.D == null) {
            this.D = new ArrayList<>();
        }
        this.D.add(jVar);
        return this;
    }

    public g0 c0(View view, boolean z10) {
        TransitionSet transitionSet = this.f63492r;
        if (transitionSet != null) {
            return transitionSet.c0(view, z10);
        }
        return (g0) (z10 ? this.f63490p : this.f63491q).f63605a.get(view);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected void cancel() {
        int size = this.f63498x.size();
        Animator[] animatorArr = (Animator[]) this.f63498x.toArray(this.f63499y);
        this.f63499y = Y;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f63499y = animatorArr;
        p0(k.f63526c, false);
    }

    public Transition d(@androidx.annotation.d0 int i10) {
        if (i10 != 0) {
            this.f63479e.add(Integer.valueOf(i10));
        }
        return this;
    }

    boolean d0() {
        return !this.f63498x.isEmpty();
    }

    public Transition e(View view) {
        this.f63480f.add(view);
        return this;
    }

    public boolean e0() {
        return this instanceof ChangeBounds;
    }

    public Transition f(Class<?> cls) {
        if (this.f63482h == null) {
            this.f63482h = new ArrayList<>();
        }
        this.f63482h.add(cls);
        return this;
    }

    public boolean f0(g0 g0Var, g0 g0Var2) {
        if (g0Var != null && g0Var2 != null) {
            String[] strArrB0 = b0();
            if (strArrB0 != null) {
                for (String str : strArrB0) {
                    if (i0(g0Var, g0Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = g0Var.f63594a.keySet().iterator();
                while (it.hasNext()) {
                    if (i0(g0Var, g0Var2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public Transition g(String str) {
        if (this.f63481g == null) {
            this.f63481g = new ArrayList<>();
        }
        this.f63481g.add(str);
        return this;
    }

    boolean h0(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.f63483i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f63484j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f63485k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f63485k.get(i10).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f63486l != null && y1.C0(view) != null && this.f63486l.contains(y1.C0(view))) {
            return false;
        }
        if ((this.f63479e.size() == 0 && this.f63480f.size() == 0 && (((arrayList = this.f63482h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f63481g) == null || arrayList2.isEmpty()))) || this.f63479e.contains(Integer.valueOf(id2)) || this.f63480f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f63481g;
        if (arrayList6 != null && arrayList6.contains(y1.C0(view))) {
            return true;
        }
        if (this.f63482h != null) {
            for (int i11 = 0; i11 < this.f63482h.size(); i11++) {
                if (this.f63482h.get(i11).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected void k(Animator animator) {
        if (animator == null) {
            v();
            return;
        }
        if (L() >= 0) {
            animator.setDuration(L());
        }
        if (V() >= 0) {
            animator.setStartDelay(animator.getStartDelay() + V());
        }
        if (O() != null) {
            animator.setInterpolator(O());
        }
        animator.addListener(new c());
        animator.start();
    }

    public abstract void l(g0 g0Var);

    void n(g0 g0Var) {
        String[] strArrB;
        if (this.F == null || g0Var.f63594a.isEmpty() || (strArrB = this.F.b()) == null) {
            return;
        }
        for (String str : strArrB) {
            if (!g0Var.f63594a.containsKey(str)) {
                this.F.a(g0Var);
                return;
            }
        }
    }

    public abstract void o(g0 g0Var);

    void p(ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        androidx.collection.a<String, String> aVar;
        q(z10);
        if ((this.f63479e.size() > 0 || this.f63480f.size() > 0) && (((arrayList = this.f63481g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f63482h) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f63479e.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(this.f63479e.get(i10).intValue());
                if (viewFindViewById != null) {
                    g0 g0Var = new g0(viewFindViewById);
                    if (z10) {
                        o(g0Var);
                    } else {
                        l(g0Var);
                    }
                    g0Var.f63596c.add(this);
                    n(g0Var);
                    if (z10) {
                        i(this.f63490p, viewFindViewById, g0Var);
                    } else {
                        i(this.f63491q, viewFindViewById, g0Var);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f63480f.size(); i11++) {
                View view = this.f63480f.get(i11);
                g0 g0Var2 = new g0(view);
                if (z10) {
                    o(g0Var2);
                } else {
                    l(g0Var2);
                }
                g0Var2.f63596c.add(this);
                n(g0Var2);
                if (z10) {
                    i(this.f63490p, view, g0Var2);
                } else {
                    i(this.f63491q, view, g0Var2);
                }
            }
        } else {
            m(viewGroup, z10);
        }
        if (z10 || (aVar = this.H) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add((View) this.f63490p.f63608d.remove((String) this.H.h(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f63490p.f63608d.put((String) this.H.l(i13), view2);
            }
        }
    }

    void p0(k kVar, boolean z10) {
        o0(this, kVar, z10);
    }

    void q(boolean z10) {
        if (z10) {
            this.f63490p.f63605a.clear();
            this.f63490p.f63606b.clear();
            this.f63490p.f63607c.b();
        } else {
            this.f63491q.f63605a.clear();
            this.f63491q.f63606b.clear();
            this.f63491q.f63607c.b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.E = new ArrayList<>();
            transition.f63490p = new h0();
            transition.f63491q = new h0();
            transition.f63494t = null;
            transition.f63495u = null;
            transition.M = null;
            transition.C = this;
            transition.D = null;
            return transition;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void r0(View view) {
        if (this.B) {
            return;
        }
        int size = this.f63498x.size();
        Animator[] animatorArr = (Animator[]) this.f63498x.toArray(this.f63499y);
        this.f63499y = Y;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f63499y = animatorArr;
        p0(k.f63527d, false);
        this.A = true;
    }

    public Animator s(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        return null;
    }

    void s0(ViewGroup viewGroup) {
        d dVar;
        this.f63494t = new ArrayList<>();
        this.f63495u = new ArrayList<>();
        n0(this.f63490p, this.f63491q);
        androidx.collection.a<Animator, d> aVarU = U();
        int size = aVarU.size();
        WindowId windowId = viewGroup.getWindowId();
        ArrayList arrayList = new ArrayList();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = (Animator) aVarU.h(i10);
            if (animator != null && (dVar = (d) aVarU.get(animator)) != null && dVar.f63504a != null && windowId.equals(dVar.f63507d)) {
                g0 g0Var = dVar.f63506c;
                View view = dVar.f63504a;
                g0 g0VarC0 = c0(view, true);
                g0 g0VarP = P(view, true);
                if (g0VarC0 == null && g0VarP == null) {
                    g0VarP = (g0) this.f63491q.f63605a.get(view);
                }
                if ((g0VarC0 != null || g0VarP != null) && dVar.f63508e.f0(g0Var, g0VarP)) {
                    Transition transition = dVar.f63508e;
                    if (transition.T().M != null) {
                        animator.cancel();
                        transition.f63498x.remove(animator);
                        aVarU.j(i10);
                        if (transition.f63498x.size() == 0) {
                            arrayList.add(transition);
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        aVarU.j(i10);
                    }
                }
            }
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Transition transition2 = (Transition) arrayList.get(i11);
            transition2.p0(k.f63526c, false);
            if (!transition2.B) {
                transition2.B = true;
                transition2.p0(k.f63525b, false);
            }
        }
        t(viewGroup, this.f63490p, this.f63491q, this.f63494t, this.f63495u);
        if (this.M == null) {
            B0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            t0();
            this.M.w();
            this.M.x();
        }
    }

    void t(ViewGroup viewGroup, h0 h0Var, h0 h0Var2, ArrayList<g0> arrayList, ArrayList<g0> arrayList2) {
        Animator animatorS;
        Animator animator;
        int i10;
        boolean z10;
        int i11;
        View view;
        g0 g0Var;
        Object obj;
        View view2;
        Animator animator2;
        androidx.collection.a<Animator, d> aVarU = U();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z11 = T().M != null;
        long jMin = Long.MAX_VALUE;
        int i12 = 0;
        while (i12 < size) {
            g0 g0Var2 = arrayList.get(i12);
            g0 g0Var3 = arrayList2.get(i12);
            if (g0Var2 != null && !g0Var2.f63596c.contains(this)) {
                g0Var2 = null;
            }
            if (g0Var3 != null && !g0Var3.f63596c.contains(this)) {
                g0Var3 = null;
            }
            if (!(g0Var2 == null && g0Var3 == null) && ((g0Var2 == null || g0Var3 == null || f0(g0Var2, g0Var3)) && (animatorS = s(viewGroup, g0Var2, g0Var3)) != null)) {
                if (g0Var3 != null) {
                    View view3 = g0Var3.f63595b;
                    String[] strArrB0 = b0();
                    if (strArrB0 != null && strArrB0.length > 0) {
                        g0Var = new g0(view3);
                        i10 = size;
                        z10 = z11;
                        g0 g0Var4 = (g0) h0Var2.f63605a.get(view3);
                        i11 = i12;
                        if (g0Var4 != null) {
                            int i13 = 0;
                            while (i13 < strArrB0.length) {
                                Map<String, Object> map = g0Var.f63594a;
                                int i14 = i13;
                                String str = strArrB0[i14];
                                map.put(str, g0Var4.f63594a.get(str));
                                i13 = i14 + 1;
                                strArrB0 = strArrB0;
                            }
                        }
                        int size2 = aVarU.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size2) {
                                view2 = view3;
                                animator2 = animatorS;
                                break;
                            }
                            d dVar = (d) aVarU.get((Animator) aVarU.h(i15));
                            if (dVar.f63506c != null && dVar.f63504a == view3) {
                                view2 = view3;
                                if (dVar.f63505b.equals(Q()) && dVar.f63506c.equals(g0Var)) {
                                    animator2 = null;
                                    break;
                                }
                            } else {
                                view2 = view3;
                            }
                            i15++;
                            view3 = view2;
                        }
                    } else {
                        view2 = view3;
                        i10 = size;
                        z10 = z11;
                        i11 = i12;
                        animator2 = animatorS;
                        g0Var = null;
                    }
                    animator = animator2;
                    view = view2;
                } else {
                    animator = animatorS;
                    i10 = size;
                    z10 = z11;
                    i11 = i12;
                    view = g0Var2.f63595b;
                    g0Var = null;
                }
                if (animator != null) {
                    d0 d0Var = this.F;
                    if (d0Var != null) {
                        long jC = d0Var.c(viewGroup, this, g0Var2, g0Var3);
                        sparseIntArray.put(this.E.size(), (int) jC);
                        jMin = Math.min(jC, jMin);
                    }
                    long j10 = jMin;
                    View view4 = view;
                    g0 g0Var5 = g0Var;
                    Animator animator3 = animator;
                    d dVar2 = new d(view4, Q(), this, viewGroup.getWindowId(), g0Var5, animator3);
                    if (z10) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator3);
                        obj = animatorSet;
                    } else {
                        obj = animator3;
                    }
                    aVarU.put(obj, dVar2);
                    this.E.add((Animator) obj);
                    jMin = j10;
                }
            } else {
                i10 = size;
                z10 = z11;
                i11 = i12;
            }
            i12 = i11 + 1;
            size = i10;
            z11 = z10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i16 = 0; i16 < sparseIntArray.size(); i16++) {
                d dVar3 = (d) aVarU.get(this.E.get(sparseIntArray.keyAt(i16)));
                dVar3.f63509f.setStartDelay(dVar3.f63509f.getStartDelay() + (((long) sparseIntArray.valueAt(i16)) - jMin));
            }
        }
    }

    @androidx.annotation.x0(34)
    void t0() {
        androidx.collection.a<Animator, d> aVarU = U();
        this.L = 0L;
        for (int i10 = 0; i10 < this.E.size(); i10++) {
            Animator animator = this.E.get(i10);
            d dVar = (d) aVarU.get(animator);
            if (animator != null && dVar != null) {
                if (L() >= 0) {
                    dVar.f63509f.setDuration(L());
                }
                if (V() >= 0) {
                    dVar.f63509f.setStartDelay(dVar.f63509f.getStartDelay() + V());
                }
                if (O() != null) {
                    dVar.f63509f.setInterpolator(O());
                }
                this.f63498x.add(animator);
                this.L = Math.max(this.L, animator.getTotalDuration());
            }
        }
        this.E.clear();
    }

    public String toString() {
        return N0("");
    }

    @androidx.annotation.x0(34)
    e0 u() {
        i iVar = new i();
        this.M = iVar;
        c(iVar);
        return this.M;
    }

    public Transition u0(j jVar) {
        Transition transition;
        ArrayList<j> arrayList = this.D;
        if (arrayList != null) {
            if (!arrayList.remove(jVar) && (transition = this.C) != null) {
                transition.u0(jVar);
            }
            if (this.D.size() == 0) {
                this.D = null;
            }
        }
        return this;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected void v() {
        int i10 = this.f63500z - 1;
        this.f63500z = i10;
        if (i10 == 0) {
            p0(k.f63525b, false);
            for (int i11 = 0; i11 < this.f63490p.f63607c.v(); i11++) {
                View view = (View) this.f63490p.f63607c.w(i11);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f63491q.f63607c.v(); i12++) {
                View view2 = (View) this.f63491q.f63607c.w(i12);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.B = true;
        }
    }

    public Transition v0(@androidx.annotation.d0 int i10) {
        if (i10 != 0) {
            this.f63479e.remove(Integer.valueOf(i10));
        }
        return this;
    }

    public Transition w(@androidx.annotation.d0 int i10, boolean z10) {
        this.f63487m = A(this.f63487m, i10, z10);
        return this;
    }

    public Transition w0(View view) {
        this.f63480f.remove(view);
        return this;
    }

    public Transition x(View view, boolean z10) {
        this.f63488n = J(this.f63488n, view, z10);
        return this;
    }

    public Transition x0(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.f63482h;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public Transition y(Class<?> cls, boolean z10) {
        this.f63489o = H(this.f63489o, cls, z10);
        return this;
    }

    public Transition y0(String str) {
        ArrayList<String> arrayList = this.f63481g;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void z0(View view) {
        if (this.A) {
            if (!this.B) {
                int size = this.f63498x.size();
                Animator[] animatorArr = (Animator[]) this.f63498x.toArray(this.f63499y);
                this.f63499y = Y;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f63499y = animatorArr;
                p0(k.f63528e, false);
            }
            this.A = false;
        }
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63682c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jK = androidx.core.content.res.n.k(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jK >= 0) {
            F0(jK);
        }
        long j10 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startDelay") != null ? typedArrayObtainStyledAttributes.getInt(2, -1) : -1;
        if (j10 > 0) {
            L0(j10);
        }
        int resourceId = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null ? typedArrayObtainStyledAttributes.getResourceId(0, 0) : 0;
        if (resourceId > 0) {
            H0(AnimationUtils.loadInterpolator(context, resourceId));
        }
        String strM = androidx.core.content.res.n.m(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (strM != null) {
            I0(q0(strM));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}