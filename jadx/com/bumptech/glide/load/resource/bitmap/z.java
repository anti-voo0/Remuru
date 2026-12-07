package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.io.IOException;

/* JADX INFO: compiled from: ParcelFileDescriptorBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(21)
public final class z implements com.bumptech.glide.load.k<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f75788a;

    public z(p pVar) {
        this.f75788a = pVar;
    }

    @Override // com.bumptech.glide.load.k
    public /* bridge */ /* synthetic */ boolean a(@o0 ParcelFileDescriptor parcelFileDescriptor, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        d(parcelFileDescriptor, iVar);
        return true;
    }

    @Override // com.bumptech.glide.load.k
    @q0
    public com.bumptech.glide.load.engine.u<Bitmap> b(@o0 ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return this.f75788a.d(parcelFileDescriptor, i10, i11, iVar);
    }

    @q0
    public com.bumptech.glide.load.engine.u<Bitmap> c(@o0 ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return this.f75788a.d(parcelFileDescriptor, i10, i11, iVar);
    }

    public boolean d(@o0 ParcelFileDescriptor parcelFileDescriptor, @o0 com.bumptech.glide.load.i iVar) {
        this.f75788a.getClass();
        return true;
    }
}