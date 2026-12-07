.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder$1;
.super Ljava/lang/Object;
.source "Socks5AddressEncoder.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public encodeAddress(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->byteValue()B

    .line 4
    move-result v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->IPv4:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 7
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->byteValue()B

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    if-eqz p2, :cond_0

    .line 16
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->createByteArrayFromIpAddressString(Ljava/lang/String;)[B

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 27
    return-void

    .line 28
    :cond_1
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->DOMAIN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 30
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->byteValue()B

    .line 33
    move-result v1

    .line 34
    if-ne v0, v1, :cond_3

    .line 36
    if-eqz p2, :cond_2

    .line 38
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 41
    move-result p1

    .line 42
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 45
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    .line 47
    invoke-virtual {p3, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {p3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 54
    return-void

    .line 55
    :cond_3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->IPv6:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 57
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->byteValue()B

    .line 60
    move-result v1

    .line 61
    if-ne v0, v1, :cond_5

    .line 63
    if-eqz p2, :cond_4

    .line 65
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->createByteArrayFromIpAddressString(Ljava/lang/String;)[B

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 72
    return-void

    .line 73
    :cond_4
    const-wide/16 p1, 0x0

    .line 75
    invoke-virtual {p3, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 78
    invoke-virtual {p3, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 81
    return-void

    .line 82
    :cond_5
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;

    .line 84
    new-instance p3, Ljava/lang/StringBuilder;

    .line 86
    const-string v0, "unsupported addrType: "

    .line 88
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->byteValue()B

    .line 94
    move-result p1

    .line 95
    and-int/lit16 p1, p1, 0xff

    .line 97
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    move-result-object p1

    .line 104
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;-><init>(Ljava/lang/String;)V

    .line 107
    throw p2
.end method
