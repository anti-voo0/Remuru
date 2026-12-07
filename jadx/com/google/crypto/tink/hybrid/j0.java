package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.proto.x2;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: HybridUtil.java */
/* JADX INFO: loaded from: classes5.dex */
final class j0 {

    /* JADX INFO: compiled from: HybridUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85791a;

        static {
            int[] iArr = new int[x2.values().length];
            f85791a = iArr;
            try {
                iArr[x2.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85791a[x2.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85791a[x2.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85791a[x2.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85791a[x2.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private j0() {
    }

    public static String a(x2 hash) throws NoSuchAlgorithmException {
        int i10 = a.f85791a[hash.ordinal()];
        if (i10 == 1) {
            return "HmacSha1";
        }
        if (i10 == 2) {
            return "HmacSha224";
        }
        if (i10 == 3) {
            return "HmacSha256";
        }
        if (i10 == 4) {
            return "HmacSha384";
        }
        if (i10 == 5) {
            return "HmacSha512";
        }
        throw new NoSuchAlgorithmException("hash unsupported for HMAC: " + hash);
    }
}