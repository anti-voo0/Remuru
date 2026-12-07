.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;
.source "Socks5CommandResponseDecoder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;",
        ">;"
    }
.end annotation


# instance fields
.field private final addressDecoder:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;)V
    .locals 1

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;->INIT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;-><init>(Ljava/lang/Object;)V

    .line 3
    const-string v0, "addressDecoder"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder;->addressDecoder:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;

    return-void
.end method

.method private fail(Ljava/util/List;Ljava/lang/Exception;)V
    .locals 5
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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;->FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;

    .line 13
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->checkpoint(Ljava/lang/Object;)V

    .line 16
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;

    .line 18
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;->FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 20
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->IPv4:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;I)V

    .line 27
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->failure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 30
    move-result-object p2

    .line 31
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 34
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    return-void
.end method


# virtual methods
.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 4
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
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$1;->$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5CommandResponseDecoder$State:[I

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->state()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;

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
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->SOCKS5:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 43
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    .line 46
    move-result v3

    .line 47
    if-ne v0, v3, :cond_3

    .line 49
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 52
    move-result p1

    .line 53
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;->valueOf(B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 60
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readByte()B

    .line 63
    move-result v0

    .line 64
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->valueOf(B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder;->addressDecoder:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;

    .line 70
    invoke-interface {v1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;->decodeAddress(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljava/lang/String;

    .line 73
    move-result-object v1

    .line 74
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->readUnsignedShortBE(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 77
    move-result v2

    .line 78
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;

    .line 80
    invoke-direct {v3, p1, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;I)V

    .line 83
    invoke-interface {p3, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder$State;

    .line 88
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ReplayingDecoder;->checkpoint(Ljava/lang/Object;)V

    .line 91
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->actualReadableBytes()I

    .line 94
    move-result p1

    .line 95
    if-lez p1, :cond_4

    .line 97
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 100
    move-result-object p1

    .line 101
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    return-void

    .line 105
    :cond_3
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 107
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    const-string p1, " (expected: "

    .line 117
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    .line 123
    move-result p1

    .line 124
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    const/16 p1, 0x29

    .line 129
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 132
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    move-result-object p1

    .line 136
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/String;)V

    .line 139
    throw p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    :goto_0
    invoke-direct {p0, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder;->fail(Ljava/util/List;Ljava/lang/Exception;)V

    .line 143
    :cond_4
    :goto_1
    return-void
.end method
