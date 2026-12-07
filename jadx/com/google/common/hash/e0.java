package com.google.common.hash;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: compiled from: MessageDigestHashFunction.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@y5.j
final class e0 extends com.google.common.hash.c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageDigest f84004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f84006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f84007d;

    /* JADX INFO: compiled from: MessageDigestHashFunction.java */
    private static final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MessageDigest f84008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f84009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f84010d;

        private void u() {
            com.google.common.base.j0.h0(!this.f84010d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.r
        public p n() {
            u();
            this.f84010d = true;
            return this.f84009c == this.f84008b.getDigestLength() ? p.h(this.f84008b.digest()) : p.h(Arrays.copyOf(this.f84008b.digest(), this.f84009c));
        }

        @Override // com.google.common.hash.a
        protected void q(byte b10) {
            u();
            this.f84008b.update(b10);
        }

        @Override // com.google.common.hash.a
        protected void r(ByteBuffer bytes) {
            u();
            this.f84008b.update(bytes);
        }

        @Override // com.google.common.hash.a
        protected void t(byte[] b10, int off, int len) {
            u();
            this.f84008b.update(b10, off, len);
        }

        private b(MessageDigest digest, int bytes) {
            this.f84008b = digest;
            this.f84009c = bytes;
        }
    }

    /* JADX INFO: compiled from: MessageDigestHashFunction.java */
    private static final class c implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84011d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f84012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f84014c;

        private Object a() {
            return new e0(this.f84012a, this.f84013b, this.f84014c);
        }

        private c(String algorithmName, int bytes, String toString) {
            this.f84012a = algorithmName;
            this.f84013b = bytes;
            this.f84014c = toString;
        }
    }

    e0(String algorithmName, int bytes, String toString) {
        toString.getClass();
        this.f84007d = toString;
        MessageDigest messageDigestL = l(algorithmName);
        this.f84004a = messageDigestL;
        int digestLength = messageDigestL.getDigestLength();
        com.google.common.base.j0.m(bytes >= 4 && bytes <= digestLength, "bytes (%s) must be >= 4 and < %s", bytes, digestLength);
        this.f84005b = bytes;
        this.f84006c = n(messageDigestL);
    }

    private static MessageDigest l(String algorithmName) {
        try {
            return MessageDigest.getInstance(algorithmName);
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private static boolean n(MessageDigest digest) {
        try {
            digest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.q
    public int h() {
        return this.f84005b * 8;
    }

    @Override // com.google.common.hash.q
    public r i() {
        if (this.f84006c) {
            try {
                return new b((MessageDigest) this.f84004a.clone(), this.f84005b);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(l(this.f84004a.getAlgorithm()), this.f84005b);
    }

    Object o() {
        return new c(this.f84004a.getAlgorithm(), this.f84005b, this.f84007d);
    }

    public String toString() {
        return this.f84007d;
    }

    e0(String algorithmName, String toString) {
        MessageDigest messageDigestL = l(algorithmName);
        this.f84004a = messageDigestL;
        this.f84005b = messageDigestL.getDigestLength();
        toString.getClass();
        this.f84007d = toString;
        this.f84006c = n(messageDigestL);
    }
}