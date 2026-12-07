package com.airbnb.lottie.manager;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.q0;
import com.airbnb.lottie.d;
import com.airbnb.lottie.utils.j;
import com.airbnb.lottie.x0;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f70384e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final Context f70385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f70386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private d f70387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, x0> f70388d;

    public b(Drawable.Callback callback, String str, d dVar, Map<String, x0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f70386b = str;
        } else {
            this.f70386b = str.concat("/");
        }
        this.f70388d = map;
        e(dVar);
        if (callback instanceof View) {
            this.f70385a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f70385a = null;
        }
    }

    private Bitmap d(String str, @q0 Bitmap bitmap) {
        synchronized (f70384e) {
            this.f70388d.get(str).h(bitmap);
        }
        return bitmap;
    }

    @q0
    public Bitmap a(String str) {
        x0 x0Var = this.f70388d.get(str);
        if (x0Var != null) {
            Bitmap bitmapA = x0Var.a();
            if (bitmapA != null) {
                return bitmapA;
            }
            d dVar = this.f70387c;
            if (dVar != null) {
                Bitmap bitmapA2 = dVar.a(x0Var);
                if (bitmapA2 != null) {
                    d(str, bitmapA2);
                }
                return bitmapA2;
            }
            Context context = this.f70385a;
            if (context != null) {
                String strC = x0Var.c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        d(str, bitmapDecodeByteArray);
                        return bitmapDecodeByteArray;
                    } catch (IllegalArgumentException e10) {
                        com.airbnb.lottie.utils.d.f("data URL did not have correct base64 format.", e10);
                        return null;
                    }
                }
                try {
                    if (TextUtils.isEmpty(this.f70386b)) {
                        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                    }
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f70386b + strC), null, options);
                        if (bitmapDecodeStream != null) {
                            Bitmap bitmapM = j.m(bitmapDecodeStream, x0Var.f(), x0Var.d());
                            d(str, bitmapM);
                            return bitmapM;
                        }
                        com.airbnb.lottie.utils.d.e("Decoded image `" + str + "` is null.");
                        return null;
                    } catch (IllegalArgumentException e11) {
                        com.airbnb.lottie.utils.d.f("Unable to decode image `" + str + "`.", e11);
                        return null;
                    }
                } catch (IOException e12) {
                    com.airbnb.lottie.utils.d.f("Unable to open asset.", e12);
                    return null;
                }
            }
        }
        return null;
    }

    @q0
    public x0 b(String str) {
        return this.f70388d.get(str);
    }

    public boolean c(Context context) {
        if (this.f70385a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f70385a;
    }

    public void e(@q0 d dVar) {
        this.f70387c = dVar;
    }

    @q0
    public Bitmap f(String str, @q0 Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmapA = this.f70388d.get(str).a();
            d(str, bitmap);
            return bitmapA;
        }
        x0 x0Var = this.f70388d.get(str);
        Bitmap bitmapA2 = x0Var.a();
        x0Var.h(null);
        return bitmapA2;
    }
}