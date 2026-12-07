package com.google.android.material.button;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.y1;
import com.google.android.material.button.MaterialButton;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialSplitButton extends MaterialButtonGroup {
    private static final int A = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f78346z = a.n.sh;

    public MaterialSplitButton(@o0 Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.button.MaterialButtonGroup, android.view.ViewGroup
    public void addView(@o0 View view, int i10, @q0 ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            throw new IllegalArgumentException("MaterialSplitButton can only hold MaterialButtons.");
        }
        if (getChildCount() > 2) {
            throw new IllegalArgumentException("MaterialSplitButton can only hold two MaterialButtons.");
        }
        final MaterialButton materialButton = (MaterialButton) view;
        super.addView(view, i10, layoutParams);
        if (indexOfChild(view) == 1) {
            materialButton.C0(true);
            materialButton.B0(Button.class.getName());
            y1.B2(materialButton, getResources().getString(materialButton.isChecked() ? a.m.f105926u0 : a.m.f105923t0));
            materialButton.y(new MaterialButton.c() { // from class: com.google.android.material.button.l
                @Override // com.google.android.material.button.MaterialButton.c
                public final void a(MaterialButton materialButton2, boolean z10) {
                    y1.B2(materialButton, this.f78384a.getResources().getString(z10 ? a.m.f105926u0 : a.m.f105923t0));
                }
            });
        }
    }

    public MaterialSplitButton(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104551j9);
    }

    public MaterialSplitButton(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(q5.a.d(context, attributeSet, i10, f78346z), attributeSet, i10);
    }
}