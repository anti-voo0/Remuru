package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.sand.airdroidkid.common.f;
import com.sand.airdroidkid.common.ui.settings.views.TogglePreferenceV2;

/* JADX INFO: compiled from: KidFeedbackActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ScrollView f66433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final ScrollView f66436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final EditText f66439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final EditText f66440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final Guideline f66441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    public final Guideline f66442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    public final RelativeLayout f66443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.o0
    public final RelativeLayout f66444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.o0
    public final RecyclerView f66445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.o0
    public final Toolbar f66446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.o0
    public final TogglePreferenceV2 f66447o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66448p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66449q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66450r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66451s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66452t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66453u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66454v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66455w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66456x;

    private k0(@androidx.annotation.o0 ScrollView rootView, @androidx.annotation.o0 Button btSubmit, @androidx.annotation.o0 ConstraintLayout clFeedbackContent, @androidx.annotation.o0 ScrollView clRoot, @androidx.annotation.o0 View deviceDivider, @androidx.annotation.o0 ConstraintLayout deviceSelector, @androidx.annotation.o0 EditText etFeedbackContent, @androidx.annotation.o0 EditText etMail, @androidx.annotation.o0 Guideline guidelineEnd, @androidx.annotation.o0 Guideline guidelineStart, @androidx.annotation.o0 RelativeLayout relativeLayout2, @androidx.annotation.o0 RelativeLayout rlMail, @androidx.annotation.o0 RecyclerView rvAddPic, @androidx.annotation.o0 Toolbar toolbar, @androidx.annotation.o0 TogglePreferenceV2 tpPushService, @androidx.annotation.o0 TextView tvAddPicTip, @androidx.annotation.o0 TextView tvDeviceOption, @androidx.annotation.o0 TextView tvDeviceTitle, @androidx.annotation.o0 TextView tvFeedbackOption, @androidx.annotation.o0 TextView tvFeedbackTitle, @androidx.annotation.o0 TextView tvMail, @androidx.annotation.o0 View view2, @androidx.annotation.o0 View view3, @androidx.annotation.o0 View view4) {
        this.f66433a = rootView;
        this.f66434b = btSubmit;
        this.f66435c = clFeedbackContent;
        this.f66436d = clRoot;
        this.f66437e = deviceDivider;
        this.f66438f = deviceSelector;
        this.f66439g = etFeedbackContent;
        this.f66440h = etMail;
        this.f66441i = guidelineEnd;
        this.f66442j = guidelineStart;
        this.f66443k = relativeLayout2;
        this.f66444l = rlMail;
        this.f66445m = rvAddPic;
        this.f66446n = toolbar;
        this.f66447o = tpPushService;
        this.f66448p = tvAddPicTip;
        this.f66449q = tvDeviceOption;
        this.f66450r = tvDeviceTitle;
        this.f66451s = tvFeedbackOption;
        this.f66452t = tvFeedbackTitle;
        this.f66453u = tvMail;
        this.f66454v = view2;
        this.f66455w = view3;
        this.f66456x = view4;
    }

    @androidx.annotation.o0
    public static k0 a(@androidx.annotation.o0 View rootView) {
        TogglePreferenceV2 togglePreferenceV2A;
        View viewA;
        View viewA2;
        View viewA3;
        int i10 = f.j.v2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            i10 = f.j.d3;
            ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
            if (constraintLayout != null) {
                ScrollView scrollView = (ScrollView) rootView;
                i10 = f.j.m4;
                View viewA4 = a4.c.a(rootView, i10);
                if (viewA4 != null) {
                    i10 = f.j.n4;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) a4.c.a(rootView, i10);
                    if (constraintLayout2 != null) {
                        i10 = f.j.g5;
                        EditText editText = (EditText) a4.c.a(rootView, i10);
                        if (editText != null) {
                            i10 = f.j.j5;
                            EditText editText2 = (EditText) a4.c.a(rootView, i10);
                            if (editText2 != null) {
                                i10 = f.j.n7;
                                Guideline guideline = (Guideline) a4.c.a(rootView, i10);
                                if (guideline != null) {
                                    i10 = f.j.o7;
                                    Guideline guideline2 = (Guideline) a4.c.a(rootView, i10);
                                    if (guideline2 != null) {
                                        i10 = f.j.Yd;
                                        RelativeLayout relativeLayout = (RelativeLayout) a4.c.a(rootView, i10);
                                        if (relativeLayout != null) {
                                            i10 = f.j.Ee;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) a4.c.a(rootView, i10);
                                            if (relativeLayout2 != null) {
                                                i10 = f.j.Pe;
                                                RecyclerView recyclerView = (RecyclerView) a4.c.a(rootView, i10);
                                                if (recyclerView != null) {
                                                    i10 = f.j.sh;
                                                    Toolbar toolbar = (Toolbar) a4.c.a(rootView, i10);
                                                    if (toolbar != null && (togglePreferenceV2A = a4.c.a(rootView, (i10 = f.j.Bh))) != null) {
                                                        i10 = f.j.Rh;
                                                        TextView textView = (TextView) a4.c.a(rootView, i10);
                                                        if (textView != null) {
                                                            i10 = f.j.ai;
                                                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                                            if (textView2 != null) {
                                                                i10 = f.j.bi;
                                                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                                                if (textView3 != null) {
                                                                    i10 = f.j.fi;
                                                                    TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = f.j.gi;
                                                                        TextView textView5 = (TextView) a4.c.a(rootView, i10);
                                                                        if (textView5 != null) {
                                                                            i10 = f.j.ti;
                                                                            TextView textView6 = (TextView) a4.c.a(rootView, i10);
                                                                            if (textView6 != null && (viewA = a4.c.a(rootView, (i10 = f.j.bj))) != null && (viewA2 = a4.c.a(rootView, (i10 = f.j.cj))) != null && (viewA3 = a4.c.a(rootView, (i10 = f.j.dj))) != null) {
                                                                                return new k0(scrollView, button, constraintLayout, scrollView, viewA4, constraintLayout2, editText, editText2, guideline, guideline2, relativeLayout, relativeLayout2, recyclerView, toolbar, togglePreferenceV2A, textView, textView2, textView3, textView4, textView5, textView6, viewA, viewA2, viewA3);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static k0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static k0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.l1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ScrollView b() {
        return this.f66433a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66433a;
    }
}