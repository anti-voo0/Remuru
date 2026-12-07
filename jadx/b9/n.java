package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.core.widget.NestedScrollView;
import com.sand.airdroidkid.common.f;
import com.sand.airdroidkid.common.ui.custom.SimpleSurfaceView;

/* JADX INFO: compiled from: AdDlgBaseAlertDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class n implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final NestedScrollView f66476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Barrier f66477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final SimpleSurfaceView f66480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66487l;

    private n(@androidx.annotation.o0 NestedScrollView rootView, @androidx.annotation.o0 Barrier barrierIcon, @androidx.annotation.o0 ImageView ivClose, @androidx.annotation.o0 ImageView ivTitleIcon, @androidx.annotation.o0 SimpleSurfaceView svTitleAnimation, @androidx.annotation.o0 TextView tvCancel, @androidx.annotation.o0 TextView tvExtraAction, @androidx.annotation.o0 TextView tvHintMessage, @androidx.annotation.o0 TextView tvMessage, @androidx.annotation.o0 TextView tvOK, @androidx.annotation.o0 TextView tvTitle, @androidx.annotation.o0 View viewCloseExpend) {
        this.f66476a = rootView;
        this.f66477b = barrierIcon;
        this.f66478c = ivClose;
        this.f66479d = ivTitleIcon;
        this.f66480e = svTitleAnimation;
        this.f66481f = tvCancel;
        this.f66482g = tvExtraAction;
        this.f66483h = tvHintMessage;
        this.f66484i = tvMessage;
        this.f66485j = tvOK;
        this.f66486k = tvTitle;
        this.f66487l = viewCloseExpend;
    }

    @androidx.annotation.o0
    public static n a(@androidx.annotation.o0 View rootView) {
        SimpleSurfaceView simpleSurfaceViewA;
        View viewA;
        int i10 = f.j.O1;
        Barrier barrier = (Barrier) a4.c.a(rootView, i10);
        if (barrier != null) {
            i10 = f.j.c8;
            ImageView imageView = (ImageView) a4.c.a(rootView, i10);
            if (imageView != null) {
                i10 = f.j.i8;
                ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
                if (imageView2 != null && (simpleSurfaceViewA = a4.c.a(rootView, (i10 = f.j.vg))) != null) {
                    i10 = f.j.Th;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = f.j.di;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            i10 = f.j.li;
                            TextView textView3 = (TextView) a4.c.a(rootView, i10);
                            if (textView3 != null) {
                                i10 = f.j.ui;
                                TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                if (textView4 != null) {
                                    i10 = f.j.xi;
                                    TextView textView5 = (TextView) a4.c.a(rootView, i10);
                                    if (textView5 != null) {
                                        i10 = f.j.Di;
                                        TextView textView6 = (TextView) a4.c.a(rootView, i10);
                                        if (textView6 != null && (viewA = a4.c.a(rootView, (i10 = f.j.ej))) != null) {
                                            return new n((NestedScrollView) rootView, barrier, imageView, imageView2, simpleSurfaceViewA, textView, textView2, textView3, textView4, textView5, textView6, viewA);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static n c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static n d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.R, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public NestedScrollView b() {
        return this.f66476a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66476a;
    }
}