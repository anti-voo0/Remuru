package ga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.sand.airdroidkid.common.ui.custom.BottomSheetDialogOptionRadioButton;
import com.sand.airdroidkids.e1;

/* JADX INFO: compiled from: KidSelectFocusModeBottomSheetDialogBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class f0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final NestedScrollView f97886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    public final TextView f97887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    public final TextView f97888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    public final ConstraintLayout f97889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    public final View f97890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    public final ImageView f97891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    public final TextView f97892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @o0
    public final RadioGroup f97894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @o0
    public final BottomSheetDialogOptionRadioButton f97900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @o0
    public final ProgressBar f97901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    public final TextView f97902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    public final TextView f97903r;

    private f0(@o0 NestedScrollView rootView, @o0 TextView btnCancel, @o0 TextView btnOk, @o0 ConstraintLayout clOkButtonContainer, @o0 View customTimeDivider, @o0 ImageView ivMark, @o0 TextView optionCustomTime, @o0 BottomSheetDialogOptionRadioButton optionFiveHours, @o0 RadioGroup optionGroup, @o0 BottomSheetDialogOptionRadioButton optionOneHour, @o0 BottomSheetDialogOptionRadioButton optionOneMinute, @o0 BottomSheetDialogOptionRadioButton optionThreeHours, @o0 BottomSheetDialogOptionRadioButton optionToday, @o0 BottomSheetDialogOptionRadioButton optionTwoHours, @o0 BottomSheetDialogOptionRadioButton optionTwoMinutes, @o0 ProgressBar pbLoading, @o0 TextView tvContent, @o0 TextView tvTitle) {
        this.f97886a = rootView;
        this.f97887b = btnCancel;
        this.f97888c = btnOk;
        this.f97889d = clOkButtonContainer;
        this.f97890e = customTimeDivider;
        this.f97891f = ivMark;
        this.f97892g = optionCustomTime;
        this.f97893h = optionFiveHours;
        this.f97894i = optionGroup;
        this.f97895j = optionOneHour;
        this.f97896k = optionOneMinute;
        this.f97897l = optionThreeHours;
        this.f97898m = optionToday;
        this.f97899n = optionTwoHours;
        this.f97900o = optionTwoMinutes;
        this.f97901p = pbLoading;
        this.f97902q = tvContent;
        this.f97903r = tvTitle;
    }

    @o0
    public static f0 a(@o0 View rootView) {
        View viewA;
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
                i10 = e1.k.x3;
                ConstraintLayout constraintLayout = (ConstraintLayout) a4.c.a(rootView, i10);
                if (constraintLayout != null && (viewA = a4.c.a(rootView, (i10 = e1.k.p4))) != null) {
                    i10 = e1.k.z9;
                    ImageView imageView = (ImageView) a4.c.a(rootView, i10);
                    if (imageView != null) {
                        i10 = e1.k.ud;
                        TextView textView3 = (TextView) a4.c.a(rootView, i10);
                        if (textView3 != null && (bottomSheetDialogOptionRadioButtonA = a4.c.a(rootView, (i10 = e1.k.wd))) != null) {
                            i10 = e1.k.yd;
                            RadioGroup radioGroup = (RadioGroup) a4.c.a(rootView, i10);
                            if (radioGroup != null && (bottomSheetDialogOptionRadioButtonA2 = a4.c.a(rootView, (i10 = e1.k.zd))) != null && (bottomSheetDialogOptionRadioButtonA3 = a4.c.a(rootView, (i10 = e1.k.Ad))) != null && (bottomSheetDialogOptionRadioButtonA4 = a4.c.a(rootView, (i10 = e1.k.Dd))) != null && (bottomSheetDialogOptionRadioButtonA5 = a4.c.a(rootView, (i10 = e1.k.Ed))) != null && (bottomSheetDialogOptionRadioButtonA6 = a4.c.a(rootView, (i10 = e1.k.Fd))) != null && (bottomSheetDialogOptionRadioButtonA7 = a4.c.a(rootView, (i10 = e1.k.Gd))) != null) {
                                i10 = e1.k.Yd;
                                ProgressBar progressBar = (ProgressBar) a4.c.a(rootView, i10);
                                if (progressBar != null) {
                                    i10 = e1.k.vl;
                                    TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                    if (textView4 != null) {
                                        i10 = e1.k.Hm;
                                        TextView textView5 = (TextView) a4.c.a(rootView, i10);
                                        if (textView5 != null) {
                                            return new f0((NestedScrollView) rootView, textView, textView2, constraintLayout, viewA, imageView, textView3, bottomSheetDialogOptionRadioButtonA, radioGroup, bottomSheetDialogOptionRadioButtonA2, bottomSheetDialogOptionRadioButtonA3, bottomSheetDialogOptionRadioButtonA4, bottomSheetDialogOptionRadioButtonA5, bottomSheetDialogOptionRadioButtonA6, bottomSheetDialogOptionRadioButtonA7, progressBar, textView4, textView5);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @o0
    public static f0 c(@o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @o0
    public static f0 d(@o0 LayoutInflater inflater, @q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(e1.n.S1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @o0
    public NestedScrollView b() {
        return this.f97886a;
    }

    @Override // a4.b
    @o0
    public View getRoot() {
        return this.f97886a;
    }
}