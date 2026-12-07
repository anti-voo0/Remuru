package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.proto.u2;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.proto.z1;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.w;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: SigUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f87461a = "Invalid ECDSA parameters";

    /* JADX INFO: compiled from: SigUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f87463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f87464c;

        static {
            int[] iArr = new int[z1.values().length];
            f87464c = iArr;
            try {
                iArr[z1.IEEE_P1363.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87464c[z1.DER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[u2.values().length];
            f87463b = iArr2;
            try {
                iArr2[u2.NIST_P256.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87463b[u2.NIST_P384.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87463b[u2.NIST_P521.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[x2.values().length];
            f87462a = iArr3;
            try {
                iArr3[x2.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87462a[x2.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87462a[x2.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private l0() {
    }

    public static s.b a(u2 type) throws GeneralSecurityException {
        int i10 = a.f87463b[type.ordinal()];
        if (i10 == 1) {
            return s.b.NIST_P256;
        }
        if (i10 == 2) {
            return s.b.NIST_P384;
        }
        if (i10 == 3) {
            return s.b.NIST_P521;
        }
        throw new GeneralSecurityException("unknown curve type: " + type.name());
    }

    public static s.c b(z1 encoding) throws GeneralSecurityException {
        int i10 = a.f87464c[encoding.ordinal()];
        if (i10 == 1) {
            return s.c.IEEE_P1363;
        }
        if (i10 == 2) {
            return s.c.DER;
        }
        throw new GeneralSecurityException("unknown ECDSA encoding: " + encoding.name());
    }

    public static w.a c(x2 hash) throws GeneralSecurityException {
        int i10 = a.f87462a[hash.ordinal()];
        if (i10 == 1) {
            return w.a.SHA256;
        }
        if (i10 == 2) {
            return w.a.SHA384;
        }
        if (i10 == 3) {
            return w.a.SHA512;
        }
        throw new GeneralSecurityException("unsupported hash type: " + hash.name());
    }

    public static com.google.crypto.tink.shaded.protobuf.u d(BigInteger i10) {
        byte[] byteArray = i10.toByteArray();
        return byteArray[0] == 0 ? com.google.crypto.tink.shaded.protobuf.u.x(byteArray, 1, byteArray.length - 1) : com.google.crypto.tink.shaded.protobuf.u.w(byteArray);
    }
}