package com.google.firebase.platforminfo;

/* JADX INFO: compiled from: AutoValue_LibraryVersion.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90098b;

    a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f90097a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f90098b = str2;
    }

    @Override // com.google.firebase.platforminfo.f
    @tb.g
    public String b() {
        return this.f90097a;
    }

    @Override // com.google.firebase.platforminfo.f
    @tb.g
    public String c() {
        return this.f90098b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f90097a.equals(fVar.b()) && this.f90098b.equals(fVar.c());
    }

    public int hashCode() {
        return ((this.f90097a.hashCode() ^ 1000003) * 1000003) ^ this.f90098b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f90097a);
        sb2.append(", version=");
        return android.support.v4.media.c.a(sb2, this.f90098b, "}");
    }
}