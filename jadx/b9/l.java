package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdDebugServerStateListBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class l implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ExpandableListView f66458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final Toolbar f66459c;

    private l(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 ExpandableListView list, @androidx.annotation.o0 Toolbar toolbar) {
        this.f66457a = rootView;
        this.f66458b = list;
        this.f66459c = toolbar;
    }

    @androidx.annotation.o0
    public static l a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.J8;
        ExpandableListView expandableListView = (ExpandableListView) a4.c.a(rootView, i10);
        if (expandableListView != null) {
            i10 = f.j.sh;
            Toolbar toolbar = (Toolbar) a4.c.a(rootView, i10);
            if (toolbar != null) {
                return new l((LinearLayout) rootView, expandableListView, toolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static l c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static l d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.P, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66457a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66457a;
    }
}