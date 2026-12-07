package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.w0;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.x0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: compiled from: HpkePrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class m extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f85821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f85822b;

    private m(u publicKey, x5.c privateKeyBytes) {
        this.f85821a = publicKey;
        this.f85822b = privateKeyBytes;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static m g(u publicKey, x5.c privateKeyBytes) throws GeneralSecurityException {
        if (publicKey == null) {
            throw new GeneralSecurityException("HPKE private key cannot be constructed without an HPKE public key");
        }
        if (privateKeyBytes == null) {
            throw new GeneralSecurityException("HPKE private key cannot be constructed without secret");
        }
        o(publicKey.j().e(), privateKeyBytes);
        n(publicKey.j().e(), publicKey.k().d(), privateKeyBytes.e(u0.a()));
        return new m(publicKey, privateKeyBytes);
    }

    private static ECParameterSpec i(l.f kemId) {
        if (kemId == l.f.f85813c) {
            return com.google.crypto.tink.internal.g.f85930a;
        }
        if (kemId == l.f.f85814d) {
            return com.google.crypto.tink.internal.g.f85931b;
        }
        if (kemId == l.f.f85815e) {
            return com.google.crypto.tink.internal.g.f85932c;
        }
        throw new IllegalArgumentException("Unable to determine NIST curve params for " + kemId);
    }

    private static boolean m(l.f kemId) {
        return kemId == l.f.f85813c || kemId == l.f.f85814d || kemId == l.f.f85815e;
    }

    private static void n(l.f kemId, byte[] publicKeyBytes, byte[] privateKeyBytes) throws GeneralSecurityException {
        if (!m(kemId)) {
            if (kemId == l.f.f85816f) {
                if (!Arrays.equals(w0.c(privateKeyBytes), publicKeyBytes)) {
                    throw new GeneralSecurityException("Invalid private key for public key.");
                }
                return;
            } else {
                throw new IllegalArgumentException("Unable to validate key pair for " + kemId);
            }
        }
        ECParameterSpec eCParameterSpecI = i(kemId);
        BigInteger order = eCParameterSpecI.getOrder();
        BigInteger bigIntegerA = com.google.crypto.tink.internal.a.a(privateKeyBytes);
        if (bigIntegerA.signum() <= 0 || bigIntegerA.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private key.");
        }
        if (!com.google.crypto.tink.internal.g.k(bigIntegerA, eCParameterSpecI).equals(com.google.crypto.tink.subtle.s.D(eCParameterSpecI.getCurve(), s.d.UNCOMPRESSED, publicKeyBytes))) {
            throw new GeneralSecurityException("Invalid private key for public key.");
        }
    }

    private static void o(l.f kemId, x5.c privateKeyBytes) throws GeneralSecurityException {
        int iD = privateKeyBytes.d();
        String str = "Encoded private key byte length for " + kemId + " must be %d, not " + iD;
        if (kemId == l.f.f85813c) {
            if (iD != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
            return;
        }
        if (kemId == l.f.f85814d) {
            if (iD != 48) {
                throw new GeneralSecurityException(String.format(str, 48));
            }
        } else if (kemId == l.f.f85815e) {
            if (iD != 66) {
                throw new GeneralSecurityException(String.format(str, 66));
            }
        } else if (kemId == l.f.f85816f) {
            if (iD != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            throw new GeneralSecurityException("Unable to validate private key length for " + kemId);
        }
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 o10) {
        if (!(o10 instanceof m)) {
            return false;
        }
        m mVar = (m) o10;
        return this.f85821a.a(mVar.f85821a) && this.f85822b.b(mVar.f85822b);
    }

    @Override // com.google.crypto.tink.hybrid.h0, com.google.crypto.tink.x0
    public o1 c() {
        return this.f85821a.j();
    }

    @Override // com.google.crypto.tink.hybrid.h0
    /* JADX INFO: renamed from: e */
    public g0 c() {
        return this.f85821a.j();
    }

    @Override // com.google.crypto.tink.hybrid.h0
    /* JADX INFO: renamed from: f */
    public i0 h() {
        return this.f85821a;
    }

    @Override // com.google.crypto.tink.hybrid.h0, com.google.crypto.tink.q1
    public x0 h() {
        return this.f85821a;
    }

    public l j() {
        return this.f85821a.j();
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c k() {
        return this.f85822b;
    }

    public u l() {
        return this.f85821a;
    }
}