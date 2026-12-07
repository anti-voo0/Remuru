package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyKmsAeadParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f85276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f85277b;

    /* JADX INFO: compiled from: LegacyKmsAeadParameters.java */
    @y5.j
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f85278b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f85279c = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85280a;

        private a(String name) {
            this.f85280a = name;
        }

        public String toString() {
            return this.f85280a;
        }
    }

    private h1(String keyUri, a variant) {
        this.f85276a = keyUri;
        this.f85277b = variant;
    }

    public static h1 b(String keyUri) throws GeneralSecurityException {
        return new h1(keyUri, a.f85279c);
    }

    public static h1 c(String keyUri, a variant) {
        return new h1(keyUri, variant);
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85277b != a.f85279c;
    }

    public String d() {
        return this.f85276a;
    }

    public a e() {
        return this.f85277b;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) o10;
        return h1Var.f85276a.equals(this.f85276a) && h1Var.f85277b.equals(this.f85277b);
    }

    public int hashCode() {
        return Objects.hash(h1.class, this.f85276a, this.f85277b);
    }

    public String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.f85276a + ", variant: " + this.f85277b + ")";
    }
}