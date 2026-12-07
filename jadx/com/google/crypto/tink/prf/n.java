package com.google.crypto.tink.prf;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HmacPrfKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class n extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f86558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f86559b;

    /* JADX INFO: compiled from: HmacPrfKey.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private t f86560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f86561b;

        public n a() throws GeneralSecurityException {
            t tVar = this.f86560a;
            if (tVar == null || this.f86561b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (tVar.d() == this.f86561b.d()) {
                return new n(this.f86560a, this.f86561b);
            }
            throw new GeneralSecurityException("Key size mismatch");
        }

        @y5.a
        public b b(x5.c keyBytes) {
            this.f86561b = keyBytes;
            return this;
        }

        @y5.a
        public b c(t parameters) {
            this.f86560a = parameters;
            return this;
        }

        private b() {
            this.f86560a = null;
            this.f86561b = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b e() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof n)) {
            return false;
        }
        n nVar = (n) o10;
        return nVar.f86558a.equals(this.f86558a) && nVar.f86559b.b(this.f86559b);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return null;
    }

    @Override // com.google.crypto.tink.prf.e0, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f86558a;
    }

    @Override // com.google.crypto.tink.prf.e0
    /* JADX INFO: renamed from: d */
    public g0 e() {
        return this.f86558a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c f() {
        return this.f86559b;
    }

    public t g() {
        return this.f86558a;
    }

    private n(t parameters, x5.c keyBytes) {
        this.f86558a = parameters;
        this.f86559b = keyBytes;
    }
}