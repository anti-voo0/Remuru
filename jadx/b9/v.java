package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ToggleButton;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdSettingsToggleV2Binding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class v implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final u f66570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final ToggleButton f66573f;

    private v(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 View divider, @androidx.annotation.o0 u include, @androidx.annotation.o0 LinearLayout llContent, @androidx.annotation.o0 LinearLayout llRoot, @androidx.annotation.o0 ToggleButton toggle) {
        this.f66568a = rootView;
        this.f66569b = divider;
        this.f66570c = include;
        this.f66571d = llContent;
        this.f66572e = llRoot;
        this.f66573f = toggle;
    }

    @androidx.annotation.o0
    public static v a(@androidx.annotation.o0 View rootView) {
        View viewA;
        int i10 = f.j.x4;
        View viewA2 = a4.c.a(rootView, i10);
        if (viewA2 != null && (viewA = a4.c.a(rootView, (i10 = f.j.O7))) != null) {
            u uVarA = u.a(viewA);
            i10 = f.j.S8;
            LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
            if (linearLayout != null) {
                LinearLayout linearLayout2 = (LinearLayout) rootView;
                i10 = f.j.rh;
                ToggleButton toggleButton = (ToggleButton) a4.c.a(rootView, i10);
                if (toggleButton != null) {
                    return new v(linearLayout2, viewA2, uVarA, linearLayout, linearLayout2, toggleButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static v c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static v d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.Z, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66568a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66568a;
    }
}