package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.aead.l;
import com.google.crypto.tink.daead.a;
import com.google.crypto.tink.internal.s0;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.r0;
import com.google.crypto.tink.u0;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: EciesDemHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f85708a = new byte[0];

    /* JADX INFO: compiled from: EciesDemHelper.java */
    private static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.aead.r f85709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85710b;

        public a(com.google.crypto.tink.aead.r parameters) {
            this.f85709a = parameters;
            this.f85710b = parameters.f() + parameters.c();
        }

        @com.google.crypto.tink.a
        private com.google.crypto.tink.b d(byte[] symmetricKeyValue) throws GeneralSecurityException {
            byte[] bArrCopyOf = Arrays.copyOf(symmetricKeyValue, this.f85709a.c());
            byte[] bArrCopyOfRange = Arrays.copyOfRange(symmetricKeyValue, this.f85709a.c(), this.f85709a.f() + this.f85709a.c());
            l.b bVarF = com.google.crypto.tink.aead.l.f();
            bVarF.f(this.f85709a);
            bVarF.c(x5.c.a(bArrCopyOf, u0.a()));
            bVarF.d(x5.c.a(bArrCopyOfRange, u0.a()));
            return com.google.crypto.tink.subtle.t.c(bVarF.a());
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public byte[] a(byte[] demKeyValue, byte[] prefix, byte[] header, byte[] plaintext) throws GeneralSecurityException {
            return com.google.crypto.tink.subtle.h.d(prefix, header, ((com.google.crypto.tink.subtle.t) d(demKeyValue)).a(plaintext, c.f85708a));
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public byte[] b(byte[] demKeyValue, byte[] ciphertext, int prefixAndHeaderSize) throws GeneralSecurityException {
            if (ciphertext.length < prefixAndHeaderSize) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(ciphertext, prefixAndHeaderSize, ciphertext.length);
            return ((com.google.crypto.tink.subtle.t) d(demKeyValue)).b(bArrCopyOfRange, c.f85708a);
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public int c() {
            return this.f85710b;
        }
    }

    /* JADX INFO: compiled from: EciesDemHelper.java */
    private static final class b implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f85711b = 12;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f85712c = 16;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f85713a;

        public b(i0 parameters) throws GeneralSecurityException {
            if (parameters.c() != 12) {
                throw new GeneralSecurityException("invalid IV size");
            }
            if (parameters.e() != 16) {
                throw new GeneralSecurityException("invalid tag size");
            }
            if (parameters.f() != i0.c.f85291d) {
                throw new GeneralSecurityException("invalid variant");
            }
            this.f85713a = parameters.d();
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public byte[] a(byte[] demKeyValue, byte[] prefix, byte[] header, byte[] plaintext) throws GeneralSecurityException {
            if (demKeyValue.length != this.f85713a) {
                throw new GeneralSecurityException("invalid key size");
            }
            SecretKey secretKeyC = com.google.crypto.tink.aead.internal.k.c(demKeyValue);
            byte[] bArrD = s0.d(12);
            AlgorithmParameterSpec algorithmParameterSpecB = com.google.crypto.tink.aead.internal.k.b(bArrD, 0, bArrD.length);
            Cipher cipherD = com.google.crypto.tink.aead.internal.k.d();
            cipherD.init(1, secretKeyC, algorithmParameterSpecB);
            int outputSize = cipherD.getOutputSize(plaintext.length);
            int length = prefix.length + header.length;
            if (outputSize > 2147483635 - length) {
                throw new GeneralSecurityException("plaintext too long");
            }
            int i10 = length + 12;
            byte[] bArrCopyOf = Arrays.copyOf(prefix, i10 + outputSize);
            System.arraycopy(header, 0, bArrCopyOf, prefix.length, header.length);
            System.arraycopy(bArrD, 0, bArrCopyOf, length, 12);
            if (cipherD.doFinal(plaintext, 0, plaintext.length, bArrCopyOf, i10) == outputSize) {
                return bArrCopyOf;
            }
            throw new GeneralSecurityException("not enough data written");
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public byte[] b(byte[] demKeyValue, byte[] ciphertext, int prefixAndHeaderSize) throws GeneralSecurityException {
            if (ciphertext.length < prefixAndHeaderSize) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            if (demKeyValue.length != this.f85713a) {
                throw new GeneralSecurityException("invalid key size");
            }
            SecretKey secretKeyC = com.google.crypto.tink.aead.internal.k.c(demKeyValue);
            int i10 = prefixAndHeaderSize + 12;
            if (ciphertext.length < prefixAndHeaderSize + 28) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            AlgorithmParameterSpec algorithmParameterSpecB = com.google.crypto.tink.aead.internal.k.b(ciphertext, prefixAndHeaderSize, 12);
            Cipher cipherD = com.google.crypto.tink.aead.internal.k.d();
            cipherD.init(2, secretKeyC, algorithmParameterSpecB);
            return cipherD.doFinal(ciphertext, i10, (ciphertext.length - prefixAndHeaderSize) - 12);
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public int c() {
            return this.f85713a;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.hybrid.internal.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EciesDemHelper.java */
    private static final class C0908c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.daead.h f85714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85715b;

        public C0908c(com.google.crypto.tink.daead.h parameters) {
            this.f85714a = parameters;
            this.f85715b = parameters.c();
        }

        @com.google.crypto.tink.a
        private r0 d(byte[] symmetricKeyValue) throws GeneralSecurityException {
            a.b bVarF = com.google.crypto.tink.daead.a.f();
            bVarF.e(this.f85714a);
            bVarF.d(x5.c.a(symmetricKeyValue, u0.a()));
            return com.google.crypto.tink.subtle.f.c(bVarF.a());
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public byte[] a(byte[] demKeyValue, byte[] prefix, byte[] header, byte[] plaintext) throws GeneralSecurityException {
            return com.google.crypto.tink.subtle.h.d(prefix, header, ((com.google.crypto.tink.subtle.f) d(demKeyValue)).b(plaintext, c.f85708a));
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public byte[] b(byte[] demKeyValue, byte[] ciphertext, int prefixAndHeaderSize) throws GeneralSecurityException {
            if (ciphertext.length < prefixAndHeaderSize) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(ciphertext, prefixAndHeaderSize, ciphertext.length);
            return ((com.google.crypto.tink.subtle.f) d(demKeyValue)).a(bArrCopyOfRange, c.f85708a);
        }

        @Override // com.google.crypto.tink.hybrid.internal.c.d
        public int c() {
            return this.f85715b;
        }
    }

    /* JADX INFO: compiled from: EciesDemHelper.java */
    public interface d {
        byte[] a(byte[] demKeyValue, byte[] prefix, byte[] header, byte[] plaintext) throws GeneralSecurityException;

        byte[] b(byte[] demKeyValue, byte[] ciphertext, int prefixAndHeaderSize) throws GeneralSecurityException;

        int c();
    }

    private c() {
    }

    public static d b(com.google.crypto.tink.hybrid.i parameters) throws GeneralSecurityException {
        o1 o1VarF = parameters.f();
        if (o1VarF instanceof i0) {
            return new b((i0) o1VarF);
        }
        if (o1VarF instanceof com.google.crypto.tink.aead.r) {
            return new a((com.google.crypto.tink.aead.r) o1VarF);
        }
        if (o1VarF instanceof com.google.crypto.tink.daead.h) {
            return new C0908c((com.google.crypto.tink.daead.h) o1VarF);
        }
        throw new GeneralSecurityException("Unsupported DEM parameters: " + o1VarF);
    }
}