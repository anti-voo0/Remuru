package com.hivemq.client.internal.shaded.io.netty.channel;

import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public interface EventLoopTaskQueueFactory {
    Queue<Runnable> newTaskQueue(int i10);
}