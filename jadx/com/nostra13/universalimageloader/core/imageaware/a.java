package com.nostra13.universalimageloader.core.imageaware;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.nostra13.universalimageloader.core.assist.h;

/* JADX INFO: compiled from: ImageAware.java */
/* JADX INFO: loaded from: classes5.dex */
public interface a {
    h a();

    boolean b(Bitmap bitmap);

    View c();

    boolean d(Drawable drawable);

    boolean e();

    int getHeight();

    int getId();

    int getWidth();
}