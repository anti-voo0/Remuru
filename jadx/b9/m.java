package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdDefaultCrashActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class m implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinearLayout f66463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66467e;

    private m(@androidx.annotation.o0 LinearLayout rootView, @androidx.annotation.o0 Button btCrashedInfo, @androidx.annotation.o0 Button btRestart, @androidx.annotation.o0 Button btUploadLogToJIRA, @androidx.annotation.o0 TextView tvDesc) {
        this.f66463a = rootView;
        this.f66464b = btCrashedInfo;
        this.f66465c = btRestart;
        this.f66466d = btUploadLogToJIRA;
        this.f66467e = tvDesc;
    }

    @androidx.annotation.o0
    public static m a(@androidx.annotation.o0 View rootView) {
        int i10 = f.j.i2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            i10 = f.j.u2;
            Button button2 = (Button) a4.c.a(rootView, i10);
            if (button2 != null) {
                i10 = f.j.x2;
                Button button3 = (Button) a4.c.a(rootView, i10);
                if (button3 != null) {
                    i10 = f.j.Zh;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null) {
                        return new m((LinearLayout) rootView, button, button2, button3, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static m c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static m d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.Q, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public LinearLayout b() {
        return this.f66463a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66463a;
    }
}