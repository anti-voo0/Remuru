package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
/* JADX INFO: loaded from: classes5.dex */
final class e extends g0.a.AbstractC0939a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f88967c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
    static final class b extends g0.a.AbstractC0939a.AbstractC0940a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f88968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f88969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f88970c;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.AbstractC0939a.AbstractC0940a
        public g0.a.AbstractC0939a a() {
            String str;
            String str2;
            String str3 = this.f88968a;
            if (str3 != null && (str = this.f88969b) != null && (str2 = this.f88970c) != null) {
                return new e(str3, str, str2);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f88968a == null) {
                sb2.append(" arch");
            }
            if (this.f88969b == null) {
                sb2.append(" libraryName");
            }
            if (this.f88970c == null) {
                sb2.append(" buildId");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.AbstractC0939a.AbstractC0940a
        public g0.a.AbstractC0939a.AbstractC0940a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f88968a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.AbstractC0939a.AbstractC0940a
        public g0.a.AbstractC0939a.AbstractC0940a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f88970c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.AbstractC0939a.AbstractC0940a
        public g0.a.AbstractC0939a.AbstractC0940a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f88969b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a.AbstractC0939a
    @o0
    public String b() {
        return this.f88965a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a.AbstractC0939a
    @o0
    public String c() {
        return this.f88967c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a.AbstractC0939a
    @o0
    public String d() {
        return this.f88966b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.a.AbstractC0939a)) {
            return false;
        }
        g0.a.AbstractC0939a abstractC0939a = (g0.a.AbstractC0939a) obj;
        return this.f88965a.equals(abstractC0939a.b()) && this.f88966b.equals(abstractC0939a.d()) && this.f88967c.equals(abstractC0939a.c());
    }

    public int hashCode() {
        return ((((this.f88965a.hashCode() ^ 1000003) * 1000003) ^ this.f88966b.hashCode()) * 1000003) ^ this.f88967c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f88965a);
        sb2.append(", libraryName=");
        sb2.append(this.f88966b);
        sb2.append(", buildId=");
        return android.support.v4.media.c.a(sb2, this.f88967c, "}");
    }

    private e(String str, String str2, String str3) {
        this.f88965a = str;
        this.f88966b = str2;
        this.f88967c = str3;
    }
}