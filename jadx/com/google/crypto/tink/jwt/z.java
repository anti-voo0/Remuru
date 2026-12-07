package com.google.crypto.tink.jwt;

import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: JwtHmacParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public class z extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f86293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f86294c;

    /* JADX INFO: compiled from: JwtHmacParameters.java */
    @y5.j
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f86295b = new b("HS256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f86296c = new b("HS384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f86297d = new b("HS512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86298a;

        private b(String name) {
            this.f86298a = name;
        }

        public String a() {
            return this.f86298a;
        }

        public String toString() {
            return this.f86298a;
        }
    }

    /* JADX INFO: compiled from: JwtHmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional<Integer> f86299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional<d> f86300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Optional<b> f86301c;

        public z a() throws GeneralSecurityException {
            if (!this.f86299a.isPresent()) {
                throw new GeneralSecurityException("Key Size must be set");
            }
            if (!this.f86301c.isPresent()) {
                throw new GeneralSecurityException("Algorithm must be set");
            }
            if (!this.f86300b.isPresent()) {
                throw new GeneralSecurityException("KidStrategy must be set");
            }
            if (this.f86299a.get().intValue() >= 16) {
                return new z(this.f86299a.get().intValue(), this.f86300b.get(), this.f86301c.get());
            }
            throw new GeneralSecurityException("Key size must be at least 16 bytes");
        }

        @y5.a
        public c b(b algorithm) {
            this.f86301c = Optional.of(algorithm);
            return this;
        }

        @y5.a
        public c c(int keySizeBytes) {
            this.f86299a = Optional.of(Integer.valueOf(keySizeBytes));
            return this;
        }

        @y5.a
        public c d(d kidStrategy) {
            this.f86300b = Optional.of(kidStrategy);
            return this;
        }

        private c() {
            this.f86299a = Optional.empty();
            this.f86300b = Optional.empty();
            this.f86301c = Optional.empty();
        }
    }

    /* JADX INFO: compiled from: JwtHmacParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f86302b = new d("BASE64_ENCODED_KEY_ID");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f86303c = new d("IGNORED");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f86304d = new d("CUSTOM");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86305a;

        private d(String name) {
            this.f86305a = name;
        }

        public String toString() {
            return this.f86305a;
        }
    }

    private z(int keySizeBytes, d kidStrategy, b algorithm) {
        this.f86292a = keySizeBytes;
        this.f86293b = kidStrategy;
        this.f86294c = algorithm;
    }

    public static c c() {
        return new c();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f86293b.equals(d.f86302b);
    }

    @Override // com.google.crypto.tink.jwt.i0
    public boolean b() {
        return this.f86293b.equals(d.f86304d) || this.f86293b.equals(d.f86303c);
    }

    public b d() {
        return this.f86294c;
    }

    public int e() {
        return this.f86292a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof z)) {
            return false;
        }
        z zVar = (z) o10;
        return zVar.f86292a == this.f86292a && zVar.f86293b.equals(this.f86293b) && zVar.f86294c.equals(this.f86294c);
    }

    public d f() {
        return this.f86293b;
    }

    public int hashCode() {
        return Objects.hash(z.class, Integer.valueOf(this.f86292a), this.f86293b, this.f86294c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("JWT HMAC Parameters (kidStrategy: ");
        sb2.append(this.f86293b);
        sb2.append(", Algorithm ");
        sb2.append(this.f86294c);
        sb2.append(", and ");
        return android.support.v4.media.b.a(sb2, this.f86292a, "-byte key)");
    }
}