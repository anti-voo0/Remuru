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
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidAccessibilityPermissionDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class g implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ImageView f97906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ScrollView f97907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f97908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final TextView f97909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97910g;

    private g(@o0 ConstraintLayout rootView, @o0 ImageView ivAlertImgNoTitleDlg, @o0 ImageView ivClose, @o0 ScrollView scrollView2, @o0 TextView tvFocusModeEnableTitle, @o0 TextView tvMessage, @o0 TextView tvTitle) {
        this.f97904a = rootView;
        this.f97905b = ivAlertImgNoTitleDlg;
        this.f97906c = ivClose;
        this.f97907d = scrollView2;
        this.f97908e = tvFocusModeEnableTitle;
        this.f97909f = tvMessage;
        this.f97910g = tvTitle;
    }

    @o0
    public static g a(@o0 View rootView) {
        int i10 = e1.k.g9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.l9;
            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
            if (imageView2 != null) {
                i10 = e1.k.Bh;
                ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                if (scrollView != null) {
                    i10 = e1.k.Kl;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = e1.k.lm;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            i10 = e1.k.Hm;
                            TextView textView3 = (TextView) a4.c.a(rootView, i10);
                            if (textView3 != null) {
                                return new g((ConstraintLayout) rootView, imageView, imageView2, scrollView, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static g c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static g d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.o1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97904a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97904a;
    }
}