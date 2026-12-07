package com.google.crypto.tink.hybrid.internal;

/* JADX INFO: compiled from: HpkeKemEncapOutput.java */
/* JADX INFO: loaded from: classes5.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f85760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f85761b;

    r(byte[] sharedSecret, byte[] encapsulatedKey) {
        this.f85760a = sharedSecret;
        this.f85761b = encapsulatedKey;
    }

    byte[] a() {
        return this.f85761b;
    }

    byte[] b() {
        return this.f85760a;
    }
}