package com.google.crypto.tink.jwt;

import java.util.Optional;

/* JADX INFO: compiled from: JwtSignaturePrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public abstract class x1 extends com.google.crypto.tink.x0 implements com.google.crypto.tink.q1 {
    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return h().b();
    }

    public Optional<String> d() {
        return h().d();
    }

    @Override // com.google.crypto.tink.x0
    public abstract w1 e();

    @Override // com.google.crypto.tink.q1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public abstract y1 h();
}