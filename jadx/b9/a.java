package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.f;
import com.sand.airdroidkid.common.ui.custom.BottomSheetDialogOptionRadioButton;

/* JADX INFO: compiled from: ActivityAboutFeedbackBugItemBottomsheetBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class a implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ConstraintLayout f66344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final BottomSheetDialogOptionRadioButton f66345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final BottomSheetDialogOptionRadioButton f66346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final BottomSheetDialogOptionRadioButton f66347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final BottomSheetDialogOptionRadioButton f66348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final RadioGroup f66349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66352i;

    private a(@androidx.annotation.o0 ConstraintLayout rootView, @androidx.annotation.o0 BottomSheetDialogOptionRadioButton btFeedBackItemBinding, @androidx.annotation.o0 BottomSheetDialogOptionRadioButton btFeedBackItemBugReport, @androidx.annotation.o0 BottomSheetDialogOptionRadioButton btFeedBackItemOther, @androidx.annotation.o0 BottomSheetDialogOptionRadioButton btFeedBackItemSuggest, @androidx.annotation.o0 RadioGroup optionGroup, @androidx.annotation.o0 TextView tvCancel, @androidx.annotation.o0 TextView tvFeedBackItemTitle, @androidx.annotation.o0 TextView tvOK) {
        this.f66344a = rootView;
        this.f66345b = btFeedBackItemBinding;
        this.f66346c = btFeedBackItemBugReport;
        this.f66347d = btFeedBackItemOther;
        this.f66348e = btFeedBackItemSuggest;
        this.f66349f = optionGroup;
        this.f66350g = tvCancel;
        this.f66351h = tvFeedBackItemTitle;
        this.f66352i = tvOK;
    }

    @androidx.annotation.o0
    public static a a(@androidx.annotation.o0 View rootView) {
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA2;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA3;
        int i10 = f.j.l2;
        BottomSheetDialogOptionRadioButton bottomSheetDialogOptionRadioButtonA4 = a4.c.a(rootView, i10);
        if (bottomSheetDialogOptionRadioButtonA4 != null && (bottomSheetDialogOptionRadioButtonA = a4.c.a(rootView, (i10 = f.j.m2))) != null && (bottomSheetDialogOptionRadioButtonA2 = a4.c.a(rootView, (i10 = f.j.p2))) != null && (bottomSheetDialogOptionRadioButtonA3 = a4.c.a(rootView, (i10 = f.j.q2))) != null) {
            i10 = f.j.Bb;
            RadioGroup radioGroup = (RadioGroup) a4.c.a(rootView, i10);
            if (radioGroup != null) {
                i10 = f.j.Th;
                TextView textView = (TextView) a4.c.a(rootView, i10);
                if (textView != null) {
                    i10 = f.j.ei;
                    TextView textView2 = (TextView) a4.c.a(rootView, i10);
                    if (textView2 != null) {
                        i10 = f.j.xi;
                        TextView textView3 = (TextView) a4.c.a(rootView, i10);
                        if (textView3 != null) {
                            return new a((ConstraintLayout) rootView, bottomSheetDialogOptionRadioButtonA4, bottomSheetDialogOptionRadioButtonA, bottomSheetDialogOptionRadioButtonA2, bottomSheetDialogOptionRadioButtonA3, radioGroup, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static a c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static a d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.E, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public ConstraintLayout b() {
        return this.f66344a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66344a;
    }
}