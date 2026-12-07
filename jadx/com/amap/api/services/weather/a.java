package com.amap.api.services.weather;

/* JADX INFO: compiled from: LocalWeatherForecastResult.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f72475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocalWeatherForecast f72476b;

    private a(d dVar, LocalWeatherForecast localWeatherForecast) {
        this.f72475a = dVar;
        this.f72476b = localWeatherForecast;
    }

    public static a a(d dVar, LocalWeatherForecast localWeatherForecast) {
        return new a(dVar, localWeatherForecast);
    }

    public LocalWeatherForecast b() {
        return this.f72476b;
    }

    public d c() {
        return this.f72475a;
    }
}