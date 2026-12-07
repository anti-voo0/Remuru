package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
/* JADX INFO: loaded from: classes5.dex */
final class w extends g0.f.d.AbstractC0954d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89168a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
    static final class b extends g0.f.d.AbstractC0954d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89169a;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.AbstractC0954d.a
        public g0.f.d.AbstractC0954d a() {
            String str = this.f89169a;
            if (str != null) {
                return new w(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.AbstractC0954d.a
        public g0.f.d.AbstractC0954d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f89169a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.AbstractC0954d
    @o0
    public String b() {
        return this.f89168a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0.f.d.AbstractC0954d) {
            return this.f89168a.equals(((g0.f.d.AbstractC0954d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f89168a.hashCode() ^ 1000003;
    }

    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("Log{content="), this.f89168a, "}");
    }

    private w(String str) {
        this.f89168a = str;
    }
}