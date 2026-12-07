package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdBaseLoadEmptyBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class e implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66380a;

    private e(@androidx.annotation.o0 LinearLayout rootView) {
        this.f66380a = rootView;
    }

    @androidx.annotation.o0
    public static e a(@androidx.annotation.o0 View rootView) {
        if (rootView != null) {
            return new e((LinearLayout) rootView);
        }
        throw new NullPointerException("rootView");
    }

    @androidx.annotation.o0
    public static e c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static e d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.I, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66380a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66380a;
    }
}