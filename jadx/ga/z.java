package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidPermissionSkipDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class z implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ConstraintLayout f98147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final RecyclerView f98148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f98149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final TextView f98150d;

    private z(@o0 ConstraintLayout rootView, @o0 RecyclerView rvPermissionList, @o0 TextView tvContent, @o0 TextView tvTitle) {
        this.f98147a = rootView;
        this.f98148b = rvPermissionList;
        this.f98149c = tvContent;
        this.f98150d = tvTitle;
    }

    @o0
    public static z a(@o0 View rootView) {
        int i10 = e1.k.ph;
        RecyclerView recyclerView = (RecyclerView) a4.c.a(rootView, i10);
        if (recyclerView != null) {
            i10 = e1.k.vl;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                i10 = e1.k.Hm;
                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                if (textView2 != null) {
                    return new z((ConstraintLayout) rootView, recyclerView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static z c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static z d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.M1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public ConstraintLayout b() {
        return this.f98147a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f98147a;
    }
}