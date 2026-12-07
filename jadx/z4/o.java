package z4;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: ImageUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {
    private o() {
    }

    public static void a(ImageView imageView, Object obj) {
        if (obj == null) {
            return;
        }
        Drawable drawable = obj instanceof Drawable ? (Drawable) obj : obj instanceof Integer ? androidx.core.content.e.getDrawable(imageView.getContext(), ((Integer) obj).intValue()) : null;
        if (drawable == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }
}