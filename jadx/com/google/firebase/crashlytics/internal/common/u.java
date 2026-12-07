package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: CrashlyticsFileMarker.java */
/* JADX INFO: loaded from: classes5.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.g f88617b;

    public u(String str, com.google.firebase.crashlytics.internal.persistence.g gVar) {
        this.f88616a = str;
        this.f88617b = gVar;
    }

    private File b() {
        return this.f88617b.h(this.f88616a);
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Error creating marker: " + this.f88616a, e10);
            return false;
        }
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}