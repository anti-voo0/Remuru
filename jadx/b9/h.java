package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdBaseSingleFragmentBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class h implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66405b;

    private h(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 LinearLayout content) {
        this.f66404a = rootView;
        this.f66405b = content;
    }

    @androidx.annotation.o0
    public static h a(@androidx.annotation.o0 View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) rootView;
        return new h(linearLayout, linearLayout);
    }

    @androidx.annotation.o0
    public static h c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static h d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.L, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66404a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66404a;
    }
}