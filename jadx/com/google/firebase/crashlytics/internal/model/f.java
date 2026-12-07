package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
/* JADX INFO: loaded from: classes5.dex */
final class f extends g0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88981b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
    static final class b extends g0.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f88982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f88983b;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.d.a
        public g0.d a() {
            String str;
            String str2 = this.f88982a;
            if (str2 != null && (str = this.f88983b) != null) {
                return new f(str2, str);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f88982a == null) {
                sb2.append(" key");
            }
            if (this.f88983b == null) {
                sb2.append(" value");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.d.a
        public g0.d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f88982a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.d.a
        public g0.d.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f88983b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.d
    @o0
    public String b() {
        return this.f88980a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.d
    @o0
    public String c() {
        return this.f88981b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.d)) {
            return false;
        }
        g0.d dVar = (g0.d) obj;
        return this.f88980a.equals(dVar.b()) && this.f88981b.equals(dVar.c());
    }

    public int hashCode() {
        return ((this.f88980a.hashCode() ^ 1000003) * 1000003) ^ this.f88981b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f88980a);
        sb2.append(", value=");
        return android.support.v4.media.c.a(sb2, this.f88981b, "}");
    }

    private f(String str, String str2) {
        this.f88980a = str;
        this.f88981b = str2;
    }
}