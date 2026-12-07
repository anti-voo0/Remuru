package com.androidquery.util;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: BitmapCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends LinkedHashMap<String, Bitmap> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f72883e = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f72884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f72886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f72887d;

    public b(int i10, int i11, int i12) {
        super(8, 0.75f, true);
        this.f72884a = i10;
        this.f72885b = i11;
        this.f72886c = i12;
    }

    private int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight() * bitmap.getWidth();
    }

    private void d() {
        if (this.f72887d > this.f72886c) {
            Iterator<String> it = keySet().iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
                if (this.f72887d <= this.f72886c) {
                    return;
                }
            }
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap put(String str, Bitmap bitmap) {
        int iA = a(bitmap);
        if (iA > this.f72885b) {
            return null;
        }
        this.f72887d += iA;
        Bitmap bitmap2 = (Bitmap) super.put(str, bitmap);
        if (bitmap2 != null) {
            this.f72887d -= a(bitmap2);
        }
        return bitmap2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap remove(Object obj) {
        Bitmap bitmap = (Bitmap) super.remove(obj);
        if (bitmap != null) {
            this.f72887d -= a(bitmap);
        }
        return bitmap;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        this.f72887d = 0;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, Bitmap> entry) {
        if (this.f72887d > this.f72886c || size() > this.f72884a) {
            remove(entry.getKey());
        }
        d();
        return false;
    }
}