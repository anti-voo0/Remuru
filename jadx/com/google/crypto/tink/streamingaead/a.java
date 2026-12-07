package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesCtrHmacStreamingKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f87631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f87632b;

    private a(h parameters, x5.c initialKeymaterial) {
        this.f87631a = parameters;
        this.f87632b = initialKeymaterial;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static a e(h parameters, x5.c initialKeymaterial) throws GeneralSecurityException {
        if (parameters.h() == initialKeymaterial.d()) {
            return new a(parameters, initialKeymaterial);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof a)) {
            return false;
        }
        a aVar = (a) o10;
        return aVar.f87631a.equals(this.f87631a) && aVar.f87632b.b(this.f87632b);
    }

    @Override // com.google.crypto.tink.streamingaead.h0, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f87631a;
    }

    @Override // com.google.crypto.tink.streamingaead.h0
    /* JADX INFO: renamed from: d */
    public j0 e() {
        return this.f87631a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c f() {
        return this.f87632b;
    }

    public h g() {
        return this.f87631a;
    }
}