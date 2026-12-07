package com.google.crypto.tink.prf;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HkdfPrfKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class g extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f86505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f86506b;

    /* JADX INFO: compiled from: HkdfPrfKey.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private m f86507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private x5.c f86508b;

        public g a() throws GeneralSecurityException {
            m mVar = this.f86507a;
            if (mVar == null || this.f86508b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (mVar.d() == this.f86508b.d()) {
                return new g(this.f86507a, this.f86508b);
            }
            throw new GeneralSecurityException("Key size mismatch");
        }

        @y5.a
        public b b(x5.c keyBytes) {
            this.f86508b = keyBytes;
            return this;
        }

        @y5.a
        public b c(m parameters) {
            this.f86507a = parameters;
            return this;
        }

        private b() {
            this.f86507a = null;
            this.f86508b = null;
        }
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static b e() {
        return new b();
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof g)) {
            return false;
        }
        g gVar = (g) o10;
        return gVar.f86505a.equals(this.f86505a) && gVar.f86506b.b(this.f86506b);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return null;
    }

    @Override // com.google.crypto.tink.prf.e0, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f86505a;
    }

    @Override // com.google.crypto.tink.prf.e0
    /* JADX INFO: renamed from: d */
    public g0 e() {
        return this.f86505a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c f() {
        return this.f86506b;
    }

    public m g() {
        return this.f86505a;
    }

    private g(m parameters, x5.c keyBytes) {
        this.f86505a = parameters;
        this.f86506b = keyBytes;
    }
}