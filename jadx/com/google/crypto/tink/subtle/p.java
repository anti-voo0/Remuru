package com.google.crypto.tink.subtle;

import com.google.crypto.tink.subtle.s;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: compiled from: EciesHkdfSenderKem.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPublicKey f87932a;

    /* JADX INFO: compiled from: EciesHkdfSenderKem.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x5.a f87933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x5.a f87934b;

        public a(final byte[] kemBytes, final byte[] symmetricKey) {
            if (kemBytes == null) {
                throw new NullPointerException("KemBytes must be non-null");
            }
            if (symmetricKey == null) {
                throw new NullPointerException("symmetricKey must be non-null");
            }
            this.f87933a = x5.a.a(kemBytes);
            this.f87934b = x5.a.a(symmetricKey);
        }

        public byte[] a() {
            return this.f87933a.d();
        }

        public byte[] b() {
            return this.f87934b.d();
        }
    }

    public p(final ECPublicKey recipientPublicKey) {
        this.f87932a = recipientPublicKey;
    }

    public a a(String hmacAlgo, final byte[] hkdfSalt, final byte[] hkdfInfo, int keySizeInBytes, s.d pointFormat) throws GeneralSecurityException {
        KeyPair keyPairL = s.l(this.f87932a.getParams());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairL.getPublic();
        byte[] bArrB = s.b((ECPrivateKey) keyPairL.getPrivate(), this.f87932a);
        byte[] bArrF = s.F(eCPublicKey.getParams().getCurve(), pointFormat, eCPublicKey.getW());
        return new a(bArrF, y.a(bArrF, bArrB, hmacAlgo, hkdfSalt, hkdfInfo, keySizeInBytes));
    }
}