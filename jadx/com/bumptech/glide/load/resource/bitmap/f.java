package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Log;
import androidx.annotation.x0;
import java.io.IOException;

/* JADX INFO: compiled from: BitmapImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(api = 28)
public final class f extends com.bumptech.glide.load.resource.d<Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75689d = "BitmapImageDecoder";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f75690c = new com.bumptech.glide.load.engine.bitmap_recycle.f();

    @Override // com.bumptech.glide.load.resource.d
    protected com.bumptech.glide.load.engine.u<Bitmap> c(ImageDecoder.Source source, int i10, int i11, ImageDecoder$OnHeaderDecodedListener imageDecoder$OnHeaderDecodedListener) throws IOException {
        Bitmap bitmapA = androidx.core.graphics.k.a(source, imageDecoder$OnHeaderDecodedListener);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapA.getWidth();
            bitmapA.getHeight();
        }
        return new g(bitmapA, this.f75690c);
    }
}