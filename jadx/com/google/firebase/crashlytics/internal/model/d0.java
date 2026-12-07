package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.h0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_AppData.java */
/* JADX INFO: loaded from: classes5.dex */
final class d0 extends h0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f88961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f88962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f88963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.f f88964f;

    d0(String str, String str2, String str3, String str4, int i10, com.google.firebase.crashlytics.internal.f fVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f88959a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f88960b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f88961c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f88962d = str4;
        this.f88963e = i10;
        if (fVar == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f88964f = fVar;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.a
    public String a() {
        return this.f88959a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.a
    public int c() {
        return this.f88963e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.a
    public com.google.firebase.crashlytics.internal.f d() {
        return this.f88964f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.a
    public String e() {
        return this.f88962d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0.a)) {
            return false;
        }
        h0.a aVar = (h0.a) obj;
        return this.f88959a.equals(aVar.a()) && this.f88960b.equals(aVar.f()) && this.f88961c.equals(aVar.g()) && this.f88962d.equals(aVar.e()) && this.f88963e == aVar.c() && this.f88964f.equals(aVar.d());
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.a
    public String f() {
        return this.f88960b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.a
    public String g() {
        return this.f88961c;
    }

    public int hashCode() {
        return ((((((((((this.f88959a.hashCode() ^ 1000003) * 1000003) ^ this.f88960b.hashCode()) * 1000003) ^ this.f88961c.hashCode()) * 1000003) ^ this.f88962d.hashCode()) * 1000003) ^ this.f88963e) * 1000003) ^ this.f88964f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f88959a + ", versionCode=" + this.f88960b + ", versionName=" + this.f88961c + ", installUuid=" + this.f88962d + ", deliveryMechanism=" + this.f88963e + ", developmentPlatformProvider=" + this.f88964f + "}";
    }
}