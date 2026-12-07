package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.o0;
import java.util.Arrays;

/* JADX INFO: compiled from: AbsoluteCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f80480a;

    public a(float f10) {
        this.f80480a = f10;
    }

    @Override // com.google.android.material.shape.e
    public float a(@o0 RectF rectF) {
        return this.f80480a;
    }

    public float b() {
        return this.f80480a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f80480a == ((a) obj).f80480a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f80480a)});
    }

    public String toString() {
        return this.f80480a + "px";
    }
}