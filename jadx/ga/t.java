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

/* JADX INFO: compiled from: KidHideIconActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class t implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f98082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final Button f98083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Guideline f98085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final ImageView f98086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final ScrollView f98087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f98088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final TextView f98089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final TextView f98090i;

    private t(@o0 ConstraintLayout rootView, @o0 Button btHide, @o0 ConstraintLayout clRoot, @o0 Guideline guidelineTop, @o0 ImageView imageView2, @o0 ScrollView scrollViewHideIcon, @o0 TextView textView3, @o0 TextView tvHideIconMsg, @o0 TextView tvSkip) {
        this.f98082a = rootView;
        this.f98083b = btHide;
        this.f98084c = clRoot;
        this.f98085d = guidelineTop;
        this.f98086e = imageView2;
        this.f98087f = scrollViewHideIcon;
        this.f98088g = textView3;
        this.f98089h = tvHideIconMsg;
        this.f98090i = tvSkip;
    }

    @o0
    public static t a(@o0 View rootView) {
        int i10 = e1.k.v2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
            i10 = e1.k.p8;
            Guideline guideline = (Guideline) a4.c.a(rootView, i10);
            if (guideline != null) {
                i10 = e1.k.M8;
                ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                if (imageView != null) {
                    i10 = e1.k.Fh;
                    ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                    if (scrollView != null) {
                        i10 = e1.k.Qj;
                        TextView textView = (TextView) a4.c.a(rootView, i10);
                        if (textView != null) {
                            i10 = e1.k.Ul;
                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                            if (textView2 != null) {
                                i10 = e1.k.Bm;
                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                if (textView3 != null) {
                                    return new t(constraintLayout, button, constraintLayout, guideline, imageView, scrollView, textView, textView2, textView3);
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
    public static t c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static t d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.G1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f98082a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98082a;
    }
}