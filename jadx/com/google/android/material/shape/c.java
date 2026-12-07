package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.util.Arrays;

/* JADX INFO: compiled from: ClampedCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f80505a;

    public c(float f10) {
        this.f80505a = f10;
    }

    @o0
    public static c b(@o0 a aVar) {
        return new c(aVar.b());
    }

    private static float c(@o0 RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // com.google.android.material.shape.e
    public float a(@o0 RectF rectF) {
        return o1.a.d(this.f80505a, 0.0f, c(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f80505a == ((c) obj).f80505a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f80505a)});
    }
}