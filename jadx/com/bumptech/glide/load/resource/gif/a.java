package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.gifdecoder.a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.k;
import com.bumptech.glide.util.m;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements k<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f75811f = "BufferGifDecoder";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C0800a f75812g = new C0800a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f75813h = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f75814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f75815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f75816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0800a f75817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.resource.gif.b f75818e;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.gif.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    @m1
    static class C0800a {
        C0800a() {
        }

        com.bumptech.glide.gifdecoder.a a(a.InterfaceC0782a interfaceC0782a, com.bumptech.glide.gifdecoder.c cVar, ByteBuffer byteBuffer, int i10) {
            return new com.bumptech.glide.gifdecoder.f(interfaceC0782a, cVar, byteBuffer, i10);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    @m1
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<com.bumptech.glide.gifdecoder.d> f75819a = m.f(0);

        b() {
        }

        synchronized com.bumptech.glide.gifdecoder.d a(ByteBuffer byteBuffer) {
            com.bumptech.glide.gifdecoder.d dVarPoll;
            try {
                dVarPoll = this.f75819a.poll();
                if (dVarPoll == null) {
                    dVarPoll = new com.bumptech.glide.gifdecoder.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVarPoll.q(byteBuffer);
        }

        synchronized void b(com.bumptech.glide.gifdecoder.d dVar) {
            dVar.a();
            this.f75819a.offer(dVar);
        }
    }

    public a(Context context) {
        this(context, com.bumptech.glide.b.d(context).m().g(), com.bumptech.glide.b.d(context).g(), com.bumptech.glide.b.d(context).f());
    }

    @q0
    private e c(ByteBuffer byteBuffer, int i10, int i11, com.bumptech.glide.gifdecoder.d dVar, com.bumptech.glide.load.i iVar) {
        long jB = com.bumptech.glide.util.g.b();
        try {
            com.bumptech.glide.gifdecoder.c cVarD = dVar.d();
            if (cVarD.b() > 0 && cVarD.c() == 0) {
                Bitmap.Config config = iVar.a(i.f75866a) == com.bumptech.glide.load.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                com.bumptech.glide.gifdecoder.a aVarA = this.f75817d.a(this.f75818e, cVarD, byteBuffer, e(cVarD, i10, i11));
                com.bumptech.glide.gifdecoder.f fVar = (com.bumptech.glide.gifdecoder.f) aVarA;
                fVar.b(config);
                fVar.h();
                Bitmap nextFrame = fVar.getNextFrame();
                if (nextFrame != null) {
                    e eVar = new e(new c(this.f75814a, aVarA, com.bumptech.glide.load.resource.f.a(), i10, i11, nextFrame));
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        com.bumptech.glide.util.g.a(jB);
                    }
                    return eVar;
                }
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    com.bumptech.glide.util.g.a(jB);
                    return null;
                }
            } else if (Log.isLoggable("BufferGifDecoder", 2)) {
                com.bumptech.glide.util.g.a(jB);
            }
            return null;
        } finally {
        }
    }

    private static int e(com.bumptech.glide.gifdecoder.c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.a() / i11, cVar.d() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        Log.isLoggable("BufferGifDecoder", 2);
        return iMax;
    }

    @Override // com.bumptech.glide.load.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(@o0 ByteBuffer byteBuffer, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        com.bumptech.glide.gifdecoder.d dVarA = this.f75816c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, dVarA, iVar);
        } finally {
            this.f75816c.b(dVarA);
        }
    }

    @Override // com.bumptech.glide.load.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(@o0 ByteBuffer byteBuffer, @o0 com.bumptech.glide.load.i iVar) throws IOException {
        return !((Boolean) iVar.a(i.f75867b)).booleanValue() && com.bumptech.glide.load.e.f(this.f75815b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this(context, list, eVar, bVar, f75813h, f75812g);
    }

    @m1
    a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar, b bVar2, C0800a c0800a) {
        this.f75814a = context.getApplicationContext();
        this.f75815b = list;
        this.f75817d = c0800a;
        this.f75818e = new com.bumptech.glide.load.resource.gif.b(eVar, bVar);
        this.f75816c = bVar2;
    }
}