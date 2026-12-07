package com.google.firebase.installations.remote;

import androidx.annotation.q0;
import com.google.firebase.installations.remote.d;

/* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f89520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f89521e;

    /* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f89525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f89526e;

        b() {
        }

        @Override // com.google.firebase.installations.remote.d.a
        public d a() {
            return new a(this.f89522a, this.f89523b, this.f89524c, this.f89525d, this.f89526e);
        }

        @Override // com.google.firebase.installations.remote.d.a
        public d.a b(f fVar) {
            this.f89525d = fVar;
            return this;
        }

        @Override // com.google.firebase.installations.remote.d.a
        public d.a c(String str) {
            this.f89523b = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.d.a
        public d.a d(String str) {
            this.f89524c = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.d.a
        public d.a e(d.b bVar) {
            this.f89526e = bVar;
            return this;
        }

        @Override // com.google.firebase.installations.remote.d.a
        public d.a f(String str) {
            this.f89522a = str;
            return this;
        }

        private b(d dVar) {
            this.f89522a = dVar.f();
            this.f89523b = dVar.c();
            this.f89524c = dVar.d();
            this.f89525d = dVar.b();
            this.f89526e = dVar.e();
        }
    }

    @Override // com.google.firebase.installations.remote.d
    @q0
    public f b() {
        return this.f89520d;
    }

    @Override // com.google.firebase.installations.remote.d
    @q0
    public String c() {
        return this.f89518b;
    }

    @Override // com.google.firebase.installations.remote.d
    @q0
    public String d() {
        return this.f89519c;
    }

    @Override // com.google.firebase.installations.remote.d
    @q0
    public d.b e() {
        return this.f89521e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f89517a;
        if (str == null) {
            if (dVar.f() != null) {
                return false;
            }
        } else if (!str.equals(dVar.f())) {
            return false;
        }
        String str2 = this.f89518b;
        if (str2 == null) {
            if (dVar.c() != null) {
                return false;
            }
        } else if (!str2.equals(dVar.c())) {
            return false;
        }
        String str3 = this.f89519c;
        if (str3 == null) {
            if (dVar.d() != null) {
                return false;
            }
        } else if (!str3.equals(dVar.d())) {
            return false;
        }
        f fVar = this.f89520d;
        if (fVar == null) {
            if (dVar.b() != null) {
                return false;
            }
        } else if (!fVar.equals(dVar.b())) {
            return false;
        }
        d.b bVar = this.f89521e;
        return bVar == null ? dVar.e() == null : bVar.equals(dVar.e());
    }

    @Override // com.google.firebase.installations.remote.d
    @q0
    public String f() {
        return this.f89517a;
    }

    @Override // com.google.firebase.installations.remote.d
    public d.a g() {
        return new b(this);
    }

    public int hashCode() {
        String str = this.f89517a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f89518b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f89519c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f89520d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f89521e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f89517a + ", fid=" + this.f89518b + ", refreshToken=" + this.f89519c + ", authToken=" + this.f89520d + ", responseCode=" + this.f89521e + "}";
    }

    private a(@q0 String str, @q0 String str2, @q0 String str3, @q0 f fVar, @q0 d.b bVar) {
        this.f89517a = str;
        this.f89518b = str2;
        this.f89519c = str3;
        this.f89520d = fVar;
        this.f89521e = bVar;
    }
}