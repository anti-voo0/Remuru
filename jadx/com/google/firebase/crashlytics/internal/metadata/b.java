package com.google.firebase.crashlytics.internal.metadata;

/* JADX INFO: compiled from: AutoValue_RolloutAssignment.java */
/* JADX INFO: loaded from: classes5.dex */
final class b extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f88680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f88681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f88682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f88683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f88684g;

    b(String str, String str2, String str3, String str4, long j10) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f88680c = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f88681d = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f88682e = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f88683f = str4;
        this.f88684g = j10;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.i
    public String c() {
        return this.f88681d;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.i
    public String d() {
        return this.f88682e;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.i
    public String e() {
        return this.f88680c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f88680c.equals(iVar.e()) && this.f88681d.equals(iVar.c()) && this.f88682e.equals(iVar.d()) && this.f88683f.equals(iVar.g()) && this.f88684g == iVar.f();
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.i
    public long f() {
        return this.f88684g;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.i
    public String g() {
        return this.f88683f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f88680c.hashCode() ^ 1000003) * 1000003) ^ this.f88681d.hashCode()) * 1000003) ^ this.f88682e.hashCode()) * 1000003) ^ this.f88683f.hashCode()) * 1000003;
        long j10 = this.f88684g;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f88680c);
        sb2.append(", parameterKey=");
        sb2.append(this.f88681d);
        sb2.append(", parameterValue=");
        sb2.append(this.f88682e);
        sb2.append(", variantId=");
        sb2.append(this.f88683f);
        sb2.append(", templateVersion=");
        return android.support.v4.media.session.b.a(sb2, this.f88684g, "}");
    }
}