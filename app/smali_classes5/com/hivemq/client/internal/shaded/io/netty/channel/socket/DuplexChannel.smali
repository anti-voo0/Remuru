.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannel;
.super Ljava/lang/Object;
.source "DuplexChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;


# virtual methods
.method public abstract isInputShutdown()Z
.end method

.method public abstract isOutputShutdown()Z
.end method

.method public abstract isShutdown()Z
.end method

.method public abstract shutdown()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract shutdown(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract shutdownInput()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract shutdownInput(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract shutdownOutput()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract shutdownOutput(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method
