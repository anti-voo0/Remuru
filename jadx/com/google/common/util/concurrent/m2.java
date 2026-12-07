package com.google.common.util.concurrent;

import com.google.common.util.concurrent.f;

/* JADX INFO: compiled from: SettableFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
public final class m2<V> extends f.j<V> {
    private m2() {
    }

    public static <V> m2<V> a() {
        return new m2<>();
    }

    @Override // com.google.common.util.concurrent.f
    @y5.a
    public boolean set(@d2 V value) {
        return super.set(value);
    }

    @Override // com.google.common.util.concurrent.f
    @y5.a
    public boolean setException(Throwable throwable) {
        return super.setException(throwable);
    }

    @Override // com.google.common.util.concurrent.f
    @y5.a
    public boolean setFuture(t1<? extends V> future) {
        return super.setFuture(future);
    }
}