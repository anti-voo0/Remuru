package com.google.crypto.tink.jwt;

import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: JwtEcdsaParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f86076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f86077b;

    /* JADX INFO: compiled from: JwtEcdsaParameters.java */
    @y5.j
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f86078c = new b("ES256", com.google.crypto.tink.internal.g.f85930a);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f86079d = new b("ES384", com.google.crypto.tink.internal.g.f85931b);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f86080e = new b("ES512", com.google.crypto.tink.internal.g.f85932c);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ECParameterSpec f86082b;

        private b(String name, ECParameterSpec ecParameterSpec) {
            this.f86081a = name;
            this.f86082b = ecParameterSpec;
        }

        ECParameterSpec a() {
            return this.f86082b;
        }

        public String b() {
            return this.f86081a;
        }

        public String toString() {
            return this.f86081a;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.jwt.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JwtEcdsaParameters.java */
    public static final class C0911c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional<d> f86083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional<b> f86084b;

        public c a() throws GeneralSecurityException {
            if (!this.f86084b.isPresent()) {
                throw new GeneralSecurityException("Algorithm must be set");
            }
            if (this.f86083a.isPresent()) {
                return new c(this.f86083a.get(), this.f86084b.get());
            }
            throw new GeneralSecurityException("KidStrategy must be set");
        }

        @y5.a
        public C0911c b(b algorithm) {
            this.f86084b = Optional.of(algorithm);
            return this;
        }

        @y5.a
        public C0911c c(d kidStrategy) {
            this.f86083a = Optional.of(kidStrategy);
            return this;
        }

        private C0911c() {
            this.f86083a = Optional.empty();
            this.f86084b = Optional.empty();
        }
    }

    /* JADX INFO: compiled from: JwtEcdsaParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f86085b = new d("BASE64_ENCODED_KEY_ID");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f86086c = new d("IGNORED");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f86087d = new d("CUSTOM");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86088a;

        private d(String name) {
            this.f86088a = name;
        }

        public String toString() {
            return this.f86088a;
        }
    }

    private c(d kidStrategy, b algorithm) {
        this.f86076a = kidStrategy;
        this.f86077b = algorithm;
    }

    public static C0911c c() {
        return new C0911c();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f86076a.equals(d.f86085b);
    }

    @Override // com.google.crypto.tink.jwt.w1
    public boolean b() {
        return this.f86076a.equals(d.f86087d) || this.f86076a.equals(d.f86086c);
    }

    public b d() {
        return this.f86077b;
    }

    public d e() {
        return this.f86076a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof c)) {
            return false;
        }
        c cVar = (c) o10;
        return cVar.f86076a.equals(this.f86076a) && cVar.f86077b.equals(this.f86077b);
    }

    public int hashCode() {
        return Objects.hash(c.class, this.f86076a, this.f86077b);
    }

    public String toString() {
        return "JWT ECDSA Parameters (kidStrategy: " + this.f86076a + ", Algorithm " + this.f86077b + ")";
    }
}