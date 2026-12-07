package com.google.crypto.tink.signature;

import com.google.crypto.tink.q1;

/* JADX INFO: compiled from: SignaturePrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public abstract class n1 extends com.google.crypto.tink.x0 implements q1 {
    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return h().b();
    }

    public final x5.a d() {
        return h().d();
    }

    @Override // com.google.crypto.tink.x0
    public l1 e() {
        return h().e();
    }

    @Override // com.google.crypto.tink.q1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public abstract o1 h();
}