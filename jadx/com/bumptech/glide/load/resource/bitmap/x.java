package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import coil3.decode.j0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InputStreamBitmapImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(api = 28)
public final class x implements com.bumptech.glide.load.k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f75785a = new f();

    @Override // com.bumptech.glide.load.k
    public /* bridge */ /* synthetic */ boolean a(@o0 InputStream inputStream, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return true;
    }

    @Override // com.bumptech.glide.load.k
    @q0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> b(@o0 InputStream inputStream, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return this.f75785a.d(j0.a(com.bumptech.glide.util.a.b(inputStream)), i10, i11, iVar);
    }

    public boolean d(@o0 InputStream inputStream, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return true;
    }
}