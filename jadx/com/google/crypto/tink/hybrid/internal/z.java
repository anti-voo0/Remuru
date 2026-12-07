package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.s0;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: LegacyFullHybridDecrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class z implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f85785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f85786b;

    /* JADX INFO: compiled from: LegacyFullHybridDecrypt.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85787a;

        static {
            int[] iArr = new int[e6.values().length];
            f85787a = iArr;
            try {
                iArr[e6.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85787a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85787a[e6.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85787a[e6.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private z(s0 rawHybridDecrypt, byte[] outputPrefix) {
        this.f85785a = rawHybridDecrypt;
        this.f85786b = outputPrefix;
    }

    public static s0 a(com.google.crypto.tink.internal.s key) throws GeneralSecurityException {
        byte[] bArrD;
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        s0 s0Var = (s0) u1.g(bVarCa.build(), s0.class);
        e6 e6VarE = q0VarF.e();
        int i10 = a.f85787a[e6VarE.ordinal()];
        if (i10 == 1) {
            bArrD = g0.f85944d.d();
        } else if (i10 == 2 || i10 == 3) {
            bArrD = g0.a(key.b().intValue()).d();
        } else {
            if (i10 != 4) {
                throw new GeneralSecurityException("unknown output prefix type " + e6VarE);
            }
            bArrD = g0.b(key.b().intValue()).d();
        }
        return new z(s0Var, bArrD);
    }

    @Override // com.google.crypto.tink.s0
    public byte[] b(final byte[] ciphertext, final byte[] contextInfo) throws GeneralSecurityException {
        byte[] bArr = this.f85786b;
        if (bArr.length == 0) {
            return this.f85785a.b(ciphertext, contextInfo);
        }
        if (!w0.e(bArr, ciphertext)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        return this.f85785a.b(Arrays.copyOfRange(ciphertext, this.f85786b.length, ciphertext.length), contextInfo);
    }
}