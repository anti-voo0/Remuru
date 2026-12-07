.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;
.source "DomainDatagramSocketAddress.java"


# static fields
.field private static final serialVersionUID:J = -0x523c6e79b616af1fL


# instance fields
.field private final localAddress:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;

.field private final receivedAmount:I


# direct methods
.method public constructor <init>([BILcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->UTF_8:Ljava/nio/charset/Charset;

    .line 5
    invoke-direct {v0, p1, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 8
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketAddress;-><init>(Ljava/lang/String;)V

    .line 11
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;->localAddress:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;

    .line 13
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;->receivedAmount:I

    .line 15
    return-void
.end method


# virtual methods
.method public localAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;->localAddress:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;

    .line 3
    return-object v0
.end method

.method public receivedAmount()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainDatagramSocketAddress;->receivedAmount:I

    .line 3
    return v0
.end method
