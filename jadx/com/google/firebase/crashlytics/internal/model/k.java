package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application_Organization.java */
/* JADX INFO: loaded from: classes5.dex */
final class k extends g0.f.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89041a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application_Organization.java */
    static final class b extends g0.f.a.b.AbstractC0942a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89042a;

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.b.AbstractC0942a
        public g0.f.a.b a() {
            String str = this.f89042a;
            if (str != null) {
                return new k(str);
            }
            throw new IllegalStateException("Missing required properties: clsId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.b.AbstractC0942a
        public g0.f.a.b.AbstractC0942a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null clsId");
            }
            this.f89042a = str;
            return this;
        }

        b() {
        }

        private b(g0.f.a.b bVar) {
            this.f89042a = bVar.b();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.b
    @o0
    public String b() {
        return this.f89041a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.b
    protected g0.f.a.b.AbstractC0942a c() {
        return new b(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0.f.a.b) {
            return this.f89041a.equals(((g0.f.a.b) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f89041a.hashCode() ^ 1000003;
    }

    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("Organization{clsId="), this.f89041a, "}");
    }

    private k(String str) {
        this.f89041a = str;
    }
}