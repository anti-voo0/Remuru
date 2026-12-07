.class Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$2;
.super Ljava/lang/Object;
.source "AbstractChannel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$2;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$2;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 5
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 12
    return-void
.end method
