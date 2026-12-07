package com.hivemq.client.internal.netty;

import com.hivemq.client.internal.annotations.ThreadSafe;
import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFactory;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.channel.MultithreadEventLoopGroup;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.Epoll;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultThreadFactory;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.ThreadPerTaskExecutor;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ClassUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes5.dex */
@ThreadSafe
public class NettyEventLoopProvider {

    @NotNull
    public static final NettyEventLoopProvider INSTANCE;

    @NotNull
    private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(NettyEventLoopProvider.class);

    @NotNull
    private final ChannelFactory<?> channelFactory;

    @NotNull
    private final Map<Executor, Entry> entries;

    @NotNull
    private final BiFunction<Integer, Executor, MultithreadEventLoopGroup> eventLoopGroupFactory;

    private static class Entry {

        @NotNull
        final MultithreadEventLoopGroup eventLoopGroup;
        int referenceCount;

        private Entry(@NotNull MultithreadEventLoopGroup multithreadEventLoopGroup) {
            this.referenceCount = 1;
            this.eventLoopGroup = multithreadEventLoopGroup;
        }
    }

    private static class EpollHolder {
        private EpollHolder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static NettyEventLoopProvider eventLoopProvider() {
            return Epoll.isAvailable() ? new NettyEventLoopProvider(new c(), new d()) : NettyEventLoopProvider.nioEventLoopProvider();
        }
    }

    static {
        if (ClassUtil.isAvailable("com.hivemq.client.internal.shaded.io.netty.channel.epoll.Epoll")) {
            INSTANCE = EpollHolder.eventLoopProvider();
        } else {
            INSTANCE = nioEventLoopProvider();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static NettyEventLoopProvider nioEventLoopProvider() {
        return new NettyEventLoopProvider(new a(), new b());
    }

    @NotNull
    public synchronized EventLoop acquireEventLoop(@Nullable Executor executor, int i10) {
        Entry entry;
        MultithreadEventLoopGroup multithreadEventLoopGroupApply;
        try {
            entry = this.entries.get(executor);
            if (entry == null) {
                if (executor == null) {
                    multithreadEventLoopGroupApply = this.eventLoopGroupFactory.apply(Integer.valueOf(i10), new ThreadPerTaskExecutor(new DefaultThreadFactory("com.hivemq.client.mqtt", 10)));
                } else if (executor instanceof MultithreadEventLoopGroup) {
                    MultithreadEventLoopGroup multithreadEventLoopGroup = (MultithreadEventLoopGroup) executor;
                    if (i10 != 0 && multithreadEventLoopGroup.executorCount() != i10) {
                        LOGGER.warn("Tried to use a different amount of Netty threads for the provided event loop. Using {} threads instead of {}", Integer.valueOf(multithreadEventLoopGroup.executorCount()), Integer.valueOf(i10));
                    }
                    multithreadEventLoopGroupApply = multithreadEventLoopGroup;
                } else {
                    multithreadEventLoopGroupApply = this.eventLoopGroupFactory.apply(Integer.valueOf(i10), executor);
                }
                entry = new Entry(multithreadEventLoopGroupApply);
                this.entries.put(executor, entry);
            } else {
                if (i10 != 0 && entry.eventLoopGroup.executorCount() != i10) {
                    LOGGER.warn("Tried to use a different amount of Netty threads for the same executor. Using {} threads instead of {}", Integer.valueOf(entry.eventLoopGroup.executorCount()), Integer.valueOf(i10));
                }
                entry.referenceCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
        return entry.eventLoopGroup.next();
    }

    @NotNull
    public ChannelFactory<?> getChannelFactory() {
        return this.channelFactory;
    }

    public synchronized void releaseEventLoop(@Nullable Executor executor) {
        Entry entry = this.entries.get(executor);
        int i10 = entry.referenceCount - 1;
        entry.referenceCount = i10;
        if (i10 == 0) {
            this.entries.remove(executor);
            if (!(executor instanceof MultithreadEventLoopGroup)) {
                entry.eventLoopGroup.shutdownGracefully(0L, 0L, TimeUnit.MILLISECONDS);
            }
        }
    }

    private NettyEventLoopProvider(@NotNull BiFunction<Integer, Executor, MultithreadEventLoopGroup> biFunction, @NotNull ChannelFactory<?> channelFactory) {
        this.entries = new HashMap();
        this.eventLoopGroupFactory = biFunction;
        this.channelFactory = channelFactory;
    }
}