package b9;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: ToastTransparentViewBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class r0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66524b;

    private r0(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 TextView message) {
        this.f66523a = rootView;
        this.f66524b = message;
    }

    @androidx.annotation.o0
    public static r0 a(@androidx.annotation.o0 View rootView) {
        TextView textView = (TextView) a4.c.a(rootView, R.id.message);
        if (textView != null) {
            return new r0((LinearLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.message)));
    }

    @androidx.annotation.o0
    public static r0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static r0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.u3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66523a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66523a;
    }
}