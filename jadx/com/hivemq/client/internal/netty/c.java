package com.hivemq.client.internal.netty;

import com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollEventLoopGroup;
import java.util.concurrent.Executor;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements BiFunction {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return new EpollEventLoopGroup(((Integer) obj).intValue(), (Executor) obj2);
    }
}