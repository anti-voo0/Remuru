package com.google.crypto.tink.hybrid.internal;

/* JADX INFO: compiled from: HpkeKemPrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a f85762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a f85763b;

    public t(x5.a serializedPrivate, x5.a serializedPublic) {
        this.f85762a = serializedPrivate;
        this.f85763b = serializedPublic;
    }

    x5.a a() {
        return this.f85762a;
    }

    x5.a b() {
        return this.f85763b;
    }
}