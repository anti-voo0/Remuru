package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import androidx.annotation.c1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: ReversableAnimatedValueInterpolator.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class w implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f79691a;

    public w(@o0 TimeInterpolator timeInterpolator) {
        this.f79691a = timeInterpolator;
    }

    @o0
    public static TimeInterpolator a(boolean z10, @o0 TimeInterpolator timeInterpolator) {
        return z10 ? timeInterpolator : new w(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return 1.0f - this.f79691a.getInterpolation(f10);
    }
}