.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;
.source "Socks4ClientDecoder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;->START:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;-><init>(Ljava/lang/Object;)V

    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->setSingleDecode(Z)V

    .line 10
    return-void
.end method

.method private fail(Ljava/util/List;Ljava/lang/Exception;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Exception;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 7
    invoke-direct {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/Throwable;)V

    .line 10
    move-object p2, v0

    .line 11
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;

    .line 13
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;->REJECTED_OR_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;

    .line 15
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;)V

    .line 18
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->failure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 21
    move-result-object p2

    .line 22
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;->FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;

    .line 30
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->checkpoint(Ljava/lang/Object;)V

    .line 33
    return-void
.end method


# virtual methods
.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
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
    const-string p1, "unsupported reply version: "

    .line 3
    :try_start_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$1;->$SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ClientDecoder$State:[I

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->state()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result v1

    .line 15
    aget v0, v0, v1

    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_1

    .line 20
    const/4 p1, 0x2

    .line 21
    if-eq v0, p1, :cond_2

    .line 23
    const/4 p1, 0x3

    .line 24
    if-eq v0, p1, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->actualReadableBytes()I

    .line 30
    move-result p1

    .line 31
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readUnsignedByte()S

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_3

    .line 43
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 46
    move-result p1

    .line 47
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;->valueOf(B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;

    .line 50
    move-result-object p1

    .line 51
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->readUnsignedShortBE(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 54
    move-result v0

    .line 55
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->readIntBE(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 58
    move-result v1

    .line 59
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->intToIpAddress(I)Ljava/lang/String;

    .line 62
    move-result-object v1

    .line 63
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;

    .line 65
    invoke-direct {v2, p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;Ljava/lang/String;I)V

    .line 68
    invoke-interface {p3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder$State;

    .line 73
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->checkpoint(Ljava/lang/Object;)V

    .line 76
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->actualReadableBytes()I

    .line 79
    move-result p1

    .line 80
    if-lez p1, :cond_4

    .line 82
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 85
    move-result-object p1

    .line 86
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    return-void

    .line 90
    :cond_3
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 92
    new-instance v1, Ljava/lang/StringBuilder;

    .line 94
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    const-string p1, " (expected: 0)"

    .line 102
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    move-result-object p1

    .line 109
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/String;)V

    .line 112
    throw p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    :goto_0
    invoke-direct {p0, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder;->fail(Ljava/util/List;Ljava/lang/Exception;)V

    .line 116
    :cond_4
    :goto_1
    return-void
.end method
