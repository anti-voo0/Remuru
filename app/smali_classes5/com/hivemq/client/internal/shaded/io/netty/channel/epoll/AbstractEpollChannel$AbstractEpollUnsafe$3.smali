.class Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;
.super Ljava/lang/Object;
.source "AbstractEpollChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    invoke-interface {p1}, Ljava/util/concurrent/Future;->isCancelled()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method
