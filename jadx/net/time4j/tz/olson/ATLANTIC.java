package net.time4j.tz.olson;

import androidx.camera.camera2.internal.q2;
import fc.a;

/* JADX INFO: loaded from: classes7.dex */
public enum ATLANTIC implements a {
    AZORES("Azores", "PT"),
    BERMUDA("Bermuda", "BM"),
    CANARY("Canary", "ES"),
    CAPE_VERDE("Cape_Verde", "CV"),
    FAROE("Faroe", "FO"),
    MADEIRA("Madeira", "PT"),
    REYKJAVIK("Reykjavik", "IS"),
    SOUTH_GEORGIA("South_Georgia", "GS"),
    ST_HELENA("St_Helena", "SH"),
    STANLEY("Stanley", "FK");

    private final String city;
    private final String country;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f114384id;

    ATLANTIC(String str, String str2) {
        this.f114384id = q2.a("Atlantic/", str);
        this.city = str;
        this.country = str2;
    }

    @Override // fc.a
    public String a() {
        return this.city;
    }

    @Override // net.time4j.tz.k
    public String b() {
        return this.f114384id;
    }

    @Override // fc.a
    public String c() {
        return this.country;
    }

    @Override // fc.a
    public String d() {
        return "Atlantic";
    }
}