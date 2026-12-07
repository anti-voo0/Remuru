package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import com.bumptech.glide.load.resource.bitmap.p;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class e0 implements com.bumptech.glide.load.k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f75685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f75686b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements p.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f75687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.util.d f75688b;

        a(a0 a0Var, com.bumptech.glide.util.d dVar) {
            this.f75687a = a0Var;
            this.f75688b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void a() {
            this.f75687a.b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void b(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionB = this.f75688b.b();
            if (iOExceptionB != null) {
                if (bitmap == null) {
                    throw iOExceptionB;
                }
                eVar.e(bitmap);
                throw iOExceptionB;
            }
        }
    }

    public e0(p pVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f75685a = pVar;
        this.f75686b = bVar;
    }

    @Override // com.bumptech.glide.load.k
    public /* bridge */ /* synthetic */ boolean a(@o0 InputStream inputStream, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        d(inputStream, iVar);
        return true;
    }

    @Override // com.bumptech.glide.load.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> b(@o0 InputStream inputStream, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        boolean z10;
        a0 a0Var;
        if (inputStream instanceof a0) {
            a0Var = (a0) inputStream;
            z10 = false;
        } else {
            z10 = true;
            a0Var = new a0(inputStream, this.f75686b);
        }
        com.bumptech.glide.util.d dVarC = com.bumptech.glide.util.d.c(a0Var);
        try {
            com.bumptech.glide.load.engine.u<Bitmap> uVarG = this.f75685a.g(new com.bumptech.glide.util.i(dVarC), i10, i11, iVar, new a(a0Var, dVarC));
            dVarC.release();
            if (z10) {
                a0Var.release();
            }
            return uVarG;
        } finally {
        }
    }

    public boolean d(@o0 InputStream inputStream, @o0 com.bumptech.glide.load.i iVar) {
        this.f75685a.getClass();
        return true;
    }
}