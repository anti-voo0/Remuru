package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidAccessibilityPermissionNotWorkingDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class h implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final LottieAnimationView f97920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ScrollView f97921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f97922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final TextView f97923f;

    private h(@o0 ConstraintLayout rootView, @o0 ImageView ivClose, @o0 LottieAnimationView lottieAccessibilityAnimation, @o0 ScrollView scrollView2, @o0 TextView tvMessage, @o0 TextView tvTitle) {
        this.f97918a = rootView;
        this.f97919b = ivClose;
        this.f97920c = lottieAccessibilityAnimation;
        this.f97921d = scrollView2;
        this.f97922e = tvMessage;
        this.f97923f = tvTitle;
    }

    @o0
    public static h a(@o0 View rootView) {
        int i10 = e1.k.l9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.Na;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) a4.c.a(rootView, i10);
            if (lottieAnimationView != null) {
                i10 = e1.k.Bh;
                ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                if (scrollView != null) {
                    i10 = e1.k.lm;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = e1.k.Hm;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            return new h((ConstraintLayout) rootView, imageView, lottieAnimationView, scrollView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static h c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static h d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.p1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97918a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97918a;
    }
}