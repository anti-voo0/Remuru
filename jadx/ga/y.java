package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidMenuPopupwindowBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class y implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final LinearLayout f98138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f98139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ImageView f98140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ImageView f98141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final ImageView f98142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98146i;

    private y(@o0 LinearLayout rootView, @o0 ImageView ivAbout, @o0 ImageView ivFeedback, @o0 ImageView ivLogout, @o0 ImageView ivdo, @o0 ConstraintLayout llAbout, @o0 ConstraintLayout llFeedback, @o0 ConstraintLayout llLogout, @o0 ConstraintLayout lldo) {
        this.f98138a = rootView;
        this.f98139b = ivAbout;
        this.f98140c = ivFeedback;
        this.f98141d = ivLogout;
        this.f98142e = ivdo;
        this.f98143f = llAbout;
        this.f98144g = llFeedback;
        this.f98145h = llLogout;
        this.f98146i = lldo;
    }

    @o0
    public static y a(@o0 View rootView) {
        int i10 = e1.k.e9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.o9;
            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
            if (imageView2 != null) {
                i10 = e1.k.y9;
                ImageView imageView3 = (ImageView) a4.c.a(rootView, i10);
                if (imageView3 != null) {
                    i10 = e1.k.V9;
                    ImageView imageView4 = (ImageView) a4.c.a(rootView, i10);
                    if (imageView4 != null) {
                        i10 = e1.k.va;
                        ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
                        if (constraintLayout != null) {
                            i10 = e1.k.Ba;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) a4.c.a(rootView, i10);
                            if (constraintLayout2 != null) {
                                i10 = e1.k.Fa;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) a4.c.a(rootView, i10);
                                if (constraintLayout3 != null) {
                                    i10 = e1.k.Ia;
                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) a4.c.a(rootView, i10);
                                    if (constraintLayout4 != null) {
                                        return new y((LinearLayout) rootView, imageView, imageView2, imageView3, imageView4, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static y c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static y d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.L1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public LinearLayout b() {
        return this.f98138a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98138a;
    }
}