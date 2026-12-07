package com.google.android.material.animation;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;
import androidx.annotation.o0;

/* JADX INFO: compiled from: ImageMatrixProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends Property<ImageView, Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f77805a;

    public h() {
        super(Matrix.class, "imageMatrixProperty");
        this.f77805a = new Matrix();
    }

    @Override // android.util.Property
    @o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix get(@o0 ImageView imageView) {
        this.f77805a.set(imageView.getImageMatrix());
        return this.f77805a;
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(@o0 ImageView imageView, @o0 Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}