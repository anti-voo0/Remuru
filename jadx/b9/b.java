package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: ActivityChatAiWebBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ConstraintLayout f66358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final a0 f66360d;

    private b(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 ConstraintLayout clRoot, @androidx.annotation.o0 LinearLayout content, @androidx.annotation.o0 a0 layoutAppBar) {
        this.f66357a = rootView;
        this.f66358b = clRoot;
        this.f66359c = content;
        this.f66360d = layoutAppBar;
    }

    @androidx.annotation.o0
    public static b a(@androidx.annotation.o0 View rootView) {
        View viewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i10 = f.j.G3;
        LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
        if (linearLayout == null || (viewA = a4.c.a(rootView, (i10 = f.j.w8))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
        }
        return new b(constraintLayout, constraintLayout, linearLayout, a0.a(viewA));
    }

    @androidx.annotation.o0
    public static b c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static b d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.F, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66357a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66357a;
    }
}