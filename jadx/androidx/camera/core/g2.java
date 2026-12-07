package androidx.camera.core;

import android.media.ImageReader;
import androidx.annotation.c1;

/* JADX INFO: compiled from: ImageReaderProxys.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class g2 {
    private g2() {
    }

    @androidx.annotation.o0
    public static androidx.camera.core.impl.w1 a(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }
}