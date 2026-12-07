package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: KidEmptyContainerActionbarActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class i0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final a0 f66422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final FrameLayout f66424d;

    private i0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 a0 appBar, @androidx.annotation.o0 ConstraintLayout clRoot, @androidx.annotation.o0 FrameLayout container) {
        this.f66421a = rootView;
        this.f66422b = appBar;
        this.f66423c = clRoot;
        this.f66424d = container;
    }

    @androidx.annotation.o0
    public static i0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.g1;
        View viewA = a4.c.a(rootView, i10);
        if (viewA != null) {
            a0 a0VarA = a0.a(viewA);
            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
            int i11 = f.j.F3;
            FrameLayout frameLayout = (FrameLayout) a4.c.a(rootView, i11);
            if (frameLayout != null) {
                return new i0(constraintLayout, a0VarA, constraintLayout, frameLayout);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static i0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static i0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.j1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66421a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66421a;
    }
}