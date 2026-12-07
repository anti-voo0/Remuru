package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdSettingsToggleV3Binding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class w implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final RelativeLayout f66581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final RelativeLayout f66582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    public final RelativeLayout f66583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.o0
    public final ToggleButton f66586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66587n;

    private w(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 ImageView imageMore, @androidx.annotation.o0 ImageView ivDot, @androidx.annotation.o0 ImageView ivIcon, @androidx.annotation.o0 TextView ivMore, @androidx.annotation.o0 ImageView ivPass, @androidx.annotation.o0 ImageView ivWarning, @androidx.annotation.o0 RelativeLayout rlDot, @androidx.annotation.o0 RelativeLayout rlTitle, @androidx.annotation.o0 RelativeLayout rlToggle, @androidx.annotation.o0 TextView summary, @androidx.annotation.o0 TextView title, @androidx.annotation.o0 ToggleButton toggle, @androidx.annotation.o0 TextView tvGoSetting) {
        this.f66574a = rootView;
        this.f66575b = imageMore;
        this.f66576c = ivDot;
        this.f66577d = ivIcon;
        this.f66578e = ivMore;
        this.f66579f = ivPass;
        this.f66580g = ivWarning;
        this.f66581h = rlDot;
        this.f66582i = rlTitle;
        this.f66583j = rlToggle;
        this.f66584k = summary;
        this.f66585l = title;
        this.f66586m = toggle;
        this.f66587n = tvGoSetting;
    }

    @androidx.annotation.o0
    public static w a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.K7;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = f.j.l8;
            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
            if (imageView2 != null) {
                i10 = f.j.m8;
                ImageView imageView3 = (ImageView) a4.c.a(rootView, i10);
                if (imageView3 != null) {
                    i10 = f.j.n8;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = f.j.o8;
                        ImageView imageView4 = (ImageView) a4.c.a(rootView, i10);
                        if (imageView4 != null) {
                            i10 = f.j.q8;
                            ImageView imageView5 = (ImageView) a4.c.a(rootView, i10);
                            if (imageView5 != null) {
                                i10 = f.j.Ge;
                                RelativeLayout relativeLayout = (RelativeLayout) a4.c.a(rootView, i10);
                                if (relativeLayout != null) {
                                    i10 = f.j.He;
                                    RelativeLayout relativeLayout2 = (RelativeLayout) a4.c.a(rootView, i10);
                                    if (relativeLayout2 != null) {
                                        i10 = f.j.Ie;
                                        RelativeLayout relativeLayout3 = (RelativeLayout) a4.c.a(rootView, i10);
                                        if (relativeLayout3 != null) {
                                            i10 = f.j.qg;
                                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                            if (textView2 != null) {
                                                i10 = f.j.nh;
                                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                                if (textView3 != null) {
                                                    i10 = f.j.rh;
                                                    ToggleButton toggleButton = (ToggleButton) a4.c.a(rootView, i10);
                                                    if (toggleButton != null) {
                                                        i10 = f.j.hi;
                                                        TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                                        if (textView4 != null) {
                                                            return new w((LinearLayout) rootView, imageView, imageView2, imageView3, textView, imageView4, imageView5, relativeLayout, relativeLayout2, relativeLayout3, textView2, textView3, toggleButton, textView4);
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
    public static w c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static w d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.a0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66574a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66574a;
    }
}