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

/* JADX INFO: compiled from: KidPermissionSkipItemBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class a0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f97840c;

    private a0(@o0 ConstraintLayout rootView, @o0 ImageView ivIcon, @o0 TextView tvTitle) {
        this.f97838a = rootView;
        this.f97839b = ivIcon;
        this.f97840c = tvTitle;
    }

    @o0
    public static a0 a(@o0 View rootView) {
        int i10 = e1.k.t9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.Hm;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                return new a0((ConstraintLayout) rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static a0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static a0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.N1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97838a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97838a;
    }
}