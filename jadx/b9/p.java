package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdDlgBottomBtnBar2Binding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class p implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66503d;

    private p(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 LinearLayout llBtnPane, @androidx.annotation.o0 TextView tvCancel, @androidx.annotation.o0 TextView tvOK) {
        this.f66500a = rootView;
        this.f66501b = llBtnPane;
        this.f66502c = tvCancel;
        this.f66503d = tvOK;
    }

    @androidx.annotation.o0
    public static p a(@androidx.annotation.o0 View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        int i10 = f.j.Th;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            i10 = f.j.xi;
            TextView textView2 = (TextView) a4.c.a(rootView, i10);
            if (textView2 != null) {
                return new p(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static p c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static p d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.T, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66500a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66500a;
    }
}