package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidBindConfirmDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final Guideline f97954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final Guideline f97955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Guideline f97956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final Guideline f97957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final ImageView f97958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final b9.p f97959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final TextView f97960h;

    private k(@o0 ConstraintLayout rootView, @o0 Guideline glBottom, @o0 Guideline glEnd, @o0 Guideline glStart, @o0 Guideline glTop, @o0 ImageView imageView, @o0 b9.p llBtnPane, @o0 TextView tvMessage) {
        this.f97953a = rootView;
        this.f97954b = glBottom;
        this.f97955c = glEnd;
        this.f97956d = glStart;
        this.f97957e = glTop;
        this.f97958f = imageView;
        this.f97959g = llBtnPane;
        this.f97960h = tvMessage;
    }

    @o0
    public static k a(@o0 View rootView) {
        View viewA;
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
                        i10 = e1.k.L8;
                        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                        if (imageView != null && (viewA = a4.c.a(rootView, (i10 = e1.k.ya))) != null) {
                            b9.p pVarA = b9.p.a(viewA);
                            i10 = e1.k.lm;
                            TextView textView = (TextView) a4.c.a(rootView, i10);
                            if (textView != null) {
                                return new k((ConstraintLayout) rootView, guideline, guideline2, guideline3, guideline4, imageView, pVarA, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static k c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static k d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.t1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97953a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97953a;
    }
}