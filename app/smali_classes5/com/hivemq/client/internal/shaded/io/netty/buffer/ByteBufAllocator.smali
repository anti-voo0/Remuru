.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
.super Ljava/lang/Object;
.source "ByteBufAllocator.java"


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->DEFAULT_ALLOCATOR:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 3
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 5
    return-void
.end method


# virtual methods
.method public abstract buffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract buffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract calculateNewCapacity(II)I
.end method

.method public abstract compositeBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end method

.method public abstract compositeBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end method

.method public abstract compositeDirectBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end method

.method public abstract compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end method

.method public abstract compositeHeapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end method

.method public abstract compositeHeapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end method

.method public abstract directBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract heapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract ioBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract ioBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract ioBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method public abstract isDirectBufferPooled()Z
.end method
