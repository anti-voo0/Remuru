.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/AbstractSocks4Message;
.source "DefaultSocks4CommandResponse.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandResponse;


# instance fields
.field private final dstAddr:Ljava/lang/String;

.field private final dstPort:I

.field private final status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/AbstractSocks4Message;-><init>()V

    if-eqz p2, :cond_1

    .line 3
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->isValidIpV4Address(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p3, "dstAddr: "

    const-string v0, " (expected: a valid IPv4 address)"

    .line 5
    invoke-static {p3, p2, v0}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 6
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-ltz p3, :cond_2

    const v0, 0xffff

    if-gt p3, v0, :cond_2

    .line 7
    const-string v0, "cmdStatus"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;

    .line 8
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->dstAddr:Ljava/lang/String;

    .line 9
    iput p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->dstPort:I

    return-void

    .line 10
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "dstPort: "

    const-string v0, " (expected: 0~65535)"

    .line 11
    invoke-static {p2, p3, v0}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 12
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public dstAddr()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->dstAddr:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public dstPort()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->dstPort:I

    .line 3
    return v0
.end method

.method public status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x60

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
    const-string v1, ", dstAddr: "

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string v1, "(dstAddr: "

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->dstAddr()Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    const-string v1, ", dstPort: "

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandResponse;->dstPort()I

    .line 59
    move-result v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    const/16 v1, 0x29

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    move-result-object v0

    .line 72
    return-object v0
.end method
