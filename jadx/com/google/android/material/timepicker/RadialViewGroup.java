package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
class RadialViewGroup extends ConstraintLayout {
    private static final String M = "skip";
    static final int Q = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final int f81330p0 = 2;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    static final float f81331p1 = 0.66f;
    private final Runnable H;
    private int I;
    private com.google.android.material.shape.k L;

    public RadialViewGroup(@o0 Context context) {
        this(context, null);
    }

    private void b0(List<View> list, androidx.constraintlayout.widget.e eVar, int i10) {
        Iterator<View> it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            eVar.M(it.next().getId(), a.h.f105737t, i10, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable c0() {
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k();
        this.L = kVar;
        kVar.z0(new com.google.android.material.shape.o(0.5f));
        this.L.D0(ColorStateList.valueOf(-1));
        return this.L;
    }

    private static boolean g0(View view) {
        return "skip".equals(view.getTag());
    }

    private void i0() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.H);
            handler.post(this.H);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        i0();
    }

    @androidx.annotation.r
    int d0(int i10) {
        return i10 == 2 ? Math.round(this.I * f81331p1) : this.I;
    }

    @androidx.annotation.r
    public int e0() {
        return this.I;
    }

    public void f0(@androidx.annotation.r int i10) {
        this.I = i10;
        h0();
    }

    protected void h0() {
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        eVar.H(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != a.h.f105737t && !"skip".equals(childAt.getTag())) {
                int i11 = (Integer) childAt.getTag(a.h.B0);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            b0((List) entry.getValue(), eVar, d0(((Integer) entry.getKey()).intValue()));
        }
        eVar.r(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        h0();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        i0();
    }

    @Override // android.view.View
    public void setBackgroundColor(@androidx.annotation.l int i10) {
        this.L.D0(ColorStateList.valueOf(i10));
    }

    public RadialViewGroup(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadialViewGroup(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(a.k.H, this);
        setBackground(c0());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106673wa, i10, 0);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106688xa, 0);
        this.H = new Runnable() { // from class: com.google.android.material.timepicker.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f81392a.h0();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}