.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;
.super Ljava/lang/Object;
.source "WebSocketUtil.java"


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final MD5:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "Ljava/security/MessageDigest;",
            ">;"
        }
    .end annotation
.end field

.field private static final SHA1:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "Ljava/security/MessageDigest;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->MD5:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil$2;

    .line 10
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil$2;-><init>()V

    .line 13
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->SHA1:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static base64([B)Ljava/lang/String;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SuppressJava6Requirement;
        reason = "Guarded with java version check"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    invoke-static {}, Ljava/util/Base64;->getEncoder()Ljava/util/Base64$Encoder;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p0}, Ljava/util/Base64$Encoder;->encodeToString([B)Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->wrappedBuffer([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 21
    move-result-object p0

    .line 22
    :try_start_0
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/base64/Base64;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 25
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :try_start_1
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->UTF_8:Ljava/nio/charset/Charset;

    .line 28
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->toString(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 31
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    :try_start_2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 38
    return-object v1

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_0

    .line 41
    :catchall_1
    move-exception v1

    .line 42
    :try_start_3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 45
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 46
    :goto_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 49
    throw v0
.end method

.method static byteAtIndex(II)I
    .locals 0

    .prologue
    .line 1
    rsub-int/lit8 p1, p1, 0x3

    .line 3
    mul-int/lit8 p1, p1, 0x8

    .line 5
    shr-int/2addr p0, p1

    .line 6
    and-int/lit16 p0, p0, 0xff

    .line 8
    return p0
.end method

.method private static digest(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;[B)[B
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "Ljava/security/MessageDigest;",
            ">;[B)[B"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/security/MessageDigest;

    .line 7
    invoke-virtual {p0}, Ljava/security/MessageDigest;->reset()V

    .line 10
    invoke-virtual {p0, p1}, Ljava/security/MessageDigest;->digest([B)[B

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method static md5([B)[B
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->MD5:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 3
    invoke-static {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->digest(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;[B)[B

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method static randomBytes(I)[B
    .locals 1

    .prologue
    .line 1
    new-array p0, p0, [B

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->threadLocalRandom()Ljava/util/Random;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/Random;->nextBytes([B)V

    .line 10
    return-object p0
.end method

.method static randomNumber(II)I
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->threadLocalRandom()Ljava/util/Random;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Random;->nextDouble()D

    .line 8
    move-result-wide v0

    .line 9
    int-to-double v2, p0

    .line 10
    sub-int/2addr p1, p0

    .line 11
    int-to-double p0, p1

    .line 12
    mul-double/2addr v0, p0

    .line 13
    add-double/2addr v0, v2

    .line 14
    double-to-int p0, v0

    .line 15
    return p0
.end method

.method static sha1([B)[B
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->SHA1:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 3
    invoke-static {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->digest(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;[B)[B

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
