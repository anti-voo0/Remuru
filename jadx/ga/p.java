package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;
import com.sand.airdroidkids.ui.base.views.BindCodeInputPreference;

/* JADX INFO: compiled from: KidGuideBindFragmentBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class p implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ScrollView f97993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final Button f97994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ConstraintLayout f97995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ConstraintLayout f97996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final BindCodeInputPreference f97997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final BindCodeInputPreference f97998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final BindCodeInputPreference f97999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final EditText f98000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final ImageView f98001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final ScrollView f98002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    public final Toolbar f98003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public final TextView f98004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    public final TextView f98005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    public final TextView f98006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @o0
    public final TextView f98007o;

    private p(@o0 ScrollView rootView, @o0 Button btBind, @o0 ConstraintLayout clBindCode, @o0 ConstraintLayout clGuideBind, @o0 BindCodeInputPreference etCodePart1, @o0 BindCodeInputPreference etCodePart2, @o0 BindCodeInputPreference etCodePart3, @o0 EditText etNotShown, @o0 ImageView ivLogo, @o0 ScrollView svGuideBind, @o0 Toolbar toolbar, @o0 TextView tvBindGuide, @o0 TextView tvBindResult, @o0 TextView tvContent, @o0 TextView tvTitle) {
        this.f97993a = rootView;
        this.f97994b = btBind;
        this.f97995c = clBindCode;
        this.f97996d = clGuideBind;
        this.f97997e = etCodePart1;
        this.f97998f = etCodePart2;
        this.f97999g = etCodePart3;
        this.f98000h = etNotShown;
        this.f98001i = ivLogo;
        this.f98002j = svGuideBind;
        this.f98003k = toolbar;
        this.f98004l = tvBindGuide;
        this.f98005m = tvBindResult;
        this.f98006n = tvContent;
        this.f98007o = tvTitle;
    }

    @o0
    public static p a(@o0 View rootView) {
        BindCodeInputPreference bindCodeInputPreferenceA;
        BindCodeInputPreference bindCodeInputPreferenceA2;
        BindCodeInputPreference bindCodeInputPreferenceA3;
        int i10 = e1.k.i2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            i10 = e1.k.t3;
            ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
            if (constraintLayout != null) {
                i10 = e1.k.v3;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) a4.c.a(rootView, i10);
                if (constraintLayout2 != null && (bindCodeInputPreferenceA = a4.c.a(rootView, (i10 = e1.k.H5))) != null && (bindCodeInputPreferenceA2 = a4.c.a(rootView, (i10 = e1.k.I5))) != null && (bindCodeInputPreferenceA3 = a4.c.a(rootView, (i10 = e1.k.J5))) != null) {
                    i10 = e1.k.O5;
                    EditText editText = (EditText) a4.c.a(rootView, i10);
                    if (editText != null) {
                        i10 = e1.k.x9;
                        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                        if (imageView != null) {
                            ScrollView scrollView = (ScrollView) rootView;
                            i10 = e1.k.jk;
                            Toolbar toolbar = (Toolbar) a4.c.a(rootView, i10);
                            if (toolbar != null) {
                                i10 = e1.k.ml;
                                TextView textView = (TextView) a4.c.a(rootView, i10);
                                if (textView != null) {
                                    i10 = e1.k.nl;
                                    TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                    if (textView2 != null) {
                                        i10 = e1.k.vl;
                                        TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                        if (textView3 != null) {
                                            i10 = e1.k.Hm;
                                            TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                            if (textView4 != null) {
                                                return new p(scrollView, button, constraintLayout, constraintLayout2, bindCodeInputPreferenceA, bindCodeInputPreferenceA2, bindCodeInputPreferenceA3, editText, imageView, scrollView, toolbar, textView, textView2, textView3, textView4);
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
    public static p c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static p d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.C1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ScrollView b() {
        return this.f97993a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97993a;
    }
}