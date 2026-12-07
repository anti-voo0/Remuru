package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.color.u;
import com.google.android.material.motion.k;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class SnackbarContentLayout extends LinearLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f80957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f80958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private Button f80959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f80960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80961e;

    public SnackbarContentLayout(@o0 Context context) {
        this(context, null);
    }

    private static void h(@o0 View view, int i10, int i11) {
        if (view.isPaddingRelative()) {
            view.setPaddingRelative(view.getPaddingStart(), i10, view.getPaddingEnd(), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean i(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f80957a.getPaddingTop() == i11 && this.f80957a.getPaddingBottom() == i12) {
            return z10;
        }
        h(this.f80957a, i11, i12);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i10, int i11) {
        this.f80957a.setAlpha(0.0f);
        long j10 = i11;
        long j11 = i10;
        this.f80957a.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f80960d).setStartDelay(j11).start();
        if (this.f80958b.getVisibility() == 0) {
            this.f80958b.setAlpha(0.0f);
            this.f80958b.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f80960d).setStartDelay(j11).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i10, int i11) {
        this.f80957a.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.f80957a.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f80960d).setStartDelay(j11).start();
        if (this.f80958b.getVisibility() == 0) {
            this.f80958b.setAlpha(1.0f);
            this.f80958b.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f80960d).setStartDelay(j11).start();
        }
    }

    public Button c() {
        return this.f80958b;
    }

    @q0
    public Button d() {
        return this.f80959c;
    }

    public TextView e() {
        return this.f80957a;
    }

    public void f(int i10) {
        this.f80961e = i10;
    }

    void g(float f10) {
        if (f10 != 1.0f) {
            this.f80958b.setTextColor(u.t(u.d(this, a.c.f104679s2), this.f80958b.getCurrentTextColor(), f10));
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f80957a = (TextView) findViewById(a.h.D2);
        this.f80958b = (Button) findViewById(a.h.C2);
        this.f80959c = (Button) findViewById(a.h.f105763z1);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(a.f.T);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(a.f.S);
        Layout layout = this.f80957a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f80961e <= 0 || this.f80958b.getMeasuredWidth() <= this.f80961e) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!i(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!i(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public SnackbarContentLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f80960d = k.g(context, a.c.f104416aa, com.google.android.material.animation.c.f77798b);
    }
}