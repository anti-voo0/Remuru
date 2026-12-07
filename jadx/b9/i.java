package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdBaseTitleCustomViewBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class i implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final Spinner f66417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66420f;

    private i(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 LinearLayout llBack, @androidx.annotation.o0 Spinner spNavigation, @androidx.annotation.o0 TextView title, @androidx.annotation.o0 ImageView tvArrow, @androidx.annotation.o0 TextView tvConfigTitle) {
        this.f66415a = rootView;
        this.f66416b = llBack;
        this.f66417c = spNavigation;
        this.f66418d = title;
        this.f66419e = tvArrow;
        this.f66420f = tvConfigTitle;
    }

    @androidx.annotation.o0
    public static i a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.Q8;
        LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
        if (linearLayout != null) {
            i10 = f.j.Nf;
            Spinner spinner = (Spinner) a4.c.a(rootView, i10);
            if (spinner != null) {
                i10 = f.j.nh;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    i10 = f.j.Sh;
                    ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                    if (imageView != null) {
                        i10 = f.j.Vh;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            return new i((LinearLayout) rootView, linearLayout, spinner, textView, imageView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static i c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static i d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.M, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66415a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66415a;
    }
}