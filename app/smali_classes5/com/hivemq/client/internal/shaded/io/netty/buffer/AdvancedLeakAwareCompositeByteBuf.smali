.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;
.source "AdvancedLeakAwareCompositeByteBuf.java"


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    return-void
.end method


# virtual methods
.method public addComponent(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponent(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public addComponent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public addComponent(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponent(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public addComponent(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponent(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public addComponents(ILjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Iterable<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;"
        }
    .end annotation

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponents(ILjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public varargs addComponents(I[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponents(I[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public addComponents(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;"
        }
    .end annotation

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponents(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public addComponents(ZLjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/Iterable<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;"
        }
    .end annotation

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 12
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponents(ZLjava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public varargs addComponents(Z[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 10
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponents(Z[Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public varargs addComponents([Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addComponents([Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public addFlattenedComponents(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->addFlattenedComponents(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public bytesBefore(B)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->bytesBefore(B)I

    move-result p1

    return p1
.end method

.method public bytesBefore(IB)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->bytesBefore(IB)I

    move-result p1

    return p1
.end method

.method public bytesBefore(IIB)I
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->bytesBefore(IIB)I

    move-result p1

    return p1
.end method

.method public bridge synthetic capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public consolidate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->consolidate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public consolidate(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->consolidate(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public decompose(II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->decompose(II)Ljava/util/List;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public discardReadComponents()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->discardReadComponents()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public bridge synthetic discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public ensureWritable(IZ)I
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 5
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->ensureWritable(IZ)I

    move-result p1

    return p1
.end method

.method public bridge synthetic ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByte(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->forEachByte(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByteDesc(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->forEachByteDesc(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public getBoolean(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBoolean(I)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getByte(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getByte(I)B

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getBytes(ILjava/nio/channels/FileChannel;JI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 24
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 25
    invoke-super/range {p0 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILjava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public getBytes(ILjava/nio/channels/GatheringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 22
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 23
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILjava/nio/channels/GatheringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 9
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 11
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 13
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 20
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 21
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 19
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 15
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 17
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getChar(I)C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getChar(I)C

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getCharSequence(IILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getCharSequence(IILjava/nio/charset/Charset;)Ljava/lang/CharSequence;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public getDouble(I)D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getDouble(I)D

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getFloat(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getFloat(I)F

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getInt(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getInt(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getIntLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getLong(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getLongLE(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getMedium(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getMediumLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getShort(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getShort(I)S

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getShortLE(I)S

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedByte(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getUnsignedByte(I)S

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedInt(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getUnsignedInt(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getUnsignedIntLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getUnsignedIntLE(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getUnsignedMedium(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getUnsignedMediumLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedShort(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getUnsignedShort(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedShortLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->getUnsignedShortLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public indexOf(IIB)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->indexOf(IIB)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public internalNioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public isReadOnly()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->isReadOnly()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method protected newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;

    invoke-direct {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-object v0
.end method

.method protected bridge synthetic newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public nioBuffer()Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->nioBuffer()Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public nioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->nioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public nioBufferCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->nioBufferCount()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public nioBuffers()[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->nioBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public nioBuffers(II)[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->nioBuffers(II)[Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readBoolean()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBoolean()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readByte()B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readByte()B

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readBytes(Ljava/nio/channels/FileChannel;JI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 26
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 27
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Ljava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public readBytes(Ljava/nio/channels/GatheringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 24
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 25
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Ljava/nio/channels/GatheringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 9
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 11
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 13
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 15
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 22
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 23
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 20
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 21
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 17
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 19
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readChar()C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readChar()C

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readCharSequence(ILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readCharSequence(ILjava/nio/charset/Charset;)Ljava/lang/CharSequence;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readDouble()D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readDouble()D

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readFloat()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readFloat()F

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readInt()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readInt()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readIntLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readIntLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readLong()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readLong()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readLongLE()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readLongLE()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readMedium()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readMedium()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readMediumLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readMediumLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readShort()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readShort()S

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readShortLE()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readShortLE()S

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readUnsignedByte()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readUnsignedByte()S

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedInt()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readUnsignedInt()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readUnsignedIntLE()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readUnsignedIntLE()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readUnsignedMedium()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readUnsignedMedium()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedMediumLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readUnsignedMediumLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedShort()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readUnsignedShort()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedShortLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readUnsignedShortLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public release()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->release()Z

    move-result v0

    return v0
.end method

.method public release(I)Z
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->release(I)Z

    move-result p1

    return p1
.end method

.method public removeComponent(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->removeComponent(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public removeComponents(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->removeComponents(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILjava/io/InputStream;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 19
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 20
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILjava/io/InputStream;I)I

    move-result p1

    return p1
.end method

.method public setBytes(ILjava/nio/channels/FileChannel;JI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 23
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 24
    invoke-super/range {p0 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILjava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 21
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 22
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 10
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 12
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 18
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 14
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 16
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public bridge synthetic setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public toString(IILjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->toString(IILjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->toString(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record(Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Ljava/io/InputStream;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 19
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 20
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Ljava/io/InputStream;I)I

    move-result p1

    return p1
.end method

.method public writeBytes(Ljava/nio/channels/FileChannel;JI)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 23
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 24
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Ljava/nio/channels/FileChannel;JI)I

    move-result p1

    return p1
.end method

.method public writeBytes(Ljava/nio/channels/ScatteringByteChannel;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 21
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 22
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Ljava/nio/channels/ScatteringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 10
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 12
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 18
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 14
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 16
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public bridge synthetic writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeMediumLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeMediumLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeShortLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeShortLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareCompositeByteBuf;->writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    move-result-object p1

    return-object p1
.end method
