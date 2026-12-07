package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.view.Gravity;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: compiled from: RoundedBitmapDrawableFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42962a = "RoundedBitmapDrawableFa";

    /* JADX INFO: compiled from: RoundedBitmapDrawableFactory.java */
    private static class a extends g {
        a(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        @Override // androidx.core.graphics.drawable.g
        void f(int i10, int i11, int i12, Rect rect, Rect rect2) {
            Gravity.apply(i10, i11, i12, rect, rect2, 0);
        }

        @Override // androidx.core.graphics.drawable.g
        public boolean h() {
            Bitmap bitmap = this.f42949a;
            return bitmap != null && bitmap.hasMipMap();
        }

        @Override // androidx.core.graphics.drawable.g
        public void o(boolean z10) {
            Bitmap bitmap = this.f42949a;
            if (bitmap != null) {
                bitmap.setHasMipMap(z10);
                invalidateSelf();
            }
        }
    }

    private h() {
    }

    public static g a(Resources resources, Bitmap bitmap) {
        return new f(resources, bitmap);
    }

    public static g b(Resources resources, InputStream inputStream) {
        f fVar = new f(resources, BitmapFactory.decodeStream(inputStream));
        if (fVar.f42949a == null) {
            Objects.toString(inputStream);
        }
        return fVar;
    }

    public static g c(Resources resources, String str) {
        return new f(resources, BitmapFactory.decodeFile(str));
    }
}