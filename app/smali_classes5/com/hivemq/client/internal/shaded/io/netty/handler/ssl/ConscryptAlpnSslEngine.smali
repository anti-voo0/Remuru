.class abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;
.source "ConscryptAlpnSslEngine.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAdapter;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAllocatorAdapter;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ClientEngine;
    }
.end annotation


# static fields
.field private static final USE_BUFFER_ALLOCATOR:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.handler.ssl.conscrypt.useBufferAllocator"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;->USE_BUFFER_ALLOCATOR:Z

    .line 10
    return-void
.end method

.method private constructor <init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/net/ssl/SSLEngine;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;-><init>(Ljavax/net/ssl/SSLEngine;)V

    .line 3
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;->USE_BUFFER_ALLOCATOR:Z

    if-eqz v0, :cond_0

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAllocatorAdapter;

    invoke-direct {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAllocatorAdapter;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V

    invoke-static {p1, v0}, Lorg/conscrypt/Conscrypt;->setBufferAllocator(Ljavax/net/ssl/SSLEngine;Lorg/conscrypt/BufferAllocator;)V

    .line 5
    :cond_0
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    invoke-interface {p3, p2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-static {p1, p2}, Lorg/conscrypt/Conscrypt;->setApplicationProtocols(Ljavax/net/ssl/SSLEngine;[Ljava/lang/String;)V

    return-void
.end method

.method synthetic constructor <init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/util/List;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;-><init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/util/List;)V

    return-void
.end method

.method private calculateSpace(IIJ)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->getWrappedEngine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/conscrypt/Conscrypt;->maxSealOverhead(Ljavax/net/ssl/SSLEngine;)I

    .line 8
    move-result v0

    .line 9
    int-to-long v0, v0

    .line 10
    int-to-long v2, p2

    .line 11
    mul-long/2addr v0, v2

    .line 12
    int-to-long p1, p1

    .line 13
    add-long/2addr p1, v0

    .line 14
    invoke-static {p3, p4, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 17
    move-result-wide p1

    .line 18
    long-to-int p1, p1

    .line 19
    return p1
.end method

.method static newClientEngine(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ClientEngine;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ClientEngine;-><init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)V

    .line 6
    return-object v0
.end method

.method static newServerEngine(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;-><init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method final calculateOutNetBufSize(II)I
    .locals 2

    .prologue
    .line 1
    const-wide/32 v0, 0x7fffffff

    .line 4
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;->calculateSpace(IIJ)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method final calculateRequiredOutBufSpace(II)I
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lorg/conscrypt/Conscrypt;->maxEncryptedPacketLength()I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;->calculateSpace(IIJ)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method final unwrap([Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljavax/net/ssl/SSLEngineResult;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->getWrappedEngine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1, p2}, Lorg/conscrypt/Conscrypt;->unwrap(Ljavax/net/ssl/SSLEngine;[Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljavax/net/ssl/SSLEngineResult;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
