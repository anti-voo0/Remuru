.class Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;
.source "SimpleLeakAwareCompositeByteBuf.java"


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field final leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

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
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)V

    .line 4
    const-string p1, "leak"

    .line 6
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 14
    return-void
.end method

.method private closeLeak(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->close(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method private newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-virtual {p0, p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method protected newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    invoke-direct {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-object v0
.end method

.method public order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->order()Ljava/nio/ByteOrder;

    .line 4
    move-result-object v0

    .line 5
    if-ne v0, p1, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public release()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->release()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->closeLeak(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public release(I)Z
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->release(I)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 6
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->closeLeak(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedCompositeByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareCompositeByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object p1

    return-object p1
.end method
