package androidx.fragment.app;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w0;
import androidx.lifecycle.d0;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends w0 implements FragmentManager.k, FragmentManager.q {
    private static final String R = "FragmentManager";
    final FragmentManager N;
    boolean O;
    int P;
    boolean Q;

    b(@androidx.annotation.o0 FragmentManager fragmentManager) {
        super(fragmentManager.L0(), fragmentManager.O0() != null ? fragmentManager.O0().f().getClassLoader() : null);
        this.P = -1;
        this.Q = false;
        this.N = fragmentManager;
    }

    @Override // androidx.fragment.app.w0
    public boolean A() {
        return this.f46411c.isEmpty();
    }

    @Override // androidx.fragment.app.w0
    @androidx.annotation.o0
    public w0 B(@androidx.annotation.o0 Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            super.B(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.w0
    @androidx.annotation.o0
    public w0 P(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 d0.b bVar) {
        if (fragment.mFragmentManager != this.N) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.N);
        }
        if (bVar == d0.b.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar != d0.b.DESTROYED) {
            super.P(fragment, bVar);
            return this;
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.w0
    @androidx.annotation.o0
    public w0 Q(@androidx.annotation.q0 Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.N) {
            super.Q(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.w0
    @androidx.annotation.o0
    public w0 U(@androidx.annotation.o0 Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            super.U(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void V(int i10) {
        if (this.f46417i) {
            if (FragmentManager.b1(2)) {
                toString();
            }
            int size = this.f46411c.size();
            for (int i11 = 0; i11 < size; i11++) {
                w0.a aVar = this.f46411c.get(i11);
                Fragment fragment = aVar.f46429b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.b1(2)) {
                        Objects.toString(aVar.f46429b);
                        int i12 = aVar.f46429b.mBackStackNesting;
                    }
                }
            }
        }
    }

    void W() {
        int size = this.f46411c.size() - 1;
        while (size >= 0) {
            w0.a aVar = this.f46411c.get(size);
            if (aVar.f46430c) {
                if (aVar.f46428a == 8) {
                    aVar.f46430c = false;
                    this.f46411c.remove(size - 1);
                    size--;
                } else {
                    int i10 = aVar.f46429b.mContainerId;
                    aVar.f46428a = 2;
                    aVar.f46430c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        w0.a aVar2 = this.f46411c.get(i11);
                        if (aVar2.f46430c && aVar2.f46429b.mContainerId == i10) {
                            this.f46411c.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    int X(boolean z10, boolean z11) {
        if (this.O) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.b1(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new e1("FragmentManager"));
            Z("  ", printWriter, true);
            printWriter.close();
        }
        this.O = true;
        if (this.f46417i) {
            this.P = this.N.t();
        } else {
            this.P = -1;
        }
        if (z11) {
            this.N.l0(this, z10);
        }
        return this.P;
    }

    public void Y(String str, PrintWriter printWriter) {
        Z(str, printWriter, true);
    }

    public void Z(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f46419k);
            printWriter.print(" mIndex=");
            printWriter.print(this.P);
            printWriter.print(" mCommitted=");
            printWriter.println(this.O);
            if (this.f46416h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f46416h));
            }
            if (this.f46412d != 0 || this.f46413e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f46412d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f46413e));
            }
            if (this.f46414f != 0 || this.f46415g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f46414f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f46415g));
            }
            if (this.f46420l != 0 || this.f46421m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f46420l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f46421m);
            }
            if (this.f46422n != 0 || this.f46423o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f46422n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f46423o);
            }
        }
        if (this.f46411c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f46411c.size();
        for (int i10 = 0; i10 < size; i10++) {
            w0.a aVar = this.f46411c.get(i10);
            switch (aVar.f46428a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f46428a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f46429b);
            if (z10) {
                if (aVar.f46431d != 0 || aVar.f46432e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f46431d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f46432e));
                }
                if (aVar.f46433f != 0 || aVar.f46434g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f46433f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f46434g));
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentManager.q
    public boolean a(@androidx.annotation.o0 ArrayList<b> arrayList, @androidx.annotation.o0 ArrayList<Boolean> arrayList2) {
        if (FragmentManager.b1(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f46417i) {
            return true;
        }
        this.N.o(this);
        return true;
    }

    void a0() {
        int size = this.f46411c.size();
        for (int i10 = 0; i10 < size; i10++) {
            w0.a aVar = this.f46411c.get(i10);
            Fragment fragment = aVar.f46429b;
            if (fragment != null) {
                fragment.mBeingSaved = this.Q;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f46416h);
                fragment.setSharedElementNames(this.f46424p, this.f46425q);
            }
            switch (aVar.f46428a) {
                case 1:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.X1(fragment, false);
                    this.N.p(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f46428a);
                case 3:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.E1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.Y0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.X1(fragment, false);
                    this.N.e2(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.H(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.X1(fragment, false);
                    this.N.v(fragment);
                    break;
                case 8:
                    this.N.a2(fragment);
                    break;
                case 9:
                    this.N.a2(null);
                    break;
                case 10:
                    aVar.f46435h = fragment.mMaxState;
                    this.N.Z1(fragment, aVar.f46436i);
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentManager.k
    @androidx.annotation.q0
    public CharSequence b() {
        return this.f46422n != 0 ? this.N.O0().f().getText(this.f46422n) : this.f46423o;
    }

    void b0() {
        for (int size = this.f46411c.size() - 1; size >= 0; size--) {
            w0.a aVar = this.f46411c.get(size);
            Fragment fragment = aVar.f46429b;
            if (fragment != null) {
                fragment.mBeingSaved = this.Q;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.Q1(this.f46416h));
                fragment.setSharedElementNames(this.f46425q, this.f46424p);
            }
            switch (aVar.f46428a) {
                case 1:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.X1(fragment, true);
                    this.N.E1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f46428a);
                case 3:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.p(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.e2(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.X1(fragment, true);
                    this.N.Y0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.v(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f46431d, aVar.f46432e, aVar.f46433f, aVar.f46434g);
                    this.N.X1(fragment, true);
                    this.N.H(fragment);
                    break;
                case 8:
                    this.N.a2(null);
                    break;
                case 9:
                    this.N.a2(fragment);
                    break;
                case 10:
                    aVar.f46436i = fragment.mMaxState;
                    this.N.Z1(fragment, aVar.f46435h);
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentManager.k
    @androidx.annotation.q0
    public CharSequence c() {
        return this.f46420l != 0 ? this.N.O0().f().getText(this.f46420l) : this.f46421m;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Fragment c0(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f46411c.size()) {
            w0.a aVar = this.f46411c.get(i10);
            int i11 = aVar.f46428a;
            if (i11 == 1) {
                arrayList.add(aVar.f46429b);
            } else if (i11 == 2) {
                Fragment fragment3 = aVar.f46429b;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f46411c.add(i10, new w0.a(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            w0.a aVar2 = new w0.a(3, fragment4, true);
                            aVar2.f46431d = aVar.f46431d;
                            aVar2.f46433f = aVar.f46433f;
                            aVar2.f46432e = aVar.f46432e;
                            aVar2.f46434g = aVar.f46434g;
                            this.f46411c.add(i10, aVar2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f46411c.remove(i10);
                    i10--;
                } else {
                    aVar.f46428a = 1;
                    aVar.f46430c = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f46429b);
                Fragment fragment5 = aVar.f46429b;
                if (fragment5 == fragment2) {
                    this.f46411c.add(i10, new w0.a(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 != 7) {
                if (i11 == 8) {
                    this.f46411c.add(i10, new w0.a(9, fragment2, true));
                    aVar.f46430c = true;
                    i10++;
                    fragment2 = aVar.f46429b;
                }
            }
            i10++;
        }
        return fragment2;
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public int d() {
        return this.f46422n;
    }

    public void d0() {
        if (this.f46427s != null) {
            for (int i10 = 0; i10 < this.f46427s.size(); i10++) {
                this.f46427s.get(i10).run();
            }
            this.f46427s = null;
        }
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public int e() {
        return this.f46420l;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Fragment e0(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f46411c.size() - 1; size >= 0; size--) {
            w0.a aVar = this.f46411c.get(size);
            int i10 = aVar.f46428a;
            if (i10 == 1) {
                arrayList.remove(aVar.f46429b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f46429b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f46429b;
                        break;
                    case 10:
                        aVar.f46436i = aVar.f46435h;
                        break;
                }
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public int getId() {
        return this.P;
    }

    @Override // androidx.fragment.app.FragmentManager.k
    @androidx.annotation.q0
    public String getName() {
        return this.f46419k;
    }

    @Override // androidx.fragment.app.w0
    public int q() {
        return X(false, true);
    }

    @Override // androidx.fragment.app.w0
    public int r() {
        return X(true, true);
    }

    @Override // androidx.fragment.app.w0
    public void s() {
        w();
        this.N.o0(this, false);
    }

    @Override // androidx.fragment.app.w0
    public void t() {
        w();
        this.N.o0(this, true);
    }

    public String toString() {
        StringBuilder sbA = a.a(128, "BackStackEntry{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.P >= 0) {
            sbA.append(" #");
            sbA.append(this.P);
        }
        if (this.f46419k != null) {
            sbA.append(" ");
            sbA.append(this.f46419k);
        }
        sbA.append("}");
        return sbA.toString();
    }

    @Override // androidx.fragment.app.w0
    @androidx.annotation.o0
    public w0 v(@androidx.annotation.o0 Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            super.v(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.w0
    void x(int i10, Fragment fragment, @androidx.annotation.q0 String str, int i11) {
        super.x(i10, fragment, str, i11);
        fragment.mFragmentManager = this.N;
    }

    @Override // androidx.fragment.app.w0
    @androidx.annotation.o0
    public w0 y(@androidx.annotation.o0 Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.N) {
            super.y(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    b(@androidx.annotation.o0 b bVar) {
        super(bVar.N.L0(), bVar.N.O0() != null ? bVar.N.O0().f().getClassLoader() : null, bVar);
        this.P = -1;
        this.Q = false;
        this.N = bVar.N;
        this.O = bVar.O;
        this.P = bVar.P;
        this.Q = bVar.Q;
    }
}