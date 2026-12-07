.class Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$2;
.super Ljava/lang/Object;
.source "ChannelOutboundBuffer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->fireChannelWritabilityChanged(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

.field final synthetic val$pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$2;->val$pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$2;->val$pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 6
    return-void
.end method
