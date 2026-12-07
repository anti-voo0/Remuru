.class Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$2;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;
.source "EmbeddedChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->setup(Z[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer<",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

.field final synthetic val$handlers:[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$2;->val$handlers:[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method protected initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 5
    move-result-object p1

    .line 6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$2;->val$handlers:[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v4, v2, :cond_1

    .line 13
    aget-object v5, v1, v4

    .line 15
    if-nez v5, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-array v6, v0, [Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 20
    aput-object v5, v6, v3

    .line 22
    invoke-interface {p1, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast([Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 25
    add-int/2addr v4, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    return-void
.end method
