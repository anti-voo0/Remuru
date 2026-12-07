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
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidGuideMainFragmentBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class s implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f98068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final View f98069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final Button f98070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final AppCompatCheckBox f98071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final AppCompatCheckBox f98072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final View f98073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final ImageView f98074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final ScrollView f98075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final Toolbar f98076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final TextView f98077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    public final TextView f98078k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public final TextView f98079l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    public final TextView f98080m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    public final TextView f98081n;

    private s(@o0 ConstraintLayout rootView, @o0 View bottomSpace, @o0 Button btAgreePolicy, @o0 AppCompatCheckBox cbCastPolicy, @o0 AppCompatCheckBox cbPrivacyPolicy, @o0 View divider, @o0 ImageView ivLogo, @o0 ScrollView scrollView5, @o0 Toolbar toolbar, @o0 TextView tvCastPolicy, @o0 TextView tvPolicySubTitle, @o0 TextView tvPolicyTitle, @o0 TextView tvPolicyTitleMsg, @o0 TextView tvPrivacyPolicy) {
        this.f98068a = rootView;
        this.f98069b = bottomSpace;
        this.f98070c = btAgreePolicy;
        this.f98071d = cbCastPolicy;
        this.f98072e = cbPrivacyPolicy;
        this.f98073f = divider;
        this.f98074g = ivLogo;
        this.f98075h = scrollView5;
        this.f98076i = toolbar;
        this.f98077j = tvCastPolicy;
        this.f98078k = tvPolicySubTitle;
        this.f98079l = tvPolicyTitle;
        this.f98080m = tvPolicyTitleMsg;
        this.f98081n = tvPrivacyPolicy;
    }

    @o0
    public static s a(@o0 View rootView) {
        View viewA;
        int i10 = e1.k.b2;
        View viewA2 = a4.c.a(rootView, i10);
        if (viewA2 != null) {
            i10 = e1.k.h2;
            Button button = (Button) a4.c.a(rootView, i10);
            if (button != null) {
                i10 = e1.k.Y2;
                AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) a4.c.a(rootView, i10);
                if (appCompatCheckBox != null) {
                    i10 = e1.k.Z2;
                    AppCompatCheckBox appCompatCheckBox2 = (AppCompatCheckBox) a4.c.a(rootView, i10);
                    if (appCompatCheckBox2 != null && (viewA = a4.c.a(rootView, (i10 = e1.k.U4))) != null) {
                        i10 = e1.k.x9;
                        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                        if (imageView != null) {
                            i10 = e1.k.Eh;
                            ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                            if (scrollView != null) {
                                i10 = e1.k.jk;
                                Toolbar toolbar = (Toolbar) a4.c.a(rootView, i10);
                                if (toolbar != null) {
                                    i10 = e1.k.pl;
                                    TextView textView = (TextView) a4.c.a(rootView, i10);
                                    if (textView != null) {
                                        i10 = e1.k.wm;
                                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                        if (textView2 != null) {
                                            i10 = e1.k.xm;
                                            TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                            if (textView3 != null) {
                                                i10 = e1.k.ym;
                                                TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                                if (textView4 != null) {
                                                    i10 = e1.k.zm;
                                                    TextView textView5 = (TextView) a4.c.a(rootView, i10);
                                                    if (textView5 != null) {
                                                        return new s((ConstraintLayout) rootView, viewA2, button, appCompatCheckBox, appCompatCheckBox2, viewA, imageView, scrollView, toolbar, textView, textView2, textView3, textView4, textView5);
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
    public static s c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static s d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.F1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f98068a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98068a;
    }
}