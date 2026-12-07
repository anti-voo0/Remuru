package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidUninstallConfirmDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class h0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final Guideline f97925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final Guideline f97926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Guideline f97927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final Guideline f97928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final TextView f97929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97930g;

    private h0(@o0 ConstraintLayout rootView, @o0 Guideline glBottom, @o0 Guideline glEnd, @o0 Guideline glStart, @o0 Guideline glTop, @o0 TextView tvMessage, @o0 TextView tvTitle) {
        this.f97924a = rootView;
        this.f97925b = glBottom;
        this.f97926c = glEnd;
        this.f97927d = glStart;
        this.f97928e = glTop;
        this.f97929f = tvMessage;
        this.f97930g = tvTitle;
    }

    @o0
    public static h0 a(@o0 View rootView) {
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
                        i10 = e1.k.lm;
                        TextView textView = (TextView) a4.c.a(rootView, i10);
                        if (textView != null) {
                            i10 = e1.k.Hm;
                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                            if (textView2 != null) {
                                return new h0((ConstraintLayout) rootView, guideline, guideline2, guideline3, guideline4, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static h0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static h0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.U1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97924a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97924a;
    }
}