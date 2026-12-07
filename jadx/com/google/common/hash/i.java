package com.google.common.hash;

import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: ChecksumHashFunction.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@y5.j
final class i extends c implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f84055d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<? extends Checksum> f84056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f84058c;

    /* JADX INFO: compiled from: ChecksumHashFunction.java */
    private final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Checksum f84059b;

        @Override // com.google.common.hash.r
        public p n() {
            long value = this.f84059b.getValue();
            return i.this.f84057b == 32 ? p.i((int) value) : p.j(value);
        }

        @Override // com.google.common.hash.a
        protected void q(byte b10) {
            this.f84059b.update(b10);
        }

        @Override // com.google.common.hash.a
        protected void t(byte[] bytes, int off, int len) {
            this.f84059b.update(bytes, off, len);
        }

        private b(Checksum checksum) {
            checksum.getClass();
            this.f84059b = checksum;
        }
    }

    i(w<? extends Checksum> checksumSupplier, int bits, String toString) {
        checksumSupplier.getClass();
        this.f84056a = checksumSupplier;
        com.google.common.base.j0.k(bits == 32 || bits == 64, "bits (%s) must be either 32 or 64", bits);
        this.f84057b = bits;
        toString.getClass();
        this.f84058c = toString;
    }

    @Override // com.google.common.hash.q
    public int h() {
        return this.f84057b;
    }

    @Override // com.google.common.hash.q
    public r i() {
        return new b((Checksum) this.f84056a.get());
    }

    public String toString() {
        return this.f84058c;
    }
}