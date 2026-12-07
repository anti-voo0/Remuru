package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidLimitAppActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class w implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final NestedScrollView f98107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ComposeView f98110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final ImageView f98111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final ImageView f98112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final ImageView f98113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final ImageView f98114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final ProgressBar f98115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final NestedScrollView f98116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    public final TextView f98117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public final TextView f98118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    public final TextView f98119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    public final TextView f98120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @o0
    public final TextView f98121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @o0
    public final TextView f98122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    public final View f98123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    public final View f98124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @o0
    public final View f98125s;

    private w(@o0 NestedScrollView rootView, @o0 ConstraintLayout clAskRequestRoot, @o0 ConstraintLayout clHintLayout, @o0 ComposeView composeView, @o0 ImageView ivLimitPhoto, @o0 ImageView ivSuccessIcon, @o0 ImageView ivTabletBackgroundLeft, @o0 ImageView ivTabletBackgroundRight, @o0 ProgressBar pbLoading, @o0 NestedScrollView scrollViewRoot, @o0 TextView tvCancel, @o0 TextView tvDebugLimitAppName, @o0 TextView tvHintMessage, @o0 TextView tvMessage, @o0 TextView tvOK, @o0 TextView tvUsePinCode, @o0 View viewBackgroundBottom, @o0 View viewBackgroundTop, @o0 View viewCircleBackground) {
        this.f98107a = rootView;
        this.f98108b = clAskRequestRoot;
        this.f98109c = clHintLayout;
        this.f98110d = composeView;
        this.f98111e = ivLimitPhoto;
        this.f98112f = ivSuccessIcon;
        this.f98113g = ivTabletBackgroundLeft;
        this.f98114h = ivTabletBackgroundRight;
        this.f98115i = pbLoading;
        this.f98116j = scrollViewRoot;
        this.f98117k = tvCancel;
        this.f98118l = tvDebugLimitAppName;
        this.f98119m = tvHintMessage;
        this.f98120n = tvMessage;
        this.f98121o = tvOK;
        this.f98122p = tvUsePinCode;
        this.f98123q = viewBackgroundBottom;
        this.f98124r = viewBackgroundTop;
        this.f98125s = viewCircleBackground;
    }

    @o0
    public static w a(@o0 View rootView) {
        View viewA;
        View viewA2;
        View viewA3;
        int i10 = e1.k.s3;
        ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
        if (constraintLayout != null) {
            i10 = e1.k.w3;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) a4.c.a(rootView, i10);
            if (constraintLayout2 != null) {
                i10 = e1.k.P3;
                ComposeView composeView = (ComposeView) a4.c.a(rootView, i10);
                if (composeView != null) {
                    i10 = e1.k.w9;
                    ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                    if (imageView != null) {
                        i10 = e1.k.H9;
                        ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
                        if (imageView2 != null) {
                            i10 = e1.k.I9;
                            ImageView imageView3 = (ImageView) a4.c.a(rootView, i10);
                            if (imageView3 != null) {
                                i10 = e1.k.J9;
                                ImageView imageView4 = (ImageView) a4.c.a(rootView, i10);
                                if (imageView4 != null) {
                                    i10 = e1.k.Yd;
                                    ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
                                    if (progressBar != null) {
                                        NestedScrollView nestedScrollView = (NestedScrollView) rootView;
                                        i10 = e1.k.ol;
                                        TextView textView = (TextView) a4.c.a(rootView, i10);
                                        if (textView != null) {
                                            i10 = e1.k.Al;
                                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                            if (textView2 != null) {
                                                i10 = e1.k.Yl;
                                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                                if (textView3 != null) {
                                                    i10 = e1.k.lm;
                                                    TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                                    if (textView4 != null) {
                                                        i10 = e1.k.sm;
                                                        TextView textView5 = (TextView) a4.c.a(rootView, i10);
                                                        if (textView5 != null) {
                                                            i10 = e1.k.Lm;
                                                            TextView textView6 = (TextView) a4.c.a(rootView, i10);
                                                            if (textView6 != null && (viewA = a4.c.a(rootView, (i10 = e1.k.An))) != null && (viewA2 = a4.c.a(rootView, (i10 = e1.k.Bn))) != null && (viewA3 = a4.c.a(rootView, (i10 = e1.k.Cn))) != null) {
                                                                return new w(nestedScrollView, constraintLayout, constraintLayout2, composeView, imageView, imageView2, imageView3, imageView4, progressBar, nestedScrollView, textView, textView2, textView3, textView4, textView5, textView6, viewA, viewA2, viewA3);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
    public static w c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static w d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.J1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public NestedScrollView b() {
        return this.f98107a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98107a;
    }
}