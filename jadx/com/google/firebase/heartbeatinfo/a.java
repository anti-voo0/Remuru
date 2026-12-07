package com.google.firebase.heartbeatinfo;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_HeartBeatResult.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f89404b;

    a(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f89403a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f89404b = list;
    }

    @Override // com.google.firebase.heartbeatinfo.m
    public List<String> b() {
        return this.f89404b;
    }

    @Override // com.google.firebase.heartbeatinfo.m
    public String c() {
        return this.f89403a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f89403a.equals(mVar.c()) && this.f89404b.equals(mVar.b());
    }

    public int hashCode() {
        return ((this.f89403a.hashCode() ^ 1000003) * 1000003) ^ this.f89404b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HeartBeatResult{userAgent=");
        sb2.append(this.f89403a);
        sb2.append(", usedDates=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f89404b, "}");
    }
}