.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;
.source "AdvancedLeakAwareByteBuf.java"


# static fields
.field private static final ACQUIRE_AND_RELEASE_ONLY:Z

.field private static final PROP_ACQUIRE_AND_RELEASE_ONLY:Ljava/lang/String;

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.leakDetection.acquireAndReleaseOnly"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->PROP_ACQUIRE_AND_RELEASE_ONLY:Ljava/lang/String;

    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "com.hivemq.client.internal.shaded.io.netty.leakDetection.acquireAndReleaseOnly"

    .line 12
    invoke-static {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 15
    move-result v2

    .line 16
    sput-boolean v2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->ACQUIRE_AND_RELEASE_ONLY:Z

    .line 18
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 24
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    move-result-object v2

    .line 28
    const-string v4, "-D{}: {}"

    .line 30
    invoke-interface {v1, v4, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    :cond_0
    const-string v1, "touch"

    .line 35
    const-string v2, "recordLeakNonRefCountingOperation"

    .line 37
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->addExclusions(Ljava/lang/Class;[Ljava/lang/String;)V

    .line 44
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
    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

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
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    return-void
.end method

.method static recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->ACQUIRE_AND_RELEASE_ONLY:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 8
    :cond_0
    return-void
.end method


# virtual methods
.method public asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public bytesBefore(B)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->bytesBefore(B)I

    move-result p1

    return p1
.end method

.method public bytesBefore(IB)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->bytesBefore(IB)I

    move-result p1

    return p1
.end method

.method public bytesBefore(IIB)I
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->bytesBefore(IIB)I

    move-result p1

    return p1
.end method

.method public capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->capacity(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->copy(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->discardReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->discardSomeReadBytes()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public ensureWritable(IZ)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->ensureWritable(IZ)I

    move-result p1

    return p1
.end method

.method public ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByte(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->forEachByte(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->forEachByteDesc(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public forEachByteDesc(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->forEachByteDesc(Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    move-result p1

    return p1
.end method

.method public getBoolean(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBoolean(I)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getByte(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getByte(I)B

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
    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 18
    invoke-super/range {p0 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(ILjava/nio/channels/FileChannel;JI)I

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
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 16
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(ILjava/nio/channels/GatheringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 14
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(ILjava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 12
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 10
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public getChar(I)C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getChar(I)C

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getCharSequence(IILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getCharSequence(IILjava/nio/charset/Charset;)Ljava/lang/CharSequence;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public getDouble(I)D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getDouble(I)D

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getFloat(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getFloat(I)F

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getInt(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getInt(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getIntLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getIntLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getLong(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getLongLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getLongLE(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getMedium(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getMediumLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getShort(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getShort(I)S

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getShortLE(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getShortLE(I)S

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedByte(I)S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getUnsignedByte(I)S

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedInt(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getUnsignedInt(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getUnsignedIntLE(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getUnsignedIntLE(I)J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public getUnsignedMedium(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getUnsignedMedium(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedMediumLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getUnsignedMediumLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedShort(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getUnsignedShort(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public getUnsignedShortLE(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->getUnsignedShortLE(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public indexOf(IIB)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->indexOf(IIB)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public internalNioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->newLeakAwareByteBuf(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public nioBuffer()Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->nioBuffer()Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public nioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->nioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public nioBufferCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->nioBufferCount()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public nioBuffers()[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->nioBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public nioBuffers(II)[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->nioBuffers(II)[Ljava/nio/ByteBuffer;

    move-result-object p1

    return-object p1
.end method

.method public order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readBoolean()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBoolean()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readByte()B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readByte()B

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
    .line 19
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 20
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(Ljava/nio/channels/FileChannel;JI)I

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
    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 18
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(Ljava/nio/channels/GatheringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 16
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(Ljava/io/OutputStream;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 14
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 10
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 12
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public readChar()C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readChar()C

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readCharSequence(ILjava/nio/charset/Charset;)Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readCharSequence(ILjava/nio/charset/Charset;)Ljava/lang/CharSequence;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readDouble()D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readDouble()D

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readFloat()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readFloat()F

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readInt()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readInt()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readIntLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readIntLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readLong()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readLong()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readLongLE()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readLongLE()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readMedium()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readMedium()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readMediumLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readMediumLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readShort()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readShort()S

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readShortLE()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readShortLE()S

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public readUnsignedByte()S
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readUnsignedByte()S

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedInt()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readUnsignedInt()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readUnsignedIntLE()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readUnsignedIntLE()J

    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public readUnsignedMedium()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readUnsignedMedium()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedMediumLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readUnsignedMediumLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedShort()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readUnsignedShort()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public readUnsignedShortLE()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->readUnsignedShortLE()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public release()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->release()Z

    move-result v0

    return v0
.end method

.method public release(I)Z
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->release(I)Z

    move-result p1

    return p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 4
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBoolean(IZ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setByte(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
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
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 14
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(ILjava/io/InputStream;I)I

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
    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 18
    invoke-super/range {p0 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(ILjava/nio/channels/FileChannel;JI)I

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
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 16
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(ILjava/nio/channels/ScatteringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 12
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(ILjava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(I[B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 10
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setBytes(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setChar(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setCharSequence(ILjava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setDouble(ID)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setFloat(IF)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setInt(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setIntLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setLong(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setLongLE(IJ)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setMedium(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setMediumLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setShort(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setShortLE(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->setZero(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public toString(IILjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->toString(IILjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->toString(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record()V

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;->record(Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBoolean(Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeByte(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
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
    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 14
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes(Ljava/io/InputStream;I)I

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
    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 18
    invoke-super {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes(Ljava/nio/channels/FileChannel;JI)I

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
    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 16
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes(Ljava/nio/channels/ScatteringByteChannel;I)I

    move-result p1

    return p1
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 4
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 12
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes(Ljava/nio/ByteBuffer;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes([B)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 10
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeBytes([BII)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeChar(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeCharSequence(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeDouble(D)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeFloat(F)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeInt(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeIntLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeLong(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeLongLE(J)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeMedium(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeMediumLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeMediumLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeShort(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeShortLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeShortLE(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SimpleLeakAwareByteBuf;->leak:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AdvancedLeakAwareByteBuf;->recordLeakNonRefCountingOperation(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;)V

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->writeZero(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
