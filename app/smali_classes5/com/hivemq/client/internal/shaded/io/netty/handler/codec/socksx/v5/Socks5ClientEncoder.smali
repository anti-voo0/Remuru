.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder;
.source "Socks5ClientEncoder.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler$Sharable;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5Message;",
        ">;"
    }
.end annotation


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;


# instance fields
.field private final addressEncoder:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;

    .line 8
    return-void
.end method

.method protected constructor <init>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder;-><init>()V

    .line 3
    const-string v0, "addressEncoder"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->addressEncoder:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;

    return-void
.end method

.method private static encodeAuthMethodRequest(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksMessage;->version()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;->authMethods()Ljava/util/List;

    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    instance-of v1, p0, Ljava/util/RandomAccess;

    .line 25
    if-eqz v1, :cond_0

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    if-ge v1, v0, :cond_1

    .line 30
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 36
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->byteValue()B

    .line 39
    move-result v2

    .line 40
    invoke-virtual {p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    move-result-object p0

    .line 50
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 56
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 62
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->byteValue()B

    .line 65
    move-result v0

    .line 66
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    return-void
.end method

.method private encodeCommandRequest(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksMessage;->version()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;->type()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandType;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandType;->byteValue()B

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 27
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;->dstAddrType()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->byteValue()B

    .line 34
    move-result v1

    .line 35
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 38
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->addressEncoder:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;

    .line 40
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;->dstAddr()Ljava/lang/String;

    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v1, v0, v2, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;->encodeAddress(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 47
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;->dstPort()I

    .line 50
    move-result p1

    .line 51
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->writeShortBE(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 54
    return-void
.end method

.method private static encodePasswordAuthRequest(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 5
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthRequest;->username()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/CharSequence;)I

    .line 19
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthRequest;->password()Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 30
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->writeAscii(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/CharSequence;)I

    .line 33
    return-void
.end method


# virtual methods
.method protected final addressEncoder()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->addressEncoder:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;

    .line 3
    return-object v0
.end method

.method protected encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5Message;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

    if-eqz p1, :cond_0

    .line 3
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

    invoke-static {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->encodeAuthMethodRequest(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void

    .line 4
    :cond_0
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthRequest;

    if-eqz p1, :cond_1

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthRequest;

    invoke-static {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->encodePasswordAuthRequest(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void

    .line 6
    :cond_1
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;

    if-eqz p1, :cond_2

    .line 7
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;

    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->encodeCommandRequest(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void

    .line 8
    :cond_2
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "unsupported message type: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;-><init>(Ljava/lang/String;)V

    throw p1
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
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5Message;

    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5Message;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method
