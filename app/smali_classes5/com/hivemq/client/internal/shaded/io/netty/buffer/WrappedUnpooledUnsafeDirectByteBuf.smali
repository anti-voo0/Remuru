.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedUnpooledUnsafeDirectByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeDirectByteBuf;
.source "WrappedUnpooledUnsafeDirectByteBuf.java"


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;JIZ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->directBuffer(JI)Ljava/nio/ByteBuffer;

    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p1, p2, p4, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeDirectByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/nio/ByteBuffer;IZ)V

    .line 8
    return-void
.end method


# virtual methods
.method protected freeDirect(Ljava/nio/ByteBuffer;)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeDirectByteBuf;->memoryAddress:J

    .line 3
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->freeMemory(J)V

    .line 6
    return-void
.end method
