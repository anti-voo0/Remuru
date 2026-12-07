package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: AdAutoEmailDropdownBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class d implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final TextView f66372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66373b;

    private d(@androidx.annotation.o0 TextView rootView, @androidx.annotation.o0 TextView emaildroplist) {
        this.f66372a = rootView;
        this.f66373b = emaildroplist;
    }

    @androidx.annotation.o0
    public static d a(@androidx.annotation.o0 View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) rootView;
        return new d(textView, textView);
    }

    @androidx.annotation.o0
    public static d c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static d d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.H, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public TextView b() {
        return this.f66372a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66372a;
    }
}