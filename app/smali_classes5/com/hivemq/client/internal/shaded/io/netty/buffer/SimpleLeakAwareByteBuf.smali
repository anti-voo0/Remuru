.class Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;
.source "SimpleLeakAwareByteBuf.java"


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

.field private final trackedByteBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 2
    const-string p1, "trackedByteBuf"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->trackedByteBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    const-string p1, "leak"

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0, p1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-void
.end method

.method private closeLeak()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->trackedByteBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 5
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->close(Ljava/lang/Object;)Z

    .line 8
    return-void
.end method

.method private newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object p1

    return-object p1
.end method

.method private newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->trackedByteBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method private static unwrapSwapped(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p0

    .line 9
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;

    .line 11
    if-nez v0, :cond_0

    .line 13
    :cond_1
    return-object p0
.end method

.method private unwrappedDerived(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->unwrapSwapped(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;

    .line 11
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractPooledDerivedByteBuf;->parent(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 14
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->leakDetector:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    .line 16
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->trackForcibly(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method


# virtual methods
.method public asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->order()Ljava/nio/ByteOrder;

    .line 4
    move-result-object v0

    .line 5
    if-ne v0, p1, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->unwrappedDerived(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public release()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->release()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->closeLeak()V

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public release(I)Z
    .locals 0

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->release(I)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->closeLeak()V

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
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->unwrappedDerived(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->unwrappedDerived(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->unwrappedDerived(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->newSharedLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method
