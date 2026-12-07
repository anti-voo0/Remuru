package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: CustomErrorDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class e0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final NestedScrollView f66381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66384d;

    private e0(@androidx.annotation.o0 NestedScrollView rootView, @androidx.annotation.o0 LinearLayout buttonContainer, @androidx.annotation.o0 TextView tvMessage, @androidx.annotation.o0 TextView tvTitle) {
        this.f66381a = rootView;
        this.f66382b = buttonContainer;
        this.f66383c = tvMessage;
        this.f66384d = tvTitle;
    }

    @androidx.annotation.o0
    public static e0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.C2;
        LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
        if (linearLayout != null) {
            i10 = f.j.ui;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                i10 = f.j.Di;
                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                if (textView2 != null) {
                    return new e0((NestedScrollView) rootView, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static e0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static e0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.v0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public NestedScrollView b() {
        return this.f66381a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66381a;
    }
}