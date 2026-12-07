package androidx.camera.core.internal.compat;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ImageWriterCompatApi23Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(23)
final class b {
    private b() {
    }

    static void a(ImageWriter imageWriter) {
        imageWriter.close();
    }

    @o0
    static Image b(@o0 ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }

    @o0
    static ImageWriter c(@o0 Surface surface, @g0(from = 1) int i10) {
        return ImageWriter.newInstance(surface, i10);
    }

    static void d(@o0 ImageWriter imageWriter, @o0 Image image) {
        imageWriter.queueInputImage(image);
    }
}