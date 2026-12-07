package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.mac.h;
import com.google.crypto.tink.subtle.u;
import com.google.crypto.tink.u0;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: ChunkedAesCmacComputation.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
final class g implements com.google.crypto.tink.mac.j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f86407j = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cipher f86408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.crypto.tink.mac.a f86409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f86410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f86411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ByteBuffer f86412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f86413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f86414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f86415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f86416i = false;

    g(com.google.crypto.tink.mac.a key) throws GeneralSecurityException {
        this.f86409b = key;
        Cipher cipherA = u.f88025b.a("AES/ECB/NoPadding");
        this.f86408a = cipherA;
        cipherA.init(1, new SecretKeySpec(key.g().e(u0.a()), "AES"));
        byte[] bArrB = f.b(cipherA.doFinal(new byte[16]));
        this.f86410c = bArrB;
        this.f86411d = f.b(bArrB);
        this.f86412e = ByteBuffer.allocate(16);
        this.f86413f = new byte[16];
        this.f86414g = new byte[16];
        this.f86415h = new byte[16];
    }

    private void b(ByteBuffer data) throws GeneralSecurityException {
        data.get(this.f86415h);
        for (int i10 = 0; i10 < 16; i10++) {
            this.f86414g[i10] = (byte) (this.f86413f[i10] ^ this.f86415h[i10]);
        }
        this.f86408a.doFinal(this.f86414g, 0, 16, this.f86413f);
    }

    @Override // com.google.crypto.tink.mac.j
    public byte[] a() throws GeneralSecurityException {
        if (this.f86416i) {
            throw new IllegalStateException("Can not compute after computing the MAC tag. Please create a new object.");
        }
        if (this.f86409b.i().f() == h.c.f86396d) {
            update(ByteBuffer.wrap(f86407j));
        }
        this.f86416i = true;
        return com.google.crypto.tink.subtle.h.d(this.f86409b.d().d(), Arrays.copyOf(this.f86408a.doFinal(com.google.crypto.tink.subtle.h.i(this.f86412e.remaining() > 0 ? com.google.crypto.tink.subtle.h.i(f.a(Arrays.copyOf(this.f86412e.array(), this.f86412e.position())), this.f86411d) : com.google.crypto.tink.subtle.h.h(this.f86412e.array(), 0, this.f86410c, 0, 16), this.f86413f)), this.f86409b.i().c()));
    }

    @Override // com.google.crypto.tink.mac.j
    public void update(ByteBuffer data) throws GeneralSecurityException {
        if (this.f86416i) {
            throw new IllegalStateException("Can not update after computing the MAC tag. Please create a new object.");
        }
        if (this.f86412e.remaining() != 16) {
            int iMin = Math.min(this.f86412e.remaining(), data.remaining());
            for (int i10 = 0; i10 < iMin; i10++) {
                this.f86412e.put(data.get());
            }
        }
        if (this.f86412e.remaining() == 0 && data.remaining() > 0) {
            this.f86412e.rewind();
            b(this.f86412e);
            this.f86412e.rewind();
        }
        while (data.remaining() > 16) {
            b(data);
        }
        this.f86412e.put(data);
    }
}