package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.q;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.w0;
import com.airbnb.lottie.x0;

/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends b {
    private final Paint H;
    private final Rect I;
    private final Rect J;

    @q0
    private final x0 K;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> L;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Bitmap, Bitmap> M;

    d(w0 w0Var, e eVar) {
        super(w0Var, eVar);
        this.H = new com.airbnb.lottie.animation.a(3);
        this.I = new Rect();
        this.J = new Rect();
        this.K = w0Var.Z(eVar.m());
    }

    @q0
    private Bitmap N() {
        Bitmap bitmap;
        com.airbnb.lottie.animation.keyframe.a<Bitmap, Bitmap> aVar = this.M;
        if (aVar != null && (bitmap = (Bitmap) aVar.h()) != null) {
            return bitmap;
        }
        Bitmap bitmapQ = this.f70555p.Q(this.f70556q.m());
        if (bitmapQ != null) {
            return bitmapQ;
        }
        x0 x0Var = this.K;
        if (x0Var != null) {
            return x0Var.a();
        }
        return null;
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.animation.content.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        if (this.K != null) {
            float fE = com.airbnb.lottie.utils.j.e();
            rectF.set(0.0f, 0.0f, this.K.f() * fE, this.K.d() * fE);
            this.f70554o.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        super.g(t10, jVar);
        if (t10 == b1.K) {
            if (jVar == null) {
                this.L = null;
                return;
            } else {
                this.L = new q(jVar, null);
                return;
            }
        }
        if (t10 == b1.N) {
            if (jVar == null) {
                this.M = null;
            } else {
                this.M = new q(jVar, null);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.b
    public void t(@o0 Canvas canvas, Matrix matrix, int i10) {
        Bitmap bitmapN = N();
        if (bitmapN == null || bitmapN.isRecycled() || this.K == null) {
            return;
        }
        float fE = com.airbnb.lottie.utils.j.e();
        this.H.setAlpha(i10);
        com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.L;
        if (aVar != null) {
            this.H.setColorFilter((ColorFilter) aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.I.set(0, 0, bitmapN.getWidth(), bitmapN.getHeight());
        if (this.f70555p.a0()) {
            this.J.set(0, 0, (int) (this.K.f() * fE), (int) (this.K.d() * fE));
        } else {
            this.J.set(0, 0, (int) (bitmapN.getWidth() * fE), (int) (bitmapN.getHeight() * fE));
        }
        canvas.drawBitmap(bitmapN, this.I, this.J, this.H);
        canvas.restore();
    }
}