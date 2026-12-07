.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;
.super Ljava/lang/Object;
.source "DefaultMaxMessagesRecvByteBufAllocator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "MaxMessageHandle"
.end annotation


# instance fields
.field private attemptedBytesRead:I

.field private config:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

.field private final defaultMaybeMoreSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

.field private lastBytesRead:I

.field private maxMessagePerRead:I

.field private final respectMaybeMoreData:Z

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;

.field private totalBytesRead:I

.field private totalMessages:I


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;)Z

    .line 9
    move-result p1

    .line 10
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->respectMaybeMoreData:Z

    .line 12
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle$1;

    .line 14
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;)V

    .line 17
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->defaultMaybeMoreSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

    .line 19
    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->attemptedBytesRead:I

    .line 3
    return p0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->lastBytesRead:I

    .line 3
    return p0
.end method


# virtual methods
.method public allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->guess()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->ioBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public attemptedBytesRead()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->attemptedBytesRead:I

    return v0
.end method

.method public attemptedBytesRead(I)V
    .locals 0

    .prologue
    .line 2
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->attemptedBytesRead:I

    return-void
.end method

.method public continueReading()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->defaultMaybeMoreSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->continueReading(Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;)Z

    move-result v0

    return v0
.end method

.method public continueReading(Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;)Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->respectMaybeMoreData:Z

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;->get()Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_0
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalMessages:I

    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->maxMessagePerRead:I

    if-ge p1, v0, :cond_2

    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;)Z

    move-result p1

    if-nez p1, :cond_1

    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalBytesRead:I

    if-lez p1, :cond_2

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final incMessagesRead(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalMessages:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalMessages:I

    .line 6
    return-void
.end method

.method public final lastBytesRead()I
    .locals 1

    .prologue
    .line 3
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->lastBytesRead:I

    return v0
.end method

.method public lastBytesRead(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->lastBytesRead:I

    if-lez p1, :cond_0

    .line 2
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalBytesRead:I

    add-int/2addr v0, p1

    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalBytesRead:I

    :cond_0
    return-void
.end method

.method public readComplete()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public reset(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->config:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;->maxMessagesPerRead()I

    .line 8
    move-result p1

    .line 9
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->maxMessagePerRead:I

    .line 11
    const/4 p1, 0x0

    .line 12
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalBytesRead:I

    .line 14
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalMessages:I

    .line 16
    return-void
.end method

.method protected final totalBytesRead()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;->totalBytesRead:I

    .line 3
    if-gez v0, :cond_0

    .line 5
    const v0, 0x7fffffff

    .line 8
    :cond_0
    return v0
.end method
