package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
/* JADX INFO: loaded from: classes5.dex */
final class b0 extends g0.f.AbstractC0956f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88935a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
    static final class b extends g0.f.AbstractC0956f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f88936a;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.AbstractC0956f.a
        public g0.f.AbstractC0956f a() {
            String str = this.f88936a;
            if (str != null) {
                return new b0(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.AbstractC0956f.a
        public g0.f.AbstractC0956f.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f88936a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.AbstractC0956f
    @o0
    public String b() {
        return this.f88935a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0.f.AbstractC0956f) {
            return this.f88935a.equals(((g0.f.AbstractC0956f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f88935a.hashCode() ^ 1000003;
    }

    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("User{identifier="), this.f88935a, "}");
    }

    private b0(String str) {
        this.f88935a = str;
    }
}