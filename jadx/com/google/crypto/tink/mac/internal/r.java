package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.s;
import com.google.crypto.tink.m1;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: LegacyFullMac.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements m1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f86437d = {0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f86438e = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m1 f86439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e6 f86440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f86441c;

    /* JADX INFO: compiled from: LegacyFullMac.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86442a;

        static {
            int[] iArr = new int[e6.values().length];
            f86442a = iArr;
            try {
                iArr[e6.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86442a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86442a[e6.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86442a[e6.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private r(m1 rawMac, e6 outputPrefixType, byte[] identifier) {
        this.f86439a = rawMac;
        this.f86440b = outputPrefixType;
        this.f86441c = identifier;
    }

    public static m1 c(s key) throws GeneralSecurityException {
        byte[] bArrD;
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        m1 m1Var = (m1) u1.g(bVarCa.build(), m1.class);
        e6 e6VarE = q0VarF.e();
        int i10 = a.f86442a[e6VarE.ordinal()];
        if (i10 == 1) {
            bArrD = g0.f85944d.d();
        } else if (i10 == 2 || i10 == 3) {
            bArrD = g0.a(key.b().intValue()).d();
        } else {
            if (i10 != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrD = g0.b(key.b().intValue()).d();
        }
        return new r(m1Var, e6VarE, bArrD);
    }

    @Override // com.google.crypto.tink.m1
    public void a(byte[] mac, byte[] data) throws GeneralSecurityException {
        if (mac.length < 10) {
            throw new GeneralSecurityException("tag too short");
        }
        if (this.f86440b.equals(e6.LEGACY)) {
            data = com.google.crypto.tink.subtle.h.d(data, f86437d);
        }
        byte[] bArr = new byte[0];
        if (!this.f86440b.equals(e6.RAW)) {
            byte[] bArrCopyOf = Arrays.copyOf(mac, 5);
            mac = Arrays.copyOfRange(mac, 5, mac.length);
            bArr = bArrCopyOf;
        }
        if (!Arrays.equals(this.f86441c, bArr)) {
            throw new GeneralSecurityException("wrong prefix");
        }
        this.f86439a.a(mac, data);
    }

    @Override // com.google.crypto.tink.m1
    public byte[] b(byte[] data) throws GeneralSecurityException {
        if (this.f86440b.equals(e6.LEGACY)) {
            data = com.google.crypto.tink.subtle.h.d(data, f86437d);
        }
        return com.google.crypto.tink.subtle.h.d(this.f86441c, this.f86439a.b(data));
    }
}