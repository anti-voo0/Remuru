package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.core.app.b;
import androidx.lifecycle.d0;
import androidx.lifecycle.n2;
import androidx.lifecycle.o2;
import androidx.savedstate.j;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentActivity extends ComponentActivity implements b.i, b.k {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final androidx.lifecycle.q0 mFragmentLifecycleRegistry;
    final x mFragments;
    boolean mResumed;
    boolean mStopped;

    class a extends z<FragmentActivity> implements androidx.core.content.d0, androidx.core.content.e0, androidx.core.app.e0, androidx.core.app.g0, o2, androidx.activity.l1, androidx.activity.result.n, androidx.savedstate.m, o0, androidx.core.view.n0 {
        public a() {
            super(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.o0
        public void a(@androidx.annotation.o0 FragmentManager fragmentManager, @androidx.annotation.o0 Fragment fragment) {
            FragmentActivity.this.onAttachFragment(fragment);
        }

        @Override // androidx.core.view.n0
        public void addMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var) {
            FragmentActivity.this.addMenuProvider(t0Var);
        }

        @Override // androidx.core.content.d0
        public void addOnConfigurationChangedListener(@androidx.annotation.o0 androidx.core.util.e<Configuration> eVar) {
            FragmentActivity.this.addOnConfigurationChangedListener(eVar);
        }

        @Override // androidx.core.app.e0
        public void addOnMultiWindowModeChangedListener(@androidx.annotation.o0 androidx.core.util.e<androidx.core.app.s> eVar) {
            FragmentActivity.this.addOnMultiWindowModeChangedListener(eVar);
        }

        @Override // androidx.core.app.g0
        public void addOnPictureInPictureModeChangedListener(@androidx.annotation.o0 androidx.core.util.e<androidx.core.app.l0> eVar) {
            FragmentActivity.this.addOnPictureInPictureModeChangedListener(eVar);
        }

        @Override // androidx.core.content.e0
        public void addOnTrimMemoryListener(@androidx.annotation.o0 androidx.core.util.e<Integer> eVar) {
            FragmentActivity.this.addOnTrimMemoryListener(eVar);
        }

        @Override // androidx.fragment.app.z, androidx.fragment.app.w
        @androidx.annotation.q0
        public View c(int i10) {
            return FragmentActivity.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.z, androidx.fragment.app.w
        public boolean d() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.result.n
        @androidx.annotation.o0
        public androidx.activity.result.m getActivityResultRegistry() {
            return FragmentActivity.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.o0
        @androidx.annotation.o0
        public androidx.lifecycle.d0 getLifecycle() {
            return FragmentActivity.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.l1
        @androidx.annotation.o0
        public androidx.activity.j1 getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // androidx.savedstate.m
        @androidx.annotation.o0
        public androidx.savedstate.j getSavedStateRegistry() {
            return FragmentActivity.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.o2
        @androidx.annotation.o0
        public n2 getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.z
        public void i(@androidx.annotation.o0 String str, @androidx.annotation.q0 FileDescriptor fileDescriptor, @androidx.annotation.o0 PrintWriter printWriter, @androidx.annotation.q0 String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.core.view.n0
        public void invalidateMenu() {
            FragmentActivity.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.z
        @androidx.annotation.o0
        public LayoutInflater k() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.z
        public int l() {
            Window window = FragmentActivity.this.getWindow();
            if (window == null) {
                return 0;
            }
            return window.getAttributes().windowAnimations;
        }

        @Override // androidx.fragment.app.z
        public boolean m() {
            return FragmentActivity.this.getWindow() != null;
        }

        @Override // androidx.fragment.app.z
        public boolean o(@androidx.annotation.o0 Fragment fragment) {
            return !FragmentActivity.this.isFinishing();
        }

        @Override // androidx.fragment.app.z
        public boolean p(@androidx.annotation.o0 String str) {
            return androidx.core.app.b.q(FragmentActivity.this, str);
        }

        @Override // androidx.core.view.n0
        public void removeMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var) {
            FragmentActivity.this.removeMenuProvider(t0Var);
        }

        @Override // androidx.core.content.d0
        public void removeOnConfigurationChangedListener(@androidx.annotation.o0 androidx.core.util.e<Configuration> eVar) {
            FragmentActivity.this.removeOnConfigurationChangedListener(eVar);
        }

        @Override // androidx.core.app.e0
        public void removeOnMultiWindowModeChangedListener(@androidx.annotation.o0 androidx.core.util.e<androidx.core.app.s> eVar) {
            FragmentActivity.this.removeOnMultiWindowModeChangedListener(eVar);
        }

        @Override // androidx.core.app.g0
        public void removeOnPictureInPictureModeChangedListener(@androidx.annotation.o0 androidx.core.util.e<androidx.core.app.l0> eVar) {
            FragmentActivity.this.removeOnPictureInPictureModeChangedListener(eVar);
        }

        @Override // androidx.core.content.e0
        public void removeOnTrimMemoryListener(@androidx.annotation.o0 androidx.core.util.e<Integer> eVar) {
            FragmentActivity.this.removeOnTrimMemoryListener(eVar);
        }

        @Override // androidx.fragment.app.z
        public void t() {
            invalidateMenu();
        }

        @Override // androidx.fragment.app.z
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public FragmentActivity j() {
            return FragmentActivity.this;
        }

        @Override // androidx.core.view.n0
        public void addMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var, @androidx.annotation.o0 androidx.lifecycle.o0 o0Var) {
            FragmentActivity.this.addMenuProvider(t0Var, o0Var);
        }

        @Override // androidx.core.view.n0
        public void addMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var, @androidx.annotation.o0 androidx.lifecycle.o0 o0Var, @androidx.annotation.o0 d0.b bVar) {
            FragmentActivity.this.addMenuProvider(t0Var, o0Var, bVar);
        }
    }

    public FragmentActivity() {
        this.mFragments = x.b(new a());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.q0(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().d("android:support:lifecycle", new j.b() { // from class: androidx.fragment.app.r
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return FragmentActivity.q(this.f46350a);
            }
        });
        addOnConfigurationChangedListener(new androidx.core.util.e() { // from class: androidx.fragment.app.s
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                this.f46351a.mFragments.F();
            }
        });
        addOnNewIntentListener(new androidx.core.util.e() { // from class: androidx.fragment.app.t
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                this.f46377a.mFragments.F();
            }
        });
        addOnContextAvailableListener(new androidx.activity.contextaware.d() { // from class: androidx.fragment.app.u
            @Override // androidx.activity.contextaware.d
            public final void a(Context context) {
                this.f46389a.mFragments.a(null);
            }
        });
    }

    private static boolean markState(FragmentManager fragmentManager, d0.b bVar) {
        boolean zMarkState = false;
        for (Fragment fragment : fragmentManager.N0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), bVar);
                }
                b1 b1Var = fragment.mViewLifecycleOwner;
                if (b1Var != null && b1Var.getLifecycle().d().c(d0.b.STARTED)) {
                    fragment.mViewLifecycleOwner.f(bVar);
                    zMarkState = true;
                }
                if (fragment.mLifecycleRegistry.d().c(d0.b.STARTED)) {
                    fragment.mLifecycleRegistry.v(bVar);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    public static /* synthetic */ Bundle q(FragmentActivity fragmentActivity) {
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.o(d0.a.ON_STOP);
        return new Bundle();
    }

    @androidx.annotation.q0
    final View dispatchFragmentsOnCreateView(@androidx.annotation.q0 View view, @androidx.annotation.o0 String str, @androidx.annotation.o0 Context context, @androidx.annotation.o0 AttributeSet attributeSet) {
        return this.mFragments.G(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(@androidx.annotation.o0 String str, @androidx.annotation.q0 FileDescriptor fileDescriptor, @androidx.annotation.o0 PrintWriter printWriter, @androidx.annotation.q0 String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                androidx.loader.app.a.d(this).b(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.D().h0(str, fileDescriptor, printWriter, strArr);
        }
    }

    @androidx.annotation.o0
    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.D();
    }

    @androidx.annotation.o0
    @Deprecated
    public androidx.loader.app.a getSupportLoaderManager() {
        return androidx.loader.app.a.d(this);
    }

    void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), d0.b.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @androidx.annotation.i
    protected void onActivityResult(int i10, int i11, @androidx.annotation.q0 Intent intent) {
        this.mFragments.F();
        super.onActivityResult(i10, i11, intent);
    }

    @androidx.annotation.l0
    @Deprecated
    public void onAttachFragment(@androidx.annotation.o0 Fragment fragment) {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@androidx.annotation.q0 Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.o(d0.a.ON_CREATE);
        this.mFragments.f();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    @androidx.annotation.q0
    public View onCreateView(@androidx.annotation.q0 View view, @androidx.annotation.o0 String str, @androidx.annotation.o0 Context context, @androidx.annotation.o0 AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mFragments.h();
        this.mFragmentLifecycleRegistry.o(d0.a.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, @androidx.annotation.o0 MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.e(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.n();
        this.mFragmentLifecycleRegistry.o(d0.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @androidx.annotation.i
    public void onRequestPermissionsResult(int i10, @androidx.annotation.o0 String[] strArr, @androidx.annotation.o0 int[] iArr) {
        this.mFragments.F();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.F();
        super.onResume();
        this.mResumed = true;
        this.mFragments.z();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.o(d0.a.ON_RESUME);
        this.mFragments.r();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.mFragments.F();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.z();
        this.mFragmentLifecycleRegistry.o(d0.a.ON_START);
        this.mFragments.s();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.F();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.t();
        this.mFragmentLifecycleRegistry.o(d0.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(@androidx.annotation.q0 androidx.core.app.p0 p0Var) {
        androidx.core.app.b.m(this, p0Var);
    }

    public void setExitSharedElementCallback(@androidx.annotation.q0 androidx.core.app.p0 p0Var) {
        androidx.core.app.b.n(this, p0Var);
    }

    public void startActivityFromFragment(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Intent intent, int i10, @androidx.annotation.q0 Bundle bundle) {
        if (i10 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i10, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 IntentSender intentSender, int i10, @androidx.annotation.q0 Intent intent, int i11, int i12, int i13, @androidx.annotation.q0 Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    @Override // androidx.core.app.b.k
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    @androidx.annotation.q0
    public View onCreateView(@androidx.annotation.o0 String str, @androidx.annotation.o0 Context context, @androidx.annotation.o0 AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    @androidx.annotation.o
    public FragmentActivity(@androidx.annotation.j0 int i10) {
        super(i10);
        this.mFragments = x.b(new a());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.q0(this);
        this.mStopped = true;
        init();
    }
}