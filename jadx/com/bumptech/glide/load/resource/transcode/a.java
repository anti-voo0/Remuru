package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.i;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: BitmapBytesTranscoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f75872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f75873b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // com.bumptech.glide.load.resource.transcode.e
    @q0
    public u<byte[]> a(@o0 u<Bitmap> uVar, @o0 i iVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        uVar.get().compress(this.f75872a, this.f75873b, byteArrayOutputStream);
        uVar.a();
        return new b5.b(byteArrayOutputStream.toByteArray());
    }

    public a(@o0 Bitmap.CompressFormat compressFormat, int i10) {
        this.f75872a = compressFormat;
        this.f75873b = i10;
    }
}