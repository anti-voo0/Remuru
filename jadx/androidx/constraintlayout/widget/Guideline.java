package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.o0;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes2.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41026a;

    public Guideline(Context context) {
        super(context);
        this.f41026a = true;
        super.setVisibility(8);
    }

    public void a(boolean z10) {
        this.f41026a = z10;
    }

    public void b(int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        if (this.f41026a && layoutParams.f40923a == i10) {
            return;
        }
        layoutParams.f40923a = i10;
        setLayoutParams(layoutParams);
    }

    public void c(int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        if (this.f41026a && layoutParams.f40925b == i10) {
            return;
        }
        layoutParams.f40925b = i10;
        setLayoutParams(layoutParams);
    }

    public void d(float f10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        if (this.f41026a && layoutParams.f40927c == f10) {
            return;
        }
        layoutParams.f40927c = f10;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@o0 Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41026a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41026a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f41026a = true;
        super.setVisibility(8);
    }
}