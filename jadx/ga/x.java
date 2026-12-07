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
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.sand.airdroidkids.e1;
import com.sand.airdroidkids.ui.custom.StepItemPreference;

/* JADX INFO: compiled from: KidLocationPermissionConfirmDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class x implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f98126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final Guideline f98128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Guideline f98129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final Guideline f98130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final Group f98131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final ImageView f98132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final ScrollView f98133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final StepItemPreference f98134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final StepItemPreference f98135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    public final TextView f98136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public final TextView f98137l;

    private x(@o0 ConstraintLayout rootView, @o0 ConstraintLayout constraintLayout2, @o0 Guideline glEnd, @o0 Guideline glStart, @o0 Guideline glTop, @o0 Group groupLocationTips, @o0 ImageView ivPosition, @o0 ScrollView scrollView3, @o0 StepItemPreference step1, @o0 StepItemPreference step2, @o0 TextView tvMessage, @o0 TextView tvTitle) {
        this.f98126a = rootView;
        this.f98127b = constraintLayout2;
        this.f98128c = glEnd;
        this.f98129d = glStart;
        this.f98130e = glTop;
        this.f98131f = groupLocationTips;
        this.f98132g = ivPosition;
        this.f98133h = scrollView3;
        this.f98134i = step1;
        this.f98135j = step2;
        this.f98136k = tvMessage;
        this.f98137l = tvTitle;
    }

    @o0
    public static x a(@o0 View rootView) {
        StepItemPreference stepItemPreferenceA;
        StepItemPreference stepItemPreferenceA2;
        int i10 = e1.k.W3;
        ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
        if (constraintLayout != null) {
            i10 = e1.k.I7;
            Guideline guideline = (Guideline) a4.c.a(rootView, i10);
            if (guideline != null) {
                i10 = e1.k.J7;
                Guideline guideline2 = (Guideline) a4.c.a(rootView, i10);
                if (guideline2 != null) {
                    i10 = e1.k.K7;
                    Guideline guideline3 = (Guideline) a4.c.a(rootView, i10);
                    if (guideline3 != null) {
                        i10 = e1.k.Y7;
                        Group group = (Group) a4.c.a(rootView, i10);
                        if (group != null) {
                            i10 = e1.k.D9;
                            ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                            if (imageView != null) {
                                i10 = e1.k.Ch;
                                ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                                if (scrollView != null && (stepItemPreferenceA = a4.c.a(rootView, (i10 = e1.k.Ui))) != null && (stepItemPreferenceA2 = a4.c.a(rootView, (i10 = e1.k.Vi))) != null) {
                                    i10 = e1.k.lm;
                                    TextView textView = (TextView) a4.c.a(rootView, i10);
                                    if (textView != null) {
                                        i10 = e1.k.Hm;
                                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                        if (textView2 != null) {
                                            return new x((ConstraintLayout) rootView, constraintLayout, guideline, guideline2, guideline3, group, imageView, scrollView, stepItemPreferenceA, stepItemPreferenceA2, textView, textView2);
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
    public static x c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static x d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.K1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f98126a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98126a;
    }
}