package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* JADX INFO: loaded from: classes5.dex */
final class g extends g0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<g0.e.b> f88987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88988b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
    static final class b extends g0.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<g0.e.b> f88989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f88990b;

        @Override // com.google.firebase.crashlytics.internal.model.g0.e.a
        public g0.e a() {
            List<g0.e.b> list = this.f88989a;
            if (list != null) {
                return new g(list, this.f88990b);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.e.a
        public g0.e.a b(List<g0.e.b> list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f88989a = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.e.a
        public g0.e.a c(String str) {
            this.f88990b = str;
            return this;
        }

        b() {
        }

        private b(g0.e eVar) {
            this.f88989a = eVar.b();
            this.f88990b = eVar.c();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.e
    @o0
    public List<g0.e.b> b() {
        return this.f88987a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.e
    @q0
    public String c() {
        return this.f88988b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.e
    g0.e.a d() {
        return new b(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.e)) {
            return false;
        }
        g0.e eVar = (g0.e) obj;
        if (!this.f88987a.equals(eVar.b())) {
            return false;
        }
        String str = this.f88988b;
        return str == null ? eVar.c() == null : str.equals(eVar.c());
    }

    public int hashCode() {
        int iHashCode = (this.f88987a.hashCode() ^ 1000003) * 1000003;
        String str = this.f88988b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f88987a);
        sb2.append(", orgId=");
        return android.support.v4.media.c.a(sb2, this.f88988b, "}");
    }

    private g(List<g0.e.b> list, @q0 String str) {
        this.f88987a = list;
        this.f88988b = str;
    }
}