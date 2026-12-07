package com.google.crypto.tink.subtle;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.crypto.tink.subtle.w;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Validators.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f88038b = 2048;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88037a = "type.googleapis.com/";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88039c = "([0-9a-zA-Z\\-\\.\\_~])+";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f88040d = Pattern.compile(String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s$", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+"), 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f88041e = Pattern.compile(String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s/cryptoKeyVersions/%s$", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+"), 2);

    /* JADX INFO: compiled from: Validators.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f88042a;

        static {
            int[] iArr = new int[w.a.values().length];
            f88042a = iArr;
            try {
                iArr[w.a.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88042a[w.a.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f88042a[w.a.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private v0() {
    }

    public static void a(int sizeInBytes) throws InvalidAlgorithmParameterException {
        if (sizeInBytes != 16 && sizeInBytes != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(sizeInBytes * 8)));
        }
    }

    public static void b(String kmsKeyUri) throws GeneralSecurityException {
        if (f88040d.matcher(kmsKeyUri).matches()) {
            return;
        }
        if (!f88041e.matcher(kmsKeyUri).matches()) {
            throw new GeneralSecurityException("Invalid Google Cloud KMS Key URI. The URI must point to a CryptoKey in the format projects/*/locations/*/keyRings/*/cryptoKeys/*. See https://cloud.google.com/kms/docs/reference/rest/v1/projects.locations.keyRings.cryptoKeys#CryptoKey");
        }
        throw new GeneralSecurityException("Invalid Google Cloud KMS Key URI. The URI must point to a CryptoKey, not a CryptoKeyVersion");
    }

    public static void c(File f10) throws IOException {
        if (!f10.exists()) {
            throw new IOException(String.format("Error: %s doesn't exist, please choose another file\n", f10));
        }
    }

    public static String d(String expectedPrefix, String kmsKeyUri) {
        if (kmsKeyUri.toLowerCase(Locale.US).startsWith(expectedPrefix)) {
            return kmsKeyUri.substring(expectedPrefix.length());
        }
        throw new IllegalArgumentException(String.format("key URI must start with %s", expectedPrefix));
    }

    public static void e(File f10) throws IOException {
        if (f10.exists()) {
            throw new IOException(String.format("%s exists, please choose another file\n", f10));
        }
    }

    public static void f(int modulusSize) throws GeneralSecurityException {
        if (modulusSize < 2048) {
            throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size >= 2048-bit is supported", Integer.valueOf(modulusSize)));
        }
        if (com.google.crypto.tink.config.internal.c.e() && modulusSize != 2048 && modulusSize != 3072) {
            throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size of 2048- or 3072-bit is supported in FIPS mode.", Integer.valueOf(modulusSize)));
        }
    }

    public static void g(BigInteger publicExponent) throws GeneralSecurityException {
        if (!publicExponent.testBit(0)) {
            throw new GeneralSecurityException("Public exponent must be odd.");
        }
        if (publicExponent.compareTo(BigInteger.valueOf(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) <= 0) {
            throw new GeneralSecurityException("Public exponent must be greater than 65536.");
        }
    }

    public static void h(w.a hash) throws GeneralSecurityException {
        int i10 = a.f88042a[hash.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return;
        }
        throw new GeneralSecurityException("Unsupported hash: " + hash.name());
    }

    public static void i(String typeUrl) throws GeneralSecurityException {
        if (!typeUrl.startsWith("type.googleapis.com/")) {
            throw new GeneralSecurityException(String.format("Error: type URL %s is invalid; it must start with %s.\n", typeUrl, "type.googleapis.com/"));
        }
        if (typeUrl.length() == 20) {
            throw new GeneralSecurityException(String.format("Error: type URL %s is invalid; it has no message name.\n", typeUrl));
        }
    }

    public static void j(int candidate, int maxExpected) throws GeneralSecurityException {
        if (candidate < 0 || candidate > maxExpected) {
            throw new GeneralSecurityException(String.format("key has version %d; only keys with version in range [0..%d] are supported", Integer.valueOf(candidate), Integer.valueOf(maxExpected)));
        }
    }
}