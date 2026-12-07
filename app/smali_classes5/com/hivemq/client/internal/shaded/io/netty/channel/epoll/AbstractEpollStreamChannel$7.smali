.class Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$7;
.super Ljava/lang/Object;
.source "AbstractEpollStreamChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->shutdownOutputDone(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field final synthetic val$shutdownOutputFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$7;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$7;->val$shutdownOutputFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$7;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$7;->val$shutdownOutputFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$7;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    invoke-static {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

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

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$7;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method
