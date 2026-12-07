package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;
import androidx.compose.material3.bb;

/* JADX INFO: compiled from: LookupTableInterpolator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f46558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f46559b;

    protected d(float[] fArr) {
        this.f46558a = fArr;
        this.f46559b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f46558a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f46559b;
        float fA = bb.a(iMin, f11, f10, f11);
        float[] fArr2 = this.f46558a;
        float f12 = fArr2[iMin];
        return androidx.appcompat.graphics.drawable.d.a(fArr2[iMin + 1], f12, fA, f12);
    }
}