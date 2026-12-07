package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: ActivityServerStateListBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class c implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final z f66368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ExpandableListView f66369c;

    private c(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 z include, @androidx.annotation.o0 ExpandableListView list) {
        this.f66367a = rootView;
        this.f66368b = include;
        this.f66369c = list;
    }

    @androidx.annotation.o0
    public static c a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.O7;
        View viewA = a4.c.a(rootView, i10);
        if (viewA != null) {
            z zVarA = z.a(viewA);
            int i11 = f.j.J8;
            ExpandableListView expandableListView = (ExpandableListView) a4.c.a(rootView, i11);
            if (expandableListView != null) {
                return new c((ConstraintLayout) rootView, zVarA, expandableListView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static c c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static c d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.G, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66367a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66367a;
    }
}