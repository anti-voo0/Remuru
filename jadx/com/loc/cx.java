package com.loc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: AbstractBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    cz f91923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f91924b;

    cx(int i10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        this.f91924b = byteBufferAllocate;
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        this.f91923a = new cz(this.f91924b);
    }

    public final cx a() {
        this.f91923a.a(this.f91924b);
        return this;
    }
}