package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: BottomSheetDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final RecyclerView f66365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66366f;

    private b0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 Button btItemCancel, @androidx.annotation.o0 View divider1, @androidx.annotation.o0 View divider2, @androidx.annotation.o0 RecyclerView rvContentItem, @androidx.annotation.o0 TextView tvDialogTitle) {
        this.f66361a = rootView;
        this.f66362b = btItemCancel;
        this.f66363c = divider1;
        this.f66364d = divider2;
        this.f66365e = rvContentItem;
        this.f66366f = tvDialogTitle;
    }

    @androidx.annotation.o0
    public static b0 a(@androidx.annotation.o0 View rootView) {
        View viewA;
        View viewA2;
        int i10 = f.j.r2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null && (viewA = a4.c.a(rootView, (i10 = f.j.y4))) != null && (viewA2 = a4.c.a(rootView, (i10 = f.j.z4))) != null) {
            i10 = f.j.Qe;
            RecyclerView recyclerView = (RecyclerView) a4.c.a(rootView, i10);
            if (recyclerView != null) {
                i10 = f.j.ci;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    return new b0((ConstraintLayout) rootView, button, viewA, viewA2, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static b0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static b0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.l0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66361a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66361a;
    }
}