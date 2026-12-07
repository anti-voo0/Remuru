package com.google.android.material.animation;

import android.util.Property;
import android.view.ViewGroup;
import androidx.annotation.o0;
import k5.a;

/* JADX INFO: compiled from: ChildrenAlphaProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends Property<ViewGroup, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Property<ViewGroup, Float> f77803a = new f("childrenAlpha");

    private f(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    @o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(@o0 ViewGroup viewGroup) {
        Float f10 = (Float) viewGroup.getTag(a.h.f105707l1);
        return f10 != null ? f10 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(@o0 ViewGroup viewGroup, @o0 Float f10) {
        float fFloatValue = f10.floatValue();
        viewGroup.setTag(a.h.f105707l1, f10);
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            viewGroup.getChildAt(i10).setAlpha(fFloatValue);
        }
    }
}