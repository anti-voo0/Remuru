package net.time4j.tz.olson;

import androidx.camera.camera2.internal.q2;
import fc.a;

/* JADX INFO: loaded from: classes7.dex */
public enum INDIAN implements a {
    ANTANANARIVO("Antananarivo", "MG"),
    CHAGOS("Chagos", "IO"),
    CHRISTMAS("Christmas", "CX"),
    COCOS("Cocos", "CC"),
    COMORO("Comoro", "KM"),
    KERGUELEN("Kerguelen", "TF"),
    MAHE("Mahe", "SC"),
    MALDIVES("Maldives", "MV"),
    MAURITIUS("Mauritius", "MU"),
    MAYOTTE("Mayotte", "YT"),
    REUNION("Reunion", "RE");

    private final String city;
    private final String country;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f114387id;

    INDIAN(String str, String str2) {
        this.f114387id = q2.a("Indian/", str);
        this.city = str;
        this.country = str2;
    }

    @Override // fc.a
    public String a() {
        return this.city;
    }

    @Override // net.time4j.tz.k
    public String b() {
        return this.f114387id;
    }

    @Override // fc.a
    public String c() {
        return this.country;
    }

    @Override // fc.a
    public String d() {
        return "Indian";
    }
}