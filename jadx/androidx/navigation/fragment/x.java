package androidx.navigation.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.c1;
import androidx.annotation.n0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w0;
import androidx.lifecycle.n2;
import androidx.navigation.b4;
import androidx.navigation.fragment.q;
import androidx.navigation.fragment.y;
import androidx.navigation.q3;
import androidx.navigation.s2;
import androidx.navigation.t2;
import androidx.navigation.t3;
import androidx.navigation.u3;
import androidx.navigation.y0;
import androidx.savedstate.j;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavHostFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0015¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\nH\u0017¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004R\u001b\u0010\u000f\u001a\u00020\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0011\u0010\u0013\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b3\u0010=¨\u0006?"}, d2 = {"Landroidx/navigation/fragment/x;", "Landroidx/fragment/app/Fragment;", "Landroidx/navigation/s2;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/navigation/t2;", "navHostController", "r", "(Landroidx/navigation/t2;)V", "Landroidx/navigation/y0;", "navController", "q", "(Landroidx/navigation/y0;)V", "Landroidx/navigation/t3;", "Landroidx/navigation/fragment/q$c;", "j", "()Landroidx/navigation/t3;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/util/AttributeSet;", "attrs", "onInflate", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroyView", "a", "Lkotlin/Lazy;", "m", "()Landroidx/navigation/t2;", "b", "Landroid/view/View;", "viewParent", "", "c", "I", "graphId", "", "d", "Z", "defaultNavHost", "l", "()I", "containerId", "()Landroidx/navigation/y0;", "e", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavHostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHostFragment.kt\nandroidx/navigation/fragment/NavHostFragment\n+ 2 NavigatorProvider.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProviderKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n*L\n1#1,395:1\n114#2,2:396\n1#3:398\n233#4,3:399\n233#4,3:402\n*S KotlinDebug\n*F\n+ 1 NavHostFragment.kt\nandroidx/navigation/fragment/NavHostFragment\n*L\n205#1:396,2\n275#1:399,3\n282#1:402,3\n*E\n"})
public class x extends Fragment implements s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Lazy f59030a = LazyKt.c(new Function0() { // from class: androidx.navigation.fragment.u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return x.n(this.f59022a);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private View f59031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59033d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    public static final String f59026f = "android-support-nav:fragment:graphId";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    public static final String f59027g = "android-support-nav:fragment:startDestinationArgs";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final String f59028h = "android-support-nav:fragment:navControllerState";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final String f59029i = "android-support-nav:fragment:defaultHost";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f59025e = new a();

    /* JADX INFO: compiled from: NavHostFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/navigation/fragment/x$a;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/navigation/y0;", "d", "(Landroidx/fragment/app/Fragment;)Landroidx/navigation/y0;", "", "graphResId", "Landroid/os/Bundle;", "startDestinationArgs", "Landroidx/navigation/fragment/x;", "b", "(ILandroid/os/Bundle;)Landroidx/navigation/fragment/x;", "", "KEY_GRAPH_ID", "Ljava/lang/String;", "KEY_START_DESTINATION_ARGS", "KEY_NAV_CONTROLLER_STATE", "KEY_DEFAULT_NAV_HOST", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ x c(a aVar, int i10, Bundle bundle, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                bundle = null;
            }
            return aVar.b(i10, bundle);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final x a(@n0 int i10) {
            return c(this, i10, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final x b(@n0 int i10, @qd.m Bundle bundle) {
            Bundle bundle2;
            if (i10 != 0) {
                bundle2 = new Bundle();
                bundle2.putInt("android-support-nav:fragment:graphId", i10);
            } else {
                bundle2 = null;
            }
            if (bundle != null) {
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                bundle2.putBundle("android-support-nav:fragment:startDestinationArgs", bundle);
            }
            x xVar = new x();
            if (bundle2 != null) {
                xVar.setArguments(bundle2);
            }
            return xVar;
        }

        @JvmStatic
        @qd.l
        public final y0 d(@qd.l Fragment fragment) {
            Dialog dialog;
            Window window;
            Intrinsics.p(fragment, "fragment");
            for (Fragment parentFragment = fragment; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (parentFragment instanceof x) {
                    return ((x) parentFragment).m();
                }
                Fragment fragmentS0 = parentFragment.getParentFragmentManager().S0();
                if (fragmentS0 instanceof x) {
                    return ((x) fragmentS0).m();
                }
            }
            View view = fragment.getView();
            if (view != null) {
                return q3.l(view);
            }
            View decorView = null;
            androidx.fragment.app.o oVar = fragment instanceof androidx.fragment.app.o ? (androidx.fragment.app.o) fragment : null;
            if (oVar != null && (dialog = oVar.getDialog()) != null && (window = dialog.getWindow()) != null) {
                decorView = window.getDecorView();
            }
            if (decorView != null) {
                return q3.l(decorView);
            }
            throw new IllegalStateException(androidx.fragment.app.q.a("Fragment ", fragment, " does not have a NavController set"));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final x h(@n0 int i10) {
        a aVar = f59025e;
        aVar.getClass();
        return a.c(aVar, i10, null, 2, null);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final x i(@n0 int i10, @qd.m Bundle bundle) {
        return f59025e.b(i10, bundle);
    }

    @JvmStatic
    @qd.l
    public static final y0 k(@qd.l Fragment fragment) {
        return f59025e.d(fragment);
    }

    private final int l() {
        int id2 = getId();
        return (id2 == 0 || id2 == -1) ? y.c.f59036a : id2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t2 n(final x xVar) {
        Context context = xVar.getContext();
        if (context == null) {
            throw new IllegalStateException("NavController cannot be created before the fragment is attached");
        }
        final t2 t2Var = new t2(context);
        t2Var.Z0(xVar);
        n2 viewModelStore = xVar.getViewModelStore();
        Intrinsics.o(viewModelStore, "<get-viewModelStore>(...)");
        t2Var.c1(viewModelStore);
        xVar.r(t2Var);
        Bundle bundleA = xVar.getSavedStateRegistry().a("android-support-nav:fragment:navControllerState");
        if (bundleA != null) {
            t2Var.S0(bundleA);
        }
        xVar.getSavedStateRegistry().d("android-support-nav:fragment:navControllerState", new j.b() { // from class: androidx.navigation.fragment.v
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return x.o(t2Var);
            }
        });
        Bundle bundleA2 = xVar.getSavedStateRegistry().a("android-support-nav:fragment:graphId");
        if (bundleA2 != null) {
            xVar.f59032c = bundleA2.getInt("android-support-nav:fragment:graphId");
        }
        xVar.getSavedStateRegistry().d("android-support-nav:fragment:graphId", new j.b() { // from class: androidx.navigation.fragment.w
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return x.p(this.f59024a);
            }
        });
        int i10 = xVar.f59032c;
        if (i10 != 0) {
            t2Var.V0(i10);
            return t2Var;
        }
        Bundle arguments = xVar.getArguments();
        int i11 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
        Bundle bundle = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
        if (i11 != 0) {
            t2Var.W0(i11, bundle);
        }
        return t2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle o(t2 t2Var) {
        Bundle bundleT0 = t2Var.T0();
        if (bundleT0 != null) {
            return bundleT0;
        }
        Bundle EMPTY = Bundle.EMPTY;
        Intrinsics.o(EMPTY, "EMPTY");
        return EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle p(x xVar) {
        int i10 = xVar.f59032c;
        if (i10 != 0) {
            return androidx.core.os.e.b(new Pair("android-support-nav:fragment:graphId", Integer.valueOf(i10)));
        }
        Bundle bundle = Bundle.EMPTY;
        Intrinsics.m(bundle);
        return bundle;
    }

    @Override // androidx.navigation.s2
    @qd.l
    public final y0 c() {
        return m();
    }

    @Deprecated(message = "Use {@link #onCreateNavController(NavController)}")
    @qd.l
    protected t3<? extends q.c> j() {
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.o(childFragmentManager, "getChildFragmentManager(...)");
        return new q(contextRequireContext, childFragmentManager, l());
    }

    @qd.l
    public final t2 m() {
        return (t2) this.f59030a.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    @androidx.annotation.i
    public void onAttach(@qd.l Context context) {
        Intrinsics.p(context, "context");
        super.onAttach(context);
        if (this.f59033d) {
            w0 w0VarW = getParentFragmentManager().w();
            w0VarW.Q(this);
            w0VarW.q();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @androidx.annotation.i
    public void onCreate(@qd.m Bundle bundle) {
        m();
        if (bundle != null && bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.f59033d = true;
            w0 w0VarW = getParentFragmentManager().w();
            w0VarW.Q(this);
            w0VarW.q();
        }
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @qd.m
    public View onCreateView(@qd.l LayoutInflater inflater, @qd.m ViewGroup viewGroup, @qd.m Bundle bundle) {
        Intrinsics.p(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.o(context, "getContext(...)");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(l());
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View view = this.f59031b;
        if (view != null && q3.l(view) == m()) {
            q3.q(view, null);
        }
        this.f59031b = null;
    }

    @Override // androidx.fragment.app.Fragment
    @androidx.annotation.i
    public void onInflate(@qd.l Context context, @qd.l AttributeSet attrs, @qd.m Bundle bundle) {
        Intrinsics.p(context, "context");
        Intrinsics.p(attrs, "attrs");
        super.onInflate(context, attrs, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, b4.c.f58676g);
        Intrinsics.o(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(b4.c.f58677h, 0);
        if (resourceId != 0) {
            this.f59032c = resourceId;
        }
        Unit unit = Unit.f107790a;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, y.d.f59043e);
        Intrinsics.o(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes2.getBoolean(y.d.f59044f, false)) {
            this.f59033d = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    @androidx.annotation.i
    public void onSaveInstanceState(@qd.l Bundle outState) {
        Intrinsics.p(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f59033d) {
            outState.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@qd.l View view, @qd.m Bundle bundle) {
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        q3.q(view, m());
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getParent() != null) {
            Object parent = viewGroup.getParent();
            Intrinsics.n(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.f59031b = view2;
            if (view2.getId() == getId()) {
                View view3 = this.f59031b;
                Intrinsics.m(view3);
                q3.q(view3, m());
            }
        }
    }

    @Deprecated(message = "Override {@link #onCreateNavHostController(NavHostController)} to gain\n      access to the full {@link NavHostController} that is created by this NavHostFragment.")
    @androidx.annotation.i
    protected void q(@qd.l y0 navController) {
        Intrinsics.p(navController, "navController");
        u3 u3VarP = navController.P();
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.o(childFragmentManager, "getChildFragmentManager(...)");
        u3VarP.b(new c(contextRequireContext, childFragmentManager));
        navController.P().b(j());
    }

    @androidx.annotation.i
    protected void r(@qd.l t2 navHostController) {
        Intrinsics.p(navHostController, "navHostController");
        q(navHostController);
    }
}