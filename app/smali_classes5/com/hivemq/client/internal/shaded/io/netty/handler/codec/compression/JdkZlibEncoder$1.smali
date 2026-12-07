.class Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder$1;
.super Ljava/lang/Object;
.source "JdkZlibEncoder.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

.field final synthetic val$p:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder$1;->val$p:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder$1;->val$p:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 9
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 15
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;->cascade(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 18
    return-void
.end method
