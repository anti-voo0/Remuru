package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidProgressbarDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class c0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ProgressBar f97861b;

    private c0(@o0 ConstraintLayout rootView, @o0 ProgressBar prgCheckLimitAccess) {
        this.f97860a = rootView;
        this.f97861b = prgCheckLimitAccess;
    }

    @o0
    public static c0 a(@o0 View rootView) {
        int i10 = e1.k.Vf;
        ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
        if (progressBar != null) {
            return new c0((ConstraintLayout) rootView, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static c0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static c0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.P1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97860a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97860a;
    }
}