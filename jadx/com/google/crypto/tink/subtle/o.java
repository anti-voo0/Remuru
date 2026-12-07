package com.google.crypto.tink.subtle;

import com.google.crypto.tink.subtle.s;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;

/* JADX INFO: compiled from: EciesHkdfRecipientKem.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ECPrivateKey f87931a;

    public o(final ECPrivateKey recipientPrivateKey) {
        this.f87931a = recipientPrivateKey;
    }

    public byte[] a(byte[] kemBytes, String hmacAlgo, final byte[] hkdfSalt, final byte[] hkdfInfo, int keySizeInBytes, s.d pointFormat) throws GeneralSecurityException {
        return y.a(kemBytes, s.b(this.f87931a, s.r(this.f87931a.getParams(), pointFormat, kemBytes)), hmacAlgo, hkdfSalt, hkdfInfo, keySizeInBytes);
    }
}