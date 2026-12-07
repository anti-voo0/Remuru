package com.google.crypto.tink.prf;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesCmacPrfKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class a extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f86491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f86492b;

    private a(f parameters, x5.c keyBytes) {
        this.f86491a = parameters;
        this.f86492b = keyBytes;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static a e(f parameters, x5.c keyBytes) throws GeneralSecurityException {
        if (parameters.c() == keyBytes.d()) {
            return new a(parameters, keyBytes);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof a)) {
            return false;
        }
        a aVar = (a) o10;
        return aVar.f86491a.equals(this.f86491a) && aVar.f86492b.b(this.f86492b);
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return null;
    }

    @Override // com.google.crypto.tink.prf.e0, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f86491a;
    }

    @Override // com.google.crypto.tink.prf.e0
    /* JADX INFO: renamed from: d */
    public g0 e() {
        return this.f86491a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c f() {
        return this.f86492b;
    }

    public f g() {
        return this.f86491a;
    }
}