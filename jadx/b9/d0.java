package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: ChatInsightAiHelpWindowBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class d0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final Space f66377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66379f;

    private d0(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 ImageView ivBackground, @androidx.annotation.o0 ImageView ivChatInsightHelp, @androidx.annotation.o0 Space spaceTop, @androidx.annotation.o0 TextView tvHelpMsgLeft, @androidx.annotation.o0 TextView tvHelpMsgRight) {
        this.f66374a = rootView;
        this.f66375b = ivBackground;
        this.f66376c = ivChatInsightHelp;
        this.f66377d = spaceTop;
        this.f66378e = tvHelpMsgLeft;
        this.f66379f = tvHelpMsgRight;
    }

    @androidx.annotation.o0
    public static d0 a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.a8;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = f.j.b8;
            ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
            if (imageView2 != null) {
                i10 = f.j.Of;
                Space space = (Space) a4.c.a(rootView, i10);
                if (space != null) {
                    i10 = f.j.ii;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        i10 = f.j.ji;
                        TextView textView2 = (TextView) a4.c.a(rootView, i10);
                        if (textView2 != null) {
                            return new d0((ConstraintLayout) rootView, imageView, imageView2, space, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static d0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static d0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.r0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66374a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66374a;
    }
}