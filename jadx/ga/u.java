package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidHideNotifyActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class u implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f98091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final Button f98092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Guideline f98094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final ImageView f98095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final i0 f98096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final ScrollView f98097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final TextView f98098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final TextView f98099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final TextView f98100j;

    private u(@o0 ConstraintLayout rootView, @o0 Button btHide, @o0 ConstraintLayout clRoot, @o0 Guideline guidelineTop, @o0 ImageView ivHideNotify, @o0 i0 llNotifyPref, @o0 ScrollView scrollView4, @o0 TextView tvHideNotifyMsg, @o0 TextView tvHideNotifyTitle, @o0 TextView tvSkip) {
        this.f98091a = rootView;
        this.f98092b = btHide;
        this.f98093c = clRoot;
        this.f98094d = guidelineTop;
        this.f98095e = ivHideNotify;
        this.f98096f = llNotifyPref;
        this.f98097g = scrollView4;
        this.f98098h = tvHideNotifyMsg;
        this.f98099i = tvHideNotifyTitle;
        this.f98100j = tvSkip;
    }

    @o0
    public static u a(@o0 View rootView) {
        View viewA;
        int i10 = e1.k.v2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
            i10 = e1.k.p8;
            Guideline guideline = (Guideline) a4.c.a(rootView, i10);
            if (guideline != null) {
                i10 = e1.k.s9;
                ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                if (imageView != null && (viewA = a4.c.a(rootView, (i10 = e1.k.Ga))) != null) {
                    i0 i0VarA = i0.a(viewA);
                    i10 = e1.k.Dh;
                    ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                    if (scrollView != null) {
                        i10 = e1.k.Vl;
                        TextView textView = (TextView) a4.c.a(rootView, i10);
                        if (textView != null) {
                            i10 = e1.k.Wl;
                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                            if (textView2 != null) {
                                i10 = e1.k.Bm;
                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                if (textView3 != null) {
                                    return new u(constraintLayout, button, constraintLayout, guideline, imageView, i0VarA, scrollView, textView, textView2, textView3);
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
    public static u c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static u d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.H1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f98091a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98091a;
    }
}