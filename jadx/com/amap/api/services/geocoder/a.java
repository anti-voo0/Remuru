package com.amap.api.services.geocoder;

/* JADX INFO: compiled from: GeocodeQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72040c;

    public a(String str, String str2) {
        this.f72038a = str;
        this.f72039b = str2;
    }

    public String a() {
        return this.f72039b;
    }

    public String b() {
        return this.f72040c;
    }

    public String c() {
        return this.f72038a;
    }

    public void d(String str) {
        this.f72039b = str;
    }

    public void e(String str) {
        this.f72040c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f72039b;
        if (str == null) {
            if (aVar.f72039b != null) {
                return false;
            }
        } else if (!str.equals(aVar.f72039b)) {
            return false;
        }
        String str2 = this.f72038a;
        if (str2 == null) {
            if (aVar.f72038a != null) {
                return false;
            }
        } else if (!str2.equals(aVar.f72038a)) {
            return false;
        }
        return true;
    }

    public void f(String str) {
        this.f72038a = str;
    }

    public int hashCode() {
        String str = this.f72039b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f72038a;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}