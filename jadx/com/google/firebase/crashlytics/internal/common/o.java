package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.sessions.api.b;

/* JADX INFO: compiled from: CrashlyticsAppQualitySessionsSubscriber.java */
/* JADX INFO: loaded from: classes5.dex */
public class o implements com.google.firebase.sessions.api.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f88517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f88518b;

    public o(a0 a0Var, com.google.firebase.crashlytics.internal.persistence.g gVar) {
        this.f88517a = a0Var;
        this.f88518b = new n(gVar);
    }

    @Override // com.google.firebase.sessions.api.b
    public boolean a() {
        return this.f88517a.d();
    }

    @Override // com.google.firebase.sessions.api.b
    @androidx.annotation.o0
    public b.a b() {
        return b.a.CRASHLYTICS;
    }

    @Override // com.google.firebase.sessions.api.b
    public void c(@androidx.annotation.o0 b.C0973b c0973b) {
        com.google.firebase.crashlytics.internal.g.f().b("App Quality Sessions session changed: " + c0973b);
        this.f88518b.f(c0973b.d());
    }

    @androidx.annotation.q0
    public String d(@androidx.annotation.o0 String str) {
        return this.f88518b.c(str);
    }

    public void e(@androidx.annotation.q0 String str) {
        this.f88518b.g(str);
    }
}