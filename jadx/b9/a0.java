package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AppBarNoTitleBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class a0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final AppBarLayout f66353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final Toolbar f66355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66356d;

    private a0(@androidx.annotation.o0 AppBarLayout rootView, @androidx.annotation.o0 View divider, @androidx.annotation.o0 Toolbar toolbar, @androidx.annotation.o0 TextView tvCenterTitle) {
        this.f66353a = rootView;
        this.f66354b = divider;
        this.f66355c = toolbar;
        this.f66356d = tvCenterTitle;
    }

    @androidx.annotation.o0
    public static a0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.x4;
        View viewA = a4.c.a(rootView, i10);
        if (viewA != null) {
            i10 = f.j.sh;
            Toolbar toolbar = (Toolbar) a4.c.a(rootView, i10);
            if (toolbar != null) {
                i10 = f.j.Uh;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    return new a0((AppBarLayout) rootView, viewA, toolbar, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static a0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static a0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.e0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public AppBarLayout b() {
        return this.f66353a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66353a;
    }
}