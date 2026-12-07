package b9;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: ToastTransparentViewCenterBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class s0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66530d;

    private s0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 ImageView icon, @androidx.annotation.o0 TextView message, @androidx.annotation.o0 TextView title) {
        this.f66527a = rootView;
        this.f66528b = icon;
        this.f66529c = message;
        this.f66530d = title;
    }

    @androidx.annotation.o0
    public static s0 a(@androidx.annotation.o0 View rootView) {
        int i10 = R.id.icon;
        ImageView imageView = (ImageView) a4.c.a(rootView, R.id.icon);
        if (imageView != null) {
            i10 = R.id.message;
            TextView textView = (TextView) a4.c.a(rootView, R.id.message);
            if (textView != null) {
                i10 = R.id.title;
                TextView textView2 = (TextView) a4.c.a(rootView, R.id.title);
                if (textView2 != null) {
                    return new s0((ConstraintLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static s0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static s0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.v3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66527a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66527a;
    }
}