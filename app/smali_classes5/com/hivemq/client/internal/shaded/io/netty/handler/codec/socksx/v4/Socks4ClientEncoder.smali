.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder;
.source "Socks4ClientEncoder.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler$Sharable;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;",
        ">;"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;

.field private static final IPv4_DOMAIN_MARKER:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;

    .line 8
    const/4 v0, 0x4

    .line 9
    new-array v0, v0, [B

    .line 11
    fill-array-data v0, :array_0

    .line 14
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;->IPv4_DOMAIN_MARKER:[B

    .line 16
    return-void

    .line 11
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x1t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method protected encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksMessage;->version()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    move-result p1

    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;->type()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandType;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandType;->byteValue()B

    move-result p1

    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;->dstPort()I

    move-result p1

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->writeShortBE(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 5
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;->dstAddr()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->isValidIpV4Address(Ljava/lang/String;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 6
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;->dstAddr()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->createByteArrayFromIpAddressString(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 7
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;->userId()Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/CharSequence;)I

    .line 8
    invoke-virtual {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-void

    .line 9
    :cond_0
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;->IPv4_DOMAIN_MARKER:[B

    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 10
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;->userId()Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/CharSequence;)I

    .line 11
    invoke-virtual {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;->dstAddr()Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/CharSequence;)I

    .line 13
    invoke-virtual {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-void
.end method

.method protected bridge synthetic encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;

    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;->encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method
