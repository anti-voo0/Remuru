package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.subtle.s;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HpkeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f85769a = e(1, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f85770b = e(1, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f85771c = e(2, 32);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f85772d = e(2, 16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f85773e = e(2, 17);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f85774f = e(2, 18);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f85775g = e(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f85776h = e(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f85777i = e(2, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f85778j = e(2, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f85779k = e(2, 2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f85780l = e(2, 3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte[] f85781m = new byte[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f85782n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f85783o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f85784p;

    static {
        Charset charset = w0.f86055a;
        f85782n = "KEM".getBytes(charset);
        f85783o = "HPKE".getBytes(charset);
        f85784p = "HPKE-v1".getBytes(charset);
    }

    private y() {
    }

    public static int a(l.f kemId) {
        if (kemId == l.f.f85816f) {
            return 32;
        }
        if (kemId == l.f.f85813c) {
            return 65;
        }
        if (kemId == l.f.f85814d) {
            return 97;
        }
        if (kemId == l.f.f85815e) {
            return 133;
        }
        throw new IllegalArgumentException("Unable to determine KEM-encoding length for " + kemId);
    }

    public static int b(l.f kemId) throws GeneralSecurityException {
        if (kemId == l.f.f85816f || kemId == l.f.f85813c) {
            return 32;
        }
        if (kemId == l.f.f85814d) {
            return 48;
        }
        if (kemId == l.f.f85815e) {
            return 66;
        }
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    public static int c(l.f kemId) throws GeneralSecurityException {
        if (kemId == l.f.f85816f) {
            return 32;
        }
        if (kemId == l.f.f85813c) {
            return 65;
        }
        if (kemId == l.f.f85814d) {
            return 97;
        }
        if (kemId == l.f.f85815e) {
            return 133;
        }
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    static byte[] d(byte[] kemId, byte[] kdfId, byte[] aeadId) throws GeneralSecurityException {
        return com.google.crypto.tink.subtle.h.d(f85783o, kemId, kdfId, aeadId);
    }

    public static byte[] e(int capacity, int value) {
        if (capacity > 4 || capacity < 0) {
            throw new IllegalArgumentException("capacity must be between 0 and 4");
        }
        if (value < 0 || (capacity < 4 && value >= (1 << (capacity * 8)))) {
            throw new IllegalArgumentException("value too large");
        }
        byte[] bArr = new byte[capacity];
        for (int i10 = 0; i10 < capacity; i10++) {
            bArr[i10] = (byte) ((value >> (((capacity - i10) - 1) * 8)) & 255);
        }
        return bArr;
    }

    static byte[] f(byte[] kemId) throws GeneralSecurityException {
        return com.google.crypto.tink.subtle.h.d(f85782n, kemId);
    }

    static byte[] g(String label, byte[] ikm, byte[] suiteId) throws GeneralSecurityException {
        return com.google.crypto.tink.subtle.h.d(f85784p, suiteId, label.getBytes(w0.f86055a), ikm);
    }

    static byte[] h(String label, byte[] info, byte[] suiteId, int length) throws GeneralSecurityException {
        return com.google.crypto.tink.subtle.h.d(e(2, length), f85784p, suiteId, label.getBytes(w0.f86055a), info);
    }

    static s.b i(l.f kemId) throws GeneralSecurityException {
        if (kemId == l.f.f85813c) {
            return s.b.NIST_P256;
        }
        if (kemId == l.f.f85814d) {
            return s.b.NIST_P384;
        }
        if (kemId == l.f.f85815e) {
            return s.b.NIST_P521;
        }
        throw new GeneralSecurityException("Unrecognized NIST HPKE KEM identifier");
    }
}