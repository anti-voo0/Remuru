package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: KidEmptyContainerActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class j0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final FrameLayout f66430c;

    private j0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 ConstraintLayout clRoot, @androidx.annotation.o0 FrameLayout container) {
        this.f66428a = rootView;
        this.f66429b = clRoot;
        this.f66430c = container;
    }

    @androidx.annotation.o0
    public static j0 a(@androidx.annotation.o0 View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i10 = f.j.F3;
        FrameLayout frameLayout = (FrameLayout) a4.c.a(rootView, i10);
        if (frameLayout != null) {
            return new j0(constraintLayout, constraintLayout, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static j0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static j0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.k1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66428a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66428a;
    }
}