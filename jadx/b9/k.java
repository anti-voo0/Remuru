package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdBaseWebviewLoadingBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final RelativeLayout f66431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ProgressBar f66432b;

    private k(@androidx.annotation.o0 RelativeLayout rootView, @androidx.annotation.o0 ProgressBar progress) {
        this.f66431a = rootView;
        this.f66432b = progress;
    }

    @androidx.annotation.o0
    public static k a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.Dd;
        ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
        if (progressBar != null) {
            return new k((RelativeLayout) rootView, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static k c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static k d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.O, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public RelativeLayout b() {
        return this.f66431a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66431a;
    }
}