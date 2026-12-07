package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: AdUpBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class e implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97871a;

    private e(@o0 ConstraintLayout rootView) {
        this.f97871a = rootView;
    }

    @o0
    public static e a(@o0 View rootView) {
        if (rootView != null) {
            return new e((ConstraintLayout) rootView);
        }
        throw new NullPointerException("rootView");
    }

    @o0
    public static e c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static e d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.f0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97871a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97871a;
    }
}