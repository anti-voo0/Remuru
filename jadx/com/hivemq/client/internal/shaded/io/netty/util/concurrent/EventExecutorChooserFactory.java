package com.hivemq.client.internal.shaded.io.netty.util.concurrent;

/* JADX INFO: loaded from: classes5.dex */
public interface EventExecutorChooserFactory {

    public interface EventExecutorChooser {
        EventExecutor next();
    }

    EventExecutorChooser newChooser(EventExecutor[] eventExecutorArr);
}