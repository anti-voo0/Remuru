package com.google.crypto.tink.subtle;

import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.w;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;

/* JADX INFO: compiled from: SelfKeyTestValidators.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.u f87922a = com.google.crypto.tink.shaded.protobuf.u.z("Tink and Wycheproof.");

    private m0() {
    }

    public static final void a(ECPrivateKey privateKey, ECPublicKey publicKey, w.a hash, s.c encoding) throws GeneralSecurityException {
        k kVar = new k(privateKey, hash, encoding);
        l lVar = new l(publicKey, hash, encoding);
        try {
            com.google.crypto.tink.shaded.protobuf.u uVar = f87922a;
            lVar.a(kVar.a(uVar.v0()), uVar.v0());
        } catch (GeneralSecurityException e10) {
            throw new GeneralSecurityException("ECDSA signing with private key followed by verifying with public key failed. The key may be corrupted.", e10);
        }
    }

    public static final void b(RSAPrivateCrtKey privateKey, RSAPublicKey publicKey, w.a sigHash) throws GeneralSecurityException {
        i0 i0Var = new i0(privateKey, sigHash);
        j0 j0Var = new j0(publicKey, sigHash);
        try {
            com.google.crypto.tink.shaded.protobuf.u uVar = f87922a;
            j0Var.a(i0Var.a(uVar.v0()), uVar.v0());
        } catch (GeneralSecurityException e10) {
            throw new GeneralSecurityException("RSA PKCS1 signing with private key followed by verifying with public key failed. The key may be corrupted.", e10);
        }
    }

    public static final void c(RSAPrivateCrtKey privateKey, RSAPublicKey publicKey, w.a sigHash, w.a mgf1Hash, int saltLength) throws GeneralSecurityException {
        k0 k0Var = new k0(privateKey, sigHash, mgf1Hash, saltLength);
        l0 l0Var = new l0(publicKey, sigHash, mgf1Hash, saltLength);
        try {
            com.google.crypto.tink.shaded.protobuf.u uVar = f87922a;
            l0Var.a(k0Var.a(uVar.v0()), uVar.v0());
        } catch (GeneralSecurityException e10) {
            throw new GeneralSecurityException("RSA PSS signing with private key followed by verifying with public key failed. The key may be corrupted.", e10);
        }
    }
}