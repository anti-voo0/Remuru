.class final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
.source "SslHandler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4008
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V
    .locals 6

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;-><init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$1;)V

    .line 10
    return-void
.end method


# virtual methods
.method allocateWrapBuffer(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 7
    invoke-virtual {p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->calculateOutNetBufSize(II)I

    .line 10
    move-result p1

    .line 11
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method calculatePendingData(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->sslPending()I

    .line 10
    move-result p1

    .line 11
    if-lez p1, :cond_0

    .line 13
    return p1

    .line 14
    :cond_0
    return p2
.end method

.method calculateRequiredOutBufSpace(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 7
    invoke-virtual {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->calculateMaxLengthForWrap(II)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method jdkCompatibilityMode(Ljavax/net/ssl/SSLEngine;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 3
    iget-boolean p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->jdkCompatibilityMode:Z

    .line 5
    return p1
.end method

.method unwrap(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-le v0, v2, :cond_0

    .line 12
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)[Ljava/nio/ByteBuffer;

    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writableBytes()I

    .line 27
    move-result v5

    .line 28
    invoke-static {p4, v1, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;

    .line 31
    move-result-object v5

    .line 32
    aput-object v5, v4, v3

    .line 34
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 37
    move-result v4

    .line 38
    invoke-virtual {p2, v4, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffers(II)[Ljava/nio/ByteBuffer;

    .line 41
    move-result-object p2

    .line 42
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)[Ljava/nio/ByteBuffer;

    .line 45
    move-result-object p3

    .line 46
    invoke-virtual {v0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->unwrap([Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljavax/net/ssl/SSLEngineResult;

    .line 49
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)[Ljava/nio/ByteBuffer;

    .line 53
    move-result-object p1

    .line 54
    aput-object v2, p1, v3

    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p2

    .line 58
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)[Ljava/nio/ByteBuffer;

    .line 61
    move-result-object p1

    .line 62
    aput-object v2, p1, v3

    .line 64
    throw p2

    .line 65
    :cond_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 72
    move-result v0

    .line 73
    invoke-static {p2, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;

    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writableBytes()I

    .line 80
    move-result p3

    .line 81
    invoke-static {p4, v1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;

    .line 84
    move-result-object p3

    .line 85
    invoke-virtual {p1, p2, p3}, Ljavax/net/ssl/SSLEngine;->unwrap(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)Ljavax/net/ssl/SSLEngineResult;

    .line 88
    move-result-object p2

    .line 89
    :goto_0
    invoke-virtual {p2}, Ljavax/net/ssl/SSLEngineResult;->bytesProduced()I

    .line 92
    move-result p1

    .line 93
    add-int/2addr p1, v1

    .line 94
    invoke-virtual {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 97
    return-object p2
.end method
