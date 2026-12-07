.class Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$2;
.super Ljava/lang/Object;
.source "AbstractEpollStreamChannel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->failSpliceIfClosed(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;)V

    .line 6
    return-void
.end method
