package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements com.bumptech.glide.load.k<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f75720a;

    public j(p pVar) {
        this.f75720a = pVar;
    }

    @Override // com.bumptech.glide.load.k
    public /* bridge */ /* synthetic */ boolean a(@o0 ByteBuffer byteBuffer, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        d(byteBuffer, iVar);
        return true;
    }

    @Override // com.bumptech.glide.load.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> b(@o0 ByteBuffer byteBuffer, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return this.f75720a.f(com.bumptech.glide.util.a.f(byteBuffer), i10, i11, iVar);
    }

    public boolean d(@o0 ByteBuffer byteBuffer, @o0 com.bumptech.glide.load.i iVar) {
        this.f75720a.getClass();
        return true;
    }
}