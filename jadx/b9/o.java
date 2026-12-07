package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdDlgBaseAlertNoTitleDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class o implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66492c;

    private o(@androidx.annotation.o0 LinearLayout rootView_, @androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 TextView tvMessage) {
        this.f66490a = rootView_;
        this.f66491b = rootView;
        this.f66492c = tvMessage;
    }

    @androidx.annotation.o0
    public static o a(@androidx.annotation.o0 View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        int i10 = f.j.ui;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            return new o(linearLayout, linearLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static o c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static o d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.S, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66490a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66490a;
    }
}