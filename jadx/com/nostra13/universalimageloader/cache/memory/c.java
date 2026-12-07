package com.nostra13.universalimageloader.cache.memory;

import android.graphics.Bitmap;
import java.util.Collection;

/* JADX INFO: compiled from: MemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public interface c {
    boolean a(String str, Bitmap bitmap);

    void clear();

    Bitmap get(String str);

    Bitmap remove(String str);

    Collection<String> z();
}