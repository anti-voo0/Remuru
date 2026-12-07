package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import java.io.IOException;

/* JADX INFO: compiled from: UnitBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements com.bumptech.glide.load.k<Bitmap, Bitmap> {

    /* JADX INFO: compiled from: UnitBitmapDecoder.java */
    private static final class a implements com.bumptech.glide.load.engine.u<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f75706a;

        a(@o0 Bitmap bitmap) {
            this.f75706a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.u
        public void a() {
        }

        @o0
        public Bitmap b() {
            return this.f75706a;
        }

        @Override // com.bumptech.glide.load.engine.u
        @o0
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.u
        @o0
        public Bitmap get() {
            return this.f75706a;
        }

        @Override // com.bumptech.glide.load.engine.u
        public int m() {
            return com.bumptech.glide.util.m.h(this.f75706a);
        }
    }

    @Override // com.bumptech.glide.load.k
    public /* bridge */ /* synthetic */ boolean a(@o0 Bitmap bitmap, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return true;
    }

    @Override // com.bumptech.glide.load.k
    public com.bumptech.glide.load.engine.u<Bitmap> b(@o0 Bitmap bitmap, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return new a(bitmap);
    }

    public com.bumptech.glide.load.engine.u<Bitmap> c(@o0 Bitmap bitmap, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        return new a(bitmap);
    }

    public boolean d(@o0 Bitmap bitmap, @o0 com.bumptech.glide.load.i iVar) {
        return true;
    }
}