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

/* JADX INFO: compiled from: AdBasePermissionTitlePreferenceBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class d implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final ImageView f97863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f97864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final TextView f97865d;

    private d(@o0 ConstraintLayout rootView, @o0 ImageView ivPermissionIcon, @o0 TextView tvPermissionCategorySummary, @o0 TextView tvPermissionCategoryTitle) {
        this.f97862a = rootView;
        this.f97863b = ivPermissionIcon;
        this.f97864c = tvPermissionCategorySummary;
        this.f97865d = tvPermissionCategoryTitle;
    }

    @o0
    public static d a(@o0 View rootView) {
        int i10 = e1.k.C9;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = e1.k.um;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                i10 = e1.k.vm;
                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                if (textView2 != null) {
                    return new d((ConstraintLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static d c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static d d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.O, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97862a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97862a;
    }
}