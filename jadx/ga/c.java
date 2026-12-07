package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: AdBasePermissionPerferenceBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class c implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final View f97847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final ToggleButton f97848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ToggleButton f97849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ImageView f97850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final ImageView f97851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final ImageView f97852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final ImageView f97853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final LinearLayout f97854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final RelativeLayout f97855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final RelativeLayout f97856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    public final TextView f97857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public final TextView f97858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    public final TextView f97859m;

    private c(@o0 View rootView, @q0 ToggleButton btShowGuide, @o0 ToggleButton btSwitch, @o0 ImageView ivArrow, @o0 ImageView ivDivider, @o0 ImageView ivIcon, @o0 ImageView ivWarning, @o0 LinearLayout llContainer, @o0 RelativeLayout rlButton, @o0 RelativeLayout rlContain, @o0 TextView tvDescription, @o0 TextView tvMore, @o0 TextView tvTitle) {
        this.f97847a = rootView;
        this.f97848b = btShowGuide;
        this.f97849c = btSwitch;
        this.f97850d = ivArrow;
        this.f97851e = ivDivider;
        this.f97852f = ivIcon;
        this.f97853g = ivWarning;
        this.f97854h = llContainer;
        this.f97855i = rlButton;
        this.f97856j = rlContain;
        this.f97857k = tvDescription;
        this.f97858l = tvMore;
        this.f97859m = tvTitle;
    }

    @o0
    public static c a(@o0 View rootView) {
        ToggleButton toggleButton = (ToggleButton) a4.c.a(rootView, e1.k.A2);
        int i10 = e1.k.C2;
        ToggleButton toggleButton2 = (ToggleButton) a4.c.a(rootView, i10);
        if (toggleButton2 != null) {
            i10 = e1.k.h9;
            ImageView imageView = (ImageView) a4.c.a(rootView, i10);
            if (imageView != null) {
                i10 = e1.k.m9;
                ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
                if (imageView2 != null) {
                    i10 = e1.k.t9;
                    ImageView imageView3 = (ImageView) a4.c.a(rootView, i10);
                    if (imageView3 != null) {
                        i10 = e1.k.L9;
                        ImageView imageView4 = (ImageView) a4.c.a(rootView, i10);
                        if (imageView4 != null) {
                            i10 = e1.k.za;
                            LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
                            if (linearLayout != null) {
                                i10 = e1.k.Xg;
                                RelativeLayout relativeLayout = (RelativeLayout) a4.c.a(rootView, i10);
                                if (relativeLayout != null) {
                                    i10 = e1.k.Zg;
                                    RelativeLayout relativeLayout2 = (RelativeLayout) a4.c.a(rootView, i10);
                                    if (relativeLayout2 != null) {
                                        i10 = e1.k.Cl;
                                        TextView textView = (TextView) a4.c.a(rootView, i10);
                                        if (textView != null) {
                                            i10 = e1.k.qm;
                                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                            if (textView2 != null) {
                                                i10 = e1.k.Hm;
                                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                                if (textView3 != null) {
                                                    return new c(rootView, toggleButton, toggleButton2, imageView, imageView2, imageView3, imageView4, linearLayout, relativeLayout, relativeLayout2, textView, textView2, textView3);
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
    public static c b(@o0 LayoutInflater inflater, @o0 ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(e1.n.N, parent);
        return a(parent);
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97847a;
    }
}