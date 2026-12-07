package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidGuideCheckingFragmentBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class q implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ScrollView f98008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final Guideline f98009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final Guideline f98010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Guideline f98011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final Guideline f98012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final Group f98013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final ImageView f98014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final LottieAnimationView f98015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final TextView f98016i;

    private q(@o0 ScrollView rootView, @o0 Guideline glBottom, @o0 Guideline glEnd, @o0 Guideline glStart, @o0 Guideline glTop, @o0 Group group, @o0 ImageView ivLogo, @o0 LottieAnimationView lavChecking, @o0 TextView tvTitle) {
        this.f98008a = rootView;
        this.f98009b = glBottom;
        this.f98010c = glEnd;
        this.f98011d = glStart;
        this.f98012e = glTop;
        this.f98013f = group;
        this.f98014g = ivLogo;
        this.f98015h = lavChecking;
        this.f98016i = tvTitle;
    }

    @o0
    public static q a(@o0 View rootView) {
        int i10 = e1.k.H7;
        Guideline guideline = (Guideline) a4.c.a(rootView, i10);
        if (guideline != null) {
            i10 = e1.k.I7;
            Guideline guideline2 = (Guideline) a4.c.a(rootView, i10);
            if (guideline2 != null) {
                i10 = e1.k.J7;
                Guideline guideline3 = (Guideline) a4.c.a(rootView, i10);
                if (guideline3 != null) {
                    i10 = e1.k.K7;
                    Guideline guideline4 = (Guideline) a4.c.a(rootView, i10);
                    if (guideline4 != null) {
                        i10 = e1.k.U7;
                        Group group = (Group) a4.c.a(rootView, i10);
                        if (group != null) {
                            i10 = e1.k.x9;
                            ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                            if (imageView != null) {
                                i10 = e1.k.aa;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) a4.c.a(rootView, i10);
                                if (lottieAnimationView != null) {
                                    i10 = e1.k.Hm;
                                    TextView textView = (TextView) a4.c.a(rootView, i10);
                                    if (textView != null) {
                                        return new q((ScrollView) rootView, guideline, guideline2, guideline3, guideline4, group, imageView, lottieAnimationView, textView);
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
    public static q c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static q d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.D1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ScrollView b() {
        return this.f98008a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98008a;
    }
}