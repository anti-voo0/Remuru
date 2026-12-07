package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidRemovePermissionDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class d0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ImageView f97868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final TextView f97869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f97870e;

    private d0(@o0 ConstraintLayout rootView, @o0 ImageView ivAlertImgNoTitleDlg, @o0 ImageView ivGuideClose, @o0 TextView tvMessage, @o0 TextView tvTitle) {
        this.f97866a = rootView;
        this.f97867b = ivAlertImgNoTitleDlg;
        this.f97868c = ivGuideClose;
        this.f97869d = tvMessage;
        this.f97870e = tvTitle;
    }

    @o0
    public static d0 a(@o0 View rootView) {
        int i10 = e1.k.g9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.p9;
            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
            if (imageView2 != null) {
                i10 = e1.k.lm;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    i10 = e1.k.Hm;
                    TextView textView2 = (TextView) a4.c.a(rootView, i10);
                    if (textView2 != null) {
                        return new d0((ConstraintLayout) rootView, imageView, imageView2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static d0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static d0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.Q1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97866a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97866a;
    }
}