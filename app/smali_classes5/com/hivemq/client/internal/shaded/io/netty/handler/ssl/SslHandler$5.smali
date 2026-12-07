.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;
.super Ljava/lang/Object;
.source "SslHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutboundAndChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener<",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    return-void
.end method
