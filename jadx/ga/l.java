package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidBindGuideDailog2Binding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class l implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final m f97965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ImageView f97966c;

    private l(@o0 ConstraintLayout rootView, @o0 m include2, @o0 ImageView ivGuideLogo) {
        this.f97964a = rootView;
        this.f97965b = include2;
        this.f97966c = ivGuideLogo;
    }

    @o0
    public static l a(@o0 View rootView) {
        int i10 = e1.k.T8;
        View viewA = a4.c.a(rootView, i10);
        if (viewA != null) {
            m mVarA = m.a(viewA);
            int i11 = e1.k.q9;
            ImageView imageView = (ImageView) a4.c.a(rootView, i11);
            if (imageView != null) {
                return new l((ConstraintLayout) rootView, mVarA, imageView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static l c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static l d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.u1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97964a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97964a;
    }
}