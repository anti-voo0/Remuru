package com.hivemq.client.internal.shaded.io.netty.util.concurrent;

import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes5.dex */
public final class RejectedExecutionHandlers {
    private static final RejectedExecutionHandler REJECT = new RejectedExecutionHandler() { // from class: com.hivemq.client.internal.shaded.io.netty.util.concurrent.RejectedExecutionHandlers.1
        @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.RejectedExecutionHandler
        public void rejected(Runnable runnable, SingleThreadEventExecutor singleThreadEventExecutor) {
            throw new RejectedExecutionException();
        }
    };

    private RejectedExecutionHandlers() {
    }

    public static RejectedExecutionHandler backoff(final int i10, long j10, TimeUnit timeUnit) {
        ObjectUtil.checkPositive(i10, "retries");
        final long nanos = timeUnit.toNanos(j10);
        return new RejectedExecutionHandler() { // from class: com.hivemq.client.internal.shaded.io.netty.util.concurrent.RejectedExecutionHandlers.2
            @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.RejectedExecutionHandler
            public void rejected(Runnable runnable, SingleThreadEventExecutor singleThreadEventExecutor) {
                if (!singleThreadEventExecutor.inEventLoop()) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        singleThreadEventExecutor.wakeup(false);
                        LockSupport.parkNanos(nanos);
                        if (singleThreadEventExecutor.offerTask(runnable)) {
                            return;
                        }
                    }
                }
                throw new RejectedExecutionException();
            }
        };
    }

    public static RejectedExecutionHandler reject() {
        return REJECT;
    }
}