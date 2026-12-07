package l5;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: CanvasCompat.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a {

    /* JADX INFO: renamed from: l5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CanvasCompat.java */
    public interface InterfaceC1207a {
        void a(@o0 Canvas canvas);
    }

    private a() {
    }

    public static int a(@o0 Canvas canvas, float f10, float f11, float f12, float f13, int i10) {
        return canvas.saveLayerAlpha(f10, f11, f12, f13, i10);
    }

    public static int b(@o0 Canvas canvas, @q0 RectF rectF, int i10) {
        return canvas.saveLayerAlpha(rectF, i10);
    }
}