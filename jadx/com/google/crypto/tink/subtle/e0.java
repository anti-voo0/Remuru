package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: PrfHmacJce.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
@y5.j
public final class e0 implements com.google.crypto.tink.prf.z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c.b f87808e = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f87809f = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Mac> f87810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f87812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87813d;

    /* JADX INFO: compiled from: PrfHmacJce.java */
    class a extends ThreadLocal<Mac> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac macA = u.f88026c.a(e0.this.f87811b);
                macA.init(e0.this.f87812c);
                return macA;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public e0(String algorithm, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f87810a = aVar;
        if (!f87808e.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f87811b = algorithm;
        this.f87812c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        algorithm.getClass();
        switch (algorithm) {
            case "HMACSHA1":
                this.f87813d = 20;
                break;
            case "HMACSHA224":
                this.f87813d = 28;
                break;
            case "HMACSHA256":
                this.f87813d = 32;
                break;
            case "HMACSHA384":
                this.f87813d = 48;
                break;
            case "HMACSHA512":
                this.f87813d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(algorithm));
        }
        aVar.get();
    }

    public static com.google.crypto.tink.prf.z d(com.google.crypto.tink.prf.n key) throws GeneralSecurityException {
        return new e0("HMAC" + key.g().c(), new SecretKeySpec(key.f().e(com.google.crypto.tink.u0.a()), "HMAC"));
    }

    @Override // com.google.crypto.tink.prf.z
    public byte[] a(byte[] data, int outputLength) throws GeneralSecurityException {
        if (outputLength > this.f87813d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f87810a.get().update(data);
        return Arrays.copyOf(this.f87810a.get().doFinal(), outputLength);
    }

    public int e() {
        return this.f87813d;
    }
}