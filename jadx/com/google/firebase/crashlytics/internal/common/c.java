package com.google.firebase.crashlytics.internal.common;

import java.io.File;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReportWithSessionId.java */
/* JADX INFO: loaded from: classes5.dex */
final class c extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.model.g0 f88438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f88440c;

    c(com.google.firebase.crashlytics.internal.model.g0 g0Var, String str, File file) {
        if (g0Var == null) {
            throw new NullPointerException("Null report");
        }
        this.f88438a = g0Var;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f88439b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f88440c = file;
    }

    @Override // com.google.firebase.crashlytics.internal.common.x
    public com.google.firebase.crashlytics.internal.model.g0 b() {
        return this.f88438a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.x
    public File c() {
        return this.f88440c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.x
    public String d() {
        return this.f88439b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f88438a.equals(xVar.b()) && this.f88439b.equals(xVar.d()) && this.f88440c.equals(xVar.c());
    }

    public int hashCode() {
        return ((((this.f88438a.hashCode() ^ 1000003) * 1000003) ^ this.f88439b.hashCode()) * 1000003) ^ this.f88440c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f88438a + ", sessionId=" + this.f88439b + ", reportFile=" + this.f88440c + "}";
    }
}