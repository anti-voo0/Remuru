package net.time4j.tz.olson;

import androidx.camera.camera2.internal.q2;
import fc.a;

/* JADX INFO: loaded from: classes7.dex */
public enum ANTARCTICA implements a {
    CASEY("Casey", "AQ"),
    DAVIS("Davis", "AQ"),
    DUMONTDURVILLE("DumontDUrville", "AQ"),
    MACQUARIE("Macquarie", "AU"),
    MAWSON("Mawson", "AQ"),
    MCMURDO("McMurdo", "AQ"),
    PALMER("Palmer", "AQ"),
    ROTHERA("Rothera", "AQ"),
    SYOWA("Syowa", "AQ"),
    VOSTOK("Vostok", "AQ");

    private final String city;
    private final String country;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f114382id;

    ANTARCTICA(String str, String str2) {
        this.f114382id = q2.a("Antarctica/", str);
        this.city = str;
        this.country = str2;
    }

    @Override // fc.a
    public String a() {
        return this.city;
    }

    @Override // net.time4j.tz.k
    public String b() {
        return this.f114382id;
    }

    @Override // fc.a
    public String c() {
        return this.country;
    }

    @Override // fc.a
    public String d() {
        return "Antarctica";
    }
}