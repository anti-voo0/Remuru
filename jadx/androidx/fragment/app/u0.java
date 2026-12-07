package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: FragmentStore.java */
/* JADX INFO: loaded from: classes2.dex */
class u0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f46390e = "FragmentManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f46391a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, s0> f46392b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Bundle> f46393c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n0 f46394d;

    u0() {
    }

    @androidx.annotation.q0
    ArrayList<String> A() {
        synchronized (this.f46391a) {
            try {
                if (this.f46391a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f46391a.size());
                ArrayList<Fragment> arrayList2 = this.f46391a;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Fragment fragment = arrayList2.get(i10);
                    i10++;
                    Fragment fragment2 = fragment;
                    arrayList.add(fragment2.mWho);
                    if (FragmentManager.b1(2)) {
                        fragment2.toString();
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void B(@androidx.annotation.o0 n0 n0Var) {
        this.f46394d = n0Var;
    }

    @androidx.annotation.q0
    Bundle C(@androidx.annotation.o0 String str, @androidx.annotation.q0 Bundle bundle) {
        return bundle != null ? this.f46393c.put(str, bundle) : this.f46393c.remove(str);
    }

    void a(@androidx.annotation.o0 Fragment fragment) {
        if (this.f46391a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f46391a) {
            this.f46391a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f46392b.values().removeAll(Collections.singleton(null));
    }

    boolean c(@androidx.annotation.o0 String str) {
        return this.f46392b.get(str) != null;
    }

    void d(int i10) {
        for (s0 s0Var : this.f46392b.values()) {
            if (s0Var != null) {
                s0Var.t(i10);
            }
        }
    }

    void e(@androidx.annotation.o0 String str, @androidx.annotation.q0 FileDescriptor fileDescriptor, @androidx.annotation.o0 PrintWriter printWriter, @androidx.annotation.q0 String[] strArr) {
        String strA = androidx.camera.core.k.a(str, "    ");
        if (!this.f46392b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (s0 s0Var : this.f46392b.values()) {
                printWriter.print(str);
                if (s0Var != null) {
                    Fragment fragmentK = s0Var.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(strA, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f46391a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = this.f46391a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    @androidx.annotation.q0
    Fragment f(@androidx.annotation.o0 String str) {
        s0 s0Var = this.f46392b.get(str);
        if (s0Var != null) {
            return s0Var.k();
        }
        return null;
    }

    @androidx.annotation.q0
    Fragment g(@androidx.annotation.d0 int i10) {
        for (int size = this.f46391a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f46391a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (s0 s0Var : this.f46392b.values()) {
            if (s0Var != null) {
                Fragment fragmentK = s0Var.k();
                if (fragmentK.mFragmentId == i10) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    @androidx.annotation.q0
    Fragment h(@androidx.annotation.q0 String str) {
        if (str != null) {
            for (int size = this.f46391a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f46391a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (s0 s0Var : this.f46392b.values()) {
            if (s0Var != null) {
                Fragment fragmentK = s0Var.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    @androidx.annotation.q0
    Fragment i(@androidx.annotation.o0 String str) {
        Fragment fragmentFindFragmentByWho;
        for (s0 s0Var : this.f46392b.values()) {
            if (s0Var != null && (fragmentFindFragmentByWho = s0Var.k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    int j(@androidx.annotation.o0 Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f46391a.indexOf(fragment);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = this.f46391a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f46391a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f46391a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    int k() {
        return this.f46392b.size();
    }

    @androidx.annotation.o0
    List<s0> l() {
        ArrayList arrayList = new ArrayList();
        for (s0 s0Var : this.f46392b.values()) {
            if (s0Var != null) {
                arrayList.add(s0Var);
            }
        }
        return arrayList;
    }

    @androidx.annotation.o0
    List<Fragment> m() {
        ArrayList arrayList = new ArrayList();
        for (s0 s0Var : this.f46392b.values()) {
            if (s0Var != null) {
                arrayList.add(s0Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @androidx.annotation.o0
    HashMap<String, Bundle> n() {
        return this.f46393c;
    }

    @androidx.annotation.q0
    s0 o(@androidx.annotation.o0 String str) {
        return this.f46392b.get(str);
    }

    @androidx.annotation.o0
    List<Fragment> p() {
        ArrayList arrayList;
        if (this.f46391a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f46391a) {
            arrayList = new ArrayList(this.f46391a);
        }
        return arrayList;
    }

    n0 q() {
        return this.f46394d;
    }

    @androidx.annotation.q0
    Bundle r(@androidx.annotation.o0 String str) {
        return this.f46393c.get(str);
    }

    void s(@androidx.annotation.o0 s0 s0Var) {
        Fragment fragmentK = s0Var.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f46392b.put(fragmentK.mWho, s0Var);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f46394d.b(fragmentK);
            } else {
                this.f46394d.m(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.b1(2)) {
            fragmentK.toString();
        }
    }

    void t(@androidx.annotation.o0 s0 s0Var) {
        Fragment fragmentK = s0Var.k();
        if (fragmentK.mRetainInstance) {
            this.f46394d.m(fragmentK);
        }
        if (this.f46392b.get(fragmentK.mWho) == s0Var && this.f46392b.put(fragmentK.mWho, null) != null && FragmentManager.b1(2)) {
            fragmentK.toString();
        }
    }

    void u() {
        ArrayList<Fragment> arrayList = this.f46391a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Fragment fragment = arrayList.get(i10);
            i10++;
            s0 s0Var = this.f46392b.get(fragment.mWho);
            if (s0Var != null) {
                s0Var.m();
            }
        }
        for (s0 s0Var2 : this.f46392b.values()) {
            if (s0Var2 != null) {
                s0Var2.m();
                Fragment fragmentK = s0Var2.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f46393c.containsKey(fragmentK.mWho)) {
                        C(fragmentK.mWho, s0Var2.r());
                    }
                    t(s0Var2);
                }
            }
        }
    }

    void v(@androidx.annotation.o0 Fragment fragment) {
        synchronized (this.f46391a) {
            this.f46391a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void w() {
        this.f46392b.clear();
    }

    void x(@androidx.annotation.q0 List<String> list) {
        this.f46391a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException(android.support.v4.media.d.a("No instantiated fragment for (", str, ")"));
                }
                if (FragmentManager.b1(2)) {
                    fragmentF.toString();
                }
                a(fragmentF);
            }
        }
    }

    void y(@androidx.annotation.o0 HashMap<String, Bundle> map) {
        this.f46393c.clear();
        this.f46393c.putAll(map);
    }

    @androidx.annotation.o0
    ArrayList<String> z() {
        ArrayList<String> arrayList = new ArrayList<>(this.f46392b.size());
        for (s0 s0Var : this.f46392b.values()) {
            if (s0Var != null) {
                Fragment fragmentK = s0Var.k();
                C(fragmentK.mWho, s0Var.r());
                arrayList.add(fragmentK.mWho);
                if (FragmentManager.b1(2)) {
                    fragmentK.toString();
                    Objects.toString(fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }
}