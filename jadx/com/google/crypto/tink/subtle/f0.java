package com.google.crypto.tink.subtle;

import com.google.crypto.tink.m1;
import com.google.crypto.tink.mac.h;
import com.google.crypto.tink.mac.u;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: PrfMac.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
@y5.j
public class f0 implements m1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f87823e = {0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f87824f = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.prf.z f87825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87828d;

    public f0(com.google.crypto.tink.prf.z wrappedPrf, int tagSize) throws GeneralSecurityException {
        this.f87825a = wrappedPrf;
        this.f87826b = tagSize;
        this.f87827c = new byte[0];
        this.f87828d = new byte[0];
        if (tagSize < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        wrappedPrf.a(new byte[0], tagSize);
    }

    public static m1 c(com.google.crypto.tink.mac.a key) throws GeneralSecurityException {
        return new f0(key);
    }

    public static m1 d(com.google.crypto.tink.mac.m key) throws GeneralSecurityException {
        return new f0(key);
    }

    @Override // com.google.crypto.tink.m1
    public void a(byte[] mac, byte[] data) throws GeneralSecurityException {
        if (!MessageDigest.isEqual(b(data), mac)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // com.google.crypto.tink.m1
    public byte[] b(byte[] data) throws GeneralSecurityException {
        byte[] bArr = this.f87828d;
        return bArr.length > 0 ? h.d(this.f87827c, this.f87825a.a(h.d(data, bArr), this.f87826b)) : h.d(this.f87827c, this.f87825a.a(data, this.f87826b));
    }

    private f0(com.google.crypto.tink.mac.a key) throws GeneralSecurityException {
        this.f87825a = new d0(key.g().e(com.google.crypto.tink.u0.a()));
        this.f87826b = key.i().c();
        this.f87827c = key.d().d();
        if (key.i().f().equals(h.c.f86396d)) {
            byte[] bArr = f87823e;
            this.f87828d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.f87828d = new byte[0];
        }
    }

    private f0(com.google.crypto.tink.mac.m key) throws GeneralSecurityException {
        this.f87825a = new e0("HMAC" + key.i().d(), new SecretKeySpec(key.g().e(com.google.crypto.tink.u0.a()), "HMAC"));
        this.f87826b = key.i().c();
        this.f87827c = key.d().d();
        if (key.i().g().equals(u.d.f86481d)) {
            byte[] bArr = f87823e;
            this.f87828d = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.f87828d = new byte[0];
        }
    }
}