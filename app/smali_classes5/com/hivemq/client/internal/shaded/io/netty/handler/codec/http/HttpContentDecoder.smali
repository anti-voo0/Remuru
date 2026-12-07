.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder;
.source "HttpContentDecoder.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;",
        ">;"
    }
.end annotation


# static fields
.field static final IDENTITY:Ljava/lang/String;


# instance fields
.field private continueResponse:Z

.field protected ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

.field private decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

.field private needRead:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->IDENTITY:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->IDENTITY:Ljava/lang/String;

    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageDecoder;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->needRead:Z

    .line 7
    return-void
.end method

.method private cleanup()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->finishAndReleaseAll()Z

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 11
    :cond_0
    return-void
.end method

.method private cleanupSafely(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->cleanup()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 9
    return-void
.end method

.method private decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 52
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->writeInbound([Ljava/lang/Object;)Z

    .line 53
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->fetchDecoderOutput(Ljava/util/List;)V

    return-void
.end method

.method private decodeContent(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V

    .line 8
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->finishDecode(Ljava/util/List;)V

    .line 15
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 17
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->isEmpty()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 29
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    return-void

    .line 33
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;

    .line 35
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 37
    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 40
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    :cond_1
    return-void
.end method

.method private fetchDecoderOutput(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->readInbound()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;

    .line 24
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 27
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    goto :goto_0
.end method

.method private finishDecode(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->finish()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->fetchDecoderOutput(Ljava/util/List;)V

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 15
    return-void
.end method


# virtual methods
.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->cleanupSafely(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 7
    return-void
.end method

.method public channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->needRead:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->needRead:Z

    .line 6
    :try_start_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 28
    :cond_0
    return-void

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 46
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 49
    :cond_1
    throw v1
.end method

.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;",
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
    .line 2
    const-string p1, "Object of class "

    :try_start_0
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    if-eqz v0, :cond_2

    move-object v0, p2

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->code()I

    move-result v0

    const/16 v1, 0x64

    if-ne v0, v1, :cond_2

    .line 3
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    if-nez p1, :cond_0

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->continueResponse:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    .line 5
    :cond_0
    :goto_0
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->retain(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :cond_1
    :goto_1
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p1

    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->needRead:Z

    return-void

    .line 7
    :cond_2
    :try_start_1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->continueResponse:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    .line 8
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    if-eqz p1, :cond_3

    .line 9
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->continueResponse:Z

    .line 10
    :cond_3
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->retain(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 11
    :cond_4
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    if-eqz v0, :cond_f

    .line 12
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->cleanup()V

    .line 13
    move-object v0, p2

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 14
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v2

    .line 15
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONTENT_ENCODING:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    invoke-virtual {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->get(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_5

    .line 16
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    .line 17
    :cond_5
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->TRANSFER_ENCODING:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    invoke-virtual {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->get(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 18
    const-string v5, ","

    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v5

    const/4 v6, -0x1

    if-eq v5, v6, :cond_6

    .line 19
    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    .line 20
    :cond_6
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    .line 21
    :cond_7
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->IDENTITY:Ljava/lang/String;

    .line 22
    :goto_2
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->newContentDecoder(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    move-result-object v4

    iput-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    if-nez v4, :cond_9

    .line 23
    instance-of p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    if-eqz p1, :cond_8

    .line 24
    move-object p1, v0

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    .line 25
    :cond_8
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 26
    :cond_9
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONTENT_LENGTH:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    invoke-virtual {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_a

    .line 27
    invoke-virtual {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->remove(Ljava/lang/CharSequence;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 28
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->TRANSFER_ENCODING:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->CHUNKED:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    invoke-virtual {v2, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 29
    :cond_a
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->getTargetContentEncoding(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 30
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->IDENTITY:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    invoke-virtual {v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_b

    .line 31
    invoke-virtual {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->remove(Ljava/lang/CharSequence;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    goto :goto_3

    .line 32
    :cond_b
    invoke-virtual {v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 33
    :goto_3
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    if-eqz v1, :cond_e

    .line 34
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    if-eqz v1, :cond_c

    .line 35
    move-object p1, v0

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 36
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    move-result-object v2

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;->method()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;

    move-result-object v3

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;->uri()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, v2, v3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;)V

    goto :goto_4

    .line 37
    :cond_c
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    if-eqz v1, :cond_d

    .line 38
    move-object p1, v0

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 39
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpResponse;

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    move-result-object v2

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;)V

    .line 40
    :goto_4
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object p1

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 41
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    move-result-object p1

    invoke-interface {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 42
    invoke-interface {p3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 43
    :cond_d
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " is not an HttpRequest or HttpResponse"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 44
    :cond_e
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    :cond_f
    :goto_5
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    if-eqz p1, :cond_1

    .line 46
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    .line 47
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decoder:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    if-nez p1, :cond_10

    .line 48
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    .line 49
    :cond_10
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decodeContent(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_1

    .line 50
    :goto_6
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p2

    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->needRead:Z

    .line 51
    throw p1
.end method

.method protected bridge synthetic decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;

    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;Ljava/util/List;)V

    return-void
.end method

.method protected getTargetContentEncoding(Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->IDENTITY:Ljava/lang/String;

    .line 3
    return-object p1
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
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContentDecoder;->cleanupSafely(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 7
    return-void
.end method

.method protected abstract newContentDecoder(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
