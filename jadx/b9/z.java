package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AppBarBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class z implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final AppBarLayout f66609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Toolbar f66610b;

    private z(@androidx.annotation.o0 AppBarLayout rootView, @androidx.annotation.o0 Toolbar toolbar) {
        this.f66609a = rootView;
        this.f66610b = toolbar;
    }

    @androidx.annotation.o0
    public static z a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.sh;
        Toolbar toolbar = (Toolbar) a4.c.a(rootView, i10);
        if (toolbar != null) {
            return new z((AppBarLayout) rootView, toolbar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static z c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static z d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.d0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public AppBarLayout b() {
        return this.f66609a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66609a;
    }
}