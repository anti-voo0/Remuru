package com.hivemq.client.internal.shaded.io.netty.bootstrap;

import com.hivemq.client.internal.shaded.io.netty.bootstrap.AbstractBootstrap;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFutureListener;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoopGroup;
import com.hivemq.client.internal.shaded.io.netty.resolver.AddressResolver;
import com.hivemq.client.internal.shaded.io.netty.resolver.AddressResolverGroup;
import com.hivemq.client.internal.shaded.io.netty.resolver.DefaultAddressResolverGroup;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.FutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLogger;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public class Bootstrap extends AbstractBootstrap<Bootstrap, Channel> {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) Bootstrap.class);
    private final BootstrapConfig config;
    private volatile boolean disableResolver;
    private ExternalAddressResolver externalResolver;
    private volatile SocketAddress remoteAddress;

    static final class ExternalAddressResolver {
        final AddressResolverGroup<SocketAddress> resolverGroup;

        /* JADX WARN: Multi-variable type inference failed */
        ExternalAddressResolver(AddressResolverGroup<?> addressResolverGroup) {
            this.resolverGroup = addressResolverGroup;
        }

        static AddressResolverGroup<SocketAddress> getOrDefault(ExternalAddressResolver externalAddressResolver) {
            return externalAddressResolver == null ? DefaultAddressResolverGroup.INSTANCE : externalAddressResolver.resolverGroup;
        }
    }

    public Bootstrap() {
        this.config = new BootstrapConfig(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void doConnect(final SocketAddress socketAddress, final SocketAddress socketAddress2, final ChannelPromise channelPromise) {
        final Channel channel = channelPromise.channel();
        channel.eventLoop().execute(new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.bootstrap.Bootstrap.3
            @Override // java.lang.Runnable
            public void run() {
                SocketAddress socketAddress3 = socketAddress2;
                if (socketAddress3 == null) {
                    channel.connect(socketAddress, channelPromise);
                } else {
                    channel.connect(socketAddress, socketAddress3, channelPromise);
                }
                channelPromise.addListener((GenericFutureListener<? extends Future<? super Void>>) ChannelFutureListener.CLOSE_ON_FAILURE);
            }
        });
    }

    private ChannelFuture doResolveAndConnect(final SocketAddress socketAddress, final SocketAddress socketAddress2) {
        ChannelFuture channelFutureInitAndRegister = initAndRegister();
        final Channel channel = channelFutureInitAndRegister.channel();
        if (channelFutureInitAndRegister.isDone()) {
            return !channelFutureInitAndRegister.isSuccess() ? channelFutureInitAndRegister : doResolveAndConnect0(channel, socketAddress, socketAddress2, channel.newPromise());
        }
        final AbstractBootstrap.PendingRegistrationPromise pendingRegistrationPromise = new AbstractBootstrap.PendingRegistrationPromise(channel);
        channelFutureInitAndRegister.addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: com.hivemq.client.internal.shaded.io.netty.bootstrap.Bootstrap.1
            @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                Throwable thCause = channelFuture.cause();
                if (thCause != null) {
                    pendingRegistrationPromise.setFailure(thCause);
                } else {
                    pendingRegistrationPromise.registered();
                    Bootstrap.this.doResolveAndConnect0(channel, socketAddress, socketAddress2, pendingRegistrationPromise);
                }
            }
        });
        return pendingRegistrationPromise;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChannelFuture doResolveAndConnect0(final Channel channel, SocketAddress socketAddress, final SocketAddress socketAddress2, final ChannelPromise channelPromise) {
        try {
            if (this.disableResolver) {
                doConnect(socketAddress, socketAddress2, channelPromise);
                return channelPromise;
            }
            try {
                AddressResolver<T> resolver = ExternalAddressResolver.getOrDefault(this.externalResolver).getResolver(channel.eventLoop());
                if (resolver.isSupported(socketAddress) && !resolver.isResolved(socketAddress)) {
                    Future futureResolve = resolver.resolve(socketAddress);
                    if (!futureResolve.isDone()) {
                        futureResolve.addListener(new FutureListener<SocketAddress>() { // from class: com.hivemq.client.internal.shaded.io.netty.bootstrap.Bootstrap.2
                            @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                            public void operationComplete(Future<SocketAddress> future) throws Exception {
                                if (future.cause() == null) {
                                    Bootstrap.doConnect(future.getNow(), socketAddress2, channelPromise);
                                } else {
                                    channel.close();
                                    channelPromise.setFailure(future.cause());
                                }
                            }
                        });
                        return channelPromise;
                    }
                    Throwable thCause = futureResolve.cause();
                    if (thCause == null) {
                        doConnect((SocketAddress) futureResolve.getNow(), socketAddress2, channelPromise);
                        return channelPromise;
                    }
                    channel.close();
                    channelPromise.setFailure(thCause);
                    return channelPromise;
                }
                doConnect(socketAddress, socketAddress2, channelPromise);
                return channelPromise;
            } catch (Throwable th) {
                channel.close();
                return channelPromise.setFailure(th);
            }
        } catch (Throwable th2) {
            channelPromise.tryFailure(th2);
            return channelPromise;
        }
    }

    public ChannelFuture connect() {
        validate();
        SocketAddress socketAddress = this.remoteAddress;
        if (socketAddress != null) {
            return doResolveAndConnect(socketAddress, this.config.localAddress());
        }
        throw new IllegalStateException("remoteAddress not set");
    }

    public Bootstrap disableResolver() {
        this.externalResolver = null;
        this.disableResolver = true;
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.bootstrap.AbstractBootstrap
    void init(Channel channel) {
        channel.pipeline().addLast(this.config.handler());
        AbstractBootstrap.setChannelOptions(channel, newOptionsArray(), logger);
        AbstractBootstrap.setAttributes(channel, newAttributesArray());
    }

    public Bootstrap remoteAddress(SocketAddress socketAddress) {
        this.remoteAddress = socketAddress;
        return this;
    }

    public Bootstrap resolver(AddressResolverGroup<?> addressResolverGroup) {
        this.externalResolver = addressResolverGroup == null ? null : new ExternalAddressResolver(addressResolverGroup);
        this.disableResolver = false;
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.bootstrap.AbstractBootstrap
    public final BootstrapConfig config() {
        return this.config;
    }

    public Bootstrap remoteAddress(String str, int i10) {
        this.remoteAddress = InetSocketAddress.createUnresolved(str, i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.bootstrap.AbstractBootstrap
    public Bootstrap validate() {
        super.validate();
        if (this.config.handler() != null) {
            return this;
        }
        throw new IllegalStateException("handler not set");
    }

    private Bootstrap(Bootstrap bootstrap) {
        super(bootstrap);
        this.config = new BootstrapConfig(this);
        this.externalResolver = bootstrap.externalResolver;
        this.disableResolver = bootstrap.disableResolver;
        this.remoteAddress = bootstrap.remoteAddress;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.bootstrap.AbstractBootstrap
    /* JADX INFO: renamed from: clone */
    public Bootstrap mo17clone() {
        return new Bootstrap(this);
    }

    public Bootstrap remoteAddress(InetAddress inetAddress, int i10) {
        this.remoteAddress = new InetSocketAddress(inetAddress, i10);
        return this;
    }

    final AddressResolverGroup<?> resolver() {
        if (this.disableResolver) {
            return null;
        }
        return ExternalAddressResolver.getOrDefault(this.externalResolver);
    }

    public Bootstrap clone(EventLoopGroup eventLoopGroup) {
        Bootstrap bootstrap = new Bootstrap(this);
        bootstrap.group = eventLoopGroup;
        return bootstrap;
    }

    final SocketAddress remoteAddress() {
        return this.remoteAddress;
    }

    public ChannelFuture connect(String str, int i10) {
        return connect(InetSocketAddress.createUnresolved(str, i10));
    }

    public ChannelFuture connect(InetAddress inetAddress, int i10) {
        return connect(new InetSocketAddress(inetAddress, i10));
    }

    public ChannelFuture connect(SocketAddress socketAddress) {
        ObjectUtil.checkNotNull(socketAddress, "remoteAddress");
        validate();
        return doResolveAndConnect(socketAddress, this.config.localAddress());
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        ObjectUtil.checkNotNull(socketAddress, "remoteAddress");
        validate();
        return doResolveAndConnect(socketAddress, socketAddress2);
    }
}