package com.google.android.material.animation;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.o0;

/* JADX INFO: compiled from: MatrixEvaluator.java */
/* JADX INFO: loaded from: classes4.dex */
public class i implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f77806a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f77807b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f77808c = new Matrix();

    @Override // android.animation.TypeEvaluator
    @o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix evaluate(float f10, @o0 Matrix matrix, @o0 Matrix matrix2) {
        matrix.getValues(this.f77806a);
        matrix2.getValues(this.f77807b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f77807b;
            float f11 = fArr[i10];
            float f12 = this.f77806a[i10];
            fArr[i10] = androidx.appcompat.graphics.drawable.d.a(f11, f12, f10, f12);
        }
        this.f77808c.setValues(this.f77807b);
        return this.f77808c;
    }
}