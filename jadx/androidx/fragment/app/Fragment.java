package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.c1;
import androidx.lifecycle.d0;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import androidx.lifecycle.o2;
import androidx.lifecycle.p1;
import androidx.lifecycle.q2;
import androidx.lifecycle.s2;
import androidx.lifecycle.u1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.o0, o2, androidx.lifecycle.a0, androidx.savedstate.m, androidx.activity.result.b {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    k mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;

    @androidx.annotation.o0
    FragmentManager mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;

    @androidx.annotation.j0
    private int mContentLayoutId;
    k2.c mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    FragmentManager mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    z<?> mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    androidx.lifecycle.q0 mLifecycleRegistry;
    d0.b mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<l> mOnPreAttachedListeners;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY})
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final l mSavedStateAttachListener;
    androidx.savedstate.l mSavedStateRegistryController;

    @androidx.annotation.q0
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mTransitioning;
    boolean mUserVisibleHint;
    View mView;

    @androidx.annotation.q0
    b1 mViewLifecycleOwner;
    androidx.lifecycle.b1<androidx.lifecycle.o0> mViewLifecycleOwnerLiveData;

    @androidx.annotation.o0
    String mWho;

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(@androidx.annotation.o0 String str, @androidx.annotation.q0 Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    class a<I> extends androidx.activity.result.i<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f46015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b.a f46016b;

        a(AtomicReference atomicReference, b.a aVar) {
            this.f46015a = atomicReference;
            this.f46016b = aVar;
        }

        @Override // androidx.activity.result.i
        @androidx.annotation.o0
        public b.a<I, ?> a() {
            return this.f46016b;
        }

        @Override // androidx.activity.result.i
        public void c(I i10, @androidx.annotation.q0 androidx.core.app.g gVar) {
            androidx.activity.result.i iVar = (androidx.activity.result.i) this.f46015a.get();
            if (iVar == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            iVar.c(i10, gVar);
        }

        @Override // androidx.activity.result.i
        public void d() {
            androidx.activity.result.i iVar = (androidx.activity.result.i) this.f46015a.getAndSet(null);
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.startPostponedEnterTransition();
        }
    }

    class c extends l {
        c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.l
        void a() {
            Fragment.this.mSavedStateRegistryController.c();
            p1.c(Fragment.this);
            Bundle bundle = Fragment.this.mSavedFragmentState;
            Fragment.this.mSavedStateRegistryController.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.callStartTransitionListener(false);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i1 f46021a;

        e(i1 i1Var) {
            this.f46021a = i1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f46021a.y()) {
                this.f46021a.n();
            }
        }
    }

    class f extends w {
        f() {
        }

        @Override // androidx.fragment.app.w
        @androidx.annotation.q0
        public View c(int i10) {
            View view = Fragment.this.mView;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.w
        public boolean d() {
            return Fragment.this.mView != null;
        }
    }

    class g implements androidx.lifecycle.j0 {
        g() {
        }

        @Override // androidx.lifecycle.j0
        public void k(@androidx.annotation.o0 androidx.lifecycle.o0 o0Var, @androidx.annotation.o0 d0.a aVar) {
            View view;
            if (aVar != d0.a.ON_STOP || (view = Fragment.this.mView) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    class h implements i.a<Void, androidx.activity.result.m> {
        h() {
        }

        @Override // i.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.m apply(Void r32) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.mHost;
            return obj instanceof androidx.activity.result.n ? ((androidx.activity.result.n) obj).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
        }
    }

    class i implements i.a<Void, androidx.activity.result.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.result.m f46026a;

        i(androidx.activity.result.m mVar) {
            this.f46026a = mVar;
        }

        @Override // i.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.m apply(Void r12) {
            return this.f46026a;
        }
    }

    class j extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i.a f46028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicReference f46029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b.a f46030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.activity.result.a f46031d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(i.a aVar, AtomicReference atomicReference, b.a aVar2, androidx.activity.result.a aVar3) {
            super(null);
            this.f46028a = aVar;
            this.f46029b = atomicReference;
            this.f46030c = aVar2;
            this.f46031d = aVar3;
        }

        @Override // androidx.fragment.app.Fragment.l
        void a() {
            String strGenerateActivityResultKey = Fragment.this.generateActivityResultKey();
            this.f46029b.set(((androidx.activity.result.m) this.f46028a.apply(null)).n(strGenerateActivityResultKey, Fragment.this, this.f46030c, this.f46031d));
        }
    }

    static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f46033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f46034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.a
        int f46035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.a
        int f46036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.a
        int f46037e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.a
        int f46038f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f46039g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ArrayList<String> f46040h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ArrayList<String> f46041i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f46042j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f46043k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f46044l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f46045m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f46046n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f46047o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f46048p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f46049q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        androidx.core.app.p0 f46050r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        androidx.core.app.p0 f46051s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        float f46052t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        View f46053u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f46054v;

        k() {
            Object obj = Fragment.USE_DEFAULT_TRANSITION;
            this.f46043k = obj;
            this.f46044l = null;
            this.f46045m = obj;
            this.f46046n = null;
            this.f46047o = obj;
            this.f46050r = null;
            this.f46051s = null;
            this.f46052t = 1.0f;
            this.f46053u = null;
        }
    }

    private static abstract class l {
        private l() {
        }

        abstract void a();

        /* synthetic */ l(b bVar) {
            this();
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new k0();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new b();
        this.mMaxState = d0.b.RESUMED;
        this.mViewLifecycleOwnerLiveData = new androidx.lifecycle.b1<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new c();
        initLifecycle();
    }

    public static /* synthetic */ void d(Fragment fragment) {
        fragment.mViewLifecycleOwner.d(fragment.mSavedViewRegistryState);
        fragment.mSavedViewRegistryState = null;
    }

    private k ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new k();
        }
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        d0.b bVar = this.mMaxState;
        return (bVar == d0.b.INITIALIZED || this.mParentFragment == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new androidx.lifecycle.q0(this);
        this.mSavedStateRegistryController = androidx.savedstate.l.f63059c.b(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        registerOnPreAttachListener(this.mSavedStateAttachListener);
    }

    @androidx.annotation.o0
    @Deprecated
    public static Fragment instantiate(@androidx.annotation.o0 Context context, @androidx.annotation.o0 String str) {
        return instantiate(context, str, null);
    }

    @androidx.annotation.o0
    private <I, O> androidx.activity.result.i<I> prepareCallInternal(@androidx.annotation.o0 b.a<I, O> aVar, @androidx.annotation.o0 i.a<Void, androidx.activity.result.m> aVar2, @androidx.annotation.o0 androidx.activity.result.a<O> aVar3) {
        if (this.mState > 1) {
            throw new IllegalStateException(q.a("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        registerOnPreAttachListener(new j(aVar2, atomicReference, aVar, aVar3));
        return new a(atomicReference, aVar);
    }

    private void registerOnPreAttachListener(@androidx.annotation.o0 l lVar) {
        if (this.mState >= 0) {
            lVar.a();
        } else {
            this.mOnPreAttachedListeners.add(lVar);
        }
    }

    void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        k kVar = this.mAnimationInfo;
        if (kVar != null) {
            kVar.f46054v = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (fragmentManager = this.mFragmentManager) == null) {
            return;
        }
        i1 i1VarA = i1.f46288g.a(viewGroup, fragmentManager);
        i1VarA.z();
        if (z10) {
            this.mHost.h().post(new e(i1VarA));
        } else {
            i1VarA.n();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    @androidx.annotation.o0
    w createFragmentContainer() {
        return new f();
    }

    public void dump(@androidx.annotation.o0 String str, @androidx.annotation.q0 FileDescriptor fileDescriptor, @androidx.annotation.o0 PrintWriter printWriter, @androidx.annotation.q0 String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment targetFragment = getTargetFragment(false);
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            androidx.loader.app.a.d(this).b(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.h0(androidx.camera.core.k.a(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(@androidx.annotation.q0 Object obj) {
        return super.equals(obj);
    }

    @androidx.annotation.q0
    Fragment findFragmentByWho(@androidx.annotation.o0 String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.x0(str);
    }

    @androidx.annotation.o0
    String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    @androidx.annotation.q0
    public final FragmentActivity getActivity() {
        z<?> zVar = this.mHost;
        if (zVar == null) {
            return null;
        }
        return (FragmentActivity) zVar.e();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f46049q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f46048p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    View getAnimatingAway() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f46033a;
    }

    @androidx.annotation.q0
    public final Bundle getArguments() {
        return this.mArguments;
    }

    @androidx.annotation.o0
    public final FragmentManager getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(q.a("Fragment ", this, " has not been attached yet."));
    }

    @androidx.annotation.q0
    public Context getContext() {
        z<?> zVar = this.mHost;
        if (zVar == null) {
            return null;
        }
        return zVar.f();
    }

    @Override // androidx.lifecycle.a0
    @androidx.annotation.i
    @androidx.annotation.o0
    public x2.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.b1(3)) {
            Objects.toString(requireContext().getApplicationContext());
        }
        x2.f fVar = new x2.f();
        if (application != null) {
            fVar.c(k2.a.f46854h, application);
        }
        fVar.c(p1.f46894c, this);
        fVar.c(p1.f46895d, this);
        if (getArguments() != null) {
            fVar.c(p1.f46896e, getArguments());
        }
        return fVar;
    }

    @Override // androidx.lifecycle.a0
    @androidx.annotation.o0
    public k2.c getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.b1(3)) {
                Objects.toString(requireContext().getApplicationContext());
            }
            this.mDefaultFactory = new u1(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    @androidx.annotation.a
    int getEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f46035c;
    }

    @androidx.annotation.q0
    public Object getEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f46042j;
    }

    androidx.core.app.p0 getEnterTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f46050r;
    }

    @androidx.annotation.a
    int getExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f46036d;
    }

    @androidx.annotation.q0
    public Object getExitTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f46044l;
    }

    androidx.core.app.p0 getExitTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f46051s;
    }

    View getFocusedView() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f46053u;
    }

    @androidx.annotation.q0
    @Deprecated
    public final FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    @androidx.annotation.q0
    public final Object getHost() {
        z<?> zVar = this.mHost;
        if (zVar == null) {
            return null;
        }
        return zVar.j();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @androidx.annotation.o0
    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.o0
    @androidx.annotation.o0
    public androidx.lifecycle.d0 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @androidx.annotation.o0
    @Deprecated
    public androidx.loader.app.a getLoaderManager() {
        return androidx.loader.app.a.d(this);
    }

    int getNextTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f46039g;
    }

    @androidx.annotation.q0
    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    @androidx.annotation.o0
    public final FragmentManager getParentFragmentManager() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException(q.a("Fragment ", this, " not associated with a fragment manager."));
    }

    boolean getPopDirection() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return false;
        }
        return kVar.f46034b;
    }

    @androidx.annotation.a
    int getPopEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f46037e;
    }

    @androidx.annotation.a
    int getPopExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f46038f;
    }

    float getPostOnViewCreatedAlpha() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 1.0f;
        }
        return kVar.f46052t;
    }

    @androidx.annotation.q0
    public Object getReenterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f46045m;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    @androidx.annotation.o0
    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        c2.c.k(this);
        return this.mRetainInstance;
    }

    @androidx.annotation.q0
    public Object getReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f46043k;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // androidx.savedstate.m
    @androidx.annotation.o0
    public final androidx.savedstate.j getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b();
    }

    @androidx.annotation.q0
    public Object getSharedElementEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f46046n;
    }

    @androidx.annotation.q0
    public Object getSharedElementReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f46047o;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    @androidx.annotation.o0
    ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f46040h) == null) ? new ArrayList<>() : arrayList;
    }

    @androidx.annotation.o0
    ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f46041i) == null) ? new ArrayList<>() : arrayList;
    }

    @androidx.annotation.o0
    public final String getString(@androidx.annotation.g1 int i10) {
        return getResources().getString(i10);
    }

    @androidx.annotation.q0
    public final String getTag() {
        return this.mTag;
    }

    @androidx.annotation.q0
    @Deprecated
    public final Fragment getTargetFragment() {
        return getTargetFragment(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        c2.c.l(this);
        return this.mTargetRequestCode;
    }

    @androidx.annotation.o0
    public final CharSequence getText(@androidx.annotation.g1 int i10) {
        return getResources().getText(i10);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    @androidx.annotation.q0
    public View getView() {
        return this.mView;
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    public androidx.lifecycle.o0 getViewLifecycleOwner() {
        b1 b1Var = this.mViewLifecycleOwner;
        if (b1Var != null) {
            return b1Var;
        }
        throw new IllegalStateException(q.a("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    @androidx.annotation.o0
    public androidx.lifecycle.v0<androidx.lifecycle.o0> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.o2
    @androidx.annotation.o0
    public n2 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (getMinimumMaxLifecycleState() != d0.b.INITIALIZED.ordinal()) {
            return this.mFragmentManager.W0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    void initState() {
        initLifecycle();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new k0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager != null && fragmentManager.e1(this.mParentFragment);
    }

    final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        return fragmentManager == null || fragmentManager.f1(this.mParentFragment);
    }

    boolean isPostponed() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return false;
        }
        return kVar.f46054v;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.i1();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    void noteStateNotSaved() {
        this.mChildFragmentManager.n1();
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    @Deprecated
    public void onActivityCreated(@androidx.annotation.q0 Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, @androidx.annotation.q0 Intent intent) {
        if (FragmentManager.b1(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onAttach(@androidx.annotation.o0 Context context) {
        this.mCalled = true;
        z<?> zVar = this.mHost;
        Activity activityE = zVar == null ? null : zVar.e();
        if (activityE != null) {
            this.mCalled = false;
            onAttach(activityE);
        }
    }

    @androidx.annotation.l0
    @Deprecated
    public void onAttachFragment(@androidx.annotation.o0 Fragment fragment) {
    }

    @Override // android.content.ComponentCallbacks
    @androidx.annotation.i
    public void onConfigurationChanged(@androidx.annotation.o0 Configuration configuration) {
        this.mCalled = true;
    }

    @androidx.annotation.l0
    public boolean onContextItemSelected(@androidx.annotation.o0 MenuItem menuItem) {
        return false;
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onCreate(@androidx.annotation.q0 Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        if (this.mChildFragmentManager.h1(1)) {
            return;
        }
        this.mChildFragmentManager.M();
    }

    @androidx.annotation.q0
    @androidx.annotation.l0
    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        return null;
    }

    @androidx.annotation.q0
    @androidx.annotation.l0
    public Animator onCreateAnimator(int i10, boolean z10, int i11) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    @androidx.annotation.l0
    public void onCreateContextMenu(@androidx.annotation.o0 ContextMenu contextMenu, @androidx.annotation.o0 View view, @androidx.annotation.q0 ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @androidx.annotation.l0
    @Deprecated
    public void onCreateOptionsMenu(@androidx.annotation.o0 Menu menu, @androidx.annotation.o0 MenuInflater menuInflater) {
    }

    @androidx.annotation.q0
    @androidx.annotation.l0
    public View onCreateView(@androidx.annotation.o0 LayoutInflater layoutInflater, @androidx.annotation.q0 ViewGroup viewGroup, @androidx.annotation.q0 Bundle bundle) {
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onDestroy() {
        this.mCalled = true;
    }

    @androidx.annotation.l0
    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onDestroyView() {
        this.mCalled = true;
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onDetach() {
        this.mCalled = true;
    }

    @androidx.annotation.o0
    public LayoutInflater onGetLayoutInflater(@androidx.annotation.q0 Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    @androidx.annotation.l0
    public void onHiddenChanged(boolean z10) {
    }

    @androidx.annotation.i
    @androidx.annotation.l1
    public void onInflate(@androidx.annotation.o0 Context context, @androidx.annotation.o0 AttributeSet attributeSet, @androidx.annotation.q0 Bundle bundle) {
        this.mCalled = true;
        z<?> zVar = this.mHost;
        Activity activityE = zVar == null ? null : zVar.e();
        if (activityE != null) {
            this.mCalled = false;
            onInflate(activityE, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    @androidx.annotation.i
    @androidx.annotation.l0
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z10) {
    }

    @androidx.annotation.l0
    @Deprecated
    public boolean onOptionsItemSelected(@androidx.annotation.o0 MenuItem menuItem) {
        return false;
    }

    @androidx.annotation.l0
    @Deprecated
    public void onOptionsMenuClosed(@androidx.annotation.o0 Menu menu) {
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z10) {
    }

    @androidx.annotation.l0
    @Deprecated
    public void onPrepareOptionsMenu(@androidx.annotation.o0 Menu menu) {
    }

    @androidx.annotation.l0
    public void onPrimaryNavigationFragmentChanged(boolean z10) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i10, @androidx.annotation.o0 String[] strArr, @androidx.annotation.o0 int[] iArr) {
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onResume() {
        this.mCalled = true;
    }

    @androidx.annotation.l0
    public void onSaveInstanceState(@androidx.annotation.o0 Bundle bundle) {
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onStart() {
        this.mCalled = true;
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onStop() {
        this.mCalled = true;
    }

    @androidx.annotation.l0
    public void onViewCreated(@androidx.annotation.o0 View view, @androidx.annotation.q0 Bundle bundle) {
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void onViewStateRestored(@androidx.annotation.q0 Bundle bundle) {
        this.mCalled = true;
    }

    void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.n1();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        restoreViewState();
        this.mChildFragmentManager.I();
    }

    void performAttach() {
        ArrayList<l> arrayList = this.mOnPreAttachedListeners;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            l lVar = arrayList.get(i10);
            i10++;
            lVar.a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.u(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.f());
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onAttach()"));
        }
        this.mFragmentManager.S(this);
        this.mChildFragmentManager.J();
    }

    void performConfigurationChanged(@androidx.annotation.o0 Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    boolean performContextItemSelected(@androidx.annotation.o0 MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.L(menuItem);
    }

    void performCreate(Bundle bundle) {
        this.mChildFragmentManager.n1();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.c(new g());
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.o(d0.a.ON_CREATE);
    }

    boolean performCreateOptionsMenu(@androidx.annotation.o0 Menu menu, @androidx.annotation.o0 MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z10 = true;
        }
        return this.mChildFragmentManager.N(menu, menuInflater) | z10;
    }

    void performCreateView(@androidx.annotation.o0 LayoutInflater layoutInflater, @androidx.annotation.q0 ViewGroup viewGroup, @androidx.annotation.q0 Bundle bundle) {
        this.mChildFragmentManager.n1();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new b1(this, getViewModelStore(), new Runnable() { // from class: androidx.fragment.app.p
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.d(this.f46340a);
            }
        });
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.b();
        if (FragmentManager.b1(3)) {
            Objects.toString(this.mView);
            toString();
        }
        q2.b(this.mView, this.mViewLifecycleOwner);
        s2.b(this.mView, this.mViewLifecycleOwner);
        androidx.savedstate.r.b(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.r(this.mViewLifecycleOwner);
    }

    void performDestroy() throws Exception {
        this.mChildFragmentManager.O();
        this.mLifecycleRegistry.o(d0.a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    void performDestroyView() {
        this.mChildFragmentManager.P();
        if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().d().c(d0.b.CREATED)) {
            this.mViewLifecycleOwner.a(d0.a.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        androidx.loader.app.a.d(this).h();
        this.mPerformedCreateView = false;
    }

    void performDetach() throws Exception {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onDetach()"));
        }
        if (this.mChildFragmentManager.a1()) {
            return;
        }
        this.mChildFragmentManager.O();
        this.mChildFragmentManager = new k0();
    }

    @androidx.annotation.o0
    LayoutInflater performGetLayoutInflater(@androidx.annotation.q0 Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    void performLowMemory() {
        onLowMemory();
    }

    void performMultiWindowModeChanged(boolean z10) {
        onMultiWindowModeChanged(z10);
    }

    boolean performOptionsItemSelected(@androidx.annotation.o0 MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.U(menuItem);
    }

    void performOptionsMenuClosed(@androidx.annotation.o0 Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.V(menu);
    }

    void performPause() {
        this.mChildFragmentManager.X();
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(d0.a.ON_PAUSE);
        }
        this.mLifecycleRegistry.o(d0.a.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    void performPictureInPictureModeChanged(boolean z10) {
        onPictureInPictureModeChanged(z10);
    }

    boolean performPrepareOptionsMenu(@androidx.annotation.o0 Menu menu) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z10 = true;
        }
        return this.mChildFragmentManager.Z(menu) | z10;
    }

    void performPrimaryNavigationFragmentChanged() {
        boolean zG1 = this.mFragmentManager.g1(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zG1) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zG1);
            onPrimaryNavigationFragmentChanged(zG1);
            this.mChildFragmentManager.a0();
        }
    }

    void performResume() {
        this.mChildFragmentManager.n1();
        this.mChildFragmentManager.n0(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onResume()"));
        }
        androidx.lifecycle.q0 q0Var = this.mLifecycleRegistry;
        d0.a aVar = d0.a.ON_RESUME;
        q0Var.o(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(aVar);
        }
        this.mChildFragmentManager.b0();
    }

    void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    void performStart() {
        this.mChildFragmentManager.n1();
        this.mChildFragmentManager.n0(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onStart()"));
        }
        androidx.lifecycle.q0 q0Var = this.mLifecycleRegistry;
        d0.a aVar = d0.a.ON_START;
        q0Var.o(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(aVar);
        }
        this.mChildFragmentManager.c0();
    }

    void performStop() {
        this.mChildFragmentManager.e0();
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(d0.a.ON_STOP);
        }
        this.mLifecycleRegistry.o(d0.a.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.f0();
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f46054v = true;
    }

    @Override // androidx.activity.result.b
    @androidx.annotation.o0
    @androidx.annotation.l0
    public final <I, O> androidx.activity.result.i<I> registerForActivityResult(@androidx.annotation.o0 b.a<I, O> aVar, @androidx.annotation.o0 androidx.activity.result.a<O> aVar2) {
        return prepareCallInternal(aVar, new h(), aVar2);
    }

    public void registerForContextMenu(@androidx.annotation.o0 View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(@androidx.annotation.o0 String[] strArr, int i10) {
        if (this.mHost == null) {
            throw new IllegalStateException(q.a("Fragment ", this, " not attached to Activity"));
        }
        getParentFragmentManager().j1(this, strArr, i10);
    }

    @androidx.annotation.o0
    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(q.a("Fragment ", this, " not attached to an activity."));
    }

    @androidx.annotation.o0
    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(q.a("Fragment ", this, " does not have any arguments."));
    }

    @androidx.annotation.o0
    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(q.a("Fragment ", this, " not attached to a context."));
    }

    @androidx.annotation.o0
    @Deprecated
    public final FragmentManager requireFragmentManager() {
        return getParentFragmentManager();
    }

    @androidx.annotation.o0
    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(q.a("Fragment ", this, " not attached to a host."));
    }

    @androidx.annotation.o0
    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(q.a("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    @androidx.annotation.o0
    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(q.a("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.O1(bundle);
        this.mChildFragmentManager.M();
    }

    final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new k1(q.a("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(d0.a.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f46049q = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f46048p = Boolean.valueOf(z10);
    }

    void setAnimations(@androidx.annotation.a int i10, @androidx.annotation.a int i11, @androidx.annotation.a int i12, @androidx.annotation.a int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        ensureAnimationInfo().f46035c = i10;
        ensureAnimationInfo().f46036d = i11;
        ensureAnimationInfo().f46037e = i12;
        ensureAnimationInfo().f46038f = i13;
    }

    public void setArguments(@androidx.annotation.q0 Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(@androidx.annotation.q0 androidx.core.app.p0 p0Var) {
        ensureAnimationInfo().f46050r = p0Var;
    }

    public void setEnterTransition(@androidx.annotation.q0 Object obj) {
        ensureAnimationInfo().f46042j = obj;
    }

    public void setExitSharedElementCallback(@androidx.annotation.q0 androidx.core.app.p0 p0Var) {
        ensureAnimationInfo().f46051s = p0Var;
    }

    public void setExitTransition(@androidx.annotation.q0 Object obj) {
        ensureAnimationInfo().f46044l = obj;
    }

    void setFocusedView(View view) {
        ensureAnimationInfo().f46053u = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.t();
        }
    }

    public void setInitialSavedState(@androidx.annotation.q0 SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (savedState == null || (bundle = savedState.f46014a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.t();
            }
        }
    }

    void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f46039g = i10;
    }

    void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        ensureAnimationInfo().f46034b = z10;
    }

    void setPostOnViewCreatedAlpha(float f10) {
        ensureAnimationInfo().f46052t = f10;
    }

    public void setReenterTransition(@androidx.annotation.q0 Object obj) {
        ensureAnimationInfo().f46045m = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        c2.c.o(this);
        this.mRetainInstance = z10;
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            fragmentManager.s(this);
        } else {
            fragmentManager.I1(this);
        }
    }

    public void setReturnTransition(@androidx.annotation.q0 Object obj) {
        ensureAnimationInfo().f46043k = obj;
    }

    public void setSharedElementEnterTransition(@androidx.annotation.q0 Object obj) {
        ensureAnimationInfo().f46046n = obj;
    }

    void setSharedElementNames(@androidx.annotation.q0 ArrayList<String> arrayList, @androidx.annotation.q0 ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        k kVar = this.mAnimationInfo;
        kVar.f46040h = arrayList;
        kVar.f46041i = arrayList2;
    }

    public void setSharedElementReturnTransition(@androidx.annotation.q0 Object obj) {
        ensureAnimationInfo().f46047o = obj;
    }

    @Deprecated
    public void setTargetFragment(@androidx.annotation.q0 Fragment fragment, int i10) {
        if (fragment != null) {
            c2.c.p(this, fragment, i10);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        FragmentManager fragmentManager2 = fragment != null ? fragment.mFragmentManager : null;
        if (fragmentManager != null && fragmentManager2 != null && fragmentManager != fragmentManager2) {
            throw new IllegalArgumentException(q.a("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (Fragment targetFragment = fragment; targetFragment != null; targetFragment = targetFragment.getTargetFragment(false)) {
            if (targetFragment.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i10;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        c2.c.q(this, z10);
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            FragmentManager fragmentManager = this.mFragmentManager;
            fragmentManager.q1(fragmentManager.G(this));
        }
        this.mUserVisibleHint = z10;
        this.mDeferStart = this.mState < 5 && !z10;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z10);
        }
    }

    public boolean shouldShowRequestPermissionRationale(@androidx.annotation.o0 String str) {
        z<?> zVar = this.mHost;
        if (zVar != null) {
            return zVar.p(str);
        }
        return false;
    }

    public void startActivity(@androidx.annotation.o0 Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(@androidx.annotation.o0 Intent intent, int i10) {
        startActivityForResult(intent, i10, null);
    }

    @Deprecated
    public void startIntentSenderForResult(@androidx.annotation.o0 IntentSender intentSender, int i10, @androidx.annotation.q0 Intent intent, int i11, int i12, int i13, @androidx.annotation.q0 Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            throw new IllegalStateException(q.a("Fragment ", this, " not attached to Activity"));
        }
        if (FragmentManager.b1(2)) {
            toString();
            Objects.toString(intentSender);
            Objects.toString(intent);
            Objects.toString(bundle);
        }
        getParentFragmentManager().l1(this, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !ensureAnimationInfo().f46054v) {
            return;
        }
        if (this.mHost == null) {
            ensureAnimationInfo().f46054v = false;
        } else if (Looper.myLooper() != this.mHost.h().getLooper()) {
            this.mHost.h().postAtFrontOfQueue(new d());
        } else {
            callStartTransitionListener(true);
        }
    }

    @androidx.annotation.o0
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(@androidx.annotation.o0 View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {

        @androidx.annotation.o0
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f46014a;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Bundle bundle) {
            this.f46014a = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@androidx.annotation.o0 Parcel parcel, int i10) {
            parcel.writeBundle(this.f46014a);
        }

        SavedState(@androidx.annotation.o0 Parcel parcel, @androidx.annotation.q0 ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f46014a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    @androidx.annotation.q0
    private Fragment getTargetFragment(boolean z10) {
        String str;
        if (z10) {
            c2.c.m(this);
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return fragmentManager.s0(str);
    }

    @androidx.annotation.o0
    @Deprecated
    public static Fragment instantiate(@androidx.annotation.o0 Context context, @androidx.annotation.o0 String str, @androidx.annotation.q0 Bundle bundle) {
        try {
            Fragment fragmentNewInstance = y.loadFragmentClass(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragmentNewInstance;
            }
            bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
            fragmentNewInstance.setArguments(bundle);
            return fragmentNewInstance;
        } catch (IllegalAccessException e10) {
            throw new InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), (Throwable) e10);
        } catch (java.lang.InstantiationException e11) {
            throw new InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), (Throwable) e11);
        } catch (NoSuchMethodException e12) {
            throw new InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), (Throwable) e12);
        } catch (InvocationTargetException e13) {
            throw new InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), (Throwable) e13);
        }
    }

    @androidx.annotation.o0
    public final String getString(@androidx.annotation.g1 int i10, @androidx.annotation.q0 Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final void postponeEnterTransition(long j10, @androidx.annotation.o0 TimeUnit timeUnit) {
        ensureAnimationInfo().f46054v = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            this.mPostponedHandler = fragmentManager.O0().h();
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    @Override // androidx.activity.result.b
    @androidx.annotation.o0
    @androidx.annotation.l0
    public final <I, O> androidx.activity.result.i<I> registerForActivityResult(@androidx.annotation.o0 b.a<I, O> aVar, @androidx.annotation.o0 androidx.activity.result.m mVar, @androidx.annotation.o0 androidx.activity.result.a<O> aVar2) {
        return prepareCallInternal(aVar, new i(mVar), aVar2);
    }

    public void startActivity(@androidx.annotation.o0 Intent intent, @androidx.annotation.q0 Bundle bundle) {
        z<?> zVar = this.mHost;
        if (zVar == null) {
            throw new IllegalStateException(q.a("Fragment ", this, " not attached to Activity"));
        }
        zVar.r(this, intent, -1, bundle);
    }

    @Deprecated
    public void startActivityForResult(@androidx.annotation.o0 Intent intent, int i10, @androidx.annotation.q0 Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(q.a("Fragment ", this, " not attached to Activity"));
        }
        getParentFragmentManager().k1(this, intent, i10, bundle);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @androidx.annotation.o0
    @Deprecated
    public LayoutInflater getLayoutInflater(@androidx.annotation.q0 Bundle bundle) {
        z<?> zVar = this.mHost;
        if (zVar != null) {
            LayoutInflater layoutInflaterK = zVar.k();
            layoutInflaterK.setFactory2(this.mChildFragmentManager.P0());
            return layoutInflaterK;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    @Deprecated
    public void onAttach(@androidx.annotation.o0 Activity activity) {
        this.mCalled = true;
    }

    @androidx.annotation.i
    @androidx.annotation.l1
    @Deprecated
    public void onInflate(@androidx.annotation.o0 Activity activity, @androidx.annotation.o0 AttributeSet attributeSet, @androidx.annotation.q0 Bundle bundle) {
        this.mCalled = true;
    }

    @androidx.annotation.o
    public Fragment(@androidx.annotation.j0 int i10) {
        this();
        this.mContentLayoutId = i10;
    }

    private void restoreViewState() {
        if (FragmentManager.b1(3)) {
            toString();
        }
        if (this.mView != null) {
            Bundle bundle = this.mSavedFragmentState;
            restoreViewState(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
    }
}