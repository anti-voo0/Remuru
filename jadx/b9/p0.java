package b9;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: SimpleSurfaceViewBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class p0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final FrameLayout f66504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final SurfaceView f66506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66510g;

    private p0(@androidx.annotation.o0 FrameLayout rootView, @androidx.annotation.o0 ImageView simplePlaceHolder, @androidx.annotation.o0 SurfaceView simpleSurfaceView, @androidx.annotation.o0 View viewSurfaceEdgeCoverBottom, @androidx.annotation.o0 View viewSurfaceEdgeCoverEnd, @androidx.annotation.o0 View viewSurfaceEdgeCoverStart, @androidx.annotation.o0 View viewSurfaceEdgeCoverTop) {
        this.f66504a = rootView;
        this.f66505b = simplePlaceHolder;
        this.f66506c = simpleSurfaceView;
        this.f66507d = viewSurfaceEdgeCoverBottom;
        this.f66508e = viewSurfaceEdgeCoverEnd;
        this.f66509f = viewSurfaceEdgeCoverStart;
        this.f66510g = viewSurfaceEdgeCoverTop;
    }

    @androidx.annotation.o0
    public static p0 a(@androidx.annotation.o0 View rootView) {
        View viewA;
        View viewA2;
        View viewA3;
        View viewA4;
        int i10 = f.j.Cf;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = f.j.Df;
            SurfaceView surfaceView = (SurfaceView) a4.c.a(rootView, i10);
            if (surfaceView != null && (viewA = a4.c.a(rootView, (i10 = f.j.hj))) != null && (viewA2 = a4.c.a(rootView, (i10 = f.j.ij))) != null && (viewA3 = a4.c.a(rootView, (i10 = f.j.jj))) != null && (viewA4 = a4.c.a(rootView, (i10 = f.j.kj))) != null) {
                return new p0((FrameLayout) rootView, imageView, surfaceView, viewA, viewA2, viewA3, viewA4);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static p0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static p0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.r3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public FrameLayout b() {
        return this.f66504a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66504a;
    }
}