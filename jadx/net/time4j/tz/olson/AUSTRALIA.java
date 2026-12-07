package net.time4j.tz.olson;

import androidx.camera.camera2.internal.q2;
import fc.a;

/* JADX INFO: loaded from: classes7.dex */
public enum AUSTRALIA implements a {
    ADELAIDE("Adelaide"),
    BRISBANE("Brisbane"),
    BROKEN_HILL("Broken_Hill"),
    CURRIE("Currie"),
    DARWIN("Darwin"),
    EUCLA("Eucla"),
    HOBART("Hobart"),
    LINDEMAN("Lindeman"),
    LORD_HOWE("Lord_Howe"),
    MELBOURNE("Melbourne"),
    PERTH("Perth"),
    SYDNEY("Sydney");

    private final String city;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f114385id;

    AUSTRALIA(String str) {
        this.f114385id = q2.a("Australia/", str);
        this.city = str;
    }

    @Override // fc.a
    public String a() {
        return this.city;
    }

    @Override // net.time4j.tz.k
    public String b() {
        return this.f114385id;
    }

    @Override // fc.a
    public String c() {
        return "AU";
    }

    @Override // fc.a
    public String d() {
        return "Australia";
    }
}