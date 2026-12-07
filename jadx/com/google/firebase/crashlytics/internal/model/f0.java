package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.h0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_OsData.java */
/* JADX INFO: loaded from: classes5.dex */
final class f0 extends h0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f88986c;

    f0(String str, String str2, boolean z10) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f88984a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f88985b = str2;
        this.f88986c = z10;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.c
    public boolean b() {
        return this.f88986c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.c
    public String c() {
        return this.f88985b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.c
    public String d() {
        return this.f88984a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0.c)) {
            return false;
        }
        h0.c cVar = (h0.c) obj;
        return this.f88984a.equals(cVar.d()) && this.f88985b.equals(cVar.c()) && this.f88986c == cVar.b();
    }

    public int hashCode() {
        return ((((this.f88984a.hashCode() ^ 1000003) * 1000003) ^ this.f88985b.hashCode()) * 1000003) ^ (this.f88986c ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OsData{osRelease=");
        sb2.append(this.f88984a);
        sb2.append(", osCodeName=");
        sb2.append(this.f88985b);
        sb2.append(", isRooted=");
        return androidx.appcompat.app.h.a(sb2, this.f88986c, "}");
    }
}