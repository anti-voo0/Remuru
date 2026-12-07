package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidKeepBackgroundAliveGuideActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class v implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f98101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ConstraintLayout f98102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final RecyclerView f98103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final Toolbar f98104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f98105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final TextView f98106f;

    private v(@o0 ConstraintLayout rootView, @o0 ConstraintLayout clRoot, @o0 RecyclerView rvKeepAlivePermission, @o0 Toolbar toolbar, @o0 TextView tvGoHelpCenter, @o0 TextView tvKeepBackgroundAliveTipTitle) {
        this.f98101a = rootView;
        this.f98102b = clRoot;
        this.f98103c = rvKeepAlivePermission;
        this.f98104d = toolbar;
        this.f98105e = tvGoHelpCenter;
        this.f98106f = tvKeepBackgroundAliveTipTitle;
    }

    @o0
    public static v a(@o0 View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i10 = e1.k.oh;
        RecyclerView recyclerView = (RecyclerView) a4.c.a(rootView, i10);
        if (recyclerView != null) {
            i10 = e1.k.jk;
            Toolbar toolbar = (Toolbar) a4.c.a(rootView, i10);
            if (toolbar != null) {
                i10 = e1.k.Ml;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    i10 = e1.k.cm;
                    TextView textView2 = (TextView) a4.c.a(rootView, i10);
                    if (textView2 != null) {
                        return new v(constraintLayout, constraintLayout, recyclerView, toolbar, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static v c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static v d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.I1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f98101a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98101a;
    }
}