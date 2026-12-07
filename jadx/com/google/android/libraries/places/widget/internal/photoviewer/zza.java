package com.google.android.libraries.places.widget.internal.photoviewer;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.resource.bitmap.h;
import java.security.MessageDigest;
import java.util.Objects;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zza extends h {
    private final float zza;
    private final float zzb;

    @l
    private final Context zzc;

    @JvmOverloads
    public zza(@l Context ctx, float f10, float f11) {
        Intrinsics.p(ctx, "ctx");
        this.zza = 25.0f;
        this.zzb = 0.125f;
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.o(applicationContext, "getApplicationContext(...)");
        this.zzc = applicationContext;
        double d10 = 25.0f;
        if (d10 < 0.0d || d10 > 25.0d) {
            throw new IllegalArgumentException("Blur radius must be between 0 and 25!");
        }
    }

    @Override // com.bumptech.glide.load.f
    public final boolean equals(@m Object obj) {
        if (obj == null || !(obj instanceof zza)) {
            return false;
        }
        zza zzaVar = (zza) obj;
        if (Float.valueOf(this.zza).equals(Float.valueOf(zzaVar.zza))) {
            if (Float.valueOf(this.zzb).equals(Float.valueOf(zzaVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public final int hashCode() {
        return Objects.hash("com.google.android.libraries.places.widget.internal.photoviewer.BlurTransformation", Float.valueOf(this.zza), Float.valueOf(this.zzb));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    @l
    protected final Bitmap transform(@l e pool, @l Bitmap toTransform, int i10, int i11) {
        Intrinsics.p(pool, "pool");
        Intrinsics.p(toTransform, "toTransform");
        float width = toTransform.getWidth();
        float f10 = this.zzb;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(toTransform, Math.round(width * f10), Math.round(toTransform.getHeight() * f10), false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
        Intrinsics.o(bitmapCreateBitmap, "createBitmap(...)");
        RenderScript renderScriptCreate = RenderScript.create(this.zzc);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
        try {
            scriptIntrinsicBlurCreate.setRadius(this.zza);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        } finally {
            bitmapCreateScaledBitmap.recycle();
            allocationCreateFromBitmap.destroy();
            allocationCreateFromBitmap2.destroy();
            scriptIntrinsicBlurCreate.destroy();
            renderScriptCreate.destroy();
        }
    }

    @Override // com.bumptech.glide.load.f
    public final void updateDiskCacheKey(@l MessageDigest messageDigest) {
        Intrinsics.p(messageDigest, "messageDigest");
        byte[] bytes = "blurred".getBytes(Charsets.f108688b);
        Intrinsics.o(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        messageDigest.update((byte) (this.zza * 10.0f));
        messageDigest.update((byte) (this.zzb * 10.0f));
    }
}