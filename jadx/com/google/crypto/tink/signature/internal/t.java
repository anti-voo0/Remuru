package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.t1;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: LegacyFullVerify.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class t implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t1 f87495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87497c;

    /* JADX INFO: compiled from: LegacyFullVerify.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87498a;

        static {
            int[] iArr = new int[e6.values().length];
            f87498a = iArr;
            try {
                iArr[e6.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87498a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87498a[e6.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87498a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private t(t1 rawVerifier, byte[] outputPrefix, byte[] messageSuffix) {
        this.f87495a = rawVerifier;
        this.f87496b = outputPrefix;
        this.f87497c = messageSuffix;
    }

    public static t1 b(com.google.crypto.tink.internal.s key) throws GeneralSecurityException {
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        return new t((t1) u1.g((j5) bVarCa.build(), t1.class), d(q0VarF), c(q0VarF));
    }

    static byte[] c(q0 key) {
        return key.e().equals(e6.LEGACY) ? new byte[]{0} : new byte[0];
    }

    static byte[] d(q0 key) throws GeneralSecurityException {
        int i10 = a.f87498a[key.e().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return com.google.crypto.tink.internal.g0.a(key.c().intValue()).d();
        }
        if (i10 == 3) {
            return com.google.crypto.tink.internal.g0.b(key.c().intValue()).d();
        }
        if (i10 == 4) {
            return com.google.crypto.tink.internal.g0.f85944d.d();
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }

    @Override // com.google.crypto.tink.t1
    public void a(byte[] signature, byte[] data) throws GeneralSecurityException {
        byte[] bArr = this.f87496b;
        if (bArr.length == 0 && this.f87497c.length == 0) {
            this.f87495a.a(signature, data);
            return;
        }
        if (!w0.e(bArr, signature)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        byte[] bArr2 = this.f87497c;
        if (bArr2.length != 0) {
            data = com.google.crypto.tink.subtle.h.d(data, bArr2);
        }
        this.f87495a.a(Arrays.copyOfRange(signature, this.f87496b.length, signature.length), data);
    }
}