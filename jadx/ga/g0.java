package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidSelectFocusModeCustomTimeBottomSheetDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class g0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f97911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final TextView f97912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f97913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ConstraintLayout f97914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final ComposeView f97915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final ImageView f97916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97917g;

    private g0(@o0 ConstraintLayout rootView, @o0 TextView btnCancel, @o0 TextView btnOk, @o0 ConstraintLayout clOkButtonContainer, @o0 ComposeView durationPicker, @o0 ImageView ivMark, @o0 TextView tvTitle) {
        this.f97911a = rootView;
        this.f97912b = btnCancel;
        this.f97913c = btnOk;
        this.f97914d = clOkButtonContainer;
        this.f97915e = durationPicker;
        this.f97916f = ivMark;
        this.f97917g = tvTitle;
    }

    @o0
    public static g0 a(@o0 View rootView) {
        int i10 = e1.k.F2;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            i10 = e1.k.G2;
            TextView textView2 = (TextView) a4.c.a(rootView, i10);
            if (textView2 != null) {
                i10 = e1.k.x3;
                ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
                if (constraintLayout != null) {
                    i10 = e1.k.j5;
                    ComposeView composeView = (ComposeView) a4.c.a(rootView, i10);
                    if (composeView != null) {
                        i10 = e1.k.z9;
                        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                        if (imageView != null) {
                            i10 = e1.k.Hm;
                            TextView textView3 = (TextView) a4.c.a(rootView, i10);
                            if (textView3 != null) {
                                return new g0((ConstraintLayout) rootView, textView, textView2, constraintLayout, composeView, imageView, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static g0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static g0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.T1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f97911a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97911a;
    }
}