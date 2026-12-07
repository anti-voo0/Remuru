package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0018J/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013J\u001d\u0010 \u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b \u0010\u0013J\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0013J\u001d\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b!\u0010\u0013J%\u0010#\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0018J\u001d\u0010$\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0013J\u001d\u0010%\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0013J\u001d\u0010&\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010*¨\u0006,"}, d2 = {"Landroidx/fragment/app/d0;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "Landroidx/fragment/app/FragmentManager$n;", "cb", "", "recursive", "", "o", "(Landroidx/fragment/app/FragmentManager$n;Z)V", "p", "(Landroidx/fragment/app/FragmentManager$n;)V", "Landroidx/fragment/app/Fragment;", "f", "onlyRecursive", "g", "(Landroidx/fragment/app/Fragment;Z)V", "b", "Landroid/os/Bundle;", "savedInstanceState", "h", "(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V", "c", "a", "Landroid/view/View;", "v", "m", "(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V", "k", "i", "l", "outState", "j", "n", "d", "e", "Landroidx/fragment/app/FragmentManager;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/fragment/app/d0$a;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "lifecycleCallbacks", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final FragmentManager f46199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final CopyOnWriteArrayList<a> f46200b;

    /* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/d0$a;", "", "Landroidx/fragment/app/FragmentManager$n;", "callback", "", "recursive", "<init>", "(Landroidx/fragment/app/FragmentManager$n;Z)V", "a", "Landroidx/fragment/app/FragmentManager$n;", "()Landroidx/fragment/app/FragmentManager$n;", "b", "Z", "()Z", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final FragmentManager.n f46201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f46202b;

        public a(@qd.l FragmentManager.n callback, boolean z10) {
            Intrinsics.p(callback, "callback");
            this.f46201a = callback;
            this.f46202b = z10;
        }

        @qd.l
        public final FragmentManager.n a() {
            return this.f46201a;
        }

        public final boolean b() {
            return this.f46202b;
        }
    }

    public d0(@qd.l FragmentManager fragmentManager) {
        Intrinsics.p(fragmentManager, "fragmentManager");
        this.f46199a = fragmentManager;
        this.f46200b = new CopyOnWriteArrayList<>();
    }

    public final void a(@qd.l Fragment f10, @qd.m Bundle bundle, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().a(f10, bundle, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void b(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        this.f46199a.O0().f();
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().b(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void c(@qd.l Fragment f10, @qd.m Bundle bundle, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().c(f10, bundle, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void d(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().d(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void e(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().e(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void f(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().f(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void g(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        this.f46199a.O0().f();
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().g(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void h(@qd.l Fragment f10, @qd.m Bundle bundle, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().h(f10, bundle, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void i(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().i(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void j(@qd.l Fragment f10, @qd.l Bundle outState, boolean z10) {
        Intrinsics.p(f10, "f");
        Intrinsics.p(outState, "outState");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().j(f10, outState, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void k(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().k(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void l(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().l(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void m(@qd.l Fragment f10, @qd.l View v10, @qd.m Bundle bundle, boolean z10) {
        Intrinsics.p(f10, "f");
        Intrinsics.p(v10, "v");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().m(f10, v10, bundle, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().m(this.f46199a, f10, v10, bundle);
            }
        }
    }

    public final void n(@qd.l Fragment f10, boolean z10) {
        Intrinsics.p(f10, "f");
        Fragment fragmentR0 = this.f46199a.R0();
        if (fragmentR0 != null) {
            FragmentManager parentFragmentManager = fragmentR0.getParentFragmentManager();
            Intrinsics.o(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.Q0().n(f10, true);
        }
        for (a aVar : this.f46200b) {
            if (!z10 || aVar.b()) {
                aVar.a().getClass();
            }
        }
    }

    public final void o(@qd.l FragmentManager.n cb2, boolean z10) {
        Intrinsics.p(cb2, "cb");
        this.f46200b.add(new a(cb2, z10));
    }

    public final void p(@qd.l FragmentManager.n cb2) {
        Intrinsics.p(cb2, "cb");
        synchronized (this.f46200b) {
            try {
                int size = this.f46200b.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        break;
                    }
                    if (this.f46200b.get(i10).a() == cb2) {
                        this.f46200b.remove(i10);
                        break;
                    }
                    i10++;
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}