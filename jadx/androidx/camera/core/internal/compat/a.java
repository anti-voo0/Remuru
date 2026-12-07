package androidx.camera.core.internal.compat;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.view.Surface;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ImageWriterCompat.java */
/* JADX INFO: loaded from: classes.dex */
@x0(23)
public final class a {
    private a() {
    }

    public static void a(@o0 ImageWriter imageWriter) {
        imageWriter.close();
    }

    @o0
    public static Image b(@o0 ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }

    @o0
    public static ImageWriter c(@o0 Surface surface, @g0(from = 1) int i10) {
        return ImageWriter.newInstance(surface, i10);
    }

    @o0
    public static ImageWriter d(@o0 Surface surface, @g0(from = 1) int i10, int i11) {
        return Build.VERSION.SDK_INT >= 29 ? d.a(surface, i10, i11) : c.a(surface, i10, i11);
    }

    public static void e(@o0 ImageWriter imageWriter, @o0 Image image) {
        imageWriter.queueInputImage(image);
    }
}