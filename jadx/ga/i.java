package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidBindBrowserActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class i implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ConstraintLayout f97932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final Group f97933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ImageView f97934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final CircularProgressIndicator f97935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final TextView f97936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final MaterialButton f97938h;

    private i(@o0 ConstraintLayout rootView, @o0 ConstraintLayout clRoot, @o0 Group groupBindBrowserView, @o0 ImageView ivBindBrowser, @o0 CircularProgressIndicator pbLoading, @o0 TextView tvBindBrowserInfo, @o0 TextView tvCancel, @o0 MaterialButton tvOK) {
        this.f97931a = rootView;
        this.f97932b = clRoot;
        this.f97933c = groupBindBrowserView;
        this.f97934d = ivBindBrowser;
        this.f97935e = pbLoading;
        this.f97936f = tvBindBrowserInfo;
        this.f97937g = tvCancel;
        this.f97938h = tvOK;
    }

    @o0
    public static i a(@o0 View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i10 = e1.k.V7;
        Group group = (Group) a4.c.a(rootView, i10);
        if (group != null) {
            i10 = e1.k.j9;
            ImageView imageView = (ImageView) a4.c.a(rootView, i10);
            if (imageView != null) {
                i10 = e1.k.Yd;
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) a4.c.a(rootView, i10);
                if (circularProgressIndicator != null) {
                    i10 = e1.k.ll;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = e1.k.ol;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            i10 = e1.k.sm;
                            MaterialButton materialButton = (MaterialButton) a4.c.a(rootView, i10);
                            if (materialButton != null) {
                                return new i(constraintLayout, constraintLayout, group, imageView, circularProgressIndicator, textView, textView2, materialButton);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static i c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static i d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.r1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97931a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97931a;
    }
}