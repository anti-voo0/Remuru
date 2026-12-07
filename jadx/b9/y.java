package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdUpdateProgressBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class y implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final CardView f66601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final CardView f66602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ProgressBar f66603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final r f66604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66608h;

    private y(@androidx.annotation.o0 CardView rootView, @androidx.annotation.o0 CardView cvDialog, @androidx.annotation.o0 ProgressBar pbProgress, @androidx.annotation.o0 r topTitleBar, @androidx.annotation.o0 TextView tvCancel, @androidx.annotation.o0 TextView tvMessage1, @androidx.annotation.o0 TextView tvMessage2, @androidx.annotation.o0 TextView tvPercent) {
        this.f66601a = rootView;
        this.f66602b = cvDialog;
        this.f66603c = pbProgress;
        this.f66604d = topTitleBar;
        this.f66605e = tvCancel;
        this.f66606f = tvMessage1;
        this.f66607g = tvMessage2;
        this.f66608h = tvPercent;
    }

    @androidx.annotation.o0
    public static y a(@androidx.annotation.o0 View rootView) {
        View viewA;
        CardView cardView = (CardView) rootView;
        int i10 = f.j.Tb;
        ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
        if (progressBar != null && (viewA = a4.c.a(rootView, (i10 = f.j.xh))) != null) {
            r rVarA = r.a(viewA);
            i10 = f.j.Th;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                i10 = f.j.vi;
                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                if (textView2 != null) {
                    i10 = f.j.wi;
                    TextView textView3 = (TextView) a4.c.a(rootView, i10);
                    if (textView3 != null) {
                        i10 = f.j.yi;
                        TextView textView4 = (TextView) a4.c.a(rootView, i10);
                        if (textView4 != null) {
                            return new y(cardView, cardView, progressBar, rVarA, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static y c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static y d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.c0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public CardView b() {
        return this.f66601a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66601a;
    }
}