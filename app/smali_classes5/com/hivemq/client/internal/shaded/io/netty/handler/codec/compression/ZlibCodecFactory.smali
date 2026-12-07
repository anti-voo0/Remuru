.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;
.super Ljava/lang/Object;
.source "ZlibCodecFactory.java"


# static fields
.field private static final DEFAULT_JDK_MEM_LEVEL:I = 0x8

.field private static final DEFAULT_JDK_WINDOW_SIZE:I = 0xf

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

.field private static final noJdkZlibDecoder:Z

.field private static final noJdkZlibEncoder:Z

.field private static final supportsWindowSizeAndMemLevel:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x7

    .line 16
    if-ge v1, v4, :cond_0

    .line 18
    move v1, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v1, v3

    .line 21
    :goto_0
    const-string v5, "com.hivemq.client.internal.shaded.io.netty.noJdkZlibDecoder"

    .line 23
    invoke-static {v5, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 26
    move-result v1

    .line 27
    sput-boolean v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibDecoder:Z

    .line 29
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    move-result-object v5

    .line 33
    const-string v6, "-Dio.netty.noJdkZlibDecoder: {}"

    .line 35
    invoke-interface {v0, v6, v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 38
    const-string v5, "com.hivemq.client.internal.shaded.io.netty.noJdkZlibEncoder"

    .line 40
    invoke-static {v5, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 43
    move-result v5

    .line 44
    sput-boolean v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    .line 46
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    move-result-object v5

    .line 50
    const-string v6, "-Dio.netty.noJdkZlibEncoder: {}"

    .line 52
    invoke-interface {v0, v6, v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 55
    if-nez v1, :cond_2

    .line 57
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 60
    move-result v0

    .line 61
    if-lt v0, v4, :cond_1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move v2, v3

    .line 65
    :cond_2
    :goto_1
    sput-boolean v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->supportsWindowSizeAndMemLevel:Z

    .line 67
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

.method public static isSupportingWindowSizeAndMemLevel()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->supportsWindowSizeAndMemLevel:Z

    .line 3
    return v0
.end method

.method public static newZlibDecoder()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibDecoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibDecoder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibDecoder;-><init>(Z)V

    return-object v0

    .line 3
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibDecoder;

    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibDecoder;-><init>()V

    return-object v0
.end method

.method public static newZlibDecoder(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;
    .locals 2

    .prologue
    .line 4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibDecoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibDecoder;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibDecoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;Z)V

    return-object v0

    .line 6
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibDecoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibDecoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;)V

    return-object v0
.end method

.method public static newZlibDecoder([B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibDecoder;
    .locals 2

    .prologue
    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibDecoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibDecoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibDecoder;-><init>([B)V

    return-object v0

    .line 9
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibDecoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibDecoder;-><init>([B)V

    return-object v0
.end method

.method public static newZlibEncoder(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;-><init>(I)V

    return-object v0

    .line 3
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;-><init>(I)V

    return-object v0
.end method

.method public static newZlibEncoder(III[B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
    .locals 2

    .prologue
    .line 19
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    if-nez v0, :cond_1

    const/16 v0, 0xf

    if-ne p1, v0, :cond_1

    const/16 v0, 0x8

    if-eq p2, v0, :cond_0

    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    invoke-direct {p1, p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;-><init>(I[B)V

    return-object p1

    .line 21
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;-><init>(III[B)V

    return-object v0
.end method

.method public static newZlibEncoder(I[B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
    .locals 2

    .prologue
    .line 16
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;-><init>(I[B)V

    return-object v0

    .line 18
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;-><init>(I[B)V

    return-object v0
.end method

.method public static newZlibEncoder(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
    .locals 2

    .prologue
    .line 4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;)V

    return-object v0

    .line 6
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;)V

    return-object v0
.end method

.method public static newZlibEncoder(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
    .locals 2

    .prologue
    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;I)V

    return-object v0

    .line 9
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;I)V

    return-object v0
.end method

.method public static newZlibEncoder(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;III)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
    .locals 2

    .prologue
    .line 10
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    if-nez v0, :cond_1

    const/16 v0, 0xf

    if-ne p2, v0, :cond_1

    const/16 v0, 0x8

    if-eq p3, v0, :cond_0

    goto :goto_0

    .line 11
    :cond_0
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    invoke-direct {p2, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;I)V

    return-object p2

    .line 12
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;III)V

    return-object v0
.end method

.method public static newZlibEncoder([B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
    .locals 2

    .prologue
    .line 13
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_1

    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibCodecFactory;->noJdkZlibEncoder:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JdkZlibEncoder;-><init>([B)V

    return-object v0

    .line 15
    :cond_1
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/JZlibEncoder;-><init>([B)V

    return-object v0
.end method
