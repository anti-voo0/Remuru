package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: PoiHandler.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class r3<T, V> extends c0<T, V> {
    public r3(Context context, T t10) {
        super(context, t10);
    }

    protected static boolean N(String str) {
        return str == null || str.equals("") || str.equals("[]");
    }
}