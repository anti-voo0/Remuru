.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$SubPageMemoryRegionCache;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache;
.source "PoolThreadCache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "SubPageMemoryRegionCache"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache<",
        "TT;>;"
    }
.end annotation


# direct methods
.method constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->Small:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$MemoryRegionCache;-><init>(ILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;)V

    .line 6
    return-void
.end method


# virtual methods
.method protected initBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;Ljava/nio/ByteBuffer;JLcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;ILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk<",
            "TT;>;",
            "Ljava/nio/ByteBuffer;",
            "J",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf<",
            "TT;>;I",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-wide v0, p3

    .line 2
    move-object p3, p2

    .line 3
    move-object p2, p5

    .line 4
    move-wide p4, v0

    .line 5
    invoke-virtual/range {p1 .. p7}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolChunk;->initBufWithSubpage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBuf;Ljava/nio/ByteBuffer;JILcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V

    .line 8
    return-void
.end method
