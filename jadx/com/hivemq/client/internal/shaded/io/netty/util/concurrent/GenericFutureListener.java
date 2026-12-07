package com.hivemq.client.internal.shaded.io.netty.util.concurrent;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import java.util.EventListener;

/* JADX INFO: loaded from: classes5.dex */
public interface GenericFutureListener<F extends Future<?>> extends EventListener {
    void operationComplete(F f10) throws Exception;
}