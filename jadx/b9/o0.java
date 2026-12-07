package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: RefreshItemViewBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class o0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66499g;

    private o0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 ConstraintLayout clPullRefresh, @androidx.annotation.o0 ConstraintLayout clUpdateTime, @androidx.annotation.o0 ImageView ivRefresh, @androidx.annotation.o0 TextView tvRefreshHint, @androidx.annotation.o0 TextView tvUpdateText, @androidx.annotation.o0 TextView tvUpdateTime) {
        this.f66493a = rootView;
        this.f66494b = clPullRefresh;
        this.f66495c = clUpdateTime;
        this.f66496d = ivRefresh;
        this.f66497e = tvRefreshHint;
        this.f66498f = tvUpdateText;
        this.f66499g = tvUpdateTime;
    }

    @androidx.annotation.o0
    public static o0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.e3;
        ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
        if (constraintLayout != null) {
            i10 = f.j.g3;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) a4.c.a(rootView, i10);
            if (constraintLayout2 != null) {
                i10 = f.j.f8;
                ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                if (imageView != null) {
                    i10 = f.j.zi;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = f.j.Ei;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            i10 = f.j.Fi;
                            TextView textView3 = (TextView) a4.c.a(rootView, i10);
                            if (textView3 != null) {
                                return new o0((ConstraintLayout) rootView, constraintLayout, constraintLayout2, imageView, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static o0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static o0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.m3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66493a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66493a;
    }
}