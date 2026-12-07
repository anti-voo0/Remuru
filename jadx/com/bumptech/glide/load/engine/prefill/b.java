package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.m1;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.prefill.d;
import com.bumptech.glide.util.m;
import java.util.HashMap;

/* JADX INFO: compiled from: BitmapPreFiller.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f75429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f75430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.b f75431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f75432d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f75433e;

    public b(j jVar, e eVar, com.bumptech.glide.load.b bVar) {
        this.f75429a = jVar;
        this.f75430b = eVar;
        this.f75431c = bVar;
    }

    private static int b(d dVar) {
        return m.g(dVar.d(), dVar.b(), dVar.a());
    }

    @m1
    c a(d... dVarArr) {
        long jA = this.f75430b.a() + (this.f75429a.a() - this.f75429a.e());
        int iC = 0;
        for (d dVar : dVarArr) {
            iC += dVar.c();
        }
        float f10 = jA / iC;
        HashMap map = new HashMap();
        for (d dVar2 : dVarArr) {
            map.put(dVar2, Integer.valueOf(Math.round(dVar2.c() * f10) / b(dVar2)));
        }
        return new c(map);
    }

    public void c(d.a... aVarArr) {
        a aVar = this.f75433e;
        if (aVar != null) {
            aVar.b();
        }
        d[] dVarArr = new d[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            d.a aVar2 = aVarArr[i10];
            if (aVar2.b() == null) {
                aVar2.c(this.f75431c == com.bumptech.glide.load.b.PREFER_ARGB_8888 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            dVarArr[i10] = aVar2.a();
        }
        a aVar3 = new a(this.f75430b, this.f75429a, a(dVarArr));
        this.f75433e = aVar3;
        this.f75432d.post(aVar3);
    }
}