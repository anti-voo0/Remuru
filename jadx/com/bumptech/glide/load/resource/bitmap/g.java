package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: BitmapResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements com.bumptech.glide.load.engine.u<Bitmap>, com.bumptech.glide.load.engine.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f75704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f75705b;

    public g(@o0 Bitmap bitmap, @o0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        com.bumptech.glide.util.k.e(bitmap, "Bitmap must not be null");
        this.f75704a = bitmap;
        com.bumptech.glide.util.k.e(eVar, "BitmapPool must not be null");
        this.f75705b = eVar;
    }

    @q0
    public static g e(@q0 Bitmap bitmap, @o0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        if (bitmap == null) {
            return null;
        }
        return new g(bitmap, eVar);
    }

    @Override // com.bumptech.glide.load.engine.u
    public void a() {
        this.f75705b.e(this.f75704a);
    }

    @Override // com.bumptech.glide.load.engine.q
    public void b() {
        this.f75704a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f75704a;
    }

    @Override // com.bumptech.glide.load.engine.u
    public int m() {
        return com.bumptech.glide.util.m.h(this.f75704a);
    }
}