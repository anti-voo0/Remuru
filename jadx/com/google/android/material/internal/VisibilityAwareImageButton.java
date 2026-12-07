package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.annotation.c1;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
@SuppressLint({"AppCompatCustomView"})
public class VisibilityAwareImageButton extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79535a;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    public final int l() {
        return this.f79535a;
    }

    public final void o(int i10, boolean z10) {
        super.setVisibility(i10);
        if (z10) {
            this.f79535a = i10;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        o(i10, true);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79535a = getVisibility();
    }
}