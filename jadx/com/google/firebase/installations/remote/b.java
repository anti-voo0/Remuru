package com.google.firebase.installations.remote;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.installations.remote.f;

/* JADX INFO: compiled from: AutoValue_TokenResult.java */
/* JADX INFO: loaded from: classes5.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f89528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f89529c;

    /* JADX INFO: renamed from: com.google.firebase.installations.remote.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_TokenResult.java */
    static final class C0961b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f89531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f89532c;

        C0961b() {
        }

        @Override // com.google.firebase.installations.remote.f.a
        public f a() {
            String str = this.f89531b == null ? " tokenExpirationTimestamp" : "";
            if (str.isEmpty()) {
                return new b(this.f89530a, this.f89531b.longValue(), this.f89532c);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }

        @Override // com.google.firebase.installations.remote.f.a
        public f.a b(f.b bVar) {
            this.f89532c = bVar;
            return this;
        }

        @Override // com.google.firebase.installations.remote.f.a
        public f.a c(String str) {
            this.f89530a = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.f.a
        public f.a d(long j10) {
            this.f89531b = Long.valueOf(j10);
            return this;
        }

        private C0961b(f fVar) {
            this.f89530a = fVar.c();
            this.f89531b = Long.valueOf(fVar.d());
            this.f89532c = fVar.b();
        }
    }

    @Override // com.google.firebase.installations.remote.f
    @q0
    public f.b b() {
        return this.f89529c;
    }

    @Override // com.google.firebase.installations.remote.f
    @q0
    public String c() {
        return this.f89527a;
    }

    @Override // com.google.firebase.installations.remote.f
    @o0
    public long d() {
        return this.f89528b;
    }

    @Override // com.google.firebase.installations.remote.f
    public f.a e() {
        return new C0961b(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f89527a;
        if (str == null) {
            if (fVar.c() != null) {
                return false;
            }
        } else if (!str.equals(fVar.c())) {
            return false;
        }
        if (this.f89528b != fVar.d()) {
            return false;
        }
        f.b bVar = this.f89529c;
        return bVar == null ? fVar.b() == null : bVar.equals(fVar.b());
    }

    public int hashCode() {
        String str = this.f89527a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f89528b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        f.b bVar = this.f89529c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f89527a + ", tokenExpirationTimestamp=" + this.f89528b + ", responseCode=" + this.f89529c + "}";
    }

    private b(@q0 String str, long j10, @q0 f.b bVar) {
        this.f89527a = str;
        this.f89528b = j10;
        this.f89529c = bVar;
    }
}