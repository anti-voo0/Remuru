.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;
.super Ljava/lang/Object;
.source "PreferredDirectByteBufAllocator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;


# instance fields
.field private allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public buffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public buffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public calculateNewCapacity(II)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->calculateNewCapacity(II)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public compositeBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->compositeDirectBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public compositeBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public compositeDirectBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->compositeDirectBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->compositeDirectBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public compositeHeapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->compositeHeapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public compositeHeapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->compositeHeapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public directBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public heapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->heapBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->heapBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public ioBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public ioBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public ioBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public isDirectBufferPooled()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->isDirectBufferPooled()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public updateAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 3
    return-void
.end method
