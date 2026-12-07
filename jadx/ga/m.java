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

/* JADX INFO: compiled from: KidBindGuideDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class m implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ImageView f97969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ImageView f97970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f97971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final TextView f97972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97973g;

    private m(@o0 ConstraintLayout rootView, @o0 ImageView ivDownloadParentsQrcode, @o0 ImageView ivGuideClose, @o0 ImageView ivInfo, @o0 TextView tvGuideInfo1, @o0 TextView tvGuideInfo2, @o0 TextView tvGuideTitle) {
        this.f97967a = rootView;
        this.f97968b = ivDownloadParentsQrcode;
        this.f97969c = ivGuideClose;
        this.f97970d = ivInfo;
        this.f97971e = tvGuideInfo1;
        this.f97972f = tvGuideInfo2;
        this.f97973g = tvGuideTitle;
    }

    @o0
    public static m a(@o0 View rootView) {
        int i10 = e1.k.n9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.p9;
            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
            if (imageView2 != null) {
                i10 = e1.k.u9;
                ImageView imageView3 = (ImageView) a4.c.a(rootView, i10);
                if (imageView3 != null) {
                    i10 = e1.k.Ol;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = e1.k.Pl;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            i10 = e1.k.Ql;
                            TextView textView3 = (TextView) a4.c.a(rootView, i10);
                            if (textView3 != null) {
                                return new m((ConstraintLayout) rootView, imageView, imageView2, imageView3, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static m c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static m d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.v1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97967a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97967a;
    }
}