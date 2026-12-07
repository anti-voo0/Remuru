package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.widget.NestedScrollView;
import com.sand.airdroidkid.common.ui.custom.BottomSheetDialogOptionRadioButton;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidSelectAllowUseBottomSheetDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class e0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final NestedScrollView f97872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final TextView f97873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f97874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ImageView f97875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final RadioGroup f97879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    public final TextView f97884m;

    private e0(@o0 NestedScrollView rootView, @o0 TextView btnCancel, @o0 TextView btnOk, @o0 ImageView ivMark, @o0 BottomSheetDialogOptionRadioButton optionAlways, @o0 BottomSheetDialogOptionRadioButton optionFifteenMin, @o0 BottomSheetDialogOptionRadioButton optionFiveMin, @o0 RadioGroup optionGroup, @o0 BottomSheetDialogOptionRadioButton optionOneHour, @o0 BottomSheetDialogOptionRadioButton optionTenMin, @o0 BottomSheetDialogOptionRadioButton optionThirtyMin, @o0 BottomSheetDialogOptionRadioButton optionToday, @o0 TextView tvCountdownHint) {
        this.f97872a = rootView;
        this.f97873b = btnCancel;
        this.f97874c = btnOk;
        this.f97875d = ivMark;
        this.f97876e = optionAlways;
        this.f97877f = optionFifteenMin;
        this.f97878g = optionFiveMin;
        this.f97879h = optionGroup;
        this.f97880i = optionOneHour;
        this.f97881j = optionTenMin;
        this.f97882k = optionThirtyMin;
        this.f97883l = optionToday;
        this.f97884m = tvCountdownHint;
    }

    @o0
    public static e0 a(@o0 View rootView) {
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA2;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA3;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA4;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA5;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA6;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA7;
        int i10 = e1.k.F2;
        TextView textView = (TextView) a4.c.a(rootView, i10);
        if (textView != null) {
            i10 = e1.k.G2;
            TextView textView2 = (TextView) a4.c.a(rootView, i10);
            if (textView2 != null) {
                i10 = e1.k.z9;
                ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                if (imageView != null && (bottomSheetDialogOptionRadioButtonA = a4.c.a(rootView, (i10 = e1.k.td))) != null && (bottomSheetDialogOptionRadioButtonA2 = a4.c.a(rootView, (i10 = e1.k.vd))) != null && (bottomSheetDialogOptionRadioButtonA3 = a4.c.a(rootView, (i10 = e1.k.xd))) != null) {
                    i10 = e1.k.yd;
                    RadioGroup radioGroup = (RadioGroup) a4.c.a(rootView, i10);
                    if (radioGroup != null && (bottomSheetDialogOptionRadioButtonA4 = a4.c.a(rootView, (i10 = e1.k.zd))) != null && (bottomSheetDialogOptionRadioButtonA5 = a4.c.a(rootView, (i10 = e1.k.Bd))) != null && (bottomSheetDialogOptionRadioButtonA6 = a4.c.a(rootView, (i10 = e1.k.Cd))) != null && (bottomSheetDialogOptionRadioButtonA7 = a4.c.a(rootView, (i10 = e1.k.Ed))) != null) {
                        i10 = e1.k.xl;
                        TextView textView3 = (TextView) a4.c.a(rootView, i10);
                        if (textView3 != null) {
                            return new e0((NestedScrollView) rootView, textView, textView2, imageView, bottomSheetDialogOptionRadioButtonA, bottomSheetDialogOptionRadioButtonA2, bottomSheetDialogOptionRadioButtonA3, radioGroup, bottomSheetDialogOptionRadioButtonA4, bottomSheetDialogOptionRadioButtonA5, bottomSheetDialogOptionRadioButtonA6, bottomSheetDialogOptionRadioButtonA7, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static e0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static e0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.R1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public NestedScrollView b() {
        return this.f97872a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97872a;
    }
}