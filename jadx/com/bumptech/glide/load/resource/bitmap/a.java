package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.o0;
import java.io.IOException;

/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<DataType> implements com.bumptech.glide.load.k<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.k<DataType, Bitmap> f75660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f75661b;

    public a(Context context, com.bumptech.glide.load.k<DataType, Bitmap> kVar) {
        this(context.getResources(), kVar);
    }

    @Override // com.bumptech.glide.load.k
    public boolean a(@o0 DataType datatype, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return this.f75660a.a(datatype, iVar);
    }

    @Override // com.bumptech.glide.load.k
    public com.bumptech.glide.load.engine.u<BitmapDrawable> b(@o0 DataType datatype, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return y.e(this.f75661b, this.f75660a.b(datatype, i10, i11, iVar));
    }

    @Deprecated
    public a(Resources resources, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.k<DataType, Bitmap> kVar) {
        this(resources, kVar);
    }

    public a(@o0 Resources resources, @o0 com.bumptech.glide.load.k<DataType, Bitmap> kVar) {
        com.bumptech.glide.util.k.e(resources, "Argument must not be null");
        this.f75661b = resources;
        com.bumptech.glide.util.k.e(kVar, "Argument must not be null");
        this.f75660a = kVar;
    }
}