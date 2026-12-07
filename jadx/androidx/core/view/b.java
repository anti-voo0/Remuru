package androidx.core.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.c1;

/* JADX INFO: compiled from: ActionProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f43852d = "ActionProvider(support)";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f43853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f43854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0368b f43855c;

    /* JADX INFO: compiled from: ActionProvider.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionProvider.java */
    public interface InterfaceC0368b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(Context context) {
        this.f43853a = context;
    }

    public Context a() {
        return this.f43853a;
    }

    public boolean b() {
        return this instanceof androidx.appcompat.widget.n1;
    }

    public boolean c() {
        return true;
    }

    public abstract View d();

    public View e(MenuItem menuItem) {
        return d();
    }

    public boolean f() {
        return false;
    }

    public void g(SubMenu subMenu) {
    }

    public boolean h() {
        return false;
    }

    public void i() {
        if (this.f43855c == null || !h()) {
            return;
        }
        this.f43855c.onActionProviderVisibilityChanged(c());
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void j() {
        this.f43855c = null;
        this.f43854b = null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void k(a aVar) {
        this.f43854b = aVar;
    }

    public void l(InterfaceC0368b interfaceC0368b) {
        this.f43855c = interfaceC0368b;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void m(boolean z10) {
        a aVar = this.f43854b;
        if (aVar != null) {
            aVar.a(z10);
        }
    }
}