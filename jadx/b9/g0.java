package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: FeedbackDeviceBottomSheetBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class g0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Barrier f66396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final RecyclerView f66402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final Barrier f66403i;

    private g0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 Barrier bottomBarrier, @androidx.annotation.o0 ImageView bottomSheetMark, @androidx.annotation.o0 TextView btDeviceItemTitle, @androidx.annotation.o0 Button btFeedBackItemCancel, @androidx.annotation.o0 TextView btFeedBackItemOk, @androidx.annotation.o0 ConstraintLayout feedbackDeviceBottomSheetRoot, @androidx.annotation.o0 RecyclerView rvFeedbackDevices, @androidx.annotation.o0 Barrier topBarrier) {
        this.f66395a = rootView;
        this.f66396b = bottomBarrier;
        this.f66397c = bottomSheetMark;
        this.f66398d = btDeviceItemTitle;
        this.f66399e = btFeedBackItemCancel;
        this.f66400f = btFeedBackItemOk;
        this.f66401g = feedbackDeviceBottomSheetRoot;
        this.f66402h = rvFeedbackDevices;
        this.f66403i = topBarrier;
    }

    @androidx.annotation.o0
    public static g0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.Z1;
        Barrier barrier = (Barrier) a4.c.a(rootView, i10);
        if (barrier != null) {
            i10 = f.j.a2;
            ImageView imageView = (ImageView) a4.c.a(rootView, i10);
            if (imageView != null) {
                i10 = f.j.j2;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    i10 = f.j.n2;
                    Button button = (Button) a4.c.a(rootView, i10);
                    if (button != null) {
                        i10 = f.j.o2;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                            i10 = f.j.Re;
                            RecyclerView recyclerView = (RecyclerView) a4.c.a(rootView, i10);
                            if (recyclerView != null) {
                                i10 = f.j.uh;
                                Barrier barrier2 = (Barrier) a4.c.a(rootView, i10);
                                if (barrier2 != null) {
                                    return new g0(constraintLayout, barrier, imageView, textView, button, textView2, constraintLayout, recyclerView, barrier2);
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
    public static g0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static g0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.c1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66395a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66395a;
    }
}