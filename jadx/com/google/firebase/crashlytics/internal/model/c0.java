package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.h0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData.java */
/* JADX INFO: loaded from: classes5.dex */
final class c0 extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0.a f88937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0.c f88938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0.b f88939c;

    c0(h0.a aVar, h0.c cVar, h0.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.f88937a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f88938b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f88939c = bVar;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0
    public h0.a a() {
        return this.f88937a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0
    public h0.b c() {
        return this.f88939c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.h0
    public h0.c d() {
        return this.f88938b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f88937a.equals(h0Var.a()) && this.f88938b.equals(h0Var.d()) && this.f88939c.equals(h0Var.c());
    }

    public int hashCode() {
        return ((((this.f88937a.hashCode() ^ 1000003) * 1000003) ^ this.f88938b.hashCode()) * 1000003) ^ this.f88939c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f88937a + ", osData=" + this.f88938b + ", deviceData=" + this.f88939c + "}";
    }
}