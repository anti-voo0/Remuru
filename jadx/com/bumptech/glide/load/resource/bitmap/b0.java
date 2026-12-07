package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b0 implements com.bumptech.glide.load.k<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.resource.drawable.e f75671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f75672b;

    public b0(com.bumptech.glide.load.resource.drawable.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.e eVar2) {
        this.f75671a = eVar;
        this.f75672b = eVar2;
    }

    @Override // com.bumptech.glide.load.k
    @q0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> b(@o0 Uri uri, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        com.bumptech.glide.load.engine.u<Drawable> uVarC = this.f75671a.b(uri, i10, i11, iVar);
        if (uVarC == null) {
            return null;
        }
        return q.a(this.f75672b, ((com.bumptech.glide.load.resource.drawable.b) uVarC).get(), i10, i11);
    }

    @Override // com.bumptech.glide.load.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@o0 Uri uri, @o0 com.bumptech.glide.load.i iVar) {
        return "android.resource".equals(uri.getScheme());
    }
}