package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import androidx.annotation.x0;
import java.util.Map;

/* JADX INFO: compiled from: ResourcesLoaderUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(api = 30)
final class x {
    private x() {
    }

    static boolean a(Context context, Map<Integer, Integer> map) {
        ResourcesLoader resourcesLoaderA = k.a(context, map);
        if (resourcesLoaderA == null) {
            return false;
        }
        context.getResources().addLoaders(resourcesLoaderA);
        return true;
    }

    static boolean b(int i10) {
        return 28 <= i10 && i10 <= 31;
    }
}