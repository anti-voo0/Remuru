package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: WeatherSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class t<T, V> extends c0<T, V> {
    public t(Context context, T t10) {
        super(context, t10);
    }

    public final T N() {
        return (T) this.f70897n;
    }

    @Override // com.amap.api.col.s.b2
    public String q() {
        return c3.b().concat("/weather/weatherInfo?");
    }
}