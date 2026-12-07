package com.squareup.okhttp;

/* JADX INFO: compiled from: Challenge.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f94725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f94726b;

    public h(String str, String str2) {
        this.f94725a = str;
        this.f94726b = str2;
    }

    public String a() {
        return this.f94726b;
    }

    public String b() {
        return this.f94725a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return com.squareup.okhttp.internal.j.i(this.f94725a, hVar.f94725a) && com.squareup.okhttp.internal.j.i(this.f94726b, hVar.f94726b);
    }

    public int hashCode() {
        String str = this.f94726b;
        int iHashCode = (899 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f94725a;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f94725a);
        sb2.append(" realm=\"");
        return android.support.v4.media.c.a(sb2, this.f94726b, "\"");
    }
}