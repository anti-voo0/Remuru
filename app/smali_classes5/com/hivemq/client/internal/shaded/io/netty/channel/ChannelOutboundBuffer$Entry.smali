.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;
.super Ljava/lang/Object;
.source "ChannelOutboundBuffer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Entry"
.end annotation


# static fields
.field private static final RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field buf:Ljava/nio/ByteBuffer;

.field bufs:[Ljava/nio/ByteBuffer;

.field cancelled:Z

.field count:I

.field private final handle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;",
            ">;"
        }
    .end annotation
.end field

.field msg:Ljava/lang/Object;

.field next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

.field pendingSize:I

.field progress:J

.field promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field total:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry$1;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->newPool(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 12
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->count:I

    .line 4
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V

    return-void
.end method

.method static newInstance(Ljava/lang/Object;IJLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 9
    iput-object p0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 11
    sget p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD:I

    .line 13
    add-int/2addr p1, p0

    .line 14
    iput p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 16
    iput-wide p2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->total:J

    .line 18
    iput-object p4, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 20
    return-object v0
.end method


# virtual methods
.method cancel()I
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    .line 9
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 11
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 13
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 16
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 18
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 20
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 22
    const-wide/16 v1, 0x0

    .line 24
    iput-wide v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->total:J

    .line 26
    iput-wide v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->progress:J

    .line 28
    const/4 v1, 0x0

    .line 29
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->bufs:[Ljava/nio/ByteBuffer;

    .line 31
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->buf:Ljava/nio/ByteBuffer;

    .line 33
    return v0

    .line 34
    :cond_0
    return v1
.end method

.method unguardedRecycle()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 4
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->bufs:[Ljava/nio/ByteBuffer;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->buf:Ljava/nio/ByteBuffer;

    .line 8
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 12
    const-wide/16 v0, 0x0

    .line 14
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->progress:J

    .line 16
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->total:J

    .line 18
    const/4 v0, 0x0

    .line 19
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 21
    const/4 v1, -0x1

    .line 22
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->count:I

    .line 24
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    .line 26
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 28
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;->unguardedRecycle(Ljava/lang/Object;)V

    .line 31
    return-void
.end method

.method unguardedRecycleAndGetNext()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->unguardedRecycle()V

    .line 6
    return-object v0
.end method
