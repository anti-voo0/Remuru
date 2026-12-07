package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: EmailSuggstionItemsBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class f0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66390b;

    private f0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 TextView tvSuggest) {
        this.f66389a = rootView;
        this.f66390b = tvSuggest;
    }

    @androidx.annotation.o0
    public static f0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.Bi;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            return new f0((ConstraintLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static f0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static f0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.O0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66389a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66389a;
    }
}