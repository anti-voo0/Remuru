package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: LegacyFullAead.java */
/* JADX INFO: loaded from: classes5.dex */
public class k0 implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.b f85342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f85343b;

    /* JADX INFO: compiled from: LegacyFullAead.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85344a;

        static {
            int[] iArr = new int[e6.values().length];
            f85344a = iArr;
            try {
                iArr[e6.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85344a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85344a[e6.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85344a[e6.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private k0(com.google.crypto.tink.b rawAead, byte[] identifier) {
        this.f85342a = rawAead;
        if (identifier.length != 0 && identifier.length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.f85343b = identifier;
    }

    public static com.google.crypto.tink.b c(com.google.crypto.tink.b rawAead, x5.a outputPrefix) {
        return new k0(rawAead, outputPrefix.d());
    }

    public static com.google.crypto.tink.b d(com.google.crypto.tink.internal.s key) throws GeneralSecurityException {
        byte[] bArrD;
        com.google.crypto.tink.internal.q0 q0VarF = key.f(com.google.crypto.tink.u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        com.google.crypto.tink.b bVar = (com.google.crypto.tink.b) u1.g(bVarCa.build(), com.google.crypto.tink.b.class);
        e6 e6VarE = q0VarF.e();
        int i10 = a.f85344a[e6VarE.ordinal()];
        if (i10 == 1) {
            bArrD = com.google.crypto.tink.internal.g0.f85944d.d();
        } else if (i10 == 2 || i10 == 3) {
            bArrD = com.google.crypto.tink.internal.g0.a(key.b().intValue()).d();
        } else {
            if (i10 != 4) {
                throw new GeneralSecurityException("unknown output prefix type " + e6VarE);
            }
            bArrD = com.google.crypto.tink.internal.g0.b(key.b().intValue()).d();
        }
        return new k0(bVar, bArrD);
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(byte[] plaintext, byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = this.f85343b;
        return bArr.length == 0 ? this.f85342a.a(plaintext, associatedData) : com.google.crypto.tink.subtle.h.d(bArr, this.f85342a.a(plaintext, associatedData));
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(byte[] ciphertext, byte[] associatedData) throws GeneralSecurityException {
        byte[] bArr = this.f85343b;
        if (bArr.length == 0) {
            return this.f85342a.b(ciphertext, associatedData);
        }
        if (com.google.crypto.tink.internal.w0.e(bArr, ciphertext)) {
            return this.f85342a.b(Arrays.copyOfRange(ciphertext, 5, ciphertext.length), associatedData);
        }
        throw new GeneralSecurityException("wrong prefix");
    }
}