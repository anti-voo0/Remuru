package com.google.crypto.tink.daead.internal;

import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.s;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.r0;
import com.google.crypto.tink.subtle.h;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: LegacyFullDeterministicAead.java */
/* JADX INFO: loaded from: classes5.dex */
public class f implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f85609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e6 f85610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f85611c;

    /* JADX INFO: compiled from: LegacyFullDeterministicAead.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85612a;

        static {
            int[] iArr = new int[e6.values().length];
            f85612a = iArr;
            try {
                iArr[e6.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85612a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85612a[e6.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85612a[e6.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private f(r0 rawDaead, e6 outputPrefixType, byte[] identifier) {
        this.f85609a = rawDaead;
        this.f85610b = outputPrefixType;
        this.f85611c = identifier;
    }

    public static r0 c(s key) throws GeneralSecurityException {
        byte[] bArrD;
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        r0 r0Var = (r0) u1.g(bVarCa.build(), r0.class);
        e6 e6VarE = q0VarF.e();
        int i10 = a.f85612a[e6VarE.ordinal()];
        if (i10 == 1) {
            bArrD = g0.f85944d.d();
        } else if (i10 == 2 || i10 == 3) {
            bArrD = g0.a(key.b().intValue()).d();
        } else {
            if (i10 != 4) {
                throw new GeneralSecurityException("unknown output prefix type " + e6VarE.getNumber());
            }
            bArrD = g0.b(key.b().intValue()).d();
        }
        return new f(r0Var, e6VarE, bArrD);
    }

    @Override // com.google.crypto.tink.r0
    public byte[] a(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        if (this.f85610b == e6.RAW) {
            return this.f85609a.a(ciphertext, associatedData);
        }
        if (w0.e(this.f85611c, ciphertext)) {
            return this.f85609a.a(Arrays.copyOfRange(ciphertext, 5, ciphertext.length), associatedData);
        }
        throw new GeneralSecurityException("wrong prefix");
    }

    @Override // com.google.crypto.tink.r0
    public byte[] b(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        return this.f85610b == e6.RAW ? this.f85609a.b(plaintext, associatedData) : h.d(this.f85611c, this.f85609a.b(plaintext, associatedData));
    }
}