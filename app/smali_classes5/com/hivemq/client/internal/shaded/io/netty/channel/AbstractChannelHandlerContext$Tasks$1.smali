.class Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$1;
.super Ljava/lang/Object;
.source "AbstractChannelHandlerContext.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->access$1800(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->access$1900(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 10
    return-void
.end method
