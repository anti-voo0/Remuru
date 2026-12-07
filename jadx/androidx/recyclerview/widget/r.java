package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: LayoutState.java */
/* JADX INFO: loaded from: classes3.dex */
class r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f61920j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f61921k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f61922l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f61923m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f61924n = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f61926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f61927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f61928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f61929e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f61932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f61933i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f61925a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f61930f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f61931g = 0;

    r() {
    }

    boolean a(RecyclerView.a0 a0Var) {
        int i10 = this.f61927c;
        return i10 >= 0 && i10 < a0Var.d();
    }

    View b(RecyclerView.v vVar) {
        View viewQ = vVar.q(this.f61927c, false);
        this.f61927c += this.f61928d;
        return viewQ;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LayoutState{mAvailable=");
        sb2.append(this.f61926b);
        sb2.append(", mCurrentPosition=");
        sb2.append(this.f61927c);
        sb2.append(", mItemDirection=");
        sb2.append(this.f61928d);
        sb2.append(", mLayoutDirection=");
        sb2.append(this.f61929e);
        sb2.append(", mStartLine=");
        sb2.append(this.f61930f);
        sb2.append(", mEndLine=");
        return androidx.collection.j0.a(sb2, this.f61931g, '}');
    }
}