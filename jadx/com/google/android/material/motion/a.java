package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.activity.m;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: MaterialBackAnimationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public abstract class a<V extends View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f79815g = "MaterialBackHelper";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f79816h = 300;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f79817i = 150;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f79818j = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final TimeInterpolator f79819a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    protected final V f79820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f79821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f79822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f79823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private m f79824f;

    public a(@o0 V v10) {
        this.f79820b = v10;
        Context context = v10.getContext();
        this.f79821c = com.google.android.material.resources.b.h(context, a.c.O9, 300);
        this.f79822d = com.google.android.material.resources.b.h(context, a.c.T9, 150);
        this.f79823e = com.google.android.material.resources.b.h(context, a.c.S9, 100);
    }

    public float a(float f10) {
        return this.f79819a.getInterpolation(f10);
    }

    @q0
    protected m b() {
        m mVar = this.f79824f;
        this.f79824f = null;
        return mVar;
    }

    @q0
    public m c() {
        m mVar = this.f79824f;
        this.f79824f = null;
        return mVar;
    }

    protected void d(@o0 m mVar) {
        this.f79824f = mVar;
    }

    @q0
    protected m e(@o0 m mVar) {
        m mVar2 = this.f79824f;
        this.f79824f = mVar;
        return mVar2;
    }
}