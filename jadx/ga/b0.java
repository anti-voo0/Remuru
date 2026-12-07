package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidPinCodeWarningDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final RelativeLayout f97842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f97844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final TextView f97845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f97846e;

    private b0(@o0 RelativeLayout rootView, @o0 ImageView ivLogo, @o0 TextView tvOK, @o0 TextView tvWarningMessage1, @o0 TextView tvWarningTitle) {
        this.f97842a = rootView;
        this.f97843b = ivLogo;
        this.f97844c = tvOK;
        this.f97845d = tvWarningMessage1;
        this.f97846e = tvWarningTitle;
    }

    @o0
    public static b0 a(@o0 View rootView) {
        int i10 = e1.k.x9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.sm;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                i10 = e1.k.Nm;
                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                if (textView2 != null) {
                    i10 = e1.k.Om;
                    TextView textView3 = (TextView) a4.c.a(rootView, i10);
                    if (textView3 != null) {
                        return new b0((RelativeLayout) rootView, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static b0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static b0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.O1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public RelativeLayout b() {
        return this.f97842a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97842a;
    }
}