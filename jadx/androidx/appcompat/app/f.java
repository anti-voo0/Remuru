package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.AttributeSet;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.appcompat.app.a;
import androidx.appcompat.app.f;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j2;
import androidx.collection.e0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AppCompatDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f1751a = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1755e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final int f1756f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final int f1757g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1758h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1759i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1760j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1761k = -100;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1770t = 108;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1771u = 109;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f1772v = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f1752b = "AppCompatDelegate";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f1754d = "androidx.appcompat.app.AppLocalesMetadataHolderService";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static d f1753c = new d(new e());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f1762l = -100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static androidx.core.os.p f1763m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static androidx.core.os.p f1764n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Boolean f1765o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f1766p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final androidx.collection.d<WeakReference<f>> f1767q = new androidx.collection.d<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f1768r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Object f1769s = new Object();

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    @x0(24)
    static class a {
        private a() {
        }

        @androidx.annotation.u
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    @x0(33)
    static class b {
        private b() {
        }

        @androidx.annotation.u
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @androidx.annotation.u
        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class d implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f1773a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Queue<Runnable> f1774b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f1775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Runnable f1776d;

        d(Executor executor) {
            this.f1775c = executor;
        }

        public static /* synthetic */ void a(d dVar, Runnable runnable) {
            dVar.getClass();
            try {
                runnable.run();
            } finally {
                dVar.b();
            }
        }

        protected void b() {
            synchronized (this.f1773a) {
                try {
                    Runnable runnablePoll = this.f1774b.poll();
                    this.f1776d = runnablePoll;
                    if (runnablePoll != null) {
                        this.f1775c.execute(runnablePoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f1773a) {
                try {
                    this.f1774b.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.d.a(this.f1777a, runnable);
                        }
                    });
                    if (this.f1776d == null) {
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    static class e implements Executor {
        e() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    f() {
    }

    @q0
    static androidx.core.os.p A() {
        return f1763m;
    }

    @q0
    static androidx.core.os.p B() {
        return f1764n;
    }

    static boolean G(Context context) {
        if (f1765o == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.a(context).metaData;
                if (bundle != null) {
                    f1765o = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f1765o = Boolean.FALSE;
            }
        }
        return f1765o.booleanValue();
    }

    public static boolean H() {
        return j2.b();
    }

    static void R(@o0 f fVar) {
        synchronized (f1768r) {
            S(fVar);
        }
    }

    private static void S(@o0 f fVar) {
        synchronized (f1768r) {
            try {
                Iterator<WeakReference<f>> it = f1767q.iterator();
                while (true) {
                    e0 e0Var = (e0) it;
                    if (e0Var.hasNext()) {
                        f fVar2 = (f) ((WeakReference) e0Var.next()).get();
                        if (fVar2 == fVar || fVar2 == null) {
                            e0Var.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m1
    static void U() {
        f1763m = null;
        f1764n = null;
    }

    public static void V(@o0 androidx.core.os.p pVar) {
        Objects.requireNonNull(pVar);
        if (Build.VERSION.SDK_INT >= 33) {
            Object objY = y();
            if (objY != null) {
                b.b(objY, a.a(pVar.m()));
                return;
            }
            return;
        }
        if (pVar.equals(f1763m)) {
            return;
        }
        synchronized (f1768r) {
            f1763m = pVar;
            j();
        }
    }

    public static void W(boolean z10) {
        j2.c(z10);
    }

    public static void a0(int i10) {
        if ((i10 == -1 || i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) && f1762l != i10) {
            f1762l = i10;
            i();
        }
    }

    public static /* synthetic */ void c(Context context) {
        j0(context);
        f1766p = true;
    }

    @m1
    static void c0(boolean z10) {
        f1765o = Boolean.valueOf(z10);
    }

    static void e(@o0 f fVar) {
        synchronized (f1768r) {
            S(fVar);
            f1767q.add(new WeakReference<>(fVar));
        }
    }

    private static void i() {
        synchronized (f1768r) {
            try {
                Iterator<WeakReference<f>> it = f1767q.iterator();
                while (true) {
                    e0 e0Var = (e0) it;
                    if (e0Var.hasNext()) {
                        f fVar = (f) ((WeakReference) e0Var.next()).get();
                        if (fVar != null) {
                            fVar.h();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void j() {
        Iterator<WeakReference<f>> it = f1767q.iterator();
        while (true) {
            e0 e0Var = (e0) it;
            if (!e0Var.hasNext()) {
                return;
            }
            f fVar = (f) ((WeakReference) e0Var.next()).get();
            if (fVar != null) {
                fVar.g();
            }
        }
    }

    static void j0(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (t().j()) {
                    String strB = androidx.core.app.l.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void k0(final Context context) {
        if (G(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f1766p) {
                    return;
                }
                f1753c.execute(new Runnable() { // from class: androidx.appcompat.app.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.c(context);
                    }
                });
                return;
            }
            synchronized (f1769s) {
                try {
                    androidx.core.os.p pVar = f1763m;
                    if (pVar == null) {
                        if (f1764n == null) {
                            f1764n = androidx.core.os.p.c(androidx.core.app.l.b(context));
                        }
                        if (f1764n.j()) {
                        } else {
                            f1763m = f1764n;
                        }
                    } else if (!pVar.equals(f1764n)) {
                        androidx.core.os.p pVar2 = f1763m;
                        f1764n = pVar2;
                        androidx.core.app.l.a(context, pVar2.m());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @o0
    public static f n(@o0 Activity activity, @q0 androidx.appcompat.app.c cVar) {
        return new AppCompatDelegateImpl(activity, cVar);
    }

    @o0
    public static f o(@o0 Dialog dialog, @q0 androidx.appcompat.app.c cVar) {
        return new AppCompatDelegateImpl(dialog, cVar);
    }

    @o0
    public static f p(@o0 Context context, @o0 Activity activity, @q0 androidx.appcompat.app.c cVar) {
        return new AppCompatDelegateImpl(context, activity, cVar);
    }

    @o0
    public static f q(@o0 Context context, @o0 Window window, @q0 androidx.appcompat.app.c cVar) {
        return new AppCompatDelegateImpl(context, window, cVar);
    }

    @androidx.annotation.d
    @o0
    public static androidx.core.os.p t() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objY = y();
            if (objY != null) {
                return androidx.core.os.p.o(b.a(objY));
            }
        } else {
            androidx.core.os.p pVar = f1763m;
            if (pVar != null) {
                return pVar;
            }
        }
        return androidx.core.os.p.g();
    }

    public static int v() {
        return f1762l;
    }

    @x0(33)
    static Object y() {
        Context contextU;
        Iterator<WeakReference<f>> it = f1767q.iterator();
        while (true) {
            e0 e0Var = (e0) it;
            if (!e0Var.hasNext()) {
                return null;
            }
            f fVar = (f) ((WeakReference) e0Var.next()).get();
            if (fVar != null && (contextU = fVar.u()) != null) {
                return contextU.getSystemService("locale");
            }
        }
    }

    @q0
    public abstract ActionBar C();

    public abstract boolean D(int i10);

    public abstract void E();

    public abstract void F();

    public abstract boolean I();

    public abstract void J(Configuration configuration);

    public abstract void K(Bundle bundle);

    public abstract void L();

    public abstract void M(Bundle bundle);

    public abstract void N();

    public abstract void O(Bundle bundle);

    public abstract void P();

    public abstract void Q();

    public abstract boolean T(int i10);

    public abstract void X(@j0 int i10);

    public abstract void Y(View view);

    public abstract void Z(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void b0(boolean z10);

    public abstract void d0(int i10);

    @androidx.annotation.i
    @x0(33)
    public void e0(@q0 OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void f(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void f0(@q0 Toolbar toolbar);

    boolean g() {
        return false;
    }

    public void g0(@h1 int i10) {
    }

    public abstract boolean h();

    public abstract void h0(@q0 CharSequence charSequence);

    @q0
    public abstract androidx.appcompat.view.b i0(@o0 b.a aVar);

    void k(final Context context) {
        f1753c.execute(new Runnable() { // from class: androidx.appcompat.app.e
            @Override // java.lang.Runnable
            public final void run() {
                f.k0(context);
            }
        });
    }

    @Deprecated
    public void l(Context context) {
    }

    @androidx.annotation.i
    @o0
    public Context m(@o0 Context context) {
        return context;
    }

    public abstract View r(@q0 View view, String str, @o0 Context context, @o0 AttributeSet attributeSet);

    @q0
    public abstract <T extends View> T s(@d0 int i10);

    @q0
    public Context u() {
        return null;
    }

    @q0
    public abstract a.b w();

    public int x() {
        return -100;
    }

    public abstract MenuInflater z();
}