package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidBindCodeInputPreferenceBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class j implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final LinearLayout f97944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final View f97945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final View f97946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final View f97947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final TextView f97948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final TextView f97949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97950g;

    private j(@o0 LinearLayout rootView, @o0 View divider1, @o0 View divider2, @o0 View divider3, @o0 TextView tvCode1, @o0 TextView tvCode2, @o0 TextView tvCode3) {
        this.f97944a = rootView;
        this.f97945b = divider1;
        this.f97946c = divider2;
        this.f97947d = divider3;
        this.f97948e = tvCode1;
        this.f97949f = tvCode2;
        this.f97950g = tvCode3;
    }

    @o0
    public static j a(@o0 View rootView) {
        View viewA;
        View viewA2;
        int i10 = e1.k.V4;
        View viewA3 = a4.c.a(rootView, i10);
        if (viewA3 != null && (viewA = a4.c.a(rootView, (i10 = e1.k.W4))) != null && (viewA2 = a4.c.a(rootView, (i10 = e1.k.X4))) != null) {
            i10 = e1.k.rl;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                i10 = e1.k.sl;
                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                if (textView2 != null) {
                    i10 = e1.k.tl;
                    TextView textView3 = (TextView) a4.c.a(rootView, i10);
                    if (textView3 != null) {
                        return new j((LinearLayout) rootView, viewA3, viewA, viewA2, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static j c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static j d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.s1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public LinearLayout b() {
        return this.f97944a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97944a;
    }
}