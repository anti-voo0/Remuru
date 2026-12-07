package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: MoreTriBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class m0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66475h;

    private m0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 TextView adSettingSubTitle, @androidx.annotation.o0 TextView adSettingSummary, @androidx.annotation.o0 TextView adSettingTitle, @androidx.annotation.o0 ConstraintLayout clRoot, @androidx.annotation.o0 View divider, @androidx.annotation.o0 ImageView more, @androidx.annotation.o0 ImageView photoIcon) {
        this.f66468a = rootView;
        this.f66469b = adSettingSubTitle;
        this.f66470c = adSettingSummary;
        this.f66471d = adSettingTitle;
        this.f66472e = clRoot;
        this.f66473f = divider;
        this.f66474g = more;
        this.f66475h = photoIcon;
    }

    @androidx.annotation.o0
    public static m0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.I0;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            i10 = f.j.J0;
            TextView textView2 = (TextView) a4.c.a(rootView, i10);
            if (textView2 != null) {
                i10 = f.j.K0;
                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                if (textView3 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                    i10 = f.j.x4;
                    View viewA = a4.c.a(rootView, i10);
                    if (viewA != null) {
                        i10 = f.j.S9;
                        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                        if (imageView != null) {
                            i10 = f.j.Yb;
                            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
                            if (imageView2 != null) {
                                return new m0(constraintLayout, textView, textView2, textView3, constraintLayout, viewA, imageView, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static m0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static m0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.O1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66468a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66468a;
    }
}