.class abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;
.super Ljava/lang/Object;
.source "ByteBufChecksum.java"

# interfaces
.implements Ljava/util/zip/Checksum;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$SlowByteBufChecksum;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;
    }
.end annotation


# static fields
.field private static final ADLER32_UPDATE_METHOD:Ljava/lang/reflect/Method;

.field private static final CRC32_UPDATE_METHOD:Ljava/lang/reflect/Method;


# instance fields
.field private final updateProcessor:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/util/zip/Adler32;

    .line 3
    invoke-direct {v0}, Ljava/util/zip/Adler32;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->updateByteBuffer(Ljava/util/zip/Checksum;)Ljava/lang/reflect/Method;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->ADLER32_UPDATE_METHOD:Ljava/lang/reflect/Method;

    .line 12
    new-instance v0, Ljava/util/zip/CRC32;

    .line 14
    invoke-direct {v0}, Ljava/util/zip/CRC32;-><init>()V

    .line 17
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->updateByteBuffer(Ljava/util/zip/Checksum;)Ljava/lang/reflect/Method;

    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->CRC32_UPDATE_METHOD:Ljava/lang/reflect/Method;

    .line 23
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$1;

    .line 6
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;)V

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->updateProcessor:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 11
    return-void
.end method

.method private static updateByteBuffer(Ljava/util/zip/Checksum;)Ljava/lang/reflect/Method;
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 7
    const/4 v2, 0x0

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    move-result-object v0

    .line 14
    const-string v1, "update"

    .line 16
    const-class v3, Ljava/nio/ByteBuffer;

    .line 18
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 30
    move-result-object v1

    .line 31
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    return-object v0

    .line 39
    :catchall_0
    :cond_0
    return-object v2
.end method

.method static wrapChecksum(Ljava/util/zip/Checksum;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;
    .locals 2

    .prologue
    .line 1
    const-string v0, "checksum"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;

    .line 12
    return-object p0

    .line 13
    :cond_0
    instance-of v0, p0, Ljava/util/zip/Adler32;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->ADLER32_UPDATE_METHOD:Ljava/lang/reflect/Method;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;

    .line 23
    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;-><init>(Ljava/util/zip/Checksum;Ljava/lang/reflect/Method;)V

    .line 26
    return-object v1

    .line 27
    :cond_1
    instance-of v0, p0, Ljava/util/zip/CRC32;

    .line 29
    if-eqz v0, :cond_2

    .line 31
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->CRC32_UPDATE_METHOD:Ljava/lang/reflect/Method;

    .line 33
    if-eqz v0, :cond_2

    .line 35
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;

    .line 37
    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;-><init>(Ljava/util/zip/Checksum;Ljava/lang/reflect/Method;)V

    .line 40
    return-object v1

    .line 41
    :cond_2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$SlowByteBufChecksum;

    .line 43
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$SlowByteBufChecksum;-><init>(Ljava/util/zip/Checksum;)V

    .line 46
    return-object v0
.end method


# virtual methods
.method public update(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasArray()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->arrayOffset()I

    .line 14
    move-result p1

    .line 15
    add-int/2addr p1, p2

    .line 16
    invoke-interface {p0, v0, p1, p3}, Ljava/util/zip/Checksum;->update([BII)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;->updateProcessor:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 22
    invoke-virtual {p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    .line 25
    return-void
.end method
