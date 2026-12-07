package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.y1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i1;
import androidx.lifecycle.d0;
import androidx.lifecycle.o2;
import b2.a;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: classes2.dex */
class s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f46352f = "FragmentManager";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f46353g = "state";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f46354h = "savedInstanceState";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f46355i = "registryState";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f46356j = "childFragmentManager";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f46357k = "viewState";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f46358l = "viewRegistryState";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f46359m = "arguments";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f46360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f46361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final Fragment f46362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46363d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46364e = -1;

    /* JADX INFO: compiled from: FragmentStateManager.java */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46365a;

        a(View view) {
            this.f46365a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f46365a.removeOnAttachStateChangeListener(this);
            y1.C1(this.f46365a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: FragmentStateManager.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f46367a;

        static {
            int[] iArr = new int[d0.b.values().length];
            f46367a = iArr;
            try {
                iArr[d0.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46367a[d0.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46367a[d0.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46367a[d0.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    s0(@androidx.annotation.o0 d0 d0Var, @androidx.annotation.o0 u0 u0Var, @androidx.annotation.o0 Fragment fragment) {
        this.f46360a = d0Var;
        this.f46361b = u0Var;
        this.f46362c = fragment;
    }

    private boolean l(@androidx.annotation.o0 View view) {
        if (view == this.f46362c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f46362c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        Bundle bundle = this.f46362c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f46362c.performActivityCreated(bundle2);
        this.f46360a.a(this.f46362c, bundle2, false);
    }

    void b() {
        Fragment fragmentZ0 = FragmentManager.z0(this.f46362c.mContainer);
        Fragment parentFragment = this.f46362c.getParentFragment();
        if (fragmentZ0 != null && !fragmentZ0.equals(parentFragment)) {
            Fragment fragment = this.f46362c;
            c2.c.s(fragment, fragmentZ0, fragment.mContainerId);
        }
        int iJ = this.f46361b.j(this.f46362c);
        Fragment fragment2 = this.f46362c;
        fragment2.mContainer.addView(fragment2.mView, iJ);
    }

    void c() {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        Fragment fragment = this.f46362c;
        Fragment fragment2 = fragment.mTarget;
        s0 s0VarO = null;
        if (fragment2 != null) {
            s0 s0VarO2 = this.f46361b.o(fragment2.mWho);
            if (s0VarO2 == null) {
                throw new IllegalStateException("Fragment " + this.f46362c + " declared target fragment " + this.f46362c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f46362c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            s0VarO = s0VarO2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (s0VarO = this.f46361b.o(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(this.f46362c);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(android.support.v4.media.c.a(sb2, this.f46362c.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (s0VarO != null) {
            s0VarO.m();
        }
        Fragment fragment4 = this.f46362c;
        fragment4.mHost = fragment4.mFragmentManager.O0();
        Fragment fragment5 = this.f46362c;
        fragment5.mParentFragment = fragment5.mFragmentManager.R0();
        this.f46360a.g(this.f46362c, false);
        this.f46362c.performAttach();
        this.f46360a.b(this.f46362c, false);
    }

    int d() {
        Fragment fragment = this.f46362c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f46364e;
        int i10 = b.f46367a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            iMin = i10 != 2 ? i10 != 3 ? i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment2 = this.f46362c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f46364e, 2);
                View view = this.f46362c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f46364e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f46362c;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f46362c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f46362c;
        ViewGroup viewGroup = fragment4.mContainer;
        i1.d.a aVarS = viewGroup != null ? i1.f46288g.a(viewGroup, fragment4.getParentFragmentManager()).s(this) : null;
        if (aVarS == i1.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarS == i1.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f46362c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f46362c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f46362c.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.b1(2)) {
            Objects.toString(this.f46362c);
        }
        return iMin;
    }

    void e() {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        Bundle bundle = this.f46362c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f46362c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f46360a.h(fragment, bundle2, false);
            this.f46362c.performCreate(bundle2);
            this.f46360a.c(this.f46362c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f46362c.mFromLayout) {
            return;
        }
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        Bundle bundle = this.f46362c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f46362c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f46362c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f46362c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.I0().c(this.f46362c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f46362c;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f46362c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f46362c.mContainerId) + " (" + resourceName + ") for fragment " + this.f46362c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    c2.c.r(this.f46362c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f46362c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f46362c.mView != null) {
            if (FragmentManager.b1(3)) {
                Objects.toString(this.f46362c);
            }
            this.f46362c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f46362c;
            fragment4.mView.setTag(a.c.f66092a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f46362c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.f46362c.mView.isAttachedToWindow()) {
                y1.C1(this.f46362c.mView);
            } else {
                View view = this.f46362c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f46362c.performViewCreated();
            d0 d0Var = this.f46360a;
            Fragment fragment6 = this.f46362c;
            d0Var.m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f46362c.mView.getVisibility();
            this.f46362c.setPostOnViewCreatedAlpha(this.f46362c.mView.getAlpha());
            Fragment fragment7 = this.f46362c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f46362c.setFocusedView(viewFindFocus);
                    if (FragmentManager.b1(2)) {
                        viewFindFocus.toString();
                        Objects.toString(this.f46362c);
                    }
                }
                this.f46362c.mView.setAlpha(0.0f);
            }
        }
        this.f46362c.mState = 2;
    }

    void g() throws Exception {
        Fragment fragmentF;
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        Fragment fragment = this.f46362c;
        int i10 = 0;
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        if (z10) {
            Fragment fragment2 = this.f46362c;
            if (!fragment2.mBeingSaved) {
                this.f46361b.C(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.f46361b.q().p(this.f46362c)) {
            String str = this.f46362c.mTargetWho;
            if (str != null && (fragmentF = this.f46361b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f46362c.mTarget = fragmentF;
            }
            this.f46362c.mState = 0;
            return;
        }
        z<?> zVar = this.f46362c.mHost;
        if (zVar instanceof o2) {
            zIsChangingConfigurations = this.f46361b.q().l();
        } else if (zVar.f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) zVar.f()).isChangingConfigurations();
        }
        if ((z10 && !this.f46362c.mBeingSaved) || zIsChangingConfigurations) {
            this.f46361b.q().c(this.f46362c, false);
        }
        this.f46362c.performDestroy();
        this.f46360a.d(this.f46362c, false);
        ArrayList arrayList = (ArrayList) this.f46361b.l();
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            s0 s0Var = (s0) obj;
            if (s0Var != null) {
                Fragment fragmentK = s0Var.k();
                if (this.f46362c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f46362c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f46362c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f46361b.f(str2);
        }
        this.f46361b.t(this);
    }

    void h() {
        View view;
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        Fragment fragment = this.f46362c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f46362c.performDestroyView();
        this.f46360a.n(this.f46362c, false);
        Fragment fragment2 = this.f46362c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.r(null);
        this.f46362c.mInLayout = false;
    }

    void i() throws Exception {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        this.f46362c.performDetach();
        this.f46360a.e(this.f46362c, false);
        Fragment fragment = this.f46362c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f46361b.q().p(this.f46362c)) {
            return;
        }
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        this.f46362c.initState();
    }

    void j() {
        Fragment fragment = this.f46362c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.b1(3)) {
                Objects.toString(this.f46362c);
            }
            Bundle bundle = this.f46362c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f46362c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f46362c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f46362c;
                fragment3.mView.setTag(a.c.f66092a, fragment3);
                Fragment fragment4 = this.f46362c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f46362c.performViewCreated();
                d0 d0Var = this.f46360a;
                Fragment fragment5 = this.f46362c;
                d0Var.m(fragment5, fragment5.mView, bundle2, false);
                this.f46362c.mState = 2;
            }
        }
    }

    @androidx.annotation.o0
    Fragment k() {
        return this.f46362c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f46363d) {
            if (FragmentManager.b1(2)) {
                Objects.toString(k());
                return;
            }
            return;
        }
        try {
            this.f46363d = true;
            boolean z10 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f46362c;
                int i10 = fragment.mState;
                if (iD == i10) {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f46362c.mBeingSaved) {
                        if (FragmentManager.b1(3)) {
                            Objects.toString(this.f46362c);
                        }
                        this.f46361b.q().c(this.f46362c, true);
                        this.f46361b.t(this);
                        if (FragmentManager.b1(3)) {
                            Objects.toString(this.f46362c);
                        }
                        this.f46362c.initState();
                    }
                    Fragment fragment2 = this.f46362c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            i1 i1VarA = i1.f46288g.a(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f46362c.mHidden) {
                                i1VarA.k(this);
                            } else {
                                i1VarA.m(this);
                            }
                        }
                        Fragment fragment3 = this.f46362c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.Z0(fragment3);
                        }
                        Fragment fragment4 = this.f46362c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f46362c.mChildFragmentManager.T();
                    }
                    this.f46363d = false;
                    return;
                }
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f46361b.r(fragment.mWho) == null) {
                                this.f46361b.C(this.f46362c.mWho, r());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f46362c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.b1(3)) {
                                Objects.toString(this.f46362c);
                            }
                            Fragment fragment5 = this.f46362c;
                            if (fragment5.mBeingSaved) {
                                this.f46361b.C(fragment5.mWho, r());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                s();
                            }
                            Fragment fragment6 = this.f46362c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                i1.f46288g.a(viewGroup2, fragment6.getParentFragmentManager()).l(this);
                            }
                            this.f46362c.mState = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                i1.f46288g.a(viewGroup3, fragment.getParentFragmentManager()).j(i1.d.b.c(this.f46362c.mView.getVisibility()), this);
                            }
                            this.f46362c.mState = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z10 = true;
            }
        } catch (Throwable th) {
            this.f46363d = false;
            throw th;
        }
    }

    void n() {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        this.f46362c.performPause();
        this.f46360a.f(this.f46362c, false);
    }

    void o(@androidx.annotation.o0 ClassLoader classLoader) {
        Bundle bundle = this.f46362c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f46362c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f46362c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f46362c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f46362c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.f46362c.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                Fragment fragment3 = this.f46362c;
                fragment3.mTargetWho = fragmentState.f46140m;
                fragment3.mTargetRequestCode = fragmentState.f46141n;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f46362c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = fragmentState.f46142o;
                }
            }
            Fragment fragment4 = this.f46362c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e10);
        }
    }

    void p() {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        View focusedView = this.f46362c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            focusedView.requestFocus();
            if (FragmentManager.b1(2)) {
                focusedView.toString();
                Objects.toString(this.f46362c);
                Objects.toString(this.f46362c.mView.findFocus());
            }
        }
        this.f46362c.setFocusedView(null);
        this.f46362c.performResume();
        this.f46360a.i(this.f46362c, false);
        this.f46361b.C(this.f46362c.mWho, null);
        Fragment fragment = this.f46362c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    @androidx.annotation.q0
    Fragment.SavedState q() {
        if (this.f46362c.mState > -1) {
            return new Fragment.SavedState(r());
        }
        return null;
    }

    @androidx.annotation.o0
    Bundle r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f46362c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.f46362c));
        if (this.f46362c.mState > 0) {
            Bundle bundle3 = new Bundle();
            this.f46362c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f46360a.j(this.f46362c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f46362c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleS1 = this.f46362c.mChildFragmentManager.S1();
            if (!bundleS1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleS1);
            }
            if (this.f46362c.mView != null) {
                s();
            }
            SparseArray<Parcelable> sparseArray = this.f46362c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f46362c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f46362c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void s() {
        if (this.f46362c.mView == null) {
            return;
        }
        if (FragmentManager.b1(2)) {
            Objects.toString(this.f46362c);
            Objects.toString(this.f46362c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f46362c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f46362c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f46362c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f46362c.mSavedViewRegistryState = bundle;
    }

    void t(int i10) {
        this.f46364e = i10;
    }

    void u() {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        this.f46362c.performStart();
        this.f46360a.k(this.f46362c, false);
    }

    void v() {
        if (FragmentManager.b1(3)) {
            Objects.toString(this.f46362c);
        }
        this.f46362c.performStop();
        this.f46360a.l(this.f46362c, false);
    }

    s0(@androidx.annotation.o0 d0 d0Var, @androidx.annotation.o0 u0 u0Var, @androidx.annotation.o0 ClassLoader classLoader, @androidx.annotation.o0 y yVar, @androidx.annotation.o0 Bundle bundle) {
        this.f46360a = d0Var;
        this.f46361b = u0Var;
        Fragment fragmentA = ((FragmentState) bundle.getParcelable("state")).a(yVar, classLoader);
        this.f46362c = fragmentA;
        fragmentA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle2);
        if (FragmentManager.b1(2)) {
            Objects.toString(fragmentA);
        }
    }

    s0(@androidx.annotation.o0 d0 d0Var, @androidx.annotation.o0 u0 u0Var, @androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Bundle bundle) {
        this.f46360a = d0Var;
        this.f46361b = u0Var;
        this.f46362c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}