package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: KidBaseClearableEditTextBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class h0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final View f66406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final AutoCompleteTextView f66409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final View f66411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final ImageView f66412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final CheckBox f66413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66414i;

    private h0(@androidx.annotation.o0 View rootView, @androidx.annotation.o0 ImageView clear, @androidx.annotation.o0 LinearLayout container, @androidx.annotation.o0 AutoCompleteTextView content, @androidx.annotation.o0 TextView description, @androidx.annotation.o0 View dropDownAnchor, @androidx.annotation.o0 ImageView icon, @androidx.annotation.o0 CheckBox ivShowPassword, @androidx.annotation.o0 TextView tvCountdown) {
        this.f66406a = rootView;
        this.f66407b = clear;
        this.f66408c = container;
        this.f66409d = content;
        this.f66410e = description;
        this.f66411f = dropDownAnchor;
        this.f66412g = icon;
        this.f66413h = ivShowPassword;
        this.f66414i = tvCountdown;
    }

    @androidx.annotation.o0
    public static h0 a(@androidx.annotation.o0 View rootView) {
        View viewA;
        int i10 = f.j.i3;
        ImageView imageView = (ImageView) a4.c.a(rootView, i10);
        if (imageView != null) {
            i10 = f.j.F3;
            LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
            if (linearLayout != null) {
                i10 = f.j.G3;
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) a4.c.a(rootView, i10);
                if (autoCompleteTextView != null) {
                    i10 = f.j.g4;
                    TextView textView = (TextView) a4.c.a(rootView, i10);
                    if (textView != null && (viewA = a4.c.a(rootView, (i10 = f.j.J4))) != null) {
                        i10 = f.j.B7;
                        ImageView imageView2 = (ImageView) a4.c.a(rootView, i10);
                        if (imageView2 != null) {
                            i10 = f.j.h8;
                            CheckBox checkBox = (CheckBox) a4.c.a(rootView, i10);
                            if (checkBox != null) {
                                i10 = f.j.Wh;
                                TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                if (textView2 != null) {
                                    return new h0(rootView, imageView, linearLayout, autoCompleteTextView, textView, viewA, imageView2, checkBox, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static h0 b(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.o0 ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(f.m.i1, parent);
        return a(parent);
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66406a;
    }
}