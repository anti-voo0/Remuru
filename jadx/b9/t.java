package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdSettingsPrefContentHorizontalV2Binding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class t implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final RelativeLayout f66531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66534d;

    private t(@androidx.annotation.o0 RelativeLayout rootView, @androidx.annotation.o0 TextView subTitle, @androidx.annotation.o0 TextView summary, @androidx.annotation.o0 TextView title) {
        this.f66531a = rootView;
        this.f66532b = subTitle;
        this.f66533c = summary;
        this.f66534d = title;
    }

    @androidx.annotation.o0
    public static t a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.ng;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            i10 = f.j.qg;
            TextView textView2 = (TextView) a4.c.a(rootView, i10);
            if (textView2 != null) {
                i10 = f.j.nh;
                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                if (textView3 != null) {
                    return new t((RelativeLayout) rootView, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static t c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static t d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.X, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public RelativeLayout b() {
        return this.f66531a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66531a;
    }
}