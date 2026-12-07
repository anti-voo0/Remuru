package com.hivemq.client.internal.shaded.io.netty.resolver;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface NameResolver<T> extends Closeable, AutoCloseable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    Future<T> resolve(String str);

    Future<T> resolve(String str, Promise<T> promise);

    Future<List<T>> resolveAll(String str);

    Future<List<T>> resolveAll(String str, Promise<List<T>> promise);
}