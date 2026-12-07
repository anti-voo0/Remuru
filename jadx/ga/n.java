package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidBindProcessCompleteActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class n implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final Button f97975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final ConstraintLayout f97976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Guideline f97977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final ImageView f97978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final RecyclerView f97979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final TextView f97981h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final TextView f97982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final TextView f97983j;

    private n(@o0 ConstraintLayout rootView, @o0 Button btConfirm, @o0 ConstraintLayout clRoot, @o0 Guideline guidelineTop, @o0 ImageView ivKeepLiveImage, @o0 RecyclerView rvKeepAlivePermission, @o0 TextView tvBgHelp, @o0 TextView tvKeepLiveGuideMsg, @o0 TextView tvKeepLiveTitle, @o0 TextView tvKeepLiveTitle2) {
        this.f97974a = rootView;
        this.f97975b = btConfirm;
        this.f97976c = clRoot;
        this.f97977d = guidelineTop;
        this.f97978e = ivKeepLiveImage;
        this.f97979f = rvKeepAlivePermission;
        this.f97980g = tvBgHelp;
        this.f97981h = tvKeepLiveGuideMsg;
        this.f97982i = tvKeepLiveTitle;
        this.f97983j = tvKeepLiveTitle2;
    }

    @o0
    public static n a(@o0 View rootView) {
        int i10 = e1.k.l2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
            i10 = e1.k.p8;
            Guideline guideline = (Guideline) a4.c.a(rootView, i10);
            if (guideline != null) {
                i10 = e1.k.v9;
                ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                if (imageView != null) {
                    i10 = e1.k.oh;
                    RecyclerView recyclerView = (RecyclerView) a4.c.a(rootView, i10);
                    if (recyclerView != null) {
                        i10 = e1.k.kl;
                        TextView textView = (TextView) a4.c.a(rootView, i10);
                        if (textView != null) {
                            i10 = e1.k.dm;
                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                            if (textView2 != null) {
                                i10 = e1.k.em;
                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                if (textView3 != null) {
                                    i10 = e1.k.fm;
                                    TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                    if (textView4 != null) {
                                        return new n(constraintLayout, button, constraintLayout, guideline, imageView, recyclerView, textView, textView2, textView3, textView4);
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
    public static n c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static n d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.w1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97974a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97974a;
    }
}