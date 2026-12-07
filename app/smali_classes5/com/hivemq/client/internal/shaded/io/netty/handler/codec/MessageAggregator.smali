.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder;
.source "MessageAggregator.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I:",
        "Ljava/lang/Object;",
        "S:",
        "Ljava/lang/Object;",
        "C::",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;",
        "O::",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder<",
        "TI;>;"
    }
.end annotation


# static fields
.field private static final DEFAULT_MAX_COMPOSITEBUFFER_COMPONENTS:I = 0x400


# instance fields
.field private aggregating:Z

.field private continueResponseWriteListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

.field private ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

.field private currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TO;"
        }
    .end annotation
.end field

.field private handleIncompleteAggregateDuringClose:Z

.field private handlingOversizedMessage:Z

.field private final maxContentLength:I

.field private maxCumulationBufferComponents:I


# direct methods
.method protected constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder;-><init>()V

    const/16 v0, 0x400

    .line 2
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxCumulationBufferComponents:I

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handleIncompleteAggregateDuringClose:Z

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->validateMaxContentLength(I)V

    .line 5
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxContentLength:I

    return-void
.end method

.method protected constructor <init>(ILjava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Class<",
            "+TI;>;)V"
        }
    .end annotation

    .prologue
    .line 6
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder;-><init>(Ljava/lang/Class;)V

    const/16 p2, 0x400

    .line 7
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxCumulationBufferComponents:I

    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handleIncompleteAggregateDuringClose:Z

    .line 9
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->validateMaxContentLength(I)V

    .line 10
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxContentLength:I

    return-void
.end method

