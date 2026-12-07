.class abstract Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;
.source "AbstractPooledDerivedByteBuf.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf;,
        Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

.field private final recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;",
            ">;"
        }
    .end annotation
.end field

.field private rootParent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;-><init>(I)V

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 7
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 9
    return-void
.end method


# virtual methods
.method public final alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public array()[B
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method protected final deallocate()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->recyclerHandle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 5
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;->unguardedRecycle(Ljava/lang/Object;)V

    .line 8
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 11
    return-void
.end method

.method final duplicate0()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->ensureAccessible()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V

    .line 13
    return-object v0
.end method

.method public hasArray()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasArray()Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public hasMemoryAddress()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasMemoryAddress()Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method final init(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;III)Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "III)TU;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->rootParent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 8
    :try_start_0
    invoke-virtual {p0, p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->maxCapacity(I)V

    .line 11
    invoke-virtual {p0, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->setIndex0(II)V

    .line 14
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;->resetRefCnt()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    return-object p0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    const/4 p3, 0x0

    .line 20
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->rootParent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 22
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 24
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 27
    throw p1
.end method

.method public final internalNioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffer(II)Ljava/nio/ByteBuffer;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public isContiguous()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isContiguous()Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final isDirect()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isDirect()Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public isReadOnly()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->isReadOnly()Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final nioBufferCount()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final order()Ljava/nio/ByteOrder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->order()Ljava/nio/ByteOrder;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method final parent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->parent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    return-void
.end method

.method public final retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex()I

    .line 8
    move-result v1

    .line 9
    sub-int/2addr v1, v0

    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->ensureAccessible()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf;

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, p0, v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;II)V

    .line 13
    return-object v0
.end method

.method public final unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->rootParent:Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    return-object v0
.end method

.method public bridge synthetic unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    return-object v0
.end method
