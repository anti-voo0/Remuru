package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
/* JADX INFO: loaded from: classes5.dex */
final class y extends g0.f.d.e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89180b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.java */
    static final class b extends g0.f.d.e.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89182b;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.b.a
        public g0.f.d.e.b a() {
            String str;
            String str2 = this.f89181a;
            if (str2 != null && (str = this.f89182b) != null) {
                return new y(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89181a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f89182b == null) {
                sb2.append(" variantId");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.b.a
        public g0.f.d.e.b.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f89181a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.b.a
        public g0.f.d.e.b.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f89182b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.b
    @o0
    public String b() {
        return this.f89179a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.b
    @o0
    public String c() {
        return this.f89180b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.e.b)) {
            return false;
        }
        g0.f.d.e.b bVar = (g0.f.d.e.b) obj;
        return this.f89179a.equals(bVar.b()) && this.f89180b.equals(bVar.c());
    }

    public int hashCode() {
        return ((this.f89179a.hashCode() ^ 1000003) * 1000003) ^ this.f89180b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f89179a);
        sb2.append(", variantId=");
        return android.support.v4.media.c.a(sb2, this.f89180b, "}");
    }

    private y(String str, String str2) {
        this.f89179a = str;
        this.f89180b = str2;
    }
}