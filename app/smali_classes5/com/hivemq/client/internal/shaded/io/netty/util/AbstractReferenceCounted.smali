.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;
.super Ljava/lang/Object;
.source "AbstractReferenceCounted.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;


# static fields
.field private static final AIF_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;",
            ">;"
        }
    .end annotation
.end field

.field private static final REFCNT_FIELD_OFFSET:J

.field private static final updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private volatile refCnt:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const-string v0, "refCnt"

    .line 3
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;

    .line 5
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->getUnsafeOffset(Ljava/lang/Class;Ljava/lang/String;)J

    .line 8
    move-result-wide v2

    .line 9
    sput-wide v2, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->REFCNT_FIELD_OFFSET:J

    .line 11
    invoke-static {v1, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->AIF_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 17
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted$1;

    .line 19
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted$1;-><init>()V

    .line 22
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    .line 24
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->initialValue()I

    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt:I

    .line 12
    return-void
.end method

.method static synthetic access$000()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->AIF_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 3
    return-object v0
.end method

.method static synthetic access$100()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->REFCNT_FIELD_OFFSET:J

    .line 3
    return-wide v0
.end method

.method private handleRelease(Z)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->deallocate()V

    .line 6
    :cond_0
    return p1
.end method


# virtual methods
.method protected abstract deallocate()V
.end method

.method public refCnt()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    .line 3
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->refCnt(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public release()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->release(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;)Z

    move-result v0

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->handleRelease(Z)Z

    move-result v0

    return v0
.end method

.method public release(I)Z
    .locals 1

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->release(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;I)Z

    move-result p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->handleRelease(Z)Z

    move-result p1

    return p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->retain(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    move-result-object v0

    return-object v0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->retain(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    move-result-object p1

    return-object p1
.end method

.method protected final setRefCnt(I)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->updater:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;

    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ReferenceCountUpdater;->setRefCnt(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;I)V

    .line 6
    return-void
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method
