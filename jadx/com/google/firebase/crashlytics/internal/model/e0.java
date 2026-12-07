package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.h0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_DeviceData.java */
/* JADX INFO: loaded from: classes5.dex */
final class e0 extends h0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f88971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f88974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f88975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f88976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f88977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f88978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f88979i;

    e0(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f88971a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f88972b = str;
        this.f88973c = i11;
        this.f88974d = j10;
        this.f88975e = j11;
        this.f88976f = z10;
        this.f88977g = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f88978h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f88979i = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public int a() {
        return this.f88971a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public int b() {
        return this.f88973c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public long d() {
        return this.f88975e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public boolean e() {
        return this.f88976f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0.b)) {
            return false;
        }
        h0.b bVar = (h0.b) obj;
        return this.f88971a == bVar.a() && this.f88972b.equals(bVar.g()) && this.f88973c == bVar.b() && this.f88974d == bVar.j() && this.f88975e == bVar.d() && this.f88976f == bVar.e() && this.f88977g == bVar.i() && this.f88978h.equals(bVar.f()) && this.f88979i.equals(bVar.h());
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public String f() {
        return this.f88978h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public String g() {
        return this.f88972b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public String h() {
        return this.f88979i;
    }

    public int hashCode() {
        int iHashCode = (((((this.f88971a ^ 1000003) * 1000003) ^ this.f88972b.hashCode()) * 1000003) ^ this.f88973c) * 1000003;
        long j10 = this.f88974d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f88975e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f88976f ? 1231 : 1237)) * 1000003) ^ this.f88977g) * 1000003) ^ this.f88978h.hashCode()) * 1000003) ^ this.f88979i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public int i() {
        return this.f88977g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0.b
    public long j() {
        return this.f88974d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f88971a);
        sb2.append(", model=");
        sb2.append(this.f88972b);
        sb2.append(", availableProcessors=");
        sb2.append(this.f88973c);
        sb2.append(", totalRam=");
        sb2.append(this.f88974d);
        sb2.append(", diskSpace=");
        sb2.append(this.f88975e);
        sb2.append(", isEmulator=");
        sb2.append(this.f88976f);
        sb2.append(", state=");
        sb2.append(this.f88977g);
        sb2.append(", manufacturer=");
        sb2.append(this.f88978h);
        sb2.append(", modelClass=");
        return android.support.v4.media.c.a(sb2, this.f88979i, "}");
    }
}