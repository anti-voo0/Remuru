package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.util.Arrays;

/* JADX INFO: compiled from: AdjustedCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f80486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f80487b;

    public b(float f10, @o0 e eVar) {
        while (eVar instanceof b) {
            eVar = ((b) eVar).f80486a;
            f10 += ((b) eVar).f80487b;
        }
        this.f80486a = eVar;
        this.f80487b = f10;
    }

    @Override // com.google.android.material.shape.e
    public float a(@o0 RectF rectF) {
        return Math.max(0.0f, this.f80486a.a(rectF) + this.f80487b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f80486a.equals(bVar.f80486a) && this.f80487b == bVar.f80487b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f80486a, Float.valueOf(this.f80487b)});
    }
}