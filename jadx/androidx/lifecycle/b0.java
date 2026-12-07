package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.d0;
import androidx.savedstate.j;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacySavedStateHandleController.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/lifecycle/b0;", "", "<init>", "()V", "Landroidx/savedstate/j;", "registry", "Landroidx/lifecycle/d0;", "lifecycle", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/o1;", "b", "(Landroidx/savedstate/j;Landroidx/lifecycle/d0;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/o1;", "Landroidx/lifecycle/g2;", "viewModel", "", "a", "(Landroidx/lifecycle/g2;Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V", "c", "(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V", "Ljava/lang/String;", "TAG_SAVED_STATE_HANDLE_CONTROLLER", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f46592b = "androidx.lifecycle.savedstate.vm.tag";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b0 f46591a = new b0();

    /* JADX INFO: compiled from: LegacySavedStateHandleController.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/b0$a;", "Landroidx/savedstate/j$a;", "<init>", "()V", "Landroidx/savedstate/m;", "owner", "", "a", "(Landroidx/savedstate/m;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a {
        @Override // androidx.savedstate.j.a
        public void a(@qd.l androidx.savedstate.m owner) {
            Intrinsics.p(owner, "owner");
            if (!(owner instanceof o2)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            n2 viewModelStore = ((o2) owner).getViewModelStore();
            androidx.savedstate.j savedStateRegistry = owner.getSavedStateRegistry();
            Iterator it = ((HashSet) viewModelStore.c()).iterator();
            while (it.hasNext()) {
                g2 g2VarB = viewModelStore.b((String) it.next());
                if (g2VarB != null) {
                    b0.a(g2VarB, savedStateRegistry, owner.getLifecycle());
                }
            }
            if (((HashSet) viewModelStore.c()).isEmpty()) {
                return;
            }
            savedStateRegistry.e(a.class);
        }
    }

    /* JADX INFO: compiled from: LegacySavedStateHandleController.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/b0$b", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0 f46593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.savedstate.j f46594b;

        b(d0 d0Var, androidx.savedstate.j jVar) {
            this.f46593a = d0Var;
            this.f46594b = jVar;
        }

        @Override // androidx.lifecycle.j0
        public void k(o0 source, d0.a event) {
            Intrinsics.p(source, "source");
            Intrinsics.p(event, "event");
            if (event == d0.a.ON_START) {
                this.f46593a.g(this);
                this.f46594b.e(a.class);
            }
        }
    }

    private b0() {
    }

    @JvmStatic
    public static final void a(@qd.l g2 viewModel, @qd.l androidx.savedstate.j registry, @qd.l d0 lifecycle) {
        Intrinsics.p(viewModel, "viewModel");
        Intrinsics.p(registry, "registry");
        Intrinsics.p(lifecycle, "lifecycle");
        o1 o1Var = (o1) viewModel.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (o1Var == null || o1Var.c()) {
            return;
        }
        o1Var.a(registry, lifecycle);
        f46591a.c(registry, lifecycle);
    }

    @JvmStatic
    @qd.l
    public static final o1 b(@qd.l androidx.savedstate.j registry, @qd.l d0 lifecycle, @qd.m String str, @qd.m Bundle bundle) {
        Intrinsics.p(registry, "registry");
        Intrinsics.p(lifecycle, "lifecycle");
        Intrinsics.m(str);
        o1 o1Var = new o1(str, m1.f46876c.a(registry.a(str), bundle));
        o1Var.a(registry, lifecycle);
        f46591a.c(registry, lifecycle);
        return o1Var;
    }

    private final void c(androidx.savedstate.j jVar, d0 d0Var) {
        d0.b bVarD = d0Var.d();
        if (bVarD == d0.b.INITIALIZED || bVarD.c(d0.b.STARTED)) {
            jVar.e(a.class);
        } else {
            d0Var.c(new b(d0Var, jVar));
        }
    }
}