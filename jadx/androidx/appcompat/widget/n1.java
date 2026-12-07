package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.d;
import d.a;

/* JADX INFO: compiled from: ShareActionProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class n1 extends androidx.core.view.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f2935k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f2936l = "share_history.xml";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f2938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Context f2939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f2940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f2941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d.f f2942j;

    /* JADX INFO: compiled from: ShareActionProvider.java */
    public interface a {
        boolean a(n1 n1Var, Intent intent);
    }

    /* JADX INFO: compiled from: ShareActionProvider.java */
    private class b implements d.f {
        b() {
        }

        @Override // androidx.appcompat.widget.d.f
        public boolean a(d dVar, Intent intent) {
            n1 n1Var = n1.this;
            a aVar = n1Var.f2941i;
            if (aVar == null) {
                return false;
            }
            aVar.a(n1Var, intent);
            return false;
        }
    }

    /* JADX INFO: compiled from: ShareActionProvider.java */
    private class c implements MenuItem.OnMenuItemClickListener {
        c() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            n1 n1Var = n1.this;
            Intent intentB = d.d(n1Var.f2939g, n1Var.f2940h).b(menuItem.getItemId());
            if (intentB == null) {
                return true;
            }
            String action = intentB.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                n1.this.r(intentB);
            }
            n1.this.f2939g.startActivity(intentB);
            return true;
        }
    }

    public n1(Context context) {
        super(context);
        this.f2937e = 4;
        this.f2938f = new c();
        this.f2940h = "share_history.xml";
        this.f2939g = context;
    }

    private void n() {
        if (this.f2941i == null) {
            return;
        }
        if (this.f2942j == null) {
            this.f2942j = new b();
        }
        d.d(this.f2939g, this.f2940h).u(this.f2942j);
    }

    @Override // androidx.core.view.b
    public View d() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f2939g, null);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.a(d.d(this.f2939g, this.f2940h));
        }
        TypedValue typedValue = new TypedValue();
        this.f2939g.getTheme().resolveAttribute(a.b.A, typedValue, true);
        activityChooserView.h(e.a.b(this.f2939g, typedValue.resourceId));
        activityChooserView.f2298j = this;
        activityChooserView.f(a.k.f95920z);
        activityChooserView.g(a.k.f95919y);
        return activityChooserView;
    }

    @Override // androidx.core.view.b
    public void g(SubMenu subMenu) {
        subMenu.clear();
        d dVarD = d.d(this.f2939g, this.f2940h);
        PackageManager packageManager = this.f2939g.getPackageManager();
        int iF = dVarD.f();
        int iMin = Math.min(iF, this.f2937e);
        for (int i10 = 0; i10 < iMin; i10++) {
            ResolveInfo resolveInfoE = dVarD.e(i10);
            subMenu.add(0, i10, i10, resolveInfoE.loadLabel(packageManager)).setIcon(resolveInfoE.loadIcon(packageManager)).setOnMenuItemClickListener(this.f2938f);
        }
        if (iMin < iF) {
            SubMenu subMenuAddSubMenu = subMenu.addSubMenu(0, iMin, iMin, this.f2939g.getString(a.k.f95899e));
            for (int i11 = 0; i11 < iF; i11++) {
                ResolveInfo resolveInfoE2 = dVarD.e(i11);
                subMenuAddSubMenu.add(0, i11, i11, resolveInfoE2.loadLabel(packageManager)).setIcon(resolveInfoE2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f2938f);
            }
        }
    }

    public void o(a aVar) {
        this.f2941i = aVar;
        n();
    }

    public void p(String str) {
        this.f2940h = str;
        n();
    }

    public void q(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                r(intent);
            }
        }
        d.d(this.f2939g, this.f2940h).t(intent);
    }

    void r(Intent intent) {
        intent.addFlags(134742016);
    }
}