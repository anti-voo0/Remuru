package com.airbnb.lottie.manager;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.q0;
import com.airbnb.lottie.model.i;
import com.airbnb.lottie.utils.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AssetManager f70381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.c f70382e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<String> f70378a = new i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<i<String>, Typeface> f70379b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Typeface> f70380c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f70383f = ".ttf";

    public a(Drawable.Callback callback, @q0 com.airbnb.lottie.c cVar) {
        this.f70382e = cVar;
        if (callback instanceof View) {
            this.f70381d = ((View) callback).getContext().getAssets();
        } else {
            d.e("LottieDrawable must be inside of a view for images to work.");
            this.f70381d = null;
        }
    }

    private Typeface a(com.airbnb.lottie.model.c cVar) {
        String strB = cVar.b();
        Typeface typeface = this.f70380c.get(strB);
        if (typeface != null) {
            return typeface;
        }
        com.airbnb.lottie.c cVar2 = this.f70382e;
        if (cVar2 != null) {
            cVar2.getClass();
        }
        com.airbnb.lottie.c cVar3 = this.f70382e;
        if (cVar3 != null) {
            cVar3.getClass();
        }
        if (cVar.e() != null) {
            return cVar.e();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f70381d, "fonts/" + strB + this.f70383f);
        this.f70380c.put(strB, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    private Typeface e(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i10 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public Typeface b(com.airbnb.lottie.model.c cVar) {
        this.f70378a.b(cVar.b(), cVar.d());
        Typeface typeface = this.f70379b.get(this.f70378a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceE = e(a(cVar), cVar.d());
        this.f70379b.put(this.f70378a, typefaceE);
        return typefaceE;
    }

    public void c(String str) {
        this.f70383f = str;
    }

    public void d(@q0 com.airbnb.lottie.c cVar) {
        this.f70382e = cVar;
    }
}