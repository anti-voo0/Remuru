package com.hivemq.client.internal.shaded.io.netty.resolver;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutor;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultAddressResolverGroup extends AddressResolverGroup<InetSocketAddress> {
    public static final DefaultAddressResolverGroup INSTANCE = new DefaultAddressResolverGroup();

    private DefaultAddressResolverGroup() {
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.resolver.AddressResolverGroup
    protected AddressResolver<InetSocketAddress> newResolver(EventExecutor eventExecutor) throws Exception {
        return new DefaultNameResolver(eventExecutor).asAddressResolver();
    }
}