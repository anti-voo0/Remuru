.class Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$2;
.super Ljava/lang/Object;
.source "DefaultChannelPipeline.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

.field final synthetic val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$2;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$2;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 8
    return-void
.end method
