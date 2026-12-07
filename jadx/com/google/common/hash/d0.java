package com.google.common.hash;

import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: compiled from: MacHashFunction.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@y5.j
final class d0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Mac f83995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Key f83996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f83997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f83998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f83999e;

    /* JADX INFO: compiled from: MacHashFunction.java */
    private static final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Mac f84000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f84001c;

        private void u() {
            com.google.common.base.j0.h0(!this.f84001c, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.r
        public p n() {
            u();
            this.f84001c = true;
            return p.h(this.f84000b.doFinal());
        }

        @Override // com.google.common.hash.a
        protected void q(byte b10) {
            u();
            this.f84000b.update(b10);
        }

        @Override // com.google.common.hash.a
        protected void r(ByteBuffer bytes) {
            u();
            bytes.getClass();
            this.f84000b.update(bytes);
        }

        @Override // com.google.common.hash.a
        protected void s(byte[] b10) {
            u();
            this.f84000b.update(b10);
        }

        @Override // com.google.common.hash.a
        protected void t(byte[] b10, int off, int len) {
            u();
            this.f84000b.update(b10, off, len);
        }

        private b(Mac mac) {
            this.f84000b = mac;
        }
    }

    d0(String algorithmName, Key key, String toString) {
        Mac macL = l(algorithmName, key);
        this.f83995a = macL;
        key.getClass();
        this.f83996b = key;
        toString.getClass();
        this.f83997c = toString;
        this.f83998d = macL.getMacLength() * 8;
        this.f83999e = m(macL);
    }

    private static Mac l(String algorithmName, Key key) {
        try {
            Mac mac = Mac.getInstance(algorithmName);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new IllegalStateException(e11);
        }
    }

    private static boolean m(Mac mac) {
        try {
            mac.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.q
    public int h() {
        return this.f83998d;
    }

    @Override // com.google.common.hash.q
    public r i() {
        if (this.f83999e) {
            try {
                return new b((Mac) this.f83995a.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(l(this.f83995a.getAlgorithm(), this.f83996b));
    }

    public String toString() {
        return this.f83997c;
    }
}