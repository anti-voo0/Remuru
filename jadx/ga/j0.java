package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.textview.MaterialTextView;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: SplitScreenLimitOverlayBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class j0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final FrameLayout f97951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final MaterialTextView f97952b;

    private j0(@o0 FrameLayout rootView, @o0 MaterialTextView tvSplitScreenLimitMsg) {
        this.f97951a = rootView;
        this.f97952b = tvSplitScreenLimitMsg;
    }

    @o0
    public static j0 a(@o0 View rootView) {
        int i10 = e1.k.Dm;
        MaterialTextView materialTextView = (MaterialTextView) a4.c.a(rootView, i10);
        if (materialTextView != null) {
            return new j0((FrameLayout) rootView, materialTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static j0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static j0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.d4, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public FrameLayout b() {
        return this.f97951a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97951a;
    }
}