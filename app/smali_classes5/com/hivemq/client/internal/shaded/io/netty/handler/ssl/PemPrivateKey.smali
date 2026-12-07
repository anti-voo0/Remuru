.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;
.source "PemPrivateKey.java"

# interfaces
.implements Ljava/security/PrivateKey;
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;


# static fields
.field private static final BEGIN_PRIVATE_KEY:[B

.field private static final END_PRIVATE_KEY:[B

.field private static final PKCS8_FORMAT:Ljava/lang/String;

.field private static final serialVersionUID:J = 0x6eb79c9d9ba22f38L


# instance fields
.field private final content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "PKCS#8"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->PKCS8_FORMAT:Ljava/lang/String;

    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    .line 3
    const-string v1, "-----BEGIN PRIVATE KEY-----\n"

    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    move-result-object v1

    .line 9
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->BEGIN_PRIVATE_KEY:[B

    .line 11
    const-string v1, "\n-----END PRIVATE KEY-----\n"

    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->END_PRIVATE_KEY:[B

    .line 19
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;-><init>()V

    .line 4
    const-string v0, "content"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    return-void
.end method

.method static toPEM(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;ZLjava/security/PrivateKey;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;

    if-eqz v0, :cond_0

    .line 2
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;

    move-result-object p0

    return-object p0

    .line 3
    :cond_0
    invoke-interface {p2}, Ljava/security/Key;->getEncoded()[B

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    invoke-static {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->toPEM(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Z[B)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;

    move-result-object p0

    return-object p0

    .line 5
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string p2, " does not support encoding"

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static toPEM(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Z[B)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 5

    .prologue
    .line 6
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->wrappedBuffer([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p2

    .line 7
    :try_start_0
    invoke-static {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->toBase64(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    :try_start_1
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->BEGIN_PRIVATE_KEY:[B

    array-length v2, v1

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v3

    add-int/2addr v2, v3

    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->END_PRIVATE_KEY:[B

    array-length v4, v3

    add-int/2addr v2, v4

    if-eqz p1, :cond_0

    .line 9
    invoke-interface {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-interface {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :goto_0
    :try_start_2
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    invoke-virtual {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 13
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 14
    :try_start_3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->zerooutAndRelease(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 15
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->zerooutAndRelease(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-object p1

    :catchall_1
    move-exception p0

    goto :goto_2

    :catchall_2
    move-exception p1

    .line 16
    :try_start_4
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->zerooutAndRelease(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 17
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 18
    :goto_1
    :try_start_5
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->zerooutAndRelease(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 19
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 20
    :goto_2
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->zerooutAndRelease(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 21
    throw p0
.end method

.method public static valueOf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-object v0
.end method

.method public static valueOf([B)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->wrappedBuffer([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p0

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->valueOf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;

    .line 12
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;-><init>(I)V

    .line 15
    throw v1
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method protected deallocate()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->zerooutAndRelease(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 6
    return-void
.end method

.method public destroy()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->release(I)Z

    .line 8
    return-void
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public getAlgorithm()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method public getEncoded()[B
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method public getFormat()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "PKCS#8"

    .line 3
    return-object v0
.end method

.method public isDestroyed()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public isSensitive()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-object v0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    return-object v0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;
    .locals 1

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemPrivateKey;

    move-result-object p1

    return-object p1
.end method
