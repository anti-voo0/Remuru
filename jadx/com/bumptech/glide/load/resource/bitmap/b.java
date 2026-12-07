package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.o0;
import java.io.File;

/* JADX INFO: compiled from: BitmapDrawableEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements com.bumptech.glide.load.l<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f75669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.l<Bitmap> f75670b;

    public b(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.l<Bitmap> lVar) {
        this.f75669a = eVar;
        this.f75670b = lVar;
    }

    @Override // com.bumptech.glide.load.l
    @o0
    public com.bumptech.glide.load.c b(@o0 com.bumptech.glide.load.i iVar) {
        return this.f75670b.b(iVar);
    }

    @Override // com.bumptech.glide.load.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@o0 com.bumptech.glide.load.engine.u<BitmapDrawable> uVar, @o0 File file, @o0 com.bumptech.glide.load.i iVar) {
        return this.f75670b.a((Bitmap) new g(uVar.get().getBitmap(), this.f75669a), file, iVar);
    }
}