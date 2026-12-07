package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ForwardingListenableFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
public abstract class b1<V> extends a1<V> implements t1<V> {

    /* JADX INFO: compiled from: ForwardingListenableFuture.java */
    public static abstract class a<V> extends b1<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t1<V> f84814a;

        protected a(t1<V> delegate) {
            delegate.getClass();
            this.f84814a = delegate;
        }

        @Override // com.google.common.util.concurrent.b1, com.google.common.util.concurrent.a1, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f84814a;
        }

        @Override // com.google.common.util.concurrent.b1, com.google.common.util.concurrent.a1
        protected Future P4() {
            return this.f84814a;
        }

        @Override // com.google.common.util.concurrent.b1
        /* JADX INFO: renamed from: Q4 */
        protected final t1<V> P4() {
            return this.f84814a;
        }
    }

    protected b1() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.util.concurrent.a1
    /* JADX INFO: renamed from: Q4, reason: merged with bridge method [inline-methods] */
    public abstract t1<? extends V> P4();

    @Override // com.google.common.util.concurrent.t1
    public void addListener(Runnable listener, Executor exec) {
        P4().addListener(listener, exec);
    }
}