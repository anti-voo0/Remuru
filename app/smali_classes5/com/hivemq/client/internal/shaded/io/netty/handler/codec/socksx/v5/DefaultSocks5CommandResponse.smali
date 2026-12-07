.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/AbstractSocks5Message;
.source "DefaultSocks5CommandResponse.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponse;


# instance fields
.field private final bndAddr:Ljava/lang/String;

.field private final bndAddrType:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

.field private final bndPort:I

.field private final status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;I)V
    .locals 3

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/AbstractSocks5Message;-><init>()V

    .line 3
    const-string v0, "status"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "bndAddrType"

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    if-eqz p3, :cond_5

    .line 5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->IPv4:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    const-string v1, "bndAddr: "

    if-ne p2, v0, :cond_1

    .line 6
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->isValidIpV4Address(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, " (expected: a valid IPv4 address)"

    .line 8
    invoke-static {v1, p3, p2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 9
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->DOMAIN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    if-ne p2, v0, :cond_3

    .line 11
    invoke-static {p3}, Ljava/net/IDN;->toASCII(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    .line 12
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v2, 0xff

    if-gt v0, v2, :cond_2

    goto :goto_0

    .line 13
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, " (expected: less than 256 chars)"

    .line 14
    invoke-static {v1, p3, p2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->IPv6:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    if-ne p2, v0, :cond_5

    .line 17
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->isValidIpV6Address(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_0

    .line 18
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, " (expected: a valid IPv6 address)"

    .line 19
    invoke-static {v1, p3, p2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    :goto_0
    if-ltz p4, :cond_6

    const v0, 0xffff

    if-gt p4, v0, :cond_6

    .line 21
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 22
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndAddrType:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 23
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndAddr:Ljava/lang/String;

    .line 24
    iput p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndPort:I

    return-void

    .line 25
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "bndPort: "

    const-string p3, " (expected: 0~65535)"

    .line 26
    invoke-static {p2, p4, p3}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 27
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public bndAddr()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndAddr:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public bndAddrType()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndAddrType:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 3
    return-object v0
.end method

.method public bndPort()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndPort:I

    .line 3
    return v0
.end method

.method public status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x80

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/AbstractSocksMessage;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->isSuccess()Z

    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 25
    const-string v2, "(decoderResult: "

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", status: "

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string v1, "(status: "

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    const-string v1, ", bndAddrType: "

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndAddrType()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", bndAddr: "

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndAddr()Ljava/lang/String;

    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    const-string v1, ", bndPort: "

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandResponse;->bndPort()I

    .line 83
    move-result v1

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 87
    const/16 v1, 0x29

    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    return-object v0
.end method
