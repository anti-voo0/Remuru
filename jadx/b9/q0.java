package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: SnackbarCustomViewBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class q0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ProgressBar f66516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66519f;

    private q0(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 ImageView ivSnackbarIcon, @androidx.annotation.o0 ProgressBar pbSnackbarLoading, @androidx.annotation.o0 TextView tvSnackbarMessage, @androidx.annotation.o0 View vSnackbarIconGap, @androidx.annotation.o0 View vSnackbarLoadingGap) {
        this.f66514a = rootView;
        this.f66515b = ivSnackbarIcon;
        this.f66516c = pbSnackbarLoading;
        this.f66517d = tvSnackbarMessage;
        this.f66518e = vSnackbarIconGap;
        this.f66519f = vSnackbarLoadingGap;
    }

    @androidx.annotation.o0
    public static q0 a(@androidx.annotation.o0 View rootView) {
        View viewA;
        View viewA2;
        int i10 = f.j.p8;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = f.j.Ub;
            ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
            if (progressBar != null) {
                i10 = f.j.Ji;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null && (viewA = a4.c.a(rootView, (i10 = f.j.Vi))) != null && (viewA2 = a4.c.a(rootView, (i10 = f.j.Wi))) != null) {
                    return new q0((LinearLayout) rootView, imageView, progressBar, textView, viewA, viewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static q0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static q0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.s3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66514a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66514a;
    }
}