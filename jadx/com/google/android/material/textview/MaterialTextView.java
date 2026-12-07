package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.i1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.resources.b;
import com.google.android.material.resources.c;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(@o0 Context context) {
        this(context, null);
    }

    private void P(@o0 Resources.Theme theme, int i10) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i10, a.o.f106385d8);
        int iT = T(getContext(), typedArrayObtainStyledAttributes, a.o.f106431g8, a.o.f106461i8);
        typedArrayObtainStyledAttributes.recycle();
        if (iT >= 0) {
            setLineHeight(iT);
        }
    }

    private static boolean Q(Context context) {
        return b.c(context, a.c.Qd, true);
    }

    private static int R(@o0 Resources.Theme theme, @q0 AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, a.o.f106476j8, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.o.f106491k8, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private void S(@q0 AttributeSet attributeSet, int i10, int i11) {
        int iR;
        Context context = getContext();
        if (Q(context)) {
            Resources.Theme theme = context.getTheme();
            if (U(context, theme, attributeSet, i10, i11) || (iR = R(theme, attributeSet, i10, i11)) == -1) {
                return;
            }
            P(theme, iR);
        }
    }

    private static int T(@o0 Context context, @o0 TypedArray typedArray, @o0 @i1 int... iArr) {
        int iD = -1;
        for (int i10 = 0; i10 < iArr.length && iD < 0; i10++) {
            iD = c.d(context, typedArray, iArr[i10], -1);
        }
        return iD;
    }

    private static boolean U(@o0 Context context, @o0 Resources.Theme theme, @q0 AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, a.o.f106476j8, i10, i11);
        int iT = T(context, typedArrayObtainStyledAttributes, a.o.f106506l8, a.o.f106521m8);
        typedArrayObtainStyledAttributes.recycle();
        return iT != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(@o0 Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (Q(context)) {
            P(context.getTheme(), i10);
        }
    }

    public MaterialTextView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public MaterialTextView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(q5.a.d(context, attributeSet, i10, 0), attributeSet, i10);
        S(attributeSet, i10, 0);
    }

    @Deprecated
    public MaterialTextView(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        S(attributeSet, i10, i11);
    }
}