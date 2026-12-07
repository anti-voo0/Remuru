package o5;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.d0;
import androidx.annotation.o0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ExpandableWidgetHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final View f114527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f114528b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @d0
    private int f114529c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public c(b bVar) {
        this.f114527a = (View) bVar;
    }

    private void a() {
        ViewParent parent = this.f114527a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m(this.f114527a);
        }
    }

    @d0
    public int b() {
        return this.f114529c;
    }

    public boolean c() {
        return this.f114528b;
    }

    public void d(@o0 Bundle bundle) {
        this.f114528b = bundle.getBoolean("expanded", false);
        this.f114529c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f114528b) {
            a();
        }
    }

    @o0
    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f114528b);
        bundle.putInt("expandedComponentIdHint", this.f114529c);
        return bundle;
    }

    public boolean f(boolean z10) {
        if (this.f114528b == z10) {
            return false;
        }
        this.f114528b = z10;
        a();
        return true;
    }

    public void g(@d0 int i10) {
        this.f114529c = i10;
    }
}