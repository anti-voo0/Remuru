package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: SinglePreferenceBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class i0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ToggleButton f97941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final TextView f97942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f97943e;

    private i0(@o0 ConstraintLayout rootView, @o0 ImageView ivPermissionIcon, @o0 ToggleButton toggle, @o0 TextView tvPermissionCategorySummary, @o0 TextView tvPermissionCategoryTitle) {
        this.f97939a = rootView;
        this.f97940b = ivPermissionIcon;
        this.f97941c = toggle;
        this.f97942d = tvPermissionCategorySummary;
        this.f97943e = tvPermissionCategoryTitle;
    }

    @o0
    public static i0 a(@o0 View rootView) {
        int i10 = e1.k.C9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.ik;
            ToggleButton toggleButton = (ToggleButton) a4.c.a(rootView, i10);
            if (toggleButton != null) {
                i10 = e1.k.um;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    i10 = e1.k.vm;
                    TextView textView2 = (TextView) a4.c.a(rootView, i10);
                    if (textView2 != null) {
                        return new i0((ConstraintLayout) rootView, imageView, toggleButton, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static i0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static i0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.a4, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97939a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97939a;
    }
}