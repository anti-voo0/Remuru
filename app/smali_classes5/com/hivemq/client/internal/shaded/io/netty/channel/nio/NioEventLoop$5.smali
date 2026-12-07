.class Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;
.super Ljava/lang/Object;
.source "NioEventLoop.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->register(Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;

.field final synthetic val$ch:Ljava/nio/channels/SelectableChannel;

.field final synthetic val$interestOps:I

.field final synthetic val$task:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->val$ch:Ljava/nio/channels/SelectableChannel;

    .line 5
    iput p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->val$interestOps:I

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->val$task:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->val$ch:Ljava/nio/channels/SelectableChannel;

    .line 5
    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->val$interestOps:I

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;->val$task:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V

    .line 12
    return-void
.end method
