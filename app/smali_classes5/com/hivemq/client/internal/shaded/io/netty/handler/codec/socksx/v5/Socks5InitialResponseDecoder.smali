.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;
.source "Socks5InitialResponseDecoder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;->INIT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;-><init>(Ljava/lang/Object;)V

    .line 6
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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;->FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;

    .line 13
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->checkpoint(Ljava/lang/Object;)V

    .line 16
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialResponse;

    .line 18
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->UNACCEPTED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 20
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;)V

    .line 23
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->failure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 26
    move-result-object p2

    .line 27
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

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
    const-string p1, "unsupported version: "

    .line 3
    :try_start_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$1;->$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5InitialResponseDecoder$State:[I

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->state()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;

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
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 40
    move-result v0

    .line 41
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->SOCKS5:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 43
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    .line 46
    move-result v2

    .line 47
    if-ne v0, v2, :cond_3

    .line 49
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 52
    move-result p1

    .line 53
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->valueOf(B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 56
    move-result-object p1

    .line 57
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialResponse;

    .line 59
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;)V

    .line 62
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder$State;

    .line 67
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->checkpoint(Ljava/lang/Object;)V

    .line 70
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->actualReadableBytes()I

    .line 73
    move-result p1

    .line 74
    if-lez p1, :cond_4

    .line 76
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 79
    move-result-object p1

    .line 80
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    return-void

    .line 84
    :cond_3
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 86
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    invoke-direct {v2, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    const-string p1, " (expected: "

    .line 96
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    .line 102
    move-result p1

    .line 103
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    const/16 p1, 0x29

    .line 108
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 111
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    move-result-object p1

    .line 115
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/String;)V

    .line 118
    throw p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    :goto_0
    invoke-direct {p0, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder;->fail(Ljava/util/List;Ljava/lang/Exception;)V

    .line 122
    :cond_4
    :goto_1
    return-void
.end method
