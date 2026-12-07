package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdBaseWebviewBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class j implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final FrameLayout f66425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final FrameLayout f66426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final FrameLayout f66427c;

    private j(@androidx.annotation.o0 FrameLayout rootView, @androidx.annotation.o0 FrameLayout flContainer, @androidx.annotation.o0 FrameLayout flContent) {
        this.f66425a = rootView;
        this.f66426b = flContainer;
        this.f66427c = flContent;
    }

    @androidx.annotation.o0
    public static j a(@androidx.annotation.o0 View rootView) {
        FrameLayout frameLayout = (FrameLayout) rootView;
        int i10 = f.j.I6;
        FrameLayout frameLayout2 = (FrameLayout) a4.c.a(rootView, i10);
        if (frameLayout2 != null) {
            return new j(frameLayout, frameLayout, frameLayout2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static j c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static j d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.N, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public FrameLayout b() {
        return this.f66425a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66425a;
    }
}