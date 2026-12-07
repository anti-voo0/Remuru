package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f85456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f85458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f85459d;

    /* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private d f85460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private String f85461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private c f85462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private i f85463d;

        private b() {
        }

        private static boolean b(c parsingStrategy, i aeadParameters) {
            if (parsingStrategy.equals(c.f85464b) && (aeadParameters instanceof i0)) {
                return true;
            }
            if (parsingStrategy.equals(c.f85466d) && (aeadParameters instanceof y0)) {
                return true;
            }
            if (parsingStrategy.equals(c.f85465c) && (aeadParameters instanceof r2)) {
                return true;
            }
            if (parsingStrategy.equals(c.f85467e) && (aeadParameters instanceof r)) {
                return true;
            }
            if (parsingStrategy.equals(c.f85468f) && (aeadParameters instanceof z)) {
                return true;
            }
            return parsingStrategy.equals(c.f85469g) && (aeadParameters instanceof r0);
        }

        public q1 a() throws GeneralSecurityException {
            if (this.f85460a == null) {
                this.f85460a = d.f85472c;
            }
            if (this.f85461b == null) {
                throw new GeneralSecurityException("kekUri must be set");
            }
            if (this.f85462c == null) {
                throw new GeneralSecurityException("dekParsingStrategy must be set");
            }
            i iVar = this.f85463d;
            if (iVar == null) {
                throw new GeneralSecurityException("dekParametersForNewKeys must be set");
            }
            if (iVar.a()) {
                throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
            }
            if (b(this.f85462c, this.f85463d)) {
                return new q1(this.f85460a, this.f85461b, this.f85462c, this.f85463d);
            }
            throw new GeneralSecurityException("Cannot use parsing strategy " + this.f85462c.toString() + " when new keys are picked according to " + this.f85463d + ".");
        }

        @y5.a
        public b c(i aeadParameters) {
            this.f85463d = aeadParameters;
            return this;
        }

        @y5.a
        public b d(c dekParsingStrategy) {
            this.f85462c = dekParsingStrategy;
            return this;
        }

        @y5.a
        public b e(String kekUri) {
            this.f85461b = kekUri;
            return this;
        }

        @y5.a
        public b f(d variant) {
            this.f85460a = variant;
            return this;
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f85464b = new c("ASSUME_AES_GCM");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f85465c = new c("ASSUME_XCHACHA20POLY1305");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f85466d = new c("ASSUME_CHACHA20POLY1305");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f85467e = new c("ASSUME_AES_CTR_HMAC");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f85468f = new c("ASSUME_AES_EAX");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f85469g = new c("ASSUME_AES_GCM_SIV");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85470a;

        private c(String name) {
            this.f85470a = name;
        }

        public String toString() {
            return this.f85470a;
        }
    }

    /* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f85471b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f85472c = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85473a;

        private d(String name) {
            this.f85473a = name;
        }

        public String toString() {
            return this.f85473a;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85456a != d.f85472c;
    }

    public i c() {
        return this.f85459d;
    }

    public c d() {
        return this.f85458c;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public String e() {
        return this.f85457b;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) o10;
        return q1Var.f85458c.equals(this.f85458c) && q1Var.f85459d.equals(this.f85459d) && q1Var.f85457b.equals(this.f85457b) && q1Var.f85456a.equals(this.f85456a);
    }

    public d f() {
        return this.f85456a;
    }

    public int hashCode() {
        return Objects.hash(q1.class, this.f85457b, this.f85458c, this.f85459d, this.f85456a);
    }

    public String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.f85457b + ", dekParsingStrategy: " + this.f85458c + ", dekParametersForNewKeys: " + this.f85459d + ", variant: " + this.f85456a + ")";
    }

    private q1(d variant, String kekUri, c dekParsingStrategy, i dekParametersForNewKeys) {
        this.f85456a = variant;
        this.f85457b = kekUri;
        this.f85458c = dekParsingStrategy;
        this.f85459d = dekParametersForNewKeys;
    }
}