package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdBaseLoadingBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class g implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final RelativeLayout f66391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66394d;

    private g(@androidx.annotation.o0 RelativeLayout rootView, @androidx.annotation.o0 ImageView imgLoading, @androidx.annotation.o0 ImageView imgResult, @androidx.annotation.o0 TextView tvLoading) {
        this.f66391a = rootView;
        this.f66392b = imgLoading;
        this.f66393c = imgResult;
        this.f66394d = tvLoading;
    }

    @androidx.annotation.o0
    public static g a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.L7;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = f.j.M7;
            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
            if (imageView2 != null) {
                i10 = f.j.pi;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    return new g((RelativeLayout) rootView, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static g c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static g d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.K, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public RelativeLayout b() {
        return this.f66391a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66391a;
    }
}