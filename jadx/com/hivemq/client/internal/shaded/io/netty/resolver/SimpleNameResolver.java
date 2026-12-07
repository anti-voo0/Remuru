package com.hivemq.client.internal.shaded.io.netty.resolver;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutor;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SimpleNameResolver<T> implements NameResolver<T> {
    private final EventExecutor executor;

    protected SimpleNameResolver(EventExecutor eventExecutor) {
        this.executor = (EventExecutor) ObjectUtil.checkNotNull(eventExecutor, "executor");
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.resolver.NameResolver, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    protected abstract void doResolve(String str, Promise<T> promise) throws Exception;

    protected abstract void doResolveAll(String str, Promise<List<T>> promise) throws Exception;

    protected EventExecutor executor() {
        return this.executor;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.resolver.NameResolver
    public final Future<T> resolve(String str) {
        return resolve(str, executor().newPromise());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.resolver.NameResolver
    public final Future<List<T>> resolveAll(String str) {
        return resolveAll(str, executor().newPromise());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.resolver.NameResolver
    public Future<T> resolve(String str, Promise<T> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        try {
            doResolve(str, promise);
            return promise;
        } catch (Exception e10) {
            return promise.setFailure(e10);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.resolver.NameResolver
    public Future<List<T>> resolveAll(String str, Promise<List<T>> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        try {
            doResolveAll(str, promise);
            return promise;
        } catch (Exception e10) {
            return promise.setFailure(e10);
        }
    }
}