.method private static appendPartialContent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponent(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 15
    :cond_0
    return-void
.end method

.method private finishAggregation0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TO;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->aggregating:Z

    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->finishAggregation(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V

    .line 7
    return-void
.end method

.method private invokeHandleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "TS;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handlingOversizedMessage:Z

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handleIncompleteAggregateDuringClose:Z

    .line 10
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 21
    throw p1
.end method

.method private releaseCurrentMessage()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handlingOversizedMessage:Z

    .line 14
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->aggregating:Z

    .line 16
    :cond_0
    return-void
.end method

.method private static validateMaxContentLength(I)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "maxContentLength"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 6
    return-void
.end method


# virtual methods
.method public acceptInboundMessage(Ljava/lang/Object;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder;->acceptInboundMessage(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isAggregated(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isStartMessage(Ljava/lang/Object;)Z

    .line 19
    move-result v0

    .line 20
    const/4 v2, 0x1

    .line 21
    if-eqz v0, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->aggregating:Z

    .line 26
    if-eqz v0, :cond_3

    .line 28
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isContentMessage(Ljava/lang/Object;)Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    return v1
.end method

.method protected aggregate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TO;TC;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected abstract beginAggregation(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ")TO;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->aggregating:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handleIncompleteAggregateDuringClose:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/PrematureChannelClosureException;

    .line 11
    const-string v1, "Channel closed while still aggregating message"

    .line 13
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/PrematureChannelClosureException;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 19
    :cond_0
    :try_start_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->releaseCurrentMessage()V

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->releaseCurrentMessage()V

    .line 30
    throw p1
.end method

.method public channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 22
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 25
    return-void
.end method

.method protected abstract closeAfterContinueResponse(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected final ctx()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "not added to a pipeline yet"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "TI;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isStartMessage(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_8

    .line 9
    iput-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->aggregating:Z

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handlingOversizedMessage:Z

    .line 14
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 16
    if-nez v2, :cond_7

    .line 18
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxContentLength:I

    .line 20
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p0, p2, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->newContinueResponse(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_2

    .line 30
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->continueResponseWriteListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 32
    if-nez v2, :cond_0

    .line 34
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator$1;

    .line 36
    invoke-direct {v2, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 39
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->continueResponseWriteListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 41
    :cond_0
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->closeAfterContinueResponse(Ljava/lang/Object;)Z

    .line 44
    move-result v3

    .line 45
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->ignoreContentAfterContinueResponse(Ljava/lang/Object;)Z

    .line 48
    move-result v4

    .line 49
    iput-boolean v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handlingOversizedMessage:Z

    .line 51
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 58
    move-result-object v1

    .line 59
    if-eqz v3, :cond_1

    .line 61
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handleIncompleteAggregateDuringClose:Z

    .line 63
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;->CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 65
    invoke-interface {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 68
    return-void

    .line 69
    :cond_1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handlingOversizedMessage:Z

    .line 71
    if-eqz v0, :cond_3

    .line 73
    goto/16 :goto_2

    .line 75
    :cond_2
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxContentLength:I

    .line 77
    invoke-virtual {p0, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isContentLengthInvalid(Ljava/lang/Object;I)Z

    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_3

    .line 83
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->invokeHandleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 86
    return-void

    .line 87
    :cond_3
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;

    .line 89
    if-eqz v0, :cond_5

    .line 91
    move-object v0, p2

    .line 92
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;

    .line 94
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->isSuccess()Z

    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_5

    .line 104
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 106
    if-eqz p1, :cond_4

    .line 108
    move-object p1, p2

    .line 109
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 111
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->beginAggregation(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 122
    move-result-object p1

    .line 123
    goto :goto_0

    .line 124
    :cond_4
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 126
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->beginAggregation(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 129
    move-result-object p1

    .line 130
    :goto_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->finishAggregation0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V

    .line 133
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    return-void

    .line 137
    :cond_5
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 140
    move-result-object p1

    .line 141
    iget p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxCumulationBufferComponents:I

    .line 143
    invoke-interface {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->compositeBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 146
    move-result-object p1

    .line 147
    instance-of p3, p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 149
    if-eqz p3, :cond_6

    .line 151
    move-object p3, p2

    .line 152
    check-cast p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 154
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 157
    move-result-object p3

    .line 158
    invoke-static {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->appendPartialContent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 161
    :cond_6
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->beginAggregation(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 164
    move-result-object p1

    .line 165
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 167
    return-void

    .line 168
    :cond_7
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 171
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 173
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregationException;

    .line 175
    invoke-direct {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregationException;-><init>()V

    .line 178
    throw p1

    .line 179
    :cond_8
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isContentMessage(Ljava/lang/Object;)Z

    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_f

    .line 185
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 187
    if-nez v0, :cond_9

    .line 189
    goto :goto_2

    .line 190
    :cond_9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 196
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 198
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readableBytes()I

    .line 201
    move-result v3

    .line 202
    iget v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxContentLength:I

    .line 204
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 207
    move-result-object v5

    .line 208
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 211
    move-result v5

    .line 212
    sub-int/2addr v4, v5

    .line 213
    if-le v3, v4, :cond_a

    .line 215
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 217
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->invokeHandleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 220
    return-void

    .line 221
    :cond_a
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 224
    move-result-object p1

    .line 225
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->appendPartialContent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 228
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 230
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->aggregate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V

    .line 233
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;

    .line 235
    if-eqz p1, :cond_c

    .line 237
    move-object p1, p2

    .line 238
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;

    .line 240
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 243
    move-result-object p1

    .line 244
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->isSuccess()Z

    .line 247
    move-result v0

    .line 248
    if-nez v0, :cond_b

    .line 250
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 252
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;

    .line 254
    if-eqz v0, :cond_d

    .line 256
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;

    .line 258
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->cause()Ljava/lang/Throwable;

    .line 261
    move-result-object p1

    .line 262
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->failure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 265
    move-result-object p1

    .line 266
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 269
    goto :goto_1

    .line 270
    :cond_b
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isLastContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)Z

    .line 273
    move-result v2

    .line 274
    goto :goto_1

    .line 275
    :cond_c
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->isLastContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)Z

    .line 278
    move-result v2

    .line 279
    :cond_d
    :goto_1
    if-eqz v2, :cond_e

    .line 281
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 283
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->finishAggregation0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V

    .line 286
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 288
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 291
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->currentMessage:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 293
    :cond_e
    :goto_2
    return-void

    .line 294
    :cond_f
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregationException;

    .line 296
    invoke-direct {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregationException;-><init>()V

    .line 299
    throw p1
.end method

.method protected finishAggregation(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TO;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected handleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "TS;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/TooLongFrameException;

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    const-string v1, "content length exceeded "

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxContentLength()I

    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, " bytes."

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/TooLongFrameException;-><init>(Ljava/lang/String;)V

    .line 29
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 32
    return-void
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    return-void
.end method

.method public handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->releaseCurrentMessage()V

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->releaseCurrentMessage()V

    .line 12
    throw p1
.end method

.method protected abstract ignoreContentAfterContinueResponse(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract isAggregated(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract isContentLengthInvalid(Ljava/lang/Object;I)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;I)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract isContentMessage(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public final isHandlingOversizedMessage()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->handlingOversizedMessage:Z

    .line 3
    return v0
.end method

.method protected abstract isLastContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TC;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract isStartMessage(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public final maxContentLength()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxContentLength:I

    .line 3
    return v0
.end method

.method public final maxCumulationBufferComponents()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxCumulationBufferComponents:I

    .line 3
    return v0
.end method

.method protected abstract newContinueResponse(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;I",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public final setMaxCumulationBufferComponents(I)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-lt p1, v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    if-nez v0, :cond_0

    .line 8
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->maxCumulationBufferComponents:I

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    const-string v0, "decoder properties cannot be changed once the decoder is added to a pipeline."

    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    throw p1

    .line 19
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    const-string v1, "maxCumulationBufferComponents: "

    .line 23
    const-string v2, " (expected: >= 2)"

    .line 25
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0
.end method
