package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.util.Arrays;

/* JADX INFO: compiled from: RelativeCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f80606a;

    public o(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        this.f80606a = f10;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static o b(@o0 RectF rectF, @o0 e eVar) {
        return eVar instanceof o ? (o) eVar : new o(eVar.a(rectF) / c(rectF));
    }

    private static float c(@o0 RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // com.google.android.material.shape.e
    public float a(@o0 RectF rectF) {
        return this.f80606a * c(rectF);
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public float d() {
        return this.f80606a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f80606a == ((o) obj).f80606a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f80606a)});
    }

    public String toString() {
        return android.support.v4.media.b.a(new StringBuilder(), (int) (this.f80606a * 100.0f), "%");
    }
}