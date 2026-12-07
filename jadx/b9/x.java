package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.base.SandWebView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdUpdateBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class x implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final CardView f66588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final ScrollView f66593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final ProgressBar f66594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final CardView f66595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.o0
    public final SandWebView f66600m;

    private x(@androidx.annotation.o0 CardView rootView, @androidx.annotation.o0 Button btNegative, @androidx.annotation.o0 Button btPositive, @androidx.annotation.o0 ImageView ivHeader, @androidx.annotation.o0 ConstraintLayout llBtnPane, @androidx.annotation.o0 ScrollView nestedScrollView, @androidx.annotation.o0 ProgressBar pbProgress, @androidx.annotation.o0 CardView rootCardView, @androidx.annotation.o0 TextView topSubTitleBar, @androidx.annotation.o0 TextView topTitleBar, @androidx.annotation.o0 View vHeaderBottomPadding, @androidx.annotation.o0 View vHeaderTopPadding, @androidx.annotation.o0 SandWebView webView) {
        this.f66588a = rootView;
        this.f66589b = btNegative;
        this.f66590c = btPositive;
        this.f66591d = ivHeader;
        this.f66592e = llBtnPane;
        this.f66593f = nestedScrollView;
        this.f66594g = pbProgress;
        this.f66595h = rootCardView;
        this.f66596i = topSubTitleBar;
        this.f66597j = topTitleBar;
        this.f66598k = vHeaderBottomPadding;
        this.f66599l = vHeaderTopPadding;
        this.f66600m = webView;
    }

    @androidx.annotation.o0
    public static x a(@androidx.annotation.o0 View rootView) {
        View viewA;
        View viewA2;
        SandWebView sandWebViewA;
        int i10 = f.j.s2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            i10 = f.j.t2;
            Button button2 = (Button) a4.c.a(rootView, i10);
            if (button2 != null) {
                i10 = f.j.d8;
                ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                if (imageView != null) {
                    i10 = f.j.R8;
                    ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
                    if (constraintLayout != null) {
                        i10 = f.j.Ja;
                        ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                        if (scrollView != null) {
                            i10 = f.j.Tb;
                            ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
                            if (progressBar != null) {
                                CardView cardView = (CardView) rootView;
                                i10 = f.j.wh;
                                TextView textView = (TextView) a4.c.a(rootView, i10);
                                if (textView != null) {
                                    i10 = f.j.xh;
                                    TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                    if (textView2 != null && (viewA = a4.c.a(rootView, (i10 = f.j.Ti))) != null && (viewA2 = a4.c.a(rootView, (i10 = f.j.Ui))) != null && (sandWebViewA = a4.c.a(rootView, (i10 = f.j.Dj))) != null) {
                                        return new x(cardView, button, button2, imageView, constraintLayout, scrollView, progressBar, cardView, textView, textView2, viewA, viewA2, sandWebViewA);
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

    @androidx.annotation.o0
    public static x c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static x d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.b0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public CardView b() {
        return this.f66588a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66588a;
    }
}