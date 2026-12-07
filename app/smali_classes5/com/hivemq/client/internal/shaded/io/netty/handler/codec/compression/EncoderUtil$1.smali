.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/EncoderUtil$1;
.super Ljava/lang/Object;
.source "EncoderUtil.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/EncoderUtil;->closeAfterFinishEncode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/EncoderUtil$1;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/EncoderUtil$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/EncoderUtil$1;->val$ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/EncoderUtil$1;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 8
    return-void
.end method
