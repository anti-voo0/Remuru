package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: WrongTimeDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class u0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final MaterialCardView f66565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66567c;

    private u0(@androidx.annotation.o0 MaterialCardView rootView_, @androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 TextView tvMessage) {
        this.f66565a = rootView_;
        this.f66566b = rootView;
        this.f66567c = tvMessage;
    }

    @androidx.annotation.o0
    public static u0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.Le;
        LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
        if (linearLayout != null) {
            i10 = f.j.ui;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                return new u0((MaterialCardView) rootView, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static u0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static u0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.z3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public MaterialCardView b() {
        return this.f66565a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66565a;
    }
}