package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: ProgressBarDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class n0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ProgressBar f66489b;

    private n0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 ProgressBar pbDialog) {
        this.f66488a = rootView;
        this.f66489b = pbDialog;
    }

    @androidx.annotation.o0
    public static n0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.Sb;
        ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
        if (progressBar != null) {
            return new n0((ConstraintLayout) rootView, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static n0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static n0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.k3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66488a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66488a;
    }
}