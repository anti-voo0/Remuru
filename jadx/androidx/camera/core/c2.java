package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.internal.utils.ImageUtil;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface c2 extends AutoCloseable {

    /* JADX INFO: compiled from: ImageProxy.java */
    public interface a {
        int a();

        int b();

        @androidx.annotation.o0
        ByteBuffer getBuffer();
    }

    @androidx.annotation.o0
    Rect b4();

    @Override // java.lang.AutoCloseable
    void close();

    int getFormat();

    int getHeight();

    int getWidth();

    @androidx.annotation.q0
    @o0
    Image i0();

    @androidx.annotation.o0
    y1 l2();

    @androidx.annotation.o0
    default Bitmap n2() {
        return ImageUtil.c(this);
    }

    void r3(@androidx.annotation.q0 Rect rect);

    @androidx.annotation.o0
    @SuppressLint({"ArrayReturn"})
    a[] w1();
}