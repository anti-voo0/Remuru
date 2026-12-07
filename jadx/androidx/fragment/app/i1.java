package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import b2.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SpecialEffectsController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0011\b \u0018\u0000 \u00132\u00020\u0001:\u0004>B36B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010 \u001a\u00020\u00122\u0011\u0010\u001f\u001a\r\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b(\u0010'J\u0015\u0010)\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b)\u0010'J\u0015\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0012¢\u0006\u0004\b-\u0010\u001cJ\r\u0010.\u001a\u00020\u0017¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0012¢\u0006\u0004\b0\u0010\u001cJ\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u0010\u001cJ\u0017\u00103\u001a\u00020\u00122\u0006\u00102\u001a\u00020\bH\u0000¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0012¢\u0006\u0004\b5\u0010\u001cJ*\u00106\u001a\u00020\u00122\u0011\u0010\u001f\u001a\r\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u001e0\u001d2\u0006\u0010*\u001a\u00020\u0017H&¢\u0006\u0004\b6\u00107J\"\u00108\u001a\u00020\u00122\u0011\u0010\u001f\u001a\r\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u001e0\u001dH\u0010¢\u0006\u0004\b8\u0010!J\u0015\u0010;\u001a\u00020\u00122\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010CR\u0016\u0010G\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010FR\u0016\u0010H\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010FR\u0016\u0010I\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010F¨\u0006J"}, d2 = {"Landroidx/fragment/app/i1;", "", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/fragment/app/i1$d;", "o", "(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/i1$d;", "p", "Landroidx/fragment/app/i1$d$b;", "finalState", "Landroidx/fragment/app/i1$d$a;", "lifecycleImpact", "Landroidx/fragment/app/s0;", "fragmentStateManager", "", "g", "(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/i1$d$a;Landroidx/fragment/app/s0;)V", "", "newPendingOperations", "", "x", "(Ljava/util/List;)Z", "w", "C", "()V", "", "Lkotlin/jvm/JvmSuppressWildcards;", "operations", "B", "(Ljava/util/List;)V", "s", "(Landroidx/fragment/app/s0;)Landroidx/fragment/app/i1$d$a;", "j", "(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/s0;)V", "m", "(Landroidx/fragment/app/s0;)V", "k", "l", "isPop", "D", "(Z)V", "z", "y", "()Z", "r", "n", "operation", "c", "(Landroidx/fragment/app/i1$d;)V", "q", "d", "(Ljava/util/List;Z)V", "e", "Landroidx/activity/m;", "backEvent", "A", "(Landroidx/activity/m;)V", "f", "a", "Landroid/view/ViewGroup;", "t", "()Landroid/view/ViewGroup;", "b", "Ljava/util/List;", "pendingOperations", "runningOperations", "Z", "runningNonSeekableTransition", "operationDirectionIsPop", "isContainerPostponed", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,923:1\n288#2,2:924\n288#2,2:926\n533#2,6:928\n1855#2,2:934\n1855#2:936\n1726#2,3:937\n1856#2:940\n1360#2:941\n1446#2,5:942\n1360#2:947\n1446#2,5:948\n1360#2:953\n1446#2,5:954\n1360#2:959\n1446#2,5:960\n*S KotlinDebug\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController\n*L\n67#1:924,2\n73#1:926,2\n175#1:928,6\n311#1:934,2\n321#1:936\n324#1:937,3\n321#1:940\n326#1:941\n326#1:942,5\n428#1:947\n428#1:948,5\n456#1:953\n456#1:954,5\n472#1:959\n472#1:960,5\n*E\n"})
public abstract class i1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f46288g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ViewGroup f46289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<d> f46290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<d> f46291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f46293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f46294f;

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/i1$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/i1;", "a", "(Landroid/view/ViewGroup;Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/i1;", "Landroidx/fragment/app/j1;", "factory", "b", "(Landroid/view/ViewGroup;Landroidx/fragment/app/j1;)Landroidx/fragment/app/i1;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final i1 a(@qd.l ViewGroup container, @qd.l FragmentManager fragmentManager) {
            Intrinsics.p(container, "container");
            Intrinsics.p(fragmentManager, "fragmentManager");
            j1 j1VarT0 = fragmentManager.T0();
            Intrinsics.o(j1VarT0, "fragmentManager.specialEffectsControllerFactory");
            return b(container, j1VarT0);
        }

        @JvmStatic
        @qd.l
        public final i1 b(@qd.l ViewGroup container, @qd.l j1 factory) {
            Intrinsics.p(container, "container");
            Intrinsics.p(factory, "factory");
            Object tag = container.getTag(a.c.f66093b);
            if (tag instanceof i1) {
                return (i1) tag;
            }
            i1 i1VarA = factory.a(container);
            container.setTag(a.c.f66093b, i1VarA);
            return i1VarA;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0018"}, d2 = {"Landroidx/fragment/app/i1$b;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "", "g", "(Landroid/view/ViewGroup;)V", "f", "Landroidx/activity/m;", "backEvent", "e", "(Landroidx/activity/m;Landroid/view/ViewGroup;)V", "d", "a", "c", "", "Z", "b", "()Z", "isSeekingSupported", "isStarted", "isCancelled", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f46295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f46296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f46297c;

        public final void a(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            if (!this.f46297c) {
                c(container);
            }
            this.f46297c = true;
        }

        public boolean b() {
            return this.f46295a;
        }

        public void c(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
        }

        public void d(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
        }

        public void e(@qd.l androidx.activity.m backEvent, @qd.l ViewGroup container) {
            Intrinsics.p(backEvent, "backEvent");
            Intrinsics.p(container, "container");
        }

        public void f(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
        }

        public final void g(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            if (!this.f46296b) {
                f(container);
            }
            this.f46296b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0010¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/fragment/app/i1$c;", "Landroidx/fragment/app/i1$d;", "Landroidx/fragment/app/i1$d$b;", "finalState", "Landroidx/fragment/app/i1$d$a;", "lifecycleImpact", "Landroidx/fragment/app/s0;", "fragmentStateManager", "<init>", "(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/i1$d$a;Landroidx/fragment/app/s0;)V", "", "p", "()V", "d", "l", "Landroidx/fragment/app/s0;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class c extends d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private final s0 f46298l;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@qd.l d.b finalState, @qd.l d.a lifecycleImpact, @qd.l s0 fragmentStateManager) {
            Intrinsics.p(finalState, "finalState");
            Intrinsics.p(lifecycleImpact, "lifecycleImpact");
            Intrinsics.p(fragmentStateManager, "fragmentStateManager");
            Fragment fragmentK = fragmentStateManager.k();
            Intrinsics.o(fragmentK, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentK);
            this.f46298l = fragmentStateManager;
        }

        @Override // androidx.fragment.app.i1.d
        public void d() {
            super.d();
            h().mTransitioning = false;
            this.f46298l.m();
        }

        @Override // androidx.fragment.app.i1.d
        public void p() {
            if (n()) {
                return;
            }
            super.p();
            if (i() != d.a.ADDING) {
                if (i() == d.a.REMOVING) {
                    Fragment fragmentK = this.f46298l.k();
                    Intrinsics.o(fragmentK, "fragmentStateManager.fragment");
                    View viewRequireView = fragmentK.requireView();
                    Intrinsics.o(viewRequireView, "fragment.requireView()");
                    if (FragmentManager.b1(2)) {
                        Objects.toString(viewRequireView.findFocus());
                        viewRequireView.toString();
                        fragmentK.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentK2 = this.f46298l.k();
            Intrinsics.o(fragmentK2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentK2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.setFocusedView(viewFindFocus);
                if (FragmentManager.b1(2)) {
                    viewFindFocus.toString();
                    fragmentK2.toString();
                }
            }
            View viewRequireView2 = h().requireView();
            Intrinsics.o(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                if (FragmentManager.b1(2)) {
                    fragmentK2.toString();
                    viewRequireView2.toString();
                }
                this.f46298l.b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                if (FragmentManager.b1(2)) {
                    viewRequireView2.toString();
                }
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentK2.getPostOnViewCreatedAlpha());
            if (FragmentManager.b1(2)) {
                fragmentK2.getPostOnViewCreatedAlpha();
            }
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0011¢\u0006\u0004\b\u001f\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010.R$\u00105\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u00102\u001a\u0004\b3\u00104R$\u00108\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R*\u0010<\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u0010;R$\u0010>\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b=\u00104R\"\u0010A\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00102\u001a\u0004\b?\u00104\"\u0004\b@\u0010;R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010.R \u0010E\u001a\b\u0012\u0004\u0012\u00020\u00180C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b6\u0010D¨\u0006F"}, d2 = {"Landroidx/fragment/app/i1$d;", "", "Landroidx/fragment/app/i1$d$b;", "finalState", "Landroidx/fragment/app/i1$d$a;", "lifecycleImpact", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/i1$d$a;Landroidx/fragment/app/Fragment;)V", "", "toString", "()Ljava/lang/String;", "Landroid/view/ViewGroup;", "container", "", "c", "(Landroid/view/ViewGroup;)V", "o", "(Landroidx/fragment/app/i1$d$b;Landroidx/fragment/app/i1$d$a;)V", "Ljava/lang/Runnable;", "listener", "a", "(Ljava/lang/Runnable;)V", "Landroidx/fragment/app/i1$b;", "effect", "b", "(Landroidx/fragment/app/i1$b;)V", "e", "p", "()V", "d", "Landroidx/fragment/app/i1$d$b;", "g", "()Landroidx/fragment/app/i1$d$b;", "r", "(Landroidx/fragment/app/i1$d$b;)V", "Landroidx/fragment/app/i1$d$a;", "i", "()Landroidx/fragment/app/i1$d$a;", "s", "(Landroidx/fragment/app/i1$d$a;)V", "Landroidx/fragment/app/Fragment;", "h", "()Landroidx/fragment/app/Fragment;", "", "Ljava/util/List;", "completionListeners", "", "<set-?>", "Z", "k", "()Z", "isCanceled", "f", "l", "isComplete", "m", "t", "(Z)V", "isSeeking", "n", "isStarted", "j", "q", "isAwaitingContainerChanges", "_effects", "", "()Ljava/util/List;", "effects", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController$Operation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,923:1\n1855#2,2:924\n1855#2,2:926\n*S KotlinDebug\n*F\n+ 1 SpecialEffectsController.kt\nandroidx/fragment/app/SpecialEffectsController$Operation\n*L\n679#1:924,2\n769#1:926,2\n*E\n"})
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private b f46299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private a f46300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final Fragment f46301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final List<Runnable> f46302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f46303e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f46304f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f46305g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f46306h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f46307i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final List<b> f46308j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private final List<b> f46309k;

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/fragment/app/i1$d$a;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "ADDING", "REMOVING", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Landroidx/fragment/app/i1$d$b;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "container", "", "b", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "Companion", "a", "REMOVED", "VISIBLE", "GONE", "INVISIBLE", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            @qd.l
            public static final a Companion = new a();

            /* JADX INFO: compiled from: SpecialEffectsController.kt */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/fragment/app/i1$d$b$a;", "", "<init>", "()V", "Landroid/view/View;", "Landroidx/fragment/app/i1$d$b;", "a", "(Landroid/view/View;)Landroidx/fragment/app/i1$d$b;", "", "visibility", "b", "(I)Landroidx/fragment/app/i1$d$b;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class a {
                private a() {
                }

                @qd.l
                public final b a(@qd.l View view) {
                    Intrinsics.p(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                @JvmStatic
                @qd.l
                public final b b(int i10) {
                    if (i10 == 0) {
                        return b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown visibility ", i10));
                }

                public a(DefaultConstructorMarker defaultConstructorMarker) {
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.i1$d$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SpecialEffectsController.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class C0402b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f46310a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f46310a = iArr;
                }
            }

            @JvmStatic
            @qd.l
            public static final b c(int i10) {
                return Companion.b(i10);
            }

            public final void b(@qd.l View view, @qd.l ViewGroup container) {
                Intrinsics.p(view, "view");
                Intrinsics.p(container, "container");
                FragmentManager.b1(2);
                int i10 = C0402b.f46310a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.b1(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (FragmentManager.b1(2)) {
                        view.toString();
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.b1(2)) {
                            view.toString();
                            container.toString();
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (FragmentManager.b1(2)) {
                        view.toString();
                    }
                    view.setVisibility(8);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (FragmentManager.b1(2)) {
                        view.toString();
                    }
                    view.setVisibility(4);
                }
            }
        }

        /* JADX INFO: compiled from: SpecialEffectsController.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f46311a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f46311a = iArr;
            }
        }

        public d(@qd.l b finalState, @qd.l a lifecycleImpact, @qd.l Fragment fragment) {
            Intrinsics.p(finalState, "finalState");
            Intrinsics.p(lifecycleImpact, "lifecycleImpact");
            Intrinsics.p(fragment, "fragment");
            this.f46299a = finalState;
            this.f46300b = lifecycleImpact;
            this.f46301c = fragment;
            this.f46302d = new ArrayList();
            this.f46307i = true;
            ArrayList arrayList = new ArrayList();
            this.f46308j = arrayList;
            this.f46309k = arrayList;
        }

        public final void a(@qd.l Runnable listener) {
            Intrinsics.p(listener, "listener");
            this.f46302d.add(listener);
        }

        public final void b(@qd.l b effect) {
            Intrinsics.p(effect, "effect");
            this.f46308j.add(effect);
        }

        public final void c(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            this.f46306h = false;
            if (this.f46303e) {
                return;
            }
            this.f46303e = true;
            if (this.f46308j.isEmpty()) {
                d();
                return;
            }
            Iterator it = CollectionsKt.a6(this.f46309k).iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(container);
            }
        }

        @androidx.annotation.i
        public void d() {
            this.f46306h = false;
            if (this.f46304f) {
                return;
            }
            if (FragmentManager.b1(2)) {
                toString();
            }
            this.f46304f = true;
            Iterator<T> it = this.f46302d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void e(@qd.l b effect) {
            Intrinsics.p(effect, "effect");
            if (this.f46308j.remove(effect) && this.f46308j.isEmpty()) {
                d();
            }
        }

        @qd.l
        public final List<b> f() {
            return this.f46309k;
        }

        @qd.l
        public final b g() {
            return this.f46299a;
        }

        @qd.l
        public final Fragment h() {
            return this.f46301c;
        }

        @qd.l
        public final a i() {
            return this.f46300b;
        }

        public final boolean j() {
            return this.f46307i;
        }

        public final boolean k() {
            return this.f46303e;
        }

        public final boolean l() {
            return this.f46304f;
        }

        public final boolean m() {
            return this.f46305g;
        }

        public final boolean n() {
            return this.f46306h;
        }

        public final void o(@qd.l b finalState, @qd.l a lifecycleImpact) {
            Intrinsics.p(finalState, "finalState");
            Intrinsics.p(lifecycleImpact, "lifecycleImpact");
            int i10 = c.f46311a[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.f46299a == b.REMOVED) {
                    if (FragmentManager.b1(2)) {
                        Objects.toString(this.f46301c);
                        Objects.toString(this.f46300b);
                    }
                    this.f46299a = b.VISIBLE;
                    this.f46300b = a.ADDING;
                    this.f46307i = true;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (FragmentManager.b1(2)) {
                    Objects.toString(this.f46301c);
                    Objects.toString(this.f46299a);
                    Objects.toString(this.f46300b);
                }
                this.f46299a = b.REMOVED;
                this.f46300b = a.REMOVING;
                this.f46307i = true;
                return;
            }
            if (i10 == 3 && this.f46299a != b.REMOVED) {
                if (FragmentManager.b1(2)) {
                    Objects.toString(this.f46301c);
                    Objects.toString(this.f46299a);
                    finalState.toString();
                }
                this.f46299a = finalState;
            }
        }

        @androidx.annotation.i
        public void p() {
            this.f46306h = true;
        }

        public final void q(boolean z10) {
            this.f46307i = z10;
        }

        public final void r(@qd.l b bVar) {
            Intrinsics.p(bVar, "<set-?>");
            this.f46299a = bVar;
        }

        public final void s(@qd.l a aVar) {
            Intrinsics.p(aVar, "<set-?>");
            this.f46300b = aVar;
        }

        public final void t(boolean z10) {
            this.f46305g = z10;
        }

        @qd.l
        public String toString() {
            StringBuilder sbA = androidx.appcompat.view.g.a("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
            sbA.append(this.f46299a);
            sbA.append(" lifecycleImpact = ");
            sbA.append(this.f46300b);
            sbA.append(" fragment = ");
            sbA.append(this.f46301c);
            sbA.append('}');
            return sbA.toString();
        }
    }

    /* JADX INFO: compiled from: SpecialEffectsController.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46312a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f46312a = iArr;
        }
    }

    public i1(@qd.l ViewGroup container) {
        Intrinsics.p(container, "container");
        this.f46289a = container;
        this.f46290b = new ArrayList();
        this.f46291c = new ArrayList();
    }

    private final void B(List<d> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).p();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.s0(arrayList, ((d) it.next()).f());
        }
        List listA6 = CollectionsKt.a6(CollectionsKt.f6(arrayList));
        int size2 = listA6.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((b) listA6.get(i11)).g(this.f46289a);
        }
    }

    private final void C() {
        for (d dVar : this.f46290b) {
            if (dVar.i() == d.a.ADDING) {
                View viewRequireView = dVar.h().requireView();
                Intrinsics.o(viewRequireView, "fragment.requireView()");
                dVar.o(d.b.Companion.b(viewRequireView.getVisibility()), d.a.NONE);
            }
        }
    }

    private final void g(d.b bVar, d.a aVar, s0 s0Var) {
        synchronized (this.f46290b) {
            try {
                Fragment fragmentK = s0Var.k();
                Intrinsics.o(fragmentK, "fragmentStateManager.fragment");
                d dVarO = o(fragmentK);
                if (dVarO == null) {
                    if (s0Var.k().mTransitioning || s0Var.k().mRemoving) {
                        Fragment fragmentK2 = s0Var.k();
                        Intrinsics.o(fragmentK2, "fragmentStateManager.fragment");
                        dVarO = p(fragmentK2);
                    } else {
                        dVarO = null;
                    }
                }
                if (dVarO != null) {
                    dVarO.o(bVar, aVar);
                    return;
                }
                final c cVar = new c(bVar, aVar, s0Var);
                this.f46290b.add(cVar);
                cVar.a(new Runnable() { // from class: androidx.fragment.app.g1
                    @Override // java.lang.Runnable
                    public final void run() {
                        i1.h(this.f46278a, cVar);
                    }
                });
                cVar.a(new Runnable() { // from class: androidx.fragment.app.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        i1.i(this.f46284a, cVar);
                    }
                });
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(i1 this$0, c operation) {
        Intrinsics.p(this$0, "this$0");
        Intrinsics.p(operation, "$operation");
        if (this$0.f46290b.contains(operation)) {
            d.b bVarG = operation.g();
            View view = operation.h().mView;
            Intrinsics.o(view, "operation.fragment.mView");
            bVarG.b(view, this$0.f46289a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(i1 this$0, c operation) {
        Intrinsics.p(this$0, "this$0");
        Intrinsics.p(operation, "$operation");
        this$0.f46290b.remove(operation);
        this$0.f46291c.remove(operation);
    }

    private final d o(Fragment fragment) {
        Object next;
        Iterator<T> it = this.f46290b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d dVar = (d) next;
            if (Intrinsics.g(dVar.h(), fragment) && !dVar.k()) {
                break;
            }
        }
        return (d) next;
    }

    private final d p(Fragment fragment) {
        Object next;
        Iterator<T> it = this.f46291c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d dVar = (d) next;
            if (Intrinsics.g(dVar.h(), fragment) && !dVar.k()) {
                break;
            }
        }
        return (d) next;
    }

    @JvmStatic
    @qd.l
    public static final i1 u(@qd.l ViewGroup viewGroup, @qd.l FragmentManager fragmentManager) {
        return f46288g.a(viewGroup, fragmentManager);
    }

    @JvmStatic
    @qd.l
    public static final i1 v(@qd.l ViewGroup viewGroup, @qd.l j1 j1Var) {
        return f46288g.b(viewGroup, j1Var);
    }

    private final boolean w(List<d> list) {
        boolean z10;
        List<d> list2 = list;
        loop0: while (true) {
            z10 = true;
            for (d dVar : list2) {
                if (!dVar.f().isEmpty()) {
                    List<b> listF = dVar.f();
                    if (!(listF instanceof Collection) || !listF.isEmpty()) {
                        Iterator<T> it = listF.iterator();
                        while (it.hasNext()) {
                            if (!((b) it.next()).b()) {
                                break;
                            }
                        }
                    }
                }
                z10 = false;
            }
            break loop0;
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                CollectionsKt.s0(arrayList, ((d) it2.next()).f());
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final boolean x(List<d> list) {
        Iterator<T> it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            if (!((d) it.next()).h().mTransitioning) {
                z10 = false;
            }
        }
        return z10;
    }

    public final void A(@qd.l androidx.activity.m backEvent) {
        Intrinsics.p(backEvent, "backEvent");
        FragmentManager.b1(2);
        List<d> list = this.f46291c;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.s0(arrayList, ((d) it.next()).f());
        }
        List listA6 = CollectionsKt.a6(CollectionsKt.f6(arrayList));
        int size = listA6.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listA6.get(i10)).e(backEvent, this.f46289a);
        }
    }

    public final void D(boolean z10) {
        this.f46293e = z10;
    }

    public final void c(@qd.l d operation) {
        Intrinsics.p(operation, "operation");
        if (operation.j()) {
            d.b bVarG = operation.g();
            View viewRequireView = operation.h().requireView();
            Intrinsics.o(viewRequireView, "operation.fragment.requireView()");
            bVarG.b(viewRequireView, this.f46289a);
            operation.q(false);
        }
    }

    public abstract void d(@qd.l List<d> list, boolean z10);

    public void e(@qd.l List<d> operations) {
        Intrinsics.p(operations, "operations");
        List<d> list = operations;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.s0(arrayList, ((d) it.next()).f());
        }
        List listA6 = CollectionsKt.a6(CollectionsKt.f6(arrayList));
        int size = listA6.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listA6.get(i10)).d(this.f46289a);
        }
        int size2 = operations.size();
        for (int i11 = 0; i11 < size2; i11++) {
            c(operations.get(i11));
        }
        List listA62 = CollectionsKt.a6(list);
        int size3 = listA62.size();
        for (int i12 = 0; i12 < size3; i12++) {
            d dVar = (d) listA62.get(i12);
            if (dVar.f().isEmpty()) {
                dVar.d();
            }
        }
    }

    public final void f() {
        FragmentManager.b1(3);
        B(this.f46291c);
        e(this.f46291c);
    }

    public final void j(@qd.l d.b finalState, @qd.l s0 fragmentStateManager) {
        Intrinsics.p(finalState, "finalState");
        Intrinsics.p(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.b1(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        g(finalState, d.a.ADDING, fragmentStateManager);
    }

    public final void k(@qd.l s0 fragmentStateManager) {
        Intrinsics.p(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.b1(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        g(d.b.GONE, d.a.NONE, fragmentStateManager);
    }

    public final void l(@qd.l s0 fragmentStateManager) {
        Intrinsics.p(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.b1(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        g(d.b.REMOVED, d.a.REMOVING, fragmentStateManager);
    }

    public final void m(@qd.l s0 fragmentStateManager) {
        Intrinsics.p(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.b1(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        g(d.b.VISIBLE, d.a.NONE, fragmentStateManager);
    }

    public final void n() {
        boolean z10;
        if (this.f46294f) {
            return;
        }
        if (!this.f46289a.isAttachedToWindow()) {
            q();
            this.f46293e = false;
            return;
        }
        synchronized (this.f46290b) {
            try {
                List listD6 = CollectionsKt.d6(this.f46291c);
                this.f46291c.clear();
                ArrayList arrayList = (ArrayList) listD6;
                int size = arrayList.size();
                int i10 = 0;
                while (true) {
                    z10 = true;
                    if (i10 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i10);
                    i10++;
                    d dVar = (d) obj;
                    if (this.f46290b.isEmpty() || !dVar.h().mTransitioning) {
                        z10 = false;
                    }
                    dVar.t(z10);
                }
                int size2 = arrayList.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    d dVar2 = (d) obj2;
                    if (this.f46292d) {
                        if (FragmentManager.b1(2)) {
                            Objects.toString(dVar2);
                        }
                        dVar2.d();
                    } else {
                        if (FragmentManager.b1(2)) {
                            Objects.toString(dVar2);
                        }
                        dVar2.c(this.f46289a);
                    }
                    this.f46292d = false;
                    if (!dVar2.l()) {
                        this.f46291c.add(dVar2);
                    }
                }
                if (!this.f46290b.isEmpty()) {
                    C();
                    List<d> listD62 = CollectionsKt.d6(this.f46290b);
                    ArrayList arrayList2 = (ArrayList) listD62;
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    this.f46290b.clear();
                    this.f46291c.addAll(listD62);
                    FragmentManager.b1(2);
                    d(listD62, this.f46293e);
                    boolean zW = w(listD62);
                    boolean zX = x(listD62);
                    if (!zX || zW) {
                        z10 = false;
                    }
                    this.f46292d = z10;
                    FragmentManager.b1(2);
                    if (!zX) {
                        B(listD62);
                        e(listD62);
                    } else if (zW) {
                        B(listD62);
                        int size3 = arrayList2.size();
                        for (int i12 = 0; i12 < size3; i12++) {
                            c((d) arrayList2.get(i12));
                        }
                    }
                    this.f46293e = false;
                    FragmentManager.b1(2);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        FragmentManager.b1(2);
        boolean zIsAttachedToWindow = this.f46289a.isAttachedToWindow();
        synchronized (this.f46290b) {
            try {
                C();
                B(this.f46290b);
                ArrayList arrayList = (ArrayList) CollectionsKt.d6(this.f46291c);
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    ((d) obj).t(false);
                }
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    d dVar = (d) obj2;
                    if (FragmentManager.b1(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f46289a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(dVar);
                    }
                    dVar.c(this.f46289a);
                }
                ArrayList arrayList2 = (ArrayList) CollectionsKt.d6(this.f46290b);
                int size3 = arrayList2.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList2.get(i13);
                    i13++;
                    ((d) obj3).t(false);
                }
                int size4 = arrayList2.size();
                while (i10 < size4) {
                    Object obj4 = arrayList2.get(i10);
                    i10++;
                    d dVar2 = (d) obj4;
                    if (FragmentManager.b1(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Container ");
                            sb3.append(this.f46289a);
                            sb3.append(" is not attached to window. ");
                        }
                        Objects.toString(dVar2);
                    }
                    dVar2.c(this.f46289a);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        if (this.f46294f) {
            FragmentManager.b1(2);
            this.f46294f = false;
            n();
        }
    }

    @qd.m
    public final d.a s(@qd.l s0 fragmentStateManager) {
        Intrinsics.p(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentK = fragmentStateManager.k();
        Intrinsics.o(fragmentK, "fragmentStateManager.fragment");
        d dVarO = o(fragmentK);
        d.a aVarI = dVarO != null ? dVarO.i() : null;
        d dVarP = p(fragmentK);
        d.a aVarI2 = dVarP != null ? dVarP.i() : null;
        int i10 = aVarI == null ? -1 : e.f46312a[aVarI.ordinal()];
        return (i10 == -1 || i10 == 1) ? aVarI2 : aVarI;
    }

    @qd.l
    public final ViewGroup t() {
        return this.f46289a;
    }

    public final boolean y() {
        return !this.f46290b.isEmpty();
    }

    public final void z() {
        d dVarPrevious;
        synchronized (this.f46290b) {
            try {
                C();
                List<d> list = this.f46290b;
                ListIterator<d> listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        dVarPrevious = null;
                        break;
                    }
                    dVarPrevious = listIterator.previous();
                    d dVar = dVarPrevious;
                    d.b.a aVar = d.b.Companion;
                    View view = dVar.h().mView;
                    Intrinsics.o(view, "operation.fragment.mView");
                    d.b bVarA = aVar.a(view);
                    d.b bVarG = dVar.g();
                    d.b bVar = d.b.VISIBLE;
                    if (bVarG == bVar && bVarA != bVar) {
                        break;
                    }
                }
                d dVar2 = dVarPrevious;
                Fragment fragmentH = dVar2 != null ? dVar2.h() : null;
                this.f46294f = fragmentH != null ? fragmentH.isPostponed() : false;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}