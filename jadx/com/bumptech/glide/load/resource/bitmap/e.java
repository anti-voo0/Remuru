package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: BitmapEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements com.bumptech.glide.load.l<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f75684a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75683d = "BitmapEncoder";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<Integer> f75681b = com.bumptech.glide.load.h.g("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<Bitmap.CompressFormat> f75682c = com.bumptech.glide.load.h.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    public e(@o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f75684a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, com.bumptech.glide.load.i iVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) iVar.a(f75682c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.l
    @o0
    public com.bumptech.glide.load.c b(@o0 com.bumptech.glide.load.i iVar) {
        return com.bumptech.glide.load.c.TRANSFORMED;
    }

    @Override // com.bumptech.glide.load.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@o0 com.bumptech.glide.load.engine.u<Bitmap> uVar, @o0 File file, @o0 com.bumptech.glide.load.i iVar) throws Throwable {
        boolean z10;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = uVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, iVar);
        bitmap.getWidth();
        bitmap.getHeight();
        long jB = com.bumptech.glide.util.g.b();
        int iIntValue = ((Integer) iVar.a(f75681b)).intValue();
        OutputStream cVar = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            cVar = this.f75684a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f75684a) : fileOutputStream;
            bitmap.compress(compressFormatD, iIntValue, cVar);
            cVar.close();
            try {
                cVar.close();
            } catch (IOException unused2) {
            }
            z10 = true;
        } catch (IOException unused3) {
            cVar = fileOutputStream;
            Log.isLoggable("BitmapEncoder", 3);
            if (cVar != null) {
                try {
                    cVar.close();
                } catch (IOException unused4) {
                }
            }
            z10 = false;
        } catch (Throwable th2) {
            th = th2;
            cVar = fileOutputStream;
            if (cVar != null) {
                try {
                    cVar.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
        if (Log.isLoggable("BitmapEncoder", 2)) {
            Objects.toString(compressFormatD);
            com.bumptech.glide.util.m.h(bitmap);
            com.bumptech.glide.util.g.a(jB);
            Objects.toString(iVar.a(f75682c));
            bitmap.hasAlpha();
        }
        return z10;
    }

    @Deprecated
    public e() {
        this.f75684a = null;
    }
}