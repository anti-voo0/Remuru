package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.o0;

/* JADX INFO: compiled from: BitmapDrawableResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.bumptech.glide.load.resource.drawable.b<BitmapDrawable> implements com.bumptech.glide.load.engine.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f75673b;

    public c(BitmapDrawable bitmapDrawable, com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        super(bitmapDrawable);
        this.f75673b = eVar;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void a() {
        this.f75673b.e(((BitmapDrawable) this.f75800a).getBitmap());
    }

    @Override // com.bumptech.glide.load.resource.drawable.b, com.bumptech.glide.load.engine.q
    public void b() {
        ((BitmapDrawable) this.f75800a).getBitmap().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.u
    public int m() {
        return com.bumptech.glide.util.m.h(((BitmapDrawable) this.f75800a).getBitmap());
    }
}