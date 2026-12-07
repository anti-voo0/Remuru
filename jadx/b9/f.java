package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdBaseLoadErrorBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class f implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66388d;

    private f(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 Button btnReload, @androidx.annotation.o0 ImageView ivNoNetwork, @androidx.annotation.o0 TextView tvHint) {
        this.f66385a = rootView;
        this.f66386b = btnReload;
        this.f66387c = ivNoNetwork;
        this.f66388d = tvHint;
    }

    @androidx.annotation.o0
    public static f a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.y2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            i10 = f.j.e8;
            ImageView imageView = (ImageView) a4.c.a(rootView, i10);
            if (imageView != null) {
                i10 = f.j.ki;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    return new f((ConstraintLayout) rootView, button, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static f c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static f d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.J, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66385a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66385a;
    }
}