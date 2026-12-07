package com.amap.api.services.weather;

/* JADX INFO: compiled from: LocalWeatherLiveResult.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f72477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LocalWeatherLive f72478b;

    private b(d dVar, LocalWeatherLive localWeatherLive) {
        this.f72477a = dVar;
        this.f72478b = localWeatherLive;
    }

    public static b a(d dVar, LocalWeatherLive localWeatherLive) {
        return new b(dVar, localWeatherLive);
    }

    public LocalWeatherLive b() {
        return this.f72478b;
    }

    public d c() {
        return this.f72477a;
    }
}