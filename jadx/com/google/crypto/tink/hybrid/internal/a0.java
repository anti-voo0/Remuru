package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.t0;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyFullHybridEncrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class a0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f85702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f85703b;

    /* JADX INFO: compiled from: LegacyFullHybridEncrypt.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85704a;

        static {
            int[] iArr = new int[e6.values().length];
            f85704a = iArr;
            try {
                iArr[e6.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85704a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85704a[e6.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85704a[e6.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private a0(t0 rawHybridEncrypt, byte[] outputPrefix) {
        this.f85702a = rawHybridEncrypt;
        this.f85703b = outputPrefix;
    }

    public static t0 b(com.google.crypto.tink.internal.s key) throws GeneralSecurityException {
        byte[] bArrD;
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        t0 t0Var = (t0) u1.g(bVarCa.build(), t0.class);
        e6 e6VarE = q0VarF.e();
        int i10 = a.f85704a[e6VarE.ordinal()];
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
        return new a0(t0Var, bArrD);
    }

    @Override // com.google.crypto.tink.t0
    public byte[] a(final byte[] plaintext, final byte[] contextInfo) throws GeneralSecurityException {
        byte[] bArr = this.f85703b;
        return bArr.length == 0 ? this.f85702a.a(plaintext, contextInfo) : com.google.crypto.tink.subtle.h.d(bArr, this.f85702a.a(plaintext, contextInfo));
    }
}