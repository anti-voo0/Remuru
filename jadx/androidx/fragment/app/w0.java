package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.y1;
import androidx.lifecycle.d0;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w0 {
    static final int A = 7;
    static final int B = 8;
    static final int C = 9;
    static final int D = 10;
    public static final int E = 4096;
    public static final int F = 8192;
    public static final int G = -1;
    public static final int H = 0;
    public static final int I = 4097;
    public static final int J = 8194;
    public static final int K = 4099;
    public static final int L = 4100;
    public static final int M = 8197;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f46402t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f46403u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f46404v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f46405w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f46406x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f46407y = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f46408z = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f46409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f46410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<a> f46411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f46412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f46413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f46414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f46415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f46416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f46417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f46418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    String f46419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f46420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f46421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f46422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f46423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<String> f46424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<String> f46425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f46426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList<Runnable> f46427s;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f46429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f46430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f46432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f46433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f46434g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        d0.b f46435h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        d0.b f46436i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f46428a = i10;
            this.f46429b = fragment;
            this.f46430c = false;
            d0.b bVar = d0.b.RESUMED;
            this.f46435h = bVar;
            this.f46436i = bVar;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f46428a = i10;
            this.f46429b = fragment;
            this.f46430c = z10;
            d0.b bVar = d0.b.RESUMED;
            this.f46435h = bVar;
            this.f46436i = bVar;
        }

        a(int i10, @androidx.annotation.o0 Fragment fragment, d0.b bVar) {
            this.f46428a = i10;
            this.f46429b = fragment;
            this.f46430c = false;
            this.f46435h = fragment.mMaxState;
            this.f46436i = bVar;
        }

        a(a aVar) {
            this.f46428a = aVar.f46428a;
            this.f46429b = aVar.f46429b;
            this.f46430c = aVar.f46430c;
            this.f46431d = aVar.f46431d;
            this.f46432e = aVar.f46432e;
            this.f46433f = aVar.f46433f;
            this.f46434g = aVar.f46434g;
            this.f46435h = aVar.f46435h;
            this.f46436i = aVar.f46436i;
        }
    }

    @Deprecated
    public w0() {
        this.f46411c = new ArrayList<>();
        this.f46418j = true;
        this.f46426r = false;
        this.f46409a = null;
        this.f46410b = null;
    }

    @androidx.annotation.o0
    private Fragment u(@androidx.annotation.o0 Class<? extends Fragment> cls, @androidx.annotation.q0 Bundle bundle) {
        y yVar = this.f46409a;
        if (yVar == null) {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        ClassLoader classLoader = this.f46410b;
        if (classLoader == null) {
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        Fragment fragmentInstantiate = yVar.instantiate(classLoader, cls.getName());
        if (bundle != null) {
            fragmentInstantiate.setArguments(bundle);
        }
        return fragmentInstantiate;
    }

    public boolean A() {
        return this.f46411c.isEmpty();
    }

    @androidx.annotation.o0
    public w0 B(@androidx.annotation.o0 Fragment fragment) {
        m(new a(3, fragment));
        return this;
    }

    @androidx.annotation.o0
    public w0 C(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Fragment fragment) {
        return D(i10, fragment, null);
    }

    @androidx.annotation.o0
    public w0 D(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        x(i10, fragment, str, 2);
        return this;
    }

    @androidx.annotation.o0
    public final w0 E(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Class<? extends Fragment> cls, @androidx.annotation.q0 Bundle bundle) {
        return F(i10, cls, bundle, null);
    }

    @androidx.annotation.o0
    public final w0 F(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Class<? extends Fragment> cls, @androidx.annotation.q0 Bundle bundle, @androidx.annotation.q0 String str) {
        return D(i10, u(cls, bundle), str);
    }

    @androidx.annotation.o0
    public w0 G(@androidx.annotation.o0 Runnable runnable) {
        return H(false, runnable);
    }

    @androidx.annotation.o0
    w0 H(boolean z10, @androidx.annotation.o0 Runnable runnable) {
        if (!z10) {
            w();
        }
        if (this.f46427s == null) {
            this.f46427s = new ArrayList<>();
        }
        this.f46427s.add(runnable);
        return this;
    }

    @androidx.annotation.o0
    @Deprecated
    public w0 I(boolean z10) {
        return R(z10);
    }

    @androidx.annotation.o0
    @Deprecated
    public w0 J(@androidx.annotation.g1 int i10) {
        this.f46422n = i10;
        this.f46423o = null;
        return this;
    }

    @androidx.annotation.o0
    @Deprecated
    public w0 K(@androidx.annotation.q0 CharSequence charSequence) {
        this.f46422n = 0;
        this.f46423o = charSequence;
        return this;
    }

    @androidx.annotation.o0
    @Deprecated
    public w0 L(@androidx.annotation.g1 int i10) {
        this.f46420l = i10;
        this.f46421m = null;
        return this;
    }

    @androidx.annotation.o0
    @Deprecated
    public w0 M(@androidx.annotation.q0 CharSequence charSequence) {
        this.f46420l = 0;
        this.f46421m = charSequence;
        return this;
    }

    @androidx.annotation.o0
    public w0 N(@androidx.annotation.a @androidx.annotation.b int i10, @androidx.annotation.a @androidx.annotation.b int i11) {
        return O(i10, i11, 0, 0);
    }

    @androidx.annotation.o0
    public w0 O(@androidx.annotation.a @androidx.annotation.b int i10, @androidx.annotation.a @androidx.annotation.b int i11, @androidx.annotation.a @androidx.annotation.b int i12, @androidx.annotation.a @androidx.annotation.b int i13) {
        this.f46412d = i10;
        this.f46413e = i11;
        this.f46414f = i12;
        this.f46415g = i13;
        return this;
    }

    @androidx.annotation.o0
    public w0 P(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 d0.b bVar) {
        m(new a(10, fragment, bVar));
        return this;
    }

    @androidx.annotation.o0
    public w0 Q(@androidx.annotation.q0 Fragment fragment) {
        m(new a(8, fragment));
        return this;
    }

    @androidx.annotation.o0
    public w0 R(boolean z10) {
        this.f46426r = z10;
        return this;
    }

    @androidx.annotation.o0
    public w0 S(int i10) {
        this.f46416h = i10;
        return this;
    }

    @androidx.annotation.o0
    @Deprecated
    public w0 T(@androidx.annotation.h1 int i10) {
        return this;
    }

    @androidx.annotation.o0
    public w0 U(@androidx.annotation.o0 Fragment fragment) {
        m(new a(5, fragment));
        return this;
    }

    @androidx.annotation.o0
    public w0 f(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Fragment fragment) {
        x(i10, fragment, null, 1);
        return this;
    }

    @androidx.annotation.o0
    public w0 g(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 String str) {
        x(i10, fragment, str, 1);
        return this;
    }

    @androidx.annotation.o0
    public final w0 h(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Class<? extends Fragment> cls, @androidx.annotation.q0 Bundle bundle) {
        return f(i10, u(cls, bundle));
    }

    @androidx.annotation.o0
    public final w0 i(@androidx.annotation.d0 int i10, @androidx.annotation.o0 Class<? extends Fragment> cls, @androidx.annotation.q0 Bundle bundle, @androidx.annotation.q0 String str) {
        return g(i10, u(cls, bundle), str);
    }

    @androidx.annotation.o0
    public final w0 j(@androidx.annotation.o0 ViewGroup viewGroup, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        return g(viewGroup.getId(), fragment, str);
    }

    @androidx.annotation.o0
    public w0 k(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.q0 String str) {
        x(0, fragment, str, 1);
        return this;
    }

    @androidx.annotation.o0
    public final w0 l(@androidx.annotation.o0 Class<? extends Fragment> cls, @androidx.annotation.q0 Bundle bundle, @androidx.annotation.q0 String str) {
        return k(u(cls, bundle), str);
    }

    void m(a aVar) {
        this.f46411c.add(aVar);
        aVar.f46431d = this.f46412d;
        aVar.f46432e = this.f46413e;
        aVar.f46433f = this.f46414f;
        aVar.f46434g = this.f46415g;
    }

    @androidx.annotation.o0
    public w0 n(@androidx.annotation.o0 View view, @androidx.annotation.o0 String str) {
        if (!y0.f()) {
            return this;
        }
        String strC0 = y1.C0(view);
        if (strC0 == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.f46424p == null) {
            this.f46424p = new ArrayList<>();
            this.f46425q = new ArrayList<>();
        } else {
            if (this.f46425q.contains(str)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("A shared element with the target name '", str, "' has already been added to the transaction."));
            }
            if (this.f46424p.contains(strC0)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("A shared element with the source name '", strC0, "' has already been added to the transaction."));
            }
        }
        this.f46424p.add(strC0);
        this.f46425q.add(str);
        return this;
    }

    @androidx.annotation.o0
    public w0 o(@androidx.annotation.q0 String str) {
        if (!this.f46418j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f46417i = true;
        this.f46419k = str;
        return this;
    }

    @androidx.annotation.o0
    public w0 p(@androidx.annotation.o0 Fragment fragment) {
        m(new a(7, fragment));
        return this;
    }

    public abstract int q();

    public abstract int r();

    @androidx.annotation.l0
    public abstract void s();

    @androidx.annotation.l0
    public abstract void t();

    @androidx.annotation.o0
    public w0 v(@androidx.annotation.o0 Fragment fragment) {
        m(new a(6, fragment));
        return this;
    }

    @androidx.annotation.o0
    public w0 w() {
        if (this.f46417i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f46418j = false;
        return this;
    }

    void x(int i10, Fragment fragment, @androidx.annotation.q0 String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            c2.c.i(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(fragment);
                sb2.append(": was ");
                throw new IllegalStateException(v0.a(sb2, fragment.mTag, " now ", str));
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        m(new a(i11, fragment));
    }

    @androidx.annotation.o0
    public w0 y(@androidx.annotation.o0 Fragment fragment) {
        m(new a(4, fragment));
        return this;
    }

    public boolean z() {
        return this.f46418j;
    }

    w0(@androidx.annotation.o0 y yVar, @androidx.annotation.q0 ClassLoader classLoader) {
        this.f46411c = new ArrayList<>();
        this.f46418j = true;
        this.f46426r = false;
        this.f46409a = yVar;
        this.f46410b = classLoader;
    }

    w0(@androidx.annotation.o0 y yVar, @androidx.annotation.q0 ClassLoader classLoader, @androidx.annotation.o0 w0 w0Var) {
        this(yVar, classLoader);
        ArrayList<a> arrayList = w0Var.f46411c;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            a aVar = arrayList.get(i10);
            i10++;
            this.f46411c.add(new a(aVar));
        }
        this.f46412d = w0Var.f46412d;
        this.f46413e = w0Var.f46413e;
        this.f46414f = w0Var.f46414f;
        this.f46415g = w0Var.f46415g;
        this.f46416h = w0Var.f46416h;
        this.f46417i = w0Var.f46417i;
        this.f46418j = w0Var.f46418j;
        this.f46419k = w0Var.f46419k;
        this.f46422n = w0Var.f46422n;
        this.f46423o = w0Var.f46423o;
        this.f46420l = w0Var.f46420l;
        this.f46421m = w0Var.f46421m;
        if (w0Var.f46424p != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f46424p = arrayList2;
            arrayList2.addAll(w0Var.f46424p);
        }
        if (w0Var.f46425q != null) {
            ArrayList<String> arrayList3 = new ArrayList<>();
            this.f46425q = arrayList3;
            arrayList3.addAll(w0Var.f46425q);
        }
        this.f46426r = w0Var.f46426r;
    }
}