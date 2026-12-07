package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.mac.u;
import com.google.crypto.tink.subtle.u;
import com.google.crypto.tink.u0;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: ChunkedHmacComputation.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
final class j implements com.google.crypto.tink.mac.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f86421d = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Mac f86422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.crypto.tink.mac.m f86423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f86424c = false;

    j(com.google.crypto.tink.mac.m key) throws GeneralSecurityException {
        Mac macA = u.f88026c.a(b(key));
        this.f86422a = macA;
        macA.init(new SecretKeySpec(key.g().e(u0.a()), "HMAC"));
        this.f86423b = key;
    }

    private static String b(com.google.crypto.tink.mac.m key) {
        return "HMAC" + key.i().d();
    }

    @Override // com.google.crypto.tink.mac.j
    public byte[] a() throws GeneralSecurityException {
        if (this.f86424c) {
            throw new IllegalStateException("Cannot compute after already computing the MAC tag. Please create a new object.");
        }
        if (this.f86423b.i().g() == u.d.f86481d) {
            update(ByteBuffer.wrap(f86421d));
        }
        this.f86424c = true;
        return com.google.crypto.tink.subtle.h.d(this.f86423b.d().d(), Arrays.copyOf(this.f86422a.doFinal(), this.f86423b.i().c()));
    }

    @Override // com.google.crypto.tink.mac.j
    public void update(ByteBuffer data) {
        if (this.f86424c) {
            throw new IllegalStateException("Cannot update after computing the MAC tag. Please create a new object.");
        }
        this.f86422a.update(data);
    }
}