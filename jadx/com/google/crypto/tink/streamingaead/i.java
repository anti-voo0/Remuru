package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesGcmHkdfStreamingKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f87679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f87680b;

    private i(q parameters, x5.c initialKeymaterial) {
        this.f87679a = parameters;
        this.f87680b = initialKeymaterial;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public static i e(q parameters, x5.c initialKeymaterial) throws GeneralSecurityException {
        if (parameters.f() == initialKeymaterial.d()) {
            return new i(parameters, initialKeymaterial);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof i)) {
            return false;
        }
        i iVar = (i) o10;
        return iVar.f87679a.equals(this.f87679a) && iVar.f87680b.b(this.f87680b);
    }

    @Override // com.google.crypto.tink.streamingaead.h0, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public o1 e() {
        return this.f87679a;
    }

    @Override // com.google.crypto.tink.streamingaead.h0
    /* JADX INFO: renamed from: d */
    public j0 e() {
        return this.f87679a;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c f() {
        return this.f87680b;
    }

    public q g() {
        return this.f87679a;
    }
}