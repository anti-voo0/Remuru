package com.nostra13.universalimageloader.core.display;

import android.graphics.Bitmap;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import com.nostra13.universalimageloader.core.display.d;

/* JADX INFO: compiled from: RoundedVignetteBitmapDisplayer.java */
/* JADX INFO: loaded from: classes5.dex */
public class e extends d {

    /* JADX INFO: compiled from: RoundedVignetteBitmapDisplayer.java */
    protected static class a extends d.a {
        a(Bitmap bitmap, int i10, int i11) {
            super(bitmap, i10, i11);
        }

        @Override // com.nostra13.universalimageloader.core.display.d.a, android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            RadialGradient radialGradient = new RadialGradient(this.f93240c.centerX(), (this.f93240c.centerY() * 1.0f) / 0.7f, 1.3f * this.f93240c.centerX(), new int[]{0, 0, 2130706432}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            Matrix matrix = new Matrix();
            matrix.setScale(1.0f, 0.7f);
            radialGradient.setLocalMatrix(matrix);
            this.f93243f.setShader(new ComposeShader(this.f93242e, radialGradient, PorterDuff.Mode.SRC_OVER));
        }
    }

    public e(int i10, int i11) {
        super(i10, i11);
    }

    @Override // com.nostra13.universalimageloader.core.display.d, com.nostra13.universalimageloader.core.display.a
    public void a(Bitmap bitmap, com.nostra13.universalimageloader.core.imageaware.a aVar, com.nostra13.universalimageloader.core.assist.f fVar) {
        if (!(aVar instanceof com.nostra13.universalimageloader.core.imageaware.b)) {
            throw new IllegalArgumentException("ImageAware should wrap ImageView. ImageViewAware is expected.");
        }
        aVar.d(new a(bitmap, this.f93236a, this.f93237b));
    }
}