.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$SlowByteBufChecksum;
.source "ByteBufChecksum.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "ReflectiveByteBufChecksum"
.end annotation


# instance fields
.field private final method:Ljava/lang/reflect/Method;


# direct methods
.method constructor <init>(Ljava/util/zip/Checksum;Ljava/lang/reflect/Method;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$SlowByteBufChecksum;-><init>(Ljava/util/zip/Checksum;)V

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;->method:Ljava/lang/reflect/Method;

    .line 6
    return-void
.end method


# virtual methods
.method public update(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)V
    .locals 2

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
    invoke-virtual {p0, v0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$SlowByteBufChecksum;->update([BII)V

    .line 19
    return-void

    .line 20
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$ReflectiveByteBufChecksum;->method:Ljava/lang/reflect/Method;

    .line 22
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$SlowByteBufChecksum;->checksum:Ljava/util/zip/Checksum;

    .line 24
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/CompressionUtil;->safeNioBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;

    .line 27
    move-result-object p1

    .line 28
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, v1, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    return-void

    .line 36
    :catchall_0
    new-instance p1, Ljava/lang/Error;

    .line 38
    invoke-direct {p1}, Ljava/lang/Error;-><init>()V

    .line 41
    throw p1
.end method
