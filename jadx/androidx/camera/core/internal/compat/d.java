package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.view.Surface;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ImageWriterCompatApi29Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(29)
final class d {
    private d() {
    }

    @o0
    static ImageWriter a(@o0 Surface surface, @g0(from = 1) int i10, int i11) {
        return ImageWriter.newInstance(surface, i10, i11);
    }
}