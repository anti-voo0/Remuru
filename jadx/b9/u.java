package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdSettingsPrefContentVerticalBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class u implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66564d;

    private u(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 ImageView icon, @androidx.annotation.o0 TextView summary, @androidx.annotation.o0 TextView title) {
        this.f66561a = rootView;
        this.f66562b = icon;
        this.f66563c = summary;
        this.f66564d = title;
    }

    @androidx.annotation.o0
    public static u a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.B7;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = f.j.qg;
            TextView textView = (TextView) a4.c.a(rootView, i10);
            if (textView != null) {
                i10 = f.j.nh;
                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                if (textView2 != null) {
                    return new u((LinearLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static u c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static u d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.Y, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66561a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66561a;
    }
}