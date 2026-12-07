package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.common.g0;

/* JADX INFO: compiled from: AutoValue_InstallIdProvider_InstallIds.java */
/* JADX INFO: loaded from: classes5.dex */
final class d extends g0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f88454c;

    d(String str, @androidx.annotation.q0 String str2, @androidx.annotation.q0 String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f88452a = str;
        this.f88453b = str2;
        this.f88454c = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.common.g0.a
    @androidx.annotation.o0
    public String c() {
        return this.f88452a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.g0.a
    @androidx.annotation.q0
    public String d() {
        return this.f88454c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.g0.a
    @androidx.annotation.q0
    public String e() {
        return this.f88453b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.a)) {
            return false;
        }
        g0.a aVar = (g0.a) obj;
        if (!this.f88452a.equals(aVar.c())) {
            return false;
        }
        String str = this.f88453b;
        if (str == null) {
            if (aVar.e() != null) {
                return false;
            }
        } else if (!str.equals(aVar.e())) {
            return false;
        }
        String str2 = this.f88454c;
        return str2 == null ? aVar.d() == null : str2.equals(aVar.d());
    }

    public int hashCode() {
        int iHashCode = (this.f88452a.hashCode() ^ 1000003) * 1000003;
        String str = this.f88453b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f88454c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f88452a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f88453b);
        sb2.append(", firebaseAuthenticationToken=");
        return android.support.v4.media.c.a(sb2, this.f88454c, "}");
    }
}