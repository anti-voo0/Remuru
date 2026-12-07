package com.hivemq.client.internal.shaded.io.netty.buffer;

/* JADX INFO: loaded from: classes5.dex */
public interface PoolChunkListMetric extends Iterable<PoolChunkMetric> {
    int maxUsage();

    int minUsage();
}