package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.o0;

/* JADX INFO: compiled from: BitmapPool.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e {
    long a();

    void b(int i10);

    void c();

    void d(float f10);

    void e(Bitmap bitmap);

    @o0
    Bitmap f(int i10, int i11, Bitmap.Config config);

    @o0
    Bitmap g(int i10, int i11, Bitmap.Config config);
}