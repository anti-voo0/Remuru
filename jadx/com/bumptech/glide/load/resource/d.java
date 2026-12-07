package com.bumptech.glide.load.resource;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import coil3.decode.a0;
import coil3.decode.d0;
import coil3.decode.e0;
import coil3.decode.y;
import coil3.decode.z;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.j;
import com.bumptech.glide.load.k;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.v;
import java.io.IOException;

/* JADX INFO: compiled from: ImageDecoderResourceDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(api = 28)
public abstract class d<T> implements k<ImageDecoder.Source, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75789b = "ImageDecoder";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f75790a = v.a();

    /* JADX INFO: compiled from: ImageDecoderResourceDecoder.java */
    class a implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f75791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f75792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f75793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.bumptech.glide.load.b f75794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o f75795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j f75796f;

        /* JADX INFO: renamed from: com.bumptech.glide.load.resource.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageDecoderResourceDecoder.java */
        class C0799a implements ImageDecoder$OnPartialImageListener {
            C0799a() {
            }

            public boolean onPartialImage(@o0 ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        a(int i10, int i11, boolean z10, com.bumptech.glide.load.b bVar, o oVar, j jVar) {
            this.f75791a = i10;
            this.f75792b = i11;
            this.f75793c = z10;
            this.f75794d = bVar;
            this.f75795e = oVar;
            this.f75796f = jVar;
        }

        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            if (d.this.f75790a.c(this.f75791a, this.f75792b, this.f75793c, false)) {
                y.a(imageDecoder, 3);
            } else {
                y.a(imageDecoder, 1);
            }
            if (this.f75794d == com.bumptech.glide.load.b.PREFER_RGB_565) {
                z.a(imageDecoder, 0);
            }
            b.a(imageDecoder, new C0799a());
            Size sizeA = d0.a(imageInfo);
            int width = this.f75791a;
            if (width == Integer.MIN_VALUE) {
                width = sizeA.getWidth();
            }
            int height = this.f75792b;
            if (height == Integer.MIN_VALUE) {
                height = sizeA.getHeight();
            }
            float fB = this.f75795e.b(sizeA.getWidth(), sizeA.getHeight(), width, height);
            int iRound = Math.round(sizeA.getWidth() * fB);
            int iRound2 = Math.round(fB * sizeA.getHeight());
            if (Log.isLoggable("ImageDecoder", 2)) {
                sizeA.getWidth();
                sizeA.getHeight();
            }
            e0.a(imageDecoder, iRound, iRound2);
            if (Build.VERSION.SDK_INT >= 28) {
                a0.a(imageDecoder, ColorSpace.get((this.f75796f == j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else {
                a0.a(imageDecoder, ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }

    @Override // com.bumptech.glide.load.k
    public /* bridge */ /* synthetic */ boolean a(@o0 ImageDecoder.Source source, @o0 i iVar) throws IOException {
        com.bumptech.glide.load.resource.a.a(source);
        return true;
    }

    @Override // com.bumptech.glide.load.k
    @q0
    public /* bridge */ /* synthetic */ u b(@o0 ImageDecoder.Source source, int i10, int i11, @o0 i iVar) throws IOException {
        return d(com.bumptech.glide.load.resource.a.a(source), i10, i11, iVar);
    }

    protected abstract u<T> c(ImageDecoder.Source source, int i10, int i11, ImageDecoder$OnHeaderDecodedListener imageDecoder$OnHeaderDecodedListener) throws IOException;

    @q0
    public final u<T> d(@o0 ImageDecoder.Source source, int i10, int i11, @o0 i iVar) throws IOException {
        com.bumptech.glide.load.b bVar = (com.bumptech.glide.load.b) iVar.a(p.f75739g);
        o oVar = (o) iVar.a(o.f75736h);
        h<Boolean> hVar = p.f75743k;
        return c(source, i10, i11, new a(i10, i11, iVar.a(hVar) != null && ((Boolean) iVar.a(hVar)).booleanValue(), bVar, oVar, (j) iVar.a(p.f75740h)));
    }

    public final boolean e(@o0 ImageDecoder.Source source, @o0 i iVar) {
        return true;
    }
}