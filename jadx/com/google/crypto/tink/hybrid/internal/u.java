package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.subtle.s;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: HpkePrimitiveFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u {
    private u() {
    }

    public static l a(l.b aeadId) throws GeneralSecurityException {
        if (aeadId == l.b.f85801c) {
            return new a(16);
        }
        if (aeadId == l.b.f85802d) {
            return new a(32);
        }
        if (aeadId == l.b.f85803e) {
            return new b();
        }
        throw new IllegalArgumentException("Unrecognized HPKE AEAD identifier");
    }

    public static l b(byte[] aeadId) throws GeneralSecurityException {
        if (Arrays.equals(aeadId, y.f85778j)) {
            return new a(16);
        }
        if (Arrays.equals(aeadId, y.f85779k)) {
            return new a(32);
        }
        if (Arrays.equals(aeadId, y.f85780l)) {
            return new b();
        }
        throw new IllegalArgumentException("Unrecognized HPKE AEAD identifier");
    }

    public static p c(l.e kdfId) {
        if (kdfId == l.e.f85810c) {
            return new k("HmacSha256");
        }
        if (kdfId == l.e.f85811d) {
            return new k("HmacSha384");
        }
        if (kdfId == l.e.f85812e) {
            return new k("HmacSha512");
        }
        throw new IllegalArgumentException("Unrecognized HPKE KDF identifier");
    }

    public static p d(byte[] kdfId) {
        if (Arrays.equals(kdfId, y.f85775g)) {
            return new k("HmacSha256");
        }
        if (Arrays.equals(kdfId, y.f85776h)) {
            return new k("HmacSha384");
        }
        if (Arrays.equals(kdfId, y.f85777i)) {
            return new k("HmacSha512");
        }
        throw new IllegalArgumentException("Unrecognized HPKE KDF identifier");
    }

    public static q e(l.f kemId) throws GeneralSecurityException {
        if (kemId == l.f.f85816f) {
            return new e0(new k("HmacSha256"));
        }
        if (kemId == l.f.f85813c) {
            return b0.k(s.b.NIST_P256);
        }
        if (kemId == l.f.f85814d) {
            return b0.k(s.b.NIST_P384);
        }
        if (kemId == l.f.f85815e) {
            return b0.k(s.b.NIST_P521);
        }
        throw new IllegalArgumentException("Unrecognized HPKE KEM identifier");
    }

    public static q f(byte[] kemId) throws GeneralSecurityException {
        if (Arrays.equals(kemId, y.f85771c)) {
            return new e0(new k("HmacSha256"));
        }
        if (Arrays.equals(kemId, y.f85772d)) {
            return b0.k(s.b.NIST_P256);
        }
        if (Arrays.equals(kemId, y.f85773e)) {
            return b0.k(s.b.NIST_P384);
        }
        if (Arrays.equals(kemId, y.f85774f)) {
            return b0.k(s.b.NIST_P521);
        }
        throw new IllegalArgumentException("Unrecognized HPKE KEM identifier");
    }
}