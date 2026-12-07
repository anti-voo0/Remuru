package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: StepItemPreferenceBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final View f97961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final TextView f97962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f97963c;

    private k0(@o0 View rootView, @o0 TextView tvStepNumber, @o0 TextView tvStepText) {
        this.f97961a = rootView;
        this.f97962b = tvStepNumber;
        this.f97963c = tvStepText;
    }

    @o0
    public static k0 a(@o0 View rootView) {
        int i10 = e1.k.Sm;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            i10 = e1.k.Tm;
            TextView textView2 = (TextView) a4.c.a(rootView, i10);
            if (textView2 != null) {
                return new k0(rootView, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static k0 b(@o0 LayoutInflater inflater, @o0 ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(e1.n.e4, parent);
        return a(parent);
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97961a;
    }
}