.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDuplicatedByteBuf;
.source "AbstractPooledDerivedByteBuf.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "PooledNonRetainedDuplicateByteBuf"
.end annotation


# instance fields
.field private final referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDuplicatedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    return-void
.end method


# virtual methods
.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->ensureAccessible()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;

    .line 6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    invoke-direct {v0, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;)V

    .line 11
    return-object v0
.end method

.method isAccessible0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isAccessible()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method refCnt0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->refCnt()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method release0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    move-result v0

    return v0
.end method

.method release0(I)Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release(I)Z

    move-result p1

    return p1
.end method

.method retain0()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method retain0(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDuplicatedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->writerIndex()I

    .line 12
    move-result v2

    .line 13
    invoke-static {v0, p0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDuplicatedByteBuf;->newInstance(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledDuplicatedByteBuf;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readerIndex()I

    move-result v0

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DuplicatedByteBuf;->capacity()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDuplicatedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    move-result-object v0

    invoke-static {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;->newInstance(Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledSlicedByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->checkIndex(II)V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf;

    .line 6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDuplicatedByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;

    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v0, v1, v2, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;II)V

    .line 15
    return-object v0
.end method

.method touch0()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method touch0(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf;->referenceCountDelegate:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method
