.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelUtil;
.super Ljava/lang/Object;
.source "UnixChannelUtil.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static computeRemoteAddr(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Ljava/net/InetSocketAddress;
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x7

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    :try_start_0
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 12
    invoke-virtual {p0}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Ljava/net/InetAddress;->getAddress()[B

    .line 23
    move-result-object v1

    .line 24
    invoke-static {p0, v1}, Ljava/net/InetAddress;->getByAddress(Ljava/lang/String;[B)Ljava/net/InetAddress;

    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 31
    move-result v1

    .line 32
    invoke-direct {v0, p0, v1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    return-object v0

    .line 36
    :catch_0
    :cond_0
    return-object p1

    .line 37
    :cond_1
    return-object p0
.end method

.method public static isBufferCopyNeededForWrite(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Z
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Limits;->IOV_MAX:I

    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelUtil;->isBufferCopyNeededForWrite(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Z

    move-result p0

    return p0
.end method

.method static isBufferCopyNeededForWrite(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Z
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasMemoryAddress()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isDirect()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    move-result p0

    if-le p0, p1, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method
