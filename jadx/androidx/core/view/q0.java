package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.d0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MenuHostHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f44184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<t0> f44185b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<t0, a> f44186c = new HashMap();

    /* JADX INFO: compiled from: MenuHostHelper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.d0 f44187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.j0 f44188b;

        a(androidx.lifecycle.d0 d0Var, androidx.lifecycle.j0 j0Var) {
            this.f44187a = d0Var;
            this.f44188b = j0Var;
            d0Var.c(j0Var);
        }

        void a() {
            this.f44187a.g(this.f44188b);
            this.f44188b = null;
        }
    }

    public q0(Runnable runnable) {
        this.f44184a = runnable;
    }

    public static void a(q0 q0Var, d0.b bVar, t0 t0Var, androidx.lifecycle.o0 o0Var, d0.a aVar) {
        q0Var.getClass();
        if (aVar == d0.a.g(bVar)) {
            q0Var.c(t0Var);
            return;
        }
        if (aVar == d0.a.ON_DESTROY) {
            q0Var.j(t0Var);
        } else if (aVar == d0.a.Companion.a(bVar)) {
            q0Var.f44185b.remove(t0Var);
            q0Var.f44184a.run();
        }
    }

    public static /* synthetic */ void b(q0 q0Var, t0 t0Var, androidx.lifecycle.o0 o0Var, d0.a aVar) {
        q0Var.getClass();
        if (aVar == d0.a.ON_DESTROY) {
            q0Var.j(t0Var);
        }
    }

    public void c(t0 t0Var) {
        this.f44185b.add(t0Var);
        this.f44184a.run();
    }

    public void d(final t0 t0Var, androidx.lifecycle.o0 o0Var) {
        c(t0Var);
        androidx.lifecycle.d0 lifecycle = o0Var.getLifecycle();
        a aVarRemove = this.f44186c.remove(t0Var);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f44186c.put(t0Var, new a(lifecycle, new androidx.lifecycle.j0() { // from class: androidx.core.view.p0
            @Override // androidx.lifecycle.j0
            public final void k(androidx.lifecycle.o0 o0Var2, d0.a aVar) {
                q0.b(this.f44181a, t0Var, o0Var2, aVar);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void e(final t0 t0Var, androidx.lifecycle.o0 o0Var, final d0.b bVar) {
        androidx.lifecycle.d0 lifecycle = o0Var.getLifecycle();
        a aVarRemove = this.f44186c.remove(t0Var);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f44186c.put(t0Var, new a(lifecycle, new androidx.lifecycle.j0() { // from class: androidx.core.view.o0
            @Override // androidx.lifecycle.j0
            public final void k(androidx.lifecycle.o0 o0Var2, d0.a aVar) {
                q0.a(this.f44124a, bVar, t0Var, o0Var2, aVar);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator<t0> it = this.f44185b.iterator();
        while (it.hasNext()) {
            it.next().a(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator<t0> it = this.f44185b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator<t0> it = this.f44185b.iterator();
        while (it.hasNext()) {
            if (it.next().d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator<t0> it = this.f44185b.iterator();
        while (it.hasNext()) {
            it.next().c(menu);
        }
    }

    public void j(t0 t0Var) {
        this.f44185b.remove(t0Var);
        a aVarRemove = this.f44186c.remove(t0Var);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f44184a.run();
    }
